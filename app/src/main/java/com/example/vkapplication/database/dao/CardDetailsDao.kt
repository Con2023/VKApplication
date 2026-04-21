package com.example.vkapplication.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CardDetailsDao {
    @Query("SELECT * FROM card_details WHERE id = :id")
    fun getAppDetails(id: String): Flow<CardDetailsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: CardDetailsEntity)
}