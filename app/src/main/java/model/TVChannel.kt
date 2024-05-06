package model

import java.time.LocalDate

class TVChannel(
    val id: Int,
    val name: String,
    val founded: LocalDate,
    val isHd: Boolean,
    val targetAudience: TargetAudience,
    val channelNumber: Int,
    val averageViewerRating: Double,
    val logo: String
)
