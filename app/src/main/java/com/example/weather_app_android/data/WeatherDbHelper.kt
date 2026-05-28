package com.example.weather_app_android.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// Простая модель для передачи данных в UI
data class LocalWeather(val city: String, val temp: Double, val description: String)

class WeatherDbHelper(context: Context) : SQLiteOpenHelper(context, "weather.db", null, 1) {

    companion object {
        const val TABLE_NAME = "weather_cache"
        const val COLUMN_CITY = "city"
        const val COLUMN_TEMP = "temperature"
        const val COLUMN_DESC = "description"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // Создаем таблицу. Город делаем UNIQUE, чтобы при обновлении погоды старая запись перезаписывалась
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_CITY TEXT UNIQUE,
                $COLUMN_TEMP REAL,
                $COLUMN_DESC TEXT
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // Сохраняем данные из сети в базу
    fun saveWeather(city: String, temp: Double, desc: String) {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_CITY, city)
            put(COLUMN_TEMP, temp)
            put(COLUMN_DESC, desc)
        }
        // Вставляем, а если город уже есть — заменяем данные (кэширование)
        db.insertWithOnConflict(TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE)
        db.close()
    }

    // Достаем данные, если нет интернета
    fun getWeather(city: String): LocalWeather? {
        val db = this.readableDatabase
        val cursor = db.query(
            TABLE_NAME, arrayOf(COLUMN_CITY, COLUMN_TEMP, COLUMN_DESC),
            "$COLUMN_CITY = ?", arrayOf(city),
            null, null, null
        )

        var localWeather: LocalWeather? = null
        if (cursor.moveToFirst()) {
            val temp = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TEMP))
            val desc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESC))
            localWeather = LocalWeather(city, temp, desc)
        }
        cursor.close()
        db.close()
        return localWeather
    }
}