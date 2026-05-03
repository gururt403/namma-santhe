package com.nammasanthe.ledger.data.local.converter

import androidx.room.TypeConverter
import com.nammasanthe.ledger.domain.model.TransactionType

class TransactionTypeConverter {
    @TypeConverter
    fun fromType(type: TransactionType): String = type.name

    @TypeConverter
    fun toType(value: String): TransactionType = TransactionType.valueOf(value)
}
