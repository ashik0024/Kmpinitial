package org.example.projecttest.networking.responseModelClass

import kotlinx.serialization.Serializable


@Serializable
data class CensoredText(
    val result: String
)