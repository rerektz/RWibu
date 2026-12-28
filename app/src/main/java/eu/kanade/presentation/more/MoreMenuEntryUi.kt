package eu.kanade.presentation.more

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Hub
import androidx.compose.material.icons.outlined.NewReleases
import androidx.compose.material.icons.outlined.ReportProblem
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import eu.kanade.tachiyomi.ui.more.MoreEntryId
import tachiyomi.i18n.aniyomi.AYMR
import tachiyomi.presentation.core.i18n.stringResource

/**
 * Single source of truth for the label of a «More» screen entry, shared by the screen itself and by
 * the menu customization screen so a renamed entry cannot drift apart.
 *
 * [movedTabTitle] is resolved by the caller: it comes from `navStyle.moreTab.options`, which may only
 * be read inside the bottom-nav tab navigator.
 */
@Composable
internal fun MoreEntryTitle(
    id: MoreEntryId,
    movedTabTitle: String,
): String {
    return when (id) {
        MoreEntryId.MOVED_TAB -> movedTabTitle
        MoreEntryId.SETTINGS -> stringResource(AYMR.strings.aurora_settings)
        MoreEntryId.DATA_STORAGE -> stringResource(AYMR.strings.aurora_data_storage)
        MoreEntryId.DOWNLOADS -> stringResource(AYMR.strings.aurora_downloads)
        MoreEntryId.ABOUT -> stringResource(AYMR.strings.aurora_about)
        MoreEntryId.LATTICE_GRID -> stringResource(AYMR.strings.lattice_open_manual)
        MoreEntryId.DEBUG_APP_UPDATE -> stringResource(AYMR.strings.debug_app_update_preview)
        MoreEntryId.DEBUG_CHANGELOG -> stringResource(AYMR.strings.debug_updated_changelog_preview)
        MoreEntryId.DEBUG_RESET_HEART -> stringResource(AYMR.strings.debug_reset_aurora_heart)
        MoreEntryId.DEBUG_RESET_LATTICE -> stringResource(AYMR.strings.debug_reset_lattice_resonance)
        MoreEntryId.DEBUG_FORCE_BREACH -> stringResource(AYMR.strings.debug_force_lattice_breach)
        MoreEntryId.DEBUG_CRYSTAL -> stringResource(AYMR.strings.crystal_debug_title)
    }
}

/** Icon of a «More» screen entry; [movedTabIcon] is `navStyle.moreIcon` resolved by the caller. */
internal fun moreEntryIcon(
    id: MoreEntryId,
    movedTabIcon: ImageVector,
): ImageVector {
    return when (id) {
        MoreEntryId.MOVED_TAB -> movedTabIcon
        MoreEntryId.SETTINGS -> Icons.Filled.Settings
        MoreEntryId.DATA_STORAGE -> Icons.Outlined.Storage
        MoreEntryId.DOWNLOADS -> Icons.Filled.Download
        MoreEntryId.ABOUT -> Icons.Filled.Info
        MoreEntryId.LATTICE_GRID -> Icons.Outlined.Hub
        MoreEntryId.DEBUG_APP_UPDATE -> Icons.Outlined.NewReleases
        MoreEntryId.DEBUG_CHANGELOG -> Icons.Outlined.NewReleases
        MoreEntryId.DEBUG_RESET_HEART -> Icons.Outlined.ReportProblem
        MoreEntryId.DEBUG_RESET_LATTICE -> Icons.Outlined.ReportProblem
        MoreEntryId.DEBUG_FORCE_BREACH -> Icons.Outlined.NewReleases
        MoreEntryId.DEBUG_CRYSTAL -> Icons.Outlined.NewReleases
    }
}
