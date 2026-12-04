package com.faisal.myapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.faisal.myapplication.components.InfoItem
import com.faisal.myapplication.components.ProfileCard
import com.faisal.myapplication.components.ProfileHeader
import myapplication.shared.generated.resources.Res
import myapplication.shared.generated.resources.profil
import org.jetbrains.compose.resources.painterResource

/**
 * Stateless profile screen.
 *
 * It only receives [state] and emits events through callbacks: this is the
 * "state hoisting" pattern — the composable holds no business state of its own,
 * the [ProfileViewModel] does.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    state: ProfileUiState,
    onContactClick: () -> Unit,
    onEditClick: () -> Unit,
    onToggleDarkMode: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("My Profile App", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileHeader(
                name = state.name,
                role = "NIM : ${state.nim}",
                bio = state.bio,
                avatarPainter = painterResource(Res.drawable.profil)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onContactClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Hubungi Saya")
                }
                FilledTonalButton(
                    onClick = onEditClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Edit Profil")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            ProfileCard(title = "Informasi Kontak") {
                InfoItem(
                    icon = Icons.Default.Email,
                    label = "Email",
                    value = state.email,
                    onClick = onContactClick
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))

                InfoItem(
                    icon = Icons.Default.Phone,
                    label = "Telepon",
                    value = state.phone,
                    onClick = onContactClick
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))

                InfoItem(
                    icon = Icons.Default.LocationOn,
                    label = "Lokasi",
                    value = state.location,
                    onClick = onContactClick
                )
            }

            // Dark mode card — its value comes from the ViewModel state.
            ProfileCard(title = "Tampilan") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Mode Gelap",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = if (state.isDarkMode) "Aktif" else "Nonaktif",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                    Switch(
                        checked = state.isDarkMode,
                        onCheckedChange = { onToggleDarkMode() }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
