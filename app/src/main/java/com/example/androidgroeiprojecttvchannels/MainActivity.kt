package com.example.androidgroeiprojecttvchannels

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidgroeiprojecttvchannels.ui.theme.AndroidGroeiProjectTVChannelsTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import model.Genre
import model.TVChannel
import model.TVShow
import model.TargetAudience
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidGroeiProjectTVChannelsTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    GroeiProjectAppLayout()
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
            TargetAudience.TEENS,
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
            R.drawable.spongebob_squarepante_logo_9f8baa8ea6_seeklogo_com,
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
            R.drawable.fairly_odd_parents_logo_b1b17188a4_seeklogo_com,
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
            R.drawable.teen_titans_go_logo_4c6f96feba_seeklogo_com,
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
            R.drawable.adventure_time_logo_fe1b204b3d_seeklogo_com,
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
            R.drawable.mickey_mouse_clubhouse_logo_93f3131d59_seeklogo_com,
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
            R.drawable.ducktales_logo_4851d91eaf_seeklogo_com,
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
            R.drawable.doctor_who_2023_logo_4d898403f1_seeklogo_com,
            "Doctor Who",
            Genre.SCIENCEFICTION,
            4,
            LocalDate.of(1963, 11, 23),
            true,
            694,
            "https://seeklogo.com/images/D/doctor-who-2023-logo-4D898403F1-seeklogo.com.png"
        ),
        TVShow(
            8,
            R.drawable.euphoria_logo_00acf5514a_seeklogo_com,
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
            R.drawable.masterpiece_logo_8e12cac486_seeklogo_com,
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
            R.drawable.family_guy_logo_8e8042c80b_seeklogo_com,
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


fun getAmountShows(channelId: Int): Int {
    return tvShowsToArray().count { it.channelId == channelId }
}

fun getShows(channelId: Int): List<TVShow> {
    return tvShowsToArray().filter { it.channelId == channelId }
}

@Composable
fun GroeiProjectAppLayout(modifier: Modifier = Modifier) {
    var currentIndex by remember { mutableStateOf(0) }
    val channels by remember { mutableStateOf(tvChannelsToArray()) }
    val currentChannel = channels[currentIndex]
    val amountShows = getAmountShows(currentChannel.id)
    var updatedAverageRatingLabel by remember { mutableStateOf(currentChannel.averageViewerRating) }
    val focusManager = LocalFocusManager.current
    var expandedShows by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { GroeiProjectAppBar(modifier) },
        containerColor = MaterialTheme.colorScheme.primaryContainer
    ) { it ->
        LazyColumn(
            contentPadding = it,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 8.dp),
        ) {
            item {
                ChannelLogo(
                    currentChannel.drawableLogo,
                    currentChannel.name,
                    modifier = Modifier
                        .padding(bottom = 25.dp)
                        .fillMaxWidth()
                        .height(300.dp)
                        .clip(MaterialTheme.shapes.medium)
                )
            }
            item {
                ChannelInfo(
                    currentChannel,
                    updatedAverageRatingLabel,
                    amountShows,
                    onValueChange = { newRating ->
                        updatedAverageRatingLabel = newRating
                        channels[currentIndex].averageViewerRating = newRating
                    },
                    modifier = Modifier
                        .padding(bottom = 25.dp)
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.medium)
                )
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 50.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = {
                            currentIndex = previousChannel(currentIndex)
                            updatedAverageRatingLabel = channels[currentIndex].averageViewerRating
                            focusManager.clearFocus()
                        },
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary,
                            contentColor = MaterialTheme.colorScheme.onSecondary
                        ),
                        modifier = Modifier.size(width = 120.dp, height = 50.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.previous),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Button(
                        onClick = {
                            currentIndex = nextChannel(currentIndex)
                            updatedAverageRatingLabel = channels[currentIndex].averageViewerRating
                            focusManager.clearFocus()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary,
                            contentColor = MaterialTheme.colorScheme.onSecondary
                        ),
                        modifier = Modifier
                            .size(width = 120.dp, height = 50.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.next),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
            item{
                Box(
                    modifier = Modifier
                        .background(if(expandedShows)MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.primaryContainer)
                ) {
                    ShowList(
                        showList = getShows(currentChannel.id),
                        expanded = expandedShows,
                        onClick = { expandedShows = !expandedShows },
                        modifier = Modifier
                            .padding(20.dp, 50.dp)
                    )
                }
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
    return if (index < tvChannelsToArray().size - 1) {
        index + 1
    } else {
        0
    }
}

@Composable
fun ChannelLogo(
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
            .background(color = MaterialTheme.colorScheme.onPrimaryContainer)
            .padding(20.dp),
        contentScale = ContentScale.Fit
    )
}

@Composable
fun ChannelInfo(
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
            .shadow(20.dp, shape = RoundedCornerShape(8.dp))
            .background(color = MaterialTheme.colorScheme.primary)
            .padding(30.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Row(
        ) {
            Text(
                text = currentChannel.name,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = "(${currentChannel.channelNumber})",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Text(
            text = stringResource(R.string.target_audience,
                currentChannel.targetAudience.name.lowercase()
                    .replaceFirstChar { it.uppercaseChar() }),
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onPrimary
        )
        Text(
            text = stringResource(R.string.amount_of_shows, showsAmount),
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onPrimary
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.rating),
                fontWeight = FontWeight.Light,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
            )
            OutlinedTextField(
                value = ratingInput,
                onValueChange = { ratingInput = it },
                label = {
                    Text(
                        text = currentChannelRating.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                keyboardActions = KeyboardActions(onAny = {
                    val rating = ratingInput.toDoubleOrNull() ?: currentChannelRating
                    onValueChange(rating)
                    println(currentChannel.averageViewerRating)
                    ratingInput =
                        "" //reset value so, it can go out of focus making the label bigger again in the process
                }),
                modifier = Modifier
                    .weight(2f)
                    .padding(end = 50.dp)
            )
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun GroeiProjectAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                Image(
                    modifier = Modifier
                        .size(128.dp)
                        .padding(16.dp),
                    painter = painterResource(R.drawable.foreground),
                    contentDescription = null
                )
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayMedium
                )
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.tertiary,
            titleContentColor = MaterialTheme.colorScheme.onTertiary,
        ),
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun ShowCard(show: TVShow, modifier: Modifier = Modifier) {
    val formatter = remember { DateTimeFormatter.ofPattern("dd-MM-yyyy") }
    val formattedDate = remember(show.premierDate) { show.premierDate.format(formatter) }

    Card(
        modifier = Modifier
            .padding(end = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiary,
            contentColor = MaterialTheme.colorScheme.onTertiary
        )
    ) {
        Row(
            modifier = modifier.padding(8.dp, 0.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = show.drawableLogo),
                contentDescription = show.name,
                modifier = Modifier
                    .width(128.dp)
                    .height(128.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = show.name,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = show.genre.toString().lowercase()
                        .replaceFirstChar { it.uppercaseChar() },
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Italic
                )
                Text(
                    text = stringResource(R.string.episodes, show.totalEpisodes),
                    modifier = Modifier.align(Alignment.End)
                )
                Text(
                    text = if (show.isOngoing) {
                        stringResource(R.string.ongoing)
                    } else {
                        stringResource(R.string.ended)
                    },
                    fontStyle = FontStyle.Italic,
                    modifier = Modifier.align(Alignment.End)
                )
                Text(
                    text = stringResource(R.string.premiere_date, formattedDate),
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

@Composable
fun ShowList(
    showList: List<TVShow>,
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp)
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
    ) {
        Row(modifier = Modifier
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.tertiary)
            .padding(horizontal = 150.dp),
        ) {
            Text(
                text = "Shows",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onTertiary,
                modifier = Modifier
            )
            Spacer(modifier = Modifier.weight(2f))
            IconButton(
                onClick = onClick,
                modifier = Modifier
            ) {
                Icon(
                    imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = stringResource(id = R.string.expand_button_content_description) ,
                    tint = MaterialTheme.colorScheme.onTertiary
                )
            }
        }
        if(expanded) {
            LazyRow(
                modifier = modifier,
            ) {
                items(showList) { show ->
                    ShowCard(
                        show = show,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun GroeiProjectAppLayoutPreview() {
    AndroidGroeiProjectTVChannelsTheme {
        GroeiProjectAppLayout()
    }
}

@Composable
@Preview(showBackground = true)
fun GroeiProjectAppLayoutPreviewDarkMode() {
    AndroidGroeiProjectTVChannelsTheme(darkTheme = true) {
        GroeiProjectAppLayout()
    }
}

@Composable
@Preview
fun ShowCardPreview() {
    ShowCard(show = tvShowsToArray()[1])
}