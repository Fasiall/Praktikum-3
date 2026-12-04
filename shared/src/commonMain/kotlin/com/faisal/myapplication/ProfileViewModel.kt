package com.faisal.myapplication

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel that owns the Profile screen state.
 *
 * - Exposes [uiState] as an immutable [StateFlow] so the UI can observe it
 *   with `collectAsStateWithLifecycle()`.
 * - All mutations go through intent-like functions ([startEditing],
 *   [saveProfile], [toggleDarkMode], ...) which keeps the composables free of
 *   business logic.
 * - Dark mode lives here (not in a local `remember`), so it survives
 *   recomposition and configuration changes, and can be shared by the whole app.
 */
class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    /** Draft values used while the edit form is open. */
    private val _draft = MutableStateFlow(ProfileDraft())
    val draft: StateFlow<ProfileDraft> = _draft.asStateFlow()

    // ---- Editing flow -------------------------------------------------------

    /** Opens the edit form, seeding the draft from the current profile. */
    fun startEditing() {
        val current = _uiState.value
        _draft.value = ProfileDraft(
            name = current.name,
            nim = current.nim,
            bio = current.bio,
            email = current.email,
            phone = current.phone,
            location = current.location
        )
        _uiState.update { it.copy(isEditing = true) }
    }

    fun cancelEditing() {
        _uiState.update { it.copy(isEditing = false) }
    }

    fun onNameChange(value: String) = updateDraft { it.copy(name = value) }
    fun onNimChange(value: String) = updateDraft { it.copy(nim = value) }
    fun onBioChange(value: String) = updateDraft { it.copy(bio = value) }
    fun onEmailChange(value: String) = updateDraft { it.copy(email = value) }
    fun onPhoneChange(value: String) = updateDraft { it.copy(phone = value) }
    fun onLocationChange(value: String) = updateDraft { it.copy(location = value) }

    /** Commits the draft into [uiState] and closes the edit form. */
    fun saveProfile() {
        val draft = _draft.value
        _uiState.update {
            it.copy(
                name = draft.name.trim().ifBlank { it.name },
                nim = draft.nim.trim().ifBlank { it.nim },
                bio = draft.bio.trim(),
                email = draft.email.trim(),
                phone = draft.phone.trim(),
                location = draft.location.trim(),
                isEditing = false
            )
        }
    }

    // ---- Dark mode ----------------------------------------------------------

    fun toggleDarkMode() {
        _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }
    }

    fun setDarkMode(enabled: Boolean) {
        _uiState.update { it.copy(isDarkMode = enabled) }
    }

    private inline fun updateDraft(transform: (ProfileDraft) -> ProfileDraft) {
        _draft.update(transform)
    }
}

/** Editable draft for the profile edit form. */
data class ProfileDraft(
    val name: String = "",
    val nim: String = "",
    val bio: String = "",
    val email: String = "",
    val phone: String = "",
    val location: String = ""
)
