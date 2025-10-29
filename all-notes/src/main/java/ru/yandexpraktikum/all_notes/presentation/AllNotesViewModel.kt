package ru.yandexpraktikum.all_notes.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.yandexpraktikum.all_notes.domain.interactors.DeleteNoteUsecase
import ru.yandexpraktikum.all_notes.domain.interactors.FetchAllNotesUsecase
import ru.yandexpraktikum.core.presentation.mappers.PresentationNoteMapper
import ru.yandexpraktikum.core.presentation.model.NoteUi
import javax.inject.Inject

@HiltViewModel
class AllNotesViewModel @Inject constructor(
    fetchAllNotesUsecase: FetchAllNotesUsecase,
    private val deleteNoteUsecase: DeleteNoteUsecase,
    private val mapper: PresentationNoteMapper
) : ViewModel() {

    val notes: StateFlow<List<NoteUi>> =
        fetchAllNotesUsecase()
            .map { it.map(mapper::mapToUi) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun deleteNote(note: NoteUi) {
        viewModelScope.launch {
            deleteNoteUsecase(mapper.mapToDomain(note))
        }
    }
}