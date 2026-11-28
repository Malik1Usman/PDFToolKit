package com.example.pdftoolkit.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Article
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pdftoolkit.R
import com.example.pdftoolkit.ui.screens.history.HistoryViewModel
import com.example.pdftoolkit.ui.theme.AppColors
import com.example.pdftoolkit.ui.theme.AppTextStyle
import com.example.pdftoolkit.ui.theme.PdfToolkitTheme

/* ----------------------------- Models ----------------------------- */

private data class RecentDoc(
    val name: String,
    val size: String,
    val pages: Int,
    val time: String,
    val timeHighlight: Boolean,
    val icon: ImageVector,
    val iconBg: Color,
    val accent: Color,
    val path: String = ""
)

/* ----------------------------- Sample data (jab history khali ho) ----------------------------- */

private val recentDocs = listOf(
    RecentDoc("Q3_Financial_Report_Final.pdf", "4.2 MB", 28, "10:45 AM", true, Icons.Outlined.Description, AppColors.PrimaryTint, AppColors.Primary),
    RecentDoc("Signed_Lease_Agreement.pdf", "1.8 MB", 6, "Yesterday", false, Icons.Outlined.Article, AppColors.TealTint, AppColors.Teal),
    RecentDoc("Tax_Deductions_2024.pdf", "850 KB", 4, "Oct 14", false, Icons.Outlined.Description, AppColors.SurfaceSofter, AppColors.Primary)
)

private val ScreenPadding = 16.dp

/* ----------------------------- Screen ----------------------------- */

/**
 * Home sirf 2 cheezein dikhata hai:
 *  1) Select / Scan hero card
 *  2) Recent Documents (+ "See All" -> separate History screen)
 * Saare tools ab Tools tab mein hain.
 */
@Composable
fun HomeScreen(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    viewModel: HistoryViewModel = viewModel(),
    onChooseFiles: () -> Unit = {},
    onCameraScan: () -> Unit = {},
    onSeeAllClick: () -> Unit = {},
    onDocClick: (String) -> Unit = {},
    onDocMoreClick: (String) -> Unit = {}
) {
    val dbEntities by viewModel.historyList.collectAsState()

    val docs = remember(dbEntities) {
        if (dbEntities.isNotEmpty()) {
            dbEntities.take(5).map { entity ->
                val isScan = entity.toolType == "SCAN" || entity.fileName.endsWith(".jpg", true) || entity.fileName.endsWith(".png", true)
                RecentDoc(
                    name = entity.fileName,
                    size = entity.fileSize,
                    pages = entity.pageCount.coerceAtLeast(1),
                    time = entity.timeFormatted,
                    timeHighlight = entity.groupName == "TODAY",
                    icon = if (isScan) Icons.Outlined.Image else Icons.Outlined.Description,
                    iconBg = if (isScan) AppColors.TealTint else AppColors.PrimaryTint,
                    accent = if (isScan) AppColors.Teal else AppColors.Primary,
                    path = entity.filePath
                )
            }
        } else {
            recentDocs
        }
    }

    val layoutDirection = LocalLayoutDirection.current
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(
                start = contentPadding.calculateStartPadding(layoutDirection),
                end = contentPadding.calculateEndPadding(layoutDirection),
                top = contentPadding.calculateTopPadding() + 12.dp,
                bottom = contentPadding.calculateBottomPadding() + 24.dp
            )
    ) {
        HeroCard(
            onChooseFiles = onChooseFiles,
            onCameraScan = onCameraScan,
            modifier = Modifier.padding(horizontal = ScreenPadding)
        )

        Spacer(Modifier.height(24.dp))
        RecentDocumentsSection(
            docs = docs,
            onSeeAllClick = onSeeAllClick,
            onDocClick = onDocClick,
            onDocMoreClick = onDocMoreClick,
            modifier = Modifier.padding(horizontal = ScreenPadding)
        )
    }
}

/* ----------------------------- Hero card ----------------------------- */

@Composable
private fun HeroCard(
    onChooseFiles: () -> Unit,
    onCameraScan: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(1.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(AppColors.HeroGradientStart, AppColors.SurfaceTint, AppColors.SurfaceSoft)
                )
            )
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(96.dp)
                .clip(CircleShape)
                .background(AppColors.HeroGlow)
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(AppColors.PrimaryTint)
                            .padding(horizontal = 10.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.Bolt, null, tint = AppColors.Primary, modifier = Modifier.size(12.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.home_badge_fast_secure),
                            style = AppTextStyle.Caption11Medium,
                            color = AppColors.Primary
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = stringResource(R.string.home_hero_title),
                        style = AppTextStyle.Title22SemiBold,
                        color = AppColors.TextPrimary
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = stringResource(R.string.home_hero_subtitle),
                        style = AppTextStyle.Label12Regular,
                        color = AppColors.TextSecondary
                    )
                }

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .shadow(1.dp, RoundedCornerShape(12.dp))
                        .clip(RoundedCornerShape(12.dp))
                        .background(AppColors.Surface),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.PictureAsPdf, null, tint = AppColors.Primary, modifier = Modifier.size(24.dp))
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                HeroButton(
                    text = stringResource(R.string.home_choose_files),
                    icon = Icons.Outlined.FolderOpen,
                    color = AppColors.PrimaryButton,
                    onClick = onChooseFiles,
                    modifier = Modifier.weight(1f),
                    elevation = 4.dp
                )
                HeroButton(
                    text = stringResource(R.string.home_camera_scan),
                    icon = Icons.Outlined.CameraAlt,
                    color = AppColors.Teal,
                    onClick = onCameraScan,
                    modifier = Modifier.weight(1f),
                    elevation = 1.dp
                )
            }
        }
    }
}

@Composable
private fun HeroButton(
    text: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    elevation: Dp = 1.dp
) {
    Row(
        modifier = modifier
            .height(48.dp)
            .shadow(elevation, RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .background(color)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(icon, null, tint = Color.White, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(8.dp))
        Text(text = text, style = AppTextStyle.Button14SemiBold, color = Color.White, maxLines = 1)
    }
}

/* ----------------------------- Recent documents ----------------------------- */

@Composable
private fun RecentDocumentsSection(
    docs: List<RecentDoc>,
    onSeeAllClick: () -> Unit,
    onDocClick: (String) -> Unit,
    onDocMoreClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.History, null, tint = AppColors.Primary, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.home_recent_documents),
                    style = AppTextStyle.Title16Medium,
                    color = AppColors.TextPrimary
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onSeeAllClick)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = stringResource(R.string.home_see_all),
                    style = AppTextStyle.Button14SemiBold,
                    color = AppColors.Primary
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            docs.forEach { doc ->
                val targetPath = doc.path.ifEmpty { doc.name }
                RecentDocItem(
                    doc = doc,
                    onClick = { onDocClick(targetPath) },
                    onMoreClick = { onDocMoreClick(targetPath) }
                )
            }
        }
    }
}

@Composable
private fun RecentDocItem(doc: RecentDoc, onClick: () -> Unit, onMoreClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(1.dp, RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .background(AppColors.Surface)
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(doc.iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(doc.icon, null, tint = doc.accent, modifier = Modifier.size(22.dp))
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 4.dp, bottom = 4.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(doc.accent)
                    .padding(horizontal = 4.dp)
            ) {
                Text(
                    text = stringResource(R.string.pdf_badge),
                    style = AppTextStyle.Badge9Bold,
                    color = Color.White
                )
            }
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = doc.name,
                style = AppTextStyle.Body14Medium,
                color = AppColors.TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                MetaText(doc.size)
                MetaText(stringResource(R.string.bullet_separator))
                MetaText(stringResource(R.string.doc_pages_format, doc.pages))
                MetaText(stringResource(R.string.bullet_separator))
                if (doc.timeHighlight) {
                    Text(
                        text = doc.time,
                        style = AppTextStyle.Label12Regular.copy(fontWeight = FontWeight.Medium),
                        color = AppColors.Teal,
                        maxLines = 1
                    )
                } else {
                    MetaText(doc.time)
                }
            }
        }

        IconButton(onClick = onMoreClick, modifier = Modifier.size(40.dp)) {
            Icon(
                Icons.Outlined.MoreVert,
                contentDescription = stringResource(R.string.cd_document_options, doc.name),
                tint = AppColors.TextSecondary,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun MetaText(text: String) {
    Text(text = text, style = AppTextStyle.Label12Regular, color = AppColors.TextSecondary, maxLines = 1)
}

/* ----------------------------- Preview ----------------------------- */

@Preview(showBackground = true, widthDp = 390, heightDp = 800)
@Composable
fun HomeScreenPreview() {
    PdfToolkitTheme({ HomeScreen(contentPadding = PaddingValues(0.dp)) },)
}
