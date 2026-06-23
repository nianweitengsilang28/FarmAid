package com.kh.snay_app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 占位实体（阶段 0 — Room 要求至少一个实体才能编译）
 * 后续阶段添加真实实体后可删除
 */
@Entity(tableName = "placeholder")
data class Placeholder(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String = ""
)
