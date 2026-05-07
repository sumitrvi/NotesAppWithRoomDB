package com.notes.app.utils

import androidx.room.TypeConverter
import java.sql.Date

class Convertors {

    @TypeConverter
    fun datetolong(date: Date): Long
    {
        return date.time
    }

    @TypeConverter
    fun longtodate(value: Long): Date
    {
        return Date(value)
    }
}