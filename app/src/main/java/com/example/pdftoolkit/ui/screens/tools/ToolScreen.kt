package com.example.pdftoolkit.ui.screens.tools

import androidx.annotation.StringRes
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CallSplit
import androidx.compose.material.icons.outlined.Compress
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.LibraryAdd
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MergeType
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.PictureInPictureAlt
import androidx.compose.material.icons.outlined.RotateRight
import androidx.compose.material.icons.outlined.SwapVert
import androidx.compose.material.icons.outlined.TextFields
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pdftoolkit.R
import com.example.pdftoolkit.ui.theme.AppColors
import com.example.pdftoolkit.ui.theme.AppTextStyle
import com.example.pdftoolkit.ui.theme.PdfToolkitTheme

/* ----------------------------- Models ----------------------------- */

private data class ToolItem(
    @StringRes val title: Int,
    @StringRes val subtitle: Int,
    val icon: ImageVector,
    val iconBg: Color,
    val iconTint: Color,
    @StringRes val badge: Int? = null,
    val badgeBg: Color = AppColors.PrimaryTint,
    val badgeTextColor: Color = AppColors.Primary
)

private data class ToolCategory(
    @StringRes val title: Int,
    val icon: ImageVector,
    val tools: List<ToolItem>
)

/* ----------------------------- Tool list ----------------------------- */

private val categories = listOf(
    ToolCategory(
        title = R.string.tools_popular,
        icon = Icons.Outlined.MergeType,
        tools = listOf(
            ToolItem(R.string.tool_merge_pdf, R.string.tool_merge_pdf_desc, Icons.Outlined.MergeType, AppColors.PrimaryTint, AppColors.Primary, R.string.badge_popular),
            ToolItem(R.string.tool_split_pdf, R.string.tool_split_pdf_desc, Icons.Outlined.CallSplit, AppColors.SurfaceSoft, AppColors.Primary),
            ToolItem(R.string.tool_compress, R.string.tool_compress_desc, Icons.Outlined.Compress, AppColors.TealTint, AppColors.Teal, R.string.badge_compress_percent, AppColors.TealLight, AppColors.TealOnLight),
            ToolItem(R.string.tool_photos_to_pdf, R.string.tool_photos_to_pdf_desc, Icons.Outlined.PhotoLibrary, AppColors.Peach, AppColors.OnPeach),
            ToolItem(R.string.tool_pdf_to_image, R.string.tool_pdf_to_image_desc, Icons.Outlined.Image, AppColors.SurfaceSoft, AppColors.Primary)
        )
    ),
    ToolCategory(
        title = R.string.cat_organize,
        icon = Icons.Outlined.FolderOpen,
        tools = listOf(
            ToolItem(R.string.tool_reorder, R.string.tool_reorder_desc, Icons.Outlined.SwapVert, AppColors.SurfaceSofter, AppColors.Primary),
            ToolItem(R.string.tool_rotate, R.string.tool_rotate_desc, Icons.Outlined.RotateRight, AppColors.SurfaceSofter, AppColors.Primary),
            ToolItem(R.string.tool_delete_pages, R.string.tool_delete_pages_desc, Icons.Outlined.DeleteOutline, AppColors.ErrorSoft, AppColors.Error),
            ToolItem(R.string.tool_batch_merge, R.string.tool_batch_merge_desc, Icons.Outlined.LibraryAdd, AppColors.SurfaceSofter, AppColors.Primary)
        )
    ),
    ToolCategory(
        title = R.string.cat_convert,
        icon = Icons.Outlined.TextFields,
        tools = listOf(
            ToolItem(R.string.tool_extract_text, R.string.tool_extract_text_desc, Icons.Outlined.TextFields, AppColors.TealTint, AppColors.Teal),
            ToolItem(R.string.tool_to_word, R.string.tool_to_word_desc, Icons.Outlined.Description, AppColors.SurfaceSofter, AppColors.Primary)
        )
    ),
    ToolCategory(
        title = R.string.cat_security,
        icon = Icons.Outlined.VerifiedUser,
        tools = listOf(
            ToolItem(R.string.tool_set_password, R.string.tool_set_password_desc, Icons.Outlined.Lock, AppColors.Peach, AppColors.OnPeach),
            ToolItem(R.string.tool_watermark, R.string.tool_watermark_desc, Icons.Outlined.PictureInPictureAlt, AppColors.SurfaceSofter, AppColors.Primary)
        )
    )
)

private val ScreenPadding = 16.dp
private val CardHeight = 128.dp

/* ----------------------------- Screen ----------------------------- */

/**
 * Tools tab: saare tools category-wise, 2-column card grid mein.
 * [onToolClick] ko tool ka title string-res milta hai (AppNavigation route decide karta hai).
 */
@Composable
fun ToolsScreen(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    onToolClick: (Int) -> Unit = {}
) {
    val layoutDirection = LocalLayoutDirection.current

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
            .fillMaxSize()
            .background(AppColors.Background),
        contentPadding = PaddingValues(
            start = contentPadding.calculateStartPadding(layoutDirection) + ScreenPadding,
            end = contentPadding.calculateEndPadding(layoutDirection) + ScreenPadding,
            top = contentPadding.calculateTopPadding() + 12.dp,
            bottom = contentPadding.calculateBottomPadding() + 24.dp
        ),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        categories.forEachIndexed { index, category ->
            item(
                key = "header_${category.title}",
                span = { GridItemSpan(maxLineSpan) }
            ) {
                CategoryHeader(
                    icon = category.icon,
                    titleRes = category.title,
                    modifier = Modifier.padding(top = if (index == 0) 0.dp else 12.dp)
                )
            }
            items(category.tools, key = { "${category.title}_${it.title}" }) { tool ->
                ToolCard(tool = tool, onClick = { onToolClick(tool.title) })
            }
        }
    }
}

/* ----------------------------- Pieces ----------------------------- */

@Composable
private fun CategoryHeader(icon: ImageVector, @StringRes titleRes: Int, modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = AppColors.Primary, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(
            text = stringResource(titleRes),
            style = AppTextStyle.Title16Medium,
            color = AppColors.TextPrimary
        )
    }
}

/** Vertical card: upar icon tile (+ optional badge), neeche title aur subtitle. Sab cards ki height same. */
@Composable
private fun ToolCard(tool: ToolItem, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(CardHeight)
            .shadow(1.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(AppColors.Surface)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(tool.iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(tool.icon, null, tint = tool.iconTint, modifier = Modifier.size(22.dp))
            }

            Column {
                Text(
                    text = stringResource(tool.title),
                    style = AppTextStyle.Body14SemiBold,
                    color = AppColors.TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = stringResource(tool.subtitle),
                    style = AppTextStyle.Label12Regular,
                    color = AppColors.TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        tool.badge?.let { badge ->
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 12.dp, end = 12.dp)
                    .clip(CircleShape)
                    .background(tool.badgeBg)
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text(
                    text = stringResource(badge),
                    style = AppTextStyle.Badge10Regular,
                    color = tool.badgeTextColor
                )
            }
        }
    }
}

/* ----------------------------- Preview ----------------------------- */

@Preview(showBackground = true, widthDp = 390, heightDp = 900)
@Composable
fun ToolsScreenPreview() {
    PdfToolkitTheme({ ToolsScreen(contentPadding = PaddingValues(0.dp)) },)
}
