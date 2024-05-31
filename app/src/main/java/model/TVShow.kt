package model

import androidx.annotation.DrawableRes
import java.time.LocalDate

class TVShow(
    val id: Int,
    @DrawableRes val drawableLogo:Int,
    val name: String,
    val genre: Genre,
    val channelId: Int,
    val premierDate: LocalDate,
    val isOngoing: Boolean,
    val totalEpisodes: Int,
    val logo: String
)