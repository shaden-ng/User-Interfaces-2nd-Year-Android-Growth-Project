package model

import java.time.LocalDate

class TVShow(
    val id: Int,
    val name: String,
    val genre: Genre,
    val channelId: Int,
    val premierDate: LocalDate,
    val isOngoing: Boolean,
    val totalEpisodes: Int,
    val logo: String
)