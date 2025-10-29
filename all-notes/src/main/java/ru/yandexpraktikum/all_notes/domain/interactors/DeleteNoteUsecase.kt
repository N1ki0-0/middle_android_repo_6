package ru.yandexpraktikum.all_notes.domain.interactors

import ru.yandexpraktikum.core.domain.model.Note

fun interface DeleteNoteUsecase {
    suspend operator fun invoke(note: Note)
}