package com.candleflow.app.core.data.local.converters

import androidx.room.TypeConverter
import com.candleflow.app.core.domain.models.TransactionType

class TransactionTypeConverter {
    @TypeConverter
    fun fromSide(type: TransactionType): String = type.name

    @TypeConverter
    fun toSide(value: String): TransactionType = TransactionType.valueOf(value)
}