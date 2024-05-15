package model

import androidx.annotation.DrawableRes
import java.time.LocalDate

class TVChannel(
    val id: Int,
    @DrawableRes val drawableLogo:Int,
    val name: String,
    val founded: LocalDate,
    val isHd: Boolean,
    val targetAudience: TargetAudience,
    val channelNumber: Int,
    val averageViewerRating: Double,
    val logo: String
)
