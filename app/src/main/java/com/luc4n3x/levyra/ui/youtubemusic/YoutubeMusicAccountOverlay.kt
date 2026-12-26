package com.luc4n3x.levyra.ui.youtubemusic

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.luc4n3x.levyra.ui.tv.levyraTvOverlay
import com.luc4n3x.levyra.viewmodel.LevyraViewModel
import com.luc4n3x.levyra.viewmodel.youtubemusic.YoutubeMusicAccountViewModel

@Composable
internal fun YoutubeMusicAccountOverlay(
    viewModel: LevyraViewModel,
    accountViewModel: YoutubeMusicAccountViewModel,
    languageCode: String,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier.fillMaxSize().levyraTvOverlay()) {
        YoutubeMusicAccountScreen(
            viewModel = accountViewModel,
            languageCode = languageCode,
            onPlay = { tracks, track -> onClose(); viewModel.playFrom(tracks, track) },
            onArtist = viewModel::openArtistFromHit,
            onImported = viewModel::refreshYoutubeMusicImports,
            onClose = onClose
        )
    }
}
