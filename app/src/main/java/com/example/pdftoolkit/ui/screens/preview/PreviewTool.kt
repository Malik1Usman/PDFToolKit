package com.example.pdftoolkit.ui.screens.preview

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CallSplit
import androidx.compose.material.icons.outlined.Compress
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.PictureInPictureAlt
import androidx.compose.material.icons.outlined.RotateRight
import androidx.compose.material.icons.outlined.SwapVert
import androidx.compose.material.icons.outlined.TextFields
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.pdftoolkit.R
import com.example.pdftoolkit.ui.theme.AppColors

/** Preview screen ke "More" menu mein dikhne wale tools. [route] AppNavigation ke routes se match karta hai. */
enum class PreviewTool(
    val route: String,
    @StringRes val title: Int,
    @StringRes val subtitle: Int,
    val icon: ImageVector,
    val iconBg: Color,
    val iconTint: Color
) {
    REORDER("reorder_pdf", R.string.tool_reorder, R.string.tool_reorder_desc, Icons.Outlined.SwapVert, AppColors.SurfaceSofter, AppColors.Primary),
    ROTATE("rotate", R.string.tool_rotate, R.string.tool_rotate_desc, Icons.Outlined.RotateRight, AppColors.SurfaceSofter, AppColors.Primary),
    DELETE_PAGES("delete_pages", R.string.tool_delete_pages, R.string.tool_delete_pages_desc, Icons.Outlined.DeleteOutline, AppColors.ErrorSoft, AppColors.Error),
    SET_PASSWORD("set_password", R.string.tool_set_password, R.string.tool_set_password_desc, Icons.Outlined.Lock, AppColors.Peach, AppColors.OnPeach),
    WATERMARK("watermark", R.string.tool_watermark, R.string.tool_watermark_desc, Icons.Outlined.PictureInPictureAlt, AppColors.SurfaceSofter, AppColors.Primary),
    COMPRESS("compress_pdf", R.string.tool_compress, R.string.tool_compress_desc, Icons.Outlined.Compress, AppColors.TealTint, AppColors.Teal),
    SPLIT("split_pdf", R.string.tool_split_pdf, R.string.tool_split_pdf_desc, Icons.Outlined.CallSplit, AppColors.SurfaceSoft, AppColors.Primary),
    EXTRACT_TEXT("extract_text", R.string.tool_extract_text, R.string.tool_extract_text_desc, Icons.Outlined.TextFields, AppColors.TealTint, AppColors.Teal),
    TO_WORD("pdf_to_word", R.string.tool_to_word, R.string.tool_to_word_desc, Icons.Outlined.Description, AppColors.SurfaceSofter, AppColors.Primary)
}
