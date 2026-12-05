package eu.darken.sdmse.common.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import eu.darken.sdmse.common.ui.R

/**
 * Obrix Cleaner mascot.
 *
 * The upstream project draws an animated (Lottie) character plus seasonal hats. Both the animation
 * and its still frame are assets the upstream repository does NOT license under GPLv3, so this fork
 * replaces them with an original vector mascot. The public API is kept identical so call sites did
 * not have to change; the seasonal variants render the same mascot.
 */
sealed interface SdmMascotMode {
    data object Animated : SdmMascotMode
    data object Halloween : SdmMascotMode
    data object Christmas : SdmMascotMode
    data object NewYear : SdmMascotMode
    data object Party : SdmMascotMode
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun SdmMascot(
    modifier: Modifier = Modifier,
    mode: SdmMascotMode = SdmMascotMode.Animated,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(R.drawable.obrix_mascot),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
        )
    }
}
