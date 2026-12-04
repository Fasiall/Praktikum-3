package com.faisal.myapplication

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Root composable.
 *
 * - Creates the [ProfileViewModel] (survives configuration changes).
 * - Collects its [ProfileUiState] and edit draft as Compose state.
 * - Switches between [ProfileScreen] and [EditProfileScreen] based on
 *   `state.isEditing` — no navigation library needed for this exercise.
 * - Applies dark/light [MaterialTheme] from the ViewModel state.
 */
@Composable
fun App(viewModel: ProfileViewModel = viewModel { ProfileViewModel() }) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val draft by viewModel.draft.collectAsStateWithLifecycle()

    // Dark mode comes from the ViewModel, defaulting to the system setting.
    val darkTheme = state.isDarkMode || isSystemInDarkTheme()

    MaterialTheme(
        colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme()
    ) {
        if (state.isEditing) {
            EditProfileScreen(
                draft = draft,
                onNameChange = viewModel::onNameChange,
                onNimChange = viewModel::onNimChange,
                onBioChange = viewModel::onBioChange,
                onEmailChange = viewModel::onEmailChange,
                onPhoneChange = viewModel::onPhoneChange,
                onLocationChange = viewModel::onLocationChange,
                onSave = viewModel::saveProfile,
                onCancel = viewModel::cancelEditing
            )
        } else {
            ProfileScreen(
                state = state,
                onContactClick = {},
                onEditClick = viewModel::startEditing,
                onToggleDarkMode = viewModel::toggleDarkMode
            )
        }
    }
}
