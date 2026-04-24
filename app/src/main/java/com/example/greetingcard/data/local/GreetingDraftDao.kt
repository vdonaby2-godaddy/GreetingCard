package com.example.greetingcard.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface GreetingDraftDao {

    @Query("SELECT * FROM greeting_draft WHERE id = ${GreetingDraftEntity.SINGLE_ROW_ID}")
    suspend fun getDraft(): GreetingDraftEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(draft: GreetingDraftEntity)
}
