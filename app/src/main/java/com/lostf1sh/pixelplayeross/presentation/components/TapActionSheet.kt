package com.lostf1sh.pixelplayeross.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lostf1sh.pixelplayeross.R
import com.lostf1sh.pixelplayeross.data.model.Song
import com.lostf1sh.pixelplayeross.data.preferences.TapAction
import com.lostf1sh.pixelplayeross.presentation.viewmodel.PlayerViewModel

/**
 * Collects the pending tap itself, so the big player sheet that hosts it
 * does not redraw when the sheet opens or closes.
 */
@Composable
fun TapActionSheetHost(playerViewModel: PlayerViewModel) {
    val pendingSong by playerViewModel.pendingTapSong.collectAsStateWithLifecycle()
    val song = pendingSong ?: return
    TapActionSheet(
        song = song,
        onChoice = { playerViewModel.confirmPendingTap(it) },
        onDismiss = { playerViewModel.dismissPendingTap() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TapActionSheet(
    song: Song,
    onChoice: (TapAction) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(bottom = 16.dp)
        ) {
            Text(
                text = song.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            Text(
                text = song.displayArtist,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            Spacer(Modifier.height(12.dp))
            TapChoiceRow(R.drawable.rounded_play_arrow_24, R.string.setcat_tap_action_play_now) {
                onChoice(TapAction.PLAY_NOW)
            }
            TapChoiceRow(R.drawable.rounded_skip_next_24, R.string.setcat_tap_action_play_next) {
                onChoice(TapAction.PLAY_NEXT)
            }
            TapChoiceRow(R.drawable.rounded_queue_music_24, R.string.setcat_tap_action_add_to_queue) {
                onChoice(TapAction.ADD_TO_QUEUE)
            }
        }
    }
}

@Composable
private fun TapChoiceRow(iconRes: Int, labelRes: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(labelRes),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
