@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.news.presentation.screens.options

import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.news.R
import com.example.news.presentation.utils.formatInterval
import com.example.news.presentation.utils.formatLanguage


@Composable
fun OptionsScreen(
    modifier: Modifier = Modifier,
    viewModel: OptionsViewModel = hiltViewModel(),
    toSubscriptionScreen: () -> Unit,
) {
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = {
            viewModel.processCommands(OptionsCommand.NotificationsToggle(it))
        }
    )
    Scaffold(
        modifier = modifier
            .fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.settings_title),
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    Icon(
                        modifier = Modifier
                            .padding(16.dp)
                            .clip(CircleShape)
                            .clickable {
                                toSubscriptionScreen()
                            },
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Go back to subscriptions screen"
                    )
                }
            )
        }
    ) { innerPadding ->
        val state by viewModel.state.collectAsState()
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
        ) {
            CardSpecimen(
                title = stringResource(R.string.search_language),
                description = stringResource(R.string.select_language_for_news_search),
                cardToggle = {
                    SettingsDropdown(
                        modifier = Modifier,
                        items = state.languages,
                        selectedParam = state.language,
                        toStringer = {
                            formatLanguage(it)
                        },
                        onClickedItem = {
                            viewModel.processCommands(OptionsCommand.LanguageChoice(it))
                        }
                    )
                }
            )
            Spacer(Modifier.height(16.dp))
            CardSpecimen(
                modifier = Modifier,
                title = stringResource(R.string.update_interval),
                description = stringResource(R.string.how_often_to_update_news),
                cardToggle = {
                    SettingsDropdown(
                        modifier = Modifier,
                        items = state.intervals,
                        selectedParam = state.interval,
                        toStringer = {
                            formatInterval(it)
                        },
                        onClickedItem = {
                            viewModel.processCommands(OptionsCommand.IntervalChoice(it))
                        }
                    )
                }
            )
            Spacer(Modifier.height(16.dp))
            Toggler(
                title = stringResource(R.string.notifications_title),
                description = stringResource(R.string.show_notifications_about_new_articles),
                checked = state.notificationsEnabled,
                optionToggle = { enabled ->
                    if (enabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        viewModel.processCommands(OptionsCommand.NotificationsToggle(enabled))
                    }
                }
            )
            Spacer(Modifier.height(16.dp))
            Toggler(
                title = stringResource(R.string.update_only_via_wi_fi),
                description = stringResource(R.string.save_mobile_data),
                checked = state.wifiEnabled,
                optionToggle = {
                    viewModel.processCommands(OptionsCommand.WifiOnlyToggle(it))
                }
            )
        }
    }
}



@Composable
private fun CardSpecimen(
    modifier: Modifier = Modifier,
    title: String,
    description: String,
    cardToggle: @Composable () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors()
            .copy(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        ) {
            Text(
                modifier = Modifier.padding(start = 8.dp, top = 8.dp),
                text = title,
                fontWeight = FontWeight.Bold
            )
            Text(
                modifier = Modifier.padding(start = 8.dp),
                text = description,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            cardToggle()
        }
    }
}
@Composable
private fun <T> SettingsDropdown(
    modifier: Modifier = Modifier,
    items: List<T>,
    selectedParam: T,
    toStringer: (T) -> String,
    onClickedItem: (T) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        modifier = modifier.padding(start = 8.dp),
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        TextField(
            value = toStringer(selectedParam),
            onValueChange = {},
            readOnly = true,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable, true)
                .padding(top = 8.dp, bottom = 16.dp),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach {
                DropdownMenuItem(
                    text = { Text(text = toStringer(it)) },
                    onClick = {
                        onClickedItem(it)
                        expanded = false
                    }
                )
            }
        }
    }
}
@Composable
fun Toggler(
    title: String,
    description: String,
    checked: Boolean,
    optionToggle: (Boolean) -> Unit,
) {
    CardSpecimen(
        title = title,
        description = description,
        cardToggle = {
            Switch(
                modifier = Modifier.padding(8.dp),
                checked = checked,
                onCheckedChange = {
                    optionToggle(it)
                }
            )
        }
    )
}