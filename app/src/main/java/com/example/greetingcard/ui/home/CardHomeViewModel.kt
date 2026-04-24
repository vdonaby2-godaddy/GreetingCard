package com.example.greetingcard.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.greetingcard.data.local.GreetingDraftDao
import com.example.greetingcard.data.local.GreetingDraftEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CardHomeViewModel @Inject constructor(
    private val draftDao: GreetingDraftDao,
) : ViewModel() {

    suspend fun loadDraftOnce(): GreetingDraftEntity? = draftDao.getDraft()

    fun saveDraft(recipientName: String, message: String, onFinished: (draftRowId: Int) -> Unit) {
        viewModelScope.launch {
            val rowId = GreetingDraftEntity.SINGLE_ROW_ID
            draftDao.upsert(
                GreetingDraftEntity(
                    id = rowId,
                    recipientName = recipientName,
                    message = message,
                    updatedAtMillis = System.currentTimeMillis(),
                ),
            )
            onFinished(rowId)
        }
    }
}
