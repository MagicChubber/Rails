package com.aimicor.typesafenavcompose.videoplayer.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aimicor.typesafenavcompose.videoplayer.presentation.state.VideoPlayerEvent
import com.aimicor.typesafenavcompose.videoplayer.presentation.state.VideoPlayerUiState

@Composable
fun VideoPlayerUiContent(
    state: VideoPlayerUiState,
    event: (VideoPlayerEvent) -> Unit
) {
    val playerModifier = Modifier
        .fillMaxWidth()
        .padding(WindowInsets.statusBars.asPaddingValues())
        .aspectRatio(16f / 9f)
    Box {
        LazyColumn(modifier = Modifier.padding(top = 10.dp)) {
            item { Spacer (playerModifier) }
            items(
                items = state.videos,
                key = { item -> item.video.id }
            ) {
                ShowVideoRailItem(it) {
                    event(VideoPlayerEvent.VideoSelected(it.video))
                }
            }
        }
        ShowVideoPlayer(playerModifier, state.videoPlayingState)
    }
}