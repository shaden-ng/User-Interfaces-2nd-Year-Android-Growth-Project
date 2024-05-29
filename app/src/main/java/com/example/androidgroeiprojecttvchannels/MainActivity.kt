package com.example.androidgroeiprojecttvchannels

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidgroeiprojecttvchannels.ui.theme.AndroidGroeiProjectTVChannelsTheme
import model.Genre
import model.TVChannel
import model.TVShow
import model.TargetAudience
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidGroeiProjectTVChannelsTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceChannelAppLayout()
                }
            }
        }
    }
}


// Functie om de records van hoofdentiteiten als een array van objecten terug te geven
fun tvChannelsToArray(): Array<TVChannel> {
    return arrayOf(
        TVChannel(
            1,
            R.drawable.nickelodeon_logo_fd94620787_seeklogo_com,
            "Nickelodeon",
            LocalDate.of(1977, 12, 1),
            true,
            TargetAudience.CHILDREN,
            27,
            7.5,
            "https://seeklogo.com/images/N/nickelodeon-logo-FD94620787-seeklogo.com.png"
        ),
        TVChannel(
            2,
            R.drawable.cartoon_network_logo_52c61ae091_seeklogo_com,
            "Cartoon Network",
            LocalDate.of(1992, 10, 1),
            true,
            TargetAudience.CHILDREN,
            56,
            9.2,
            "https://seeklogo.com/images/C/Cartoon_Network-logo-52C61AE091-seeklogo.com.png"
        ),
        TVChannel(
            3,
            R.drawable.new_disney_channel_logo_9e50bda03a_seeklogo_com,
            "Disney Channel",
            LocalDate.of(1983, 4, 18),
            true,
            TargetAudience.CHILDREN,
            81,
            6.8,
            "https://seeklogo.com/images/N/new-disney-channel-logo-9E50BDA03A-seeklogo.com.png"
        ),
        TVChannel(
            4,
            R.drawable.bbc_logo_fefd4c77c8_seeklogo_com,
            "BBC",
            LocalDate.of(1922, 11, 14),
            false,
            TargetAudience.GENERAL,
            12,
            8.4,
            "https://seeklogo.com/images/B/bbc-logo-FEFD4C77C8-seeklogo.com.png"
        ),
        TVChannel(
            5,
            R.drawable.hbo_logo_6d447eb3d5_seeklogo_com,
            "HBO",
            LocalDate.of(1972, 11, 8),
            false,
            TargetAudience.ADULTS,
            39,
            6.1,
            "https://seeklogo.com/images/H/HBO-logo-6D447EB3D5-seeklogo.com.png"
        ),
        TVChannel(
            6,
            R.drawable.public_broadcasting_service_pbs_logo_2783595eee_seeklogo_com,
            "PBS",
            LocalDate.of(1969, 10, 5),
            false,
            TargetAudience.GENERAL,
            72,
            5.8,
            "https://seeklogo.com/images/P/public-broadcasting-service-pbs-logo-2783595EEE-seeklogo.com.png"
        ),
        TVChannel(
            7,
            R.drawable.fox_logo_f6a19ba40c_seeklogo_com,
            "Fox",
            LocalDate.of(1986, 10, 9),
            true,
            TargetAudience.GENERAL,
            19,
            7.3,
            "https://seeklogo.com/images/F/Fox-logo-F6A19BA40C-seeklogo.com.png"
        ),
        TVChannel(
            8,
            R.drawable.tnt_latin_america_logo_6c5053d00e_seeklogo_com,
            "TNT",
            LocalDate.of(1988, 10, 3),
            true,
            TargetAudience.GENERAL,
            94,
            6.5,
            "https://seeklogo.com/images/T/tnt-latin-america-logo-6C5053D00E-seeklogo.com.png"
        ),
        TVChannel(
            9,
            R.drawable.amc_logo_ab7e62fb02_seeklogo_com,
            "AMC",
            LocalDate.of(1984, 10, 1),
            true,
            TargetAudience.ADULTS,
            37,
            8.9,
            "https://seeklogo.com/images/A/amc-logo-AB7E62FB02-seeklogo.com.png"
        ),
        TVChannel(
            10,
            R.drawable.national_geographic_logo_a43277202f_seeklogo_com,
            "National Geographic",
            LocalDate.of(1997, 9, 1),
            true,
            TargetAudience.GENERAL,
            63,
            7.6,
            "https://seeklogo.com/images/N/National_Geographic-logo-A43277202F-seeklogo.com.png"
        ),
        TVChannel(
            11,
            R.drawable.espn_logo_bc988a9422_seeklogo_com,
            "ESPN",
            LocalDate.of(1979, 9, 7),
            true,
            TargetAudience.SPORTS,
            55,
            8.2,
            "https://seeklogo.com/images/E/espn-logo-BC988A9422-seeklogo.com.png"
        ),
        TVChannel(
            12,
            R.drawable.discovery_channel_2019_logo_676a306a0b_seeklogo_com,
            "Discovery Channel",
            LocalDate.of(1985, 6, 17),
            true,
            TargetAudience.GENERAL,
            84,
            6.9,
            "https://seeklogo.com/images/D/discovery-channel-2019-logo-676A306A0B-seeklogo.com.png"
        ),
        TVChannel(
            13,
            R.drawable.history_channel_logo_7821a600fe_seeklogo_com,
            "History Channel",
            LocalDate.of(1995, 1, 1),
            false,
            TargetAudience.GENERAL,
            45,
            7.8,
            "https://seeklogo.com/images/H/history-channel-logo-7821A600FE-seeklogo.com.png"
        ),
        TVChannel(
            14,
            R.drawable.food_network_logo_9d0cb10f04_seeklogo_com,
            "Food Network",
            LocalDate.of(1993, 11, 23),
            true,
            TargetAudience.GENERAL,
            32,
            6.7,
            "https://seeklogo.com/images/F/food-network-logo-9D0CB10F04-seeklogo.com.png"
        ),
        TVChannel(
            15,
            R.drawable.mtv_music_television_logo_b016199701_seeklogo_com,
            "MTV",
            LocalDate.of(1981, 8, 1),
            true,
            TargetAudience.YOUNG_ADULTS,
            88,
            6.3,
            "https://seeklogo.com/images/M/mtv-music-television-logo-B016199701-seeklogo.com.png"
        )
    )
}

fun tvShowsToArray(): Array<TVShow> {
    return arrayOf(
        TVShow(
            1,
            "SpongeBob SquarePants",
            Genre.COMEDY,
            1,
            LocalDate.of(1999, 5, 1),
            true,
            272,
            "https://seeklogo.com/images/S/spongebob-squarepante-logo-9F8BAA8EA6-seeklogo.com.png"
        ),
        TVShow(
            2,
            "The Fairly OddParents",
            Genre.COMEDY,
            1,
            LocalDate.of(2001, 3, 30),
            false,
            172,
            "https://seeklogo.com/images/F/fairly-odd-parents-logo-B1B17188A4-seeklogo.com.png"
        ),
        TVShow(
            3,
            "Teen Titans Go!",
            Genre.ACTION,
            2,
            LocalDate.of(2013, 4, 23),
            true,
            394,
            "https://seeklogo.com/images/T/teen-titans-go-logo-4C6F96FEBA-seeklogo.com.png"
        ),
        TVShow(
            4,
            "Adventure Time",
            Genre.FANTASY,
            2,
            LocalDate.of(2010, 4, 5),
            false,
            283,
            "https://seeklogo.com/images/A/adventure-time-logo-FE1B204B3D-seeklogo.com.png"
        ),
        TVShow(
            5,
            "Mickey Mouse Clubhouse",
            Genre.KIDS,
            3,
            LocalDate.of(2006, 5, 5),
            false,
            125,
            "https://seeklogo.com/images/M/mickey-mouse-clubhouse-logo-93F3131D59-seeklogo.com.png"
        ),
        TVShow(
            6,
            "DuckTales",
            Genre.ADVENTURE,
            3,
            LocalDate.of(1987, 9, 18),
            true,
            100,
            "https://seeklogo.com/images/D/DuckTales-logo-4851D91EAF-seeklogo.com.png"
        ),
        TVShow(
            7,
            "Doctor Who",
            Genre.SCIENCE_FICTION,
            4,
            LocalDate.of(1963, 11, 23),
            true,
            694,
            "https://seeklogo.com/images/D/doctor-who-2023-logo-4D898403F1-seeklogo.com.png"
        ),
        TVShow(
            8,
            "Euphoria",
            Genre.DRAMA,
            5,
            LocalDate.of(2019, 6, 16),
            true,
            18,
            "https://seeklogo.com/images/E/euphoria-logo-00ACF5514A-seeklogo.com.png"
        ),
        TVShow(
            9,
            "Masterpiece",
            Genre.DRAMA,
            6,
            LocalDate.of(1971, 1, 10),
            false,
            84,
            "https://seeklogo.com/images/M/Masterpiece-logo-8E12CAC486-seeklogo.com.png"
        ),
        TVShow(
            10,
            "Family Guy",
            Genre.COMEDY,
            7,
            LocalDate.of(1999, 1, 31),
            true,
            392,
            "https://seeklogo.com/images/F/family-guy-logo-8E8042C80B-seeklogo.com.png"
        )
    )
}


fun getAantalShows(channelId: Int): Int {
    return tvShowsToArray().count { it.channelId == channelId }
}

@Composable
@Preview
fun ArtSpaceChannelAppLayout(modifier: Modifier = Modifier) {
    var currentIndex by remember { mutableStateOf(0) }
    val channels by remember { mutableStateOf(tvChannelsToArray()) }
    val currentChannel = channels[currentIndex]
    val showsAmount = getAantalShows(currentChannel.id)
    var updatedAverageRatingLabel by remember { mutableStateOf(currentChannel.averageViewerRating) }
    val focusManager = LocalFocusManager.current

    Column(
        modifier
            .fillMaxSize()
            .padding(50.dp)
    ) {
        ArtSpaceImage(
            currentChannel.drawableLogo,
            currentChannel.name,
            modifier = Modifier.weight(4f)
        )
        Spacer(modifier = Modifier.weight(0.5f))
        ArtSpaceInfo(
            currentChannel,
            updatedAverageRatingLabel,
            showsAmount,
            onValueChange = { newRating ->
                updatedAverageRatingLabel = newRating
                channels[currentIndex].averageViewerRating = newRating },
            modifier = Modifier.weight(2.5f)
        )
        Spacer(modifier = Modifier.weight(0.5f))
        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    currentIndex = previousChannel(currentIndex)
                    updatedAverageRatingLabel = channels[currentIndex].averageViewerRating
                    focusManager.clearFocus()
                },
                modifier = Modifier.size(width = 120.dp, height = 50.dp)
            ) {
                Text(
                    text = stringResource(R.string.previous),
                    fontSize = 16.sp
                )
            }
            Button(
                onClick = {
                    currentIndex = nextChannel(currentIndex)
                    updatedAverageRatingLabel = channels[currentIndex].averageViewerRating
                    focusManager.clearFocus()
                },
                modifier = Modifier.size(width = 120.dp, height = 50.dp)
            ) {
                Text(
                    text = stringResource(R.string.next),
                    fontSize = 16.sp
                )
            }
        }
    }
}

fun previousChannel(index: Int): Int {
    return if (index > 0) {
        index - 1
    } else {
        tvChannelsToArray().size - 1
    }
}

fun nextChannel(index: Int): Int {
    return if (index < tvChannelsToArray().size - 1 ) {
        index + 1
    } else {
        0
    }
}

@Composable
fun ArtSpaceImage(
    @DrawableRes currentChannelLogo: Int,
    currentChannelDescription: String,
    modifier: Modifier = Modifier
) {

    Image(
        painter = painterResource(id = currentChannelLogo),
        contentDescription = currentChannelDescription,
        modifier = modifier
            .fillMaxSize()
            .shadow(20.dp, shape = RoundedCornerShape(8.dp))
            .background(Color.White)
            .padding(20.dp),
        contentScale = ContentScale.Fit
    )
}

@Composable
fun ArtSpaceInfo(
    currentChannel: TVChannel,
    currentChannelRating: Double,
    showsAmount: Int,
    onValueChange: (Double) -> Unit,
    modifier: Modifier = Modifier
) {
    var ratingInput by remember { mutableStateOf("") }

    Column(
        modifier
            .fillMaxWidth()
            .background(Color.Gray)
            .padding(start = 30.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Row(
        ) {
            Text(
                text = currentChannel.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = "(${currentChannel.channelNumber})",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = "Target Audience: ${
                currentChannel.targetAudience.name.lowercase()
                    .replaceFirstChar { it.uppercaseChar() }
            }",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Amount of Shows: $showsAmount",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Rating:",
                fontSize = 16.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier
            )
            OutlinedTextField(
                value = ratingInput,
                onValueChange = { ratingInput = it },
                label = { Text(text = currentChannelRating.toString()) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                keyboardActions = KeyboardActions(onDone = {
                    val rating = ratingInput.toDoubleOrNull() ?: currentChannelRating
                    onValueChange(rating)
                    println(currentChannel.averageViewerRating)
                    ratingInput = "" //reset value so, it can go out of focus making the label bigger again in the process
                }),
                modifier = Modifier
                    .weight(2f)
//                    .height(60.dp)
                    .padding(end = 50.dp)
            )
        }

    }
}