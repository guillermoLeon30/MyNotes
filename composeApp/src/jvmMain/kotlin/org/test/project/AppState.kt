package org.test.project

import androidx.compose.runtime.mutableStateOf
import kotlin.concurrent.thread

class AppState{
    val state = mutableStateOf(UiState())

    fun loadNotes() {
        thread {
//            state.value = UiState(loading = true)
//            state.update { UiState(loading = true) }
            state.update { it.copy(loading = true) }
//            getNotes { state.value = UiState(notes = it, loading = false) }
            getNotes { notes -> state.update { UiState(notes = notes) } }
        }
    }

    data class UiState(
        val notes: List<Note>? = null,
        val loading: Boolean = false
    )
}
