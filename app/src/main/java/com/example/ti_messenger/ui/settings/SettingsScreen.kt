package com.example.ti_messenger.ui.settings

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.util.TableInfo
import com.example.ti_messenger.R
import com.example.ti_messenger.data.Message
import com.example.ti_messenger.ui.AppViewModelProvider
import com.example.ti_messenger.ui.profile.ContactProfileScreen
import com.example.ti_messenger.ui.theme.TI_MessengerTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun SettingsScreen(modifier: Modifier = Modifier,
                   onThemeSwitch: (Int) -> Unit,
                   onDarkModeSwitch: () -> Unit,
                   isDarkTheme: Boolean,
                   settingsViewModel: SettingsViewModel){
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        item { ProfilePicture(settingsViewModel = settingsViewModel)
            HorizontalDivider(Modifier.fillMaxWidth(), thickness = 1.dp, color = MaterialTheme.colorScheme.primaryContainer)
        }

        item { AccountInformation(settingsViewModel = settingsViewModel)
            HorizontalDivider(Modifier.fillMaxWidth(), thickness = 1.dp, color = MaterialTheme.colorScheme.primaryContainer)
        }
        item { ThemeSelection(onThemeSwitch = onThemeSwitch,onDarkModeSwitch = onDarkModeSwitch, isDarkTheme = isDarkTheme)
                 HorizontalDivider(Modifier.fillMaxWidth(), thickness = 1.dp, color = MaterialTheme.colorScheme.primaryContainer)}

    }
}

@Composable
fun ProfilePicture(modifier: Modifier = Modifier, settingsViewModel: SettingsViewModel){
    val profilePicPath = settingsViewModel.profilePic.collectAsStateWithLifecycle()
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) {
        it?.let(settingsViewModel::setProfilePic)
    }
    val bitmap by produceState<ImageBitmap?>(null, profilePicPath.value) {
        value = profilePicPath.value?.let {
            withContext(Dispatchers.IO) {
                BitmapFactory.decodeFile(it, BitmapFactory.Options().apply { inSampleSize = 4 })
                    ?.asImageBitmap()
            }
        }
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .background(color = MaterialTheme.colorScheme.background)
            .padding(60.dp)) {
        Image(
            painter = bitmap?.let { BitmapPainter(it) } ?: painterResource(R.drawable.pfp_placeholder),
            contentDescription = stringResource(R.string.your_profile_picture),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .clickable {
                    launcher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                }
        )
        Text(
            text = stringResource(R.string.place_holder),
        )
    }
}

@Composable
fun AccountInformation(modifier: Modifier = Modifier, settingsViewModel: SettingsViewModel){
    val phoneNumber = settingsViewModel.phoneNumber.collectAsStateWithLifecycle()
    val userName = settingsViewModel.userName.collectAsStateWithLifecycle()
    val bio = settingsViewModel.bio.collectAsStateWithLifecycle()

    var editing by remember { mutableStateOf<Int?>(null) }
    var editSettingAccount by remember { mutableStateOf("") }
    editing?.let { changing ->
        AlertDialog(
            onDismissRequest = { editing = null },
            title = {
                when (changing) {
                    0 -> Text(text = stringResource(R.string.editing_phone_number))
                    1 -> Text(text = stringResource(R.string.editing_user_name))
                    2 -> Text(text = stringResource(R.string.editing_bio))
                }
            },
            text = { OutlinedTextField(value = editSettingAccount, onValueChange = { editSettingAccount = it }) },
            confirmButton = {
                TextButton(onClick = {
                    when (changing) {
                        0 -> (settingsViewModel::setPhoneNumber)(editSettingAccount)
                        1 -> ((settingsViewModel::setUserName)(editSettingAccount))
                        2 -> (settingsViewModel::setBio)(editSettingAccount)
                    }

                    editing = null
                }) { Text(stringResource(R.string.save)) }
            },
            dismissButton = {
                TextButton(onClick = { editing = null }) { Text(stringResource(R.string.cancel)) }
            }
        )
    }

    Column(modifier = Modifier
        .background(color = MaterialTheme.colorScheme.background)
        .fillMaxWidth()
        .padding(top = 5.dp, start = 10.dp, end = 10.dp, bottom = 10.dp)) {
        Text(
            text = stringResource(R.string.account),
            fontWeight = MaterialTheme.typography.headlineMedium.fontWeight,
            fontStyle = MaterialTheme.typography.headlineMedium.fontStyle,
            fontSize = MaterialTheme.typography.headlineMedium.fontSize,
            color = MaterialTheme.typography.headlineMedium.color
        )
        Card(
            modifier = Modifier
                .background(color = MaterialTheme.colorScheme.background)
                .fillMaxWidth()
                .padding(8.dp)
                .clickable(onClick = { editing = 0 }),
            shape = RoundedCornerShape(4.dp),
            colors = CardColors(
                containerColor = MaterialTheme.colorScheme.background,
                contentColor = MaterialTheme.colorScheme.onBackground,
                disabledContainerColor = MaterialTheme.colorScheme.errorContainer,
                disabledContentColor = MaterialTheme.colorScheme.onErrorContainer
            )

        )
        {
            Text(text = phoneNumber.value)
            Text(text = "Tap to change phone number",
                fontWeight = MaterialTheme.typography.labelSmall.fontWeight,
                fontStyle = MaterialTheme.typography.labelSmall.fontStyle,
                fontSize = MaterialTheme.typography.labelSmall.fontSize,
                color = MaterialTheme.typography.labelSmall.color
            )
        }
        HorizontalDivider(Modifier.fillMaxWidth(), thickness = 1.dp, color = MaterialTheme.colorScheme.secondaryContainer)
        Card(
            modifier = Modifier
                .background(color = MaterialTheme.colorScheme.background)
                .fillMaxWidth()
                .padding(8.dp)
                .clickable(onClick = { editing = 1 }),
            shape = RoundedCornerShape(4.dp),
            colors = CardColors(
                containerColor = MaterialTheme.colorScheme.background,
                contentColor = MaterialTheme.colorScheme.onBackground,
                disabledContainerColor = MaterialTheme.colorScheme.errorContainer,
                disabledContentColor = MaterialTheme.colorScheme.onErrorContainer
            )
        ){
            Text(text = "@" + userName.value)
            Text(text = "Tap to change username",
                fontWeight = MaterialTheme.typography.labelSmall.fontWeight,
                fontStyle = MaterialTheme.typography.labelSmall.fontStyle,
                fontSize = MaterialTheme.typography.labelSmall.fontSize,
                color = MaterialTheme.typography.labelSmall.color)
        }
        HorizontalDivider(Modifier.fillMaxWidth(), thickness = 1.dp, color = MaterialTheme.colorScheme.secondaryContainer)

        Card(
            modifier = Modifier
                .background(color = MaterialTheme.colorScheme.background)
                .fillMaxWidth()
                .padding(8.dp)
                .clickable(onClick = { editing = 2 }),
            shape = RoundedCornerShape(4.dp),
            colors = CardColors(
                containerColor = MaterialTheme.colorScheme.background,
                contentColor = MaterialTheme.colorScheme.onBackground,
                disabledContainerColor = MaterialTheme.colorScheme.errorContainer,
                disabledContentColor = MaterialTheme.colorScheme.onErrorContainer
            )
        ){
            Text(text = bio.value)
            Text(text = "Tap to change bio",
                fontWeight = MaterialTheme.typography.labelSmall.fontWeight,
                fontStyle = MaterialTheme.typography.labelSmall.fontStyle,
                fontSize = MaterialTheme.typography.labelSmall.fontSize,
                color = MaterialTheme.typography.labelSmall.color)
        }
        HorizontalDivider(Modifier.fillMaxWidth(), thickness = 1.dp, color = MaterialTheme.colorScheme.secondaryContainer)

    }
}

@Composable
fun ThemeSelection(modifier: Modifier = Modifier,
                   onThemeSwitch: (Int) -> Unit,
                   onDarkModeSwitch: () -> Unit,
                   isDarkTheme: Boolean){
    Column(modifier = Modifier
        .background(color = MaterialTheme.colorScheme.background)
        .fillMaxWidth()
        .padding(top = 5.dp, start = 10.dp, end = 10.dp, bottom = 10.dp)) {
        Text(
            text = stringResource(R.string.theme),
            fontWeight = MaterialTheme.typography.headlineMedium.fontWeight,
            fontStyle = MaterialTheme.typography.headlineMedium.fontStyle,
            fontSize = MaterialTheme.typography.headlineMedium.fontSize,
            color = MaterialTheme.typography.headlineMedium.color
        )
        Row(verticalAlignment = Alignment.CenterVertically){
            IconButton(onClick = onDarkModeSwitch,
            ){
                Image(
                    painter = if (isDarkTheme) painterResource(R.drawable.baseline_dark_mode_24) else painterResource(R.drawable.baseline_wb_sunny_24),
                    contentDescription = stringResource(R.string.settings),
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.secondary)
                )
            }
            Text("Toggle Light/Dark Mode")
        }
        Row(){
            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally){
                IconButton(onClick = { onThemeSwitch(0) }, shape = RoundedCornerShape(0.dp)
                ){
                    Image(
                        painter = if (isDarkTheme) painterResource(R.drawable.light_theme_aero_plastic) else painterResource(R.drawable.dark_theme_aero_plastic),
                        contentDescription = stringResource(R.string.settings),
                    )
                }
                Text("Aero Plastic")
            }
            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(1.dp)){
                IconButton(onClick = { onThemeSwitch(2) }, shape = RoundedCornerShape(0.dp)
                ){
                    Image(
                        painter = if (isDarkTheme) painterResource(R.drawable.light_theme_caramel) else painterResource(R.drawable.dark_theme_caramel),
                        contentDescription = stringResource(R.string.settings),
                    )
                }
                Text("Caramel")
            }
            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally){
                IconButton(onClick = { onThemeSwitch(4) }, shape = RoundedCornerShape(0.dp)
                ){
                    Image(
                        painter = if (isDarkTheme) painterResource(R.drawable.light_theme_valentine) else painterResource(R.drawable.dark_theme_valentine),
                        contentDescription = stringResource(R.string.settings),
                    )
                }
                Text("Valentine")
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SettingsScreenPreview() {
    TI_MessengerTheme {
        SettingsScreen(onThemeSwitch = {}, onDarkModeSwitch = {}, isDarkTheme = false, settingsViewModel = viewModel(factory = AppViewModelProvider.Factory)
        )
    }
}