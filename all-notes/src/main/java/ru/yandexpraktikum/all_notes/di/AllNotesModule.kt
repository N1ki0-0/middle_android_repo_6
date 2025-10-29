package ru.yandexpraktikum.all_notes.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import ru.yandexpraktikum.all_notes.domain.interactors.DeleteNoteUsecase
import ru.yandexpraktikum.all_notes.domain.interactors.DeleteNoteUsecaseImpl
import ru.yandexpraktikum.all_notes.domain.interactors.FetchAllNotesUsecase
import ru.yandexpraktikum.all_notes.domain.interactors.FetchAllNotesUsecaseImpl

@Module
@InstallIn(ViewModelComponent::class)
interface AllNotesModule {
    @Binds fun bindFetch(impl: FetchAllNotesUsecaseImpl): FetchAllNotesUsecase
    @Binds fun bindDelete(impl: DeleteNoteUsecaseImpl): DeleteNoteUsecase
}