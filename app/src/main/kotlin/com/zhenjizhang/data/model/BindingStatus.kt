package com.zhenjizhang.data.model

data class BindingStatus(
    val platform: String,
    val isBound: Boolean,
    val deduplicated: Int,
    val failed: Int
)
