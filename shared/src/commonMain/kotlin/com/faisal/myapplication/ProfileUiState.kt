package com.faisal.myapplication

/**
 * Immutable representation of everything the Profile screen needs to render.
 *
 * Keeping all UI-relevant data in a single immutable state object makes the
 * screen a pure function of state, which is the core idea of MVVM + UDF
 * (unidirectional data flow) in Compose.
 */
data class ProfileUiState(
    val name: String = "Faisal H. Sinambela",
    val nim: String = "124140040",
    val bio: String = "Mahasiswa Teknik Informatika di Institut Teknologi Sumatera",
    val email: String = "faisallnambula@gmail.com",
    val phone: String = "+62 812-3456-0000",
    val location: String = "Pemda, Lampung Selatan, Lampung",
    val isEditing: Boolean = false,
    val isDarkMode: Boolean = false
)
