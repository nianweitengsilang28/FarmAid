package com.kh.snay_app.data.local.provider

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri

/**
 * ContentProvider（按老师要求实现，用于商品数据共享）
 * 当前为占位实现，后续阶段完善
 */
class SnayContentProvider : ContentProvider() {

    companion object {
        const val AUTHORITY_SUFFIX = ".provider"
    }

    override fun onCreate(): Boolean = true

    override fun query(
        uri: Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?
    ): Cursor? {
        // TODO: 阶段 4 完善 — 从 Room 数据库查询商品数据
        return MatrixCursor(projection ?: emptyArray())
    }

    override fun getType(uri: Uri): String? = null

    override fun insert(uri: Uri, values: ContentValues?): Uri? = null

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int = 0

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<out String>?
    ): Int = 0
}
