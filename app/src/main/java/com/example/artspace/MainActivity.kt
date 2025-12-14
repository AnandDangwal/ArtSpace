package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                ArtSpaceAppLayout()
            }
        }
    }
}

@Composable
fun ArtSpaceAppLayout(modifier: Modifier = Modifier) {
    var currentArtSpace by remember { mutableStateOf(1) }

    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        when (currentArtSpace) {
            1 -> {
                ChangeArtSpace(
                    modifier = Modifier.weight(1f),
                    art = R.drawable.mona_lisa,
                    title = R.string.MonaLisaTitle,
                    artist = R.string.MonaLisaArtist,
                    year = R.string.MonaLisaYear,
                    nextArtSpace = {currentArtSpace = 2},
                    previousArtSpace = {currentArtSpace = 7}
                )
            }
            2 -> {
                ChangeArtSpace(
                    modifier = Modifier.weight(1f),
                    art = R.drawable.couples,
                    title = R.string.CouplesTitle,
                    artist = R.string.CouplesArtist,
                    year = R.string.CouplesYear,
                    nextArtSpace = {currentArtSpace = 3},
                    previousArtSpace = {currentArtSpace = 1}
                )
            }
            3 -> {
                ChangeArtSpace(
                    modifier = Modifier.weight(1f),
                    art = R.drawable.indumati,
                    title = R.string.IndumatiTitle,
                    artist = R.string.IndumatiArtist,
                    year = R.string.IndumatiYear,
                    nextArtSpace = {currentArtSpace = 4},
                    previousArtSpace = {currentArtSpace = 2}
                )
            }
            4 -> {
                ChangeArtSpace(
                    modifier = Modifier.weight(1f),
                    art = R.drawable.kuch_bhi,
                    title = R.string.KuchBhiTitle,
                    artist = R.string.KuchBhiArtist,
                    year = R.string.KuchBhiYear,
                    nextArtSpace = {currentArtSpace = 5},
                    previousArtSpace = {currentArtSpace = 3}
                )
            }
            5 -> {
                ChangeArtSpace(
                    modifier = Modifier.weight(1f),
                    art = R.drawable.meena_devi,
                    title = R.string.MeenaDeviTitle,
                    artist = R.string.MeenaDeviArtist,
                    year = R.string.MeenaDeviYear,
                    nextArtSpace = {currentArtSpace = 6},
                    previousArtSpace = {currentArtSpace = 4}
                )
            }
            6 -> {
                ChangeArtSpace(
                    modifier = Modifier.weight(1f),
                    art = R.drawable.painter_sahab,
                    title = R.string.PainterSahabTitle,
                    artist = R.string.PainterSahabArtist,
                    year = R.string.PainterSahabYear,
                    nextArtSpace = {currentArtSpace = 7},
                    previousArtSpace = {currentArtSpace = 5}
                )
            }
            7 -> {
                ChangeArtSpace(
                    modifier = Modifier.weight(1f),
                    art = R.drawable.swiss_girl,
                    title = R.string.SwissGirlTitle,
                    artist = R.string.SwissGirlArtist,
                    year = R.string.SwissGirlYear,
                    nextArtSpace = {currentArtSpace = 1},
                    previousArtSpace = {currentArtSpace = 6}
                )
            }
        }
    }
}

@Composable
fun ChangeArtSpace(
    modifier: Modifier = Modifier,
    art: Int,
    title: Int,
    artist: Int,
    year: Int,
    nextArtSpace: () -> Unit,
    previousArtSpace: () -> Unit
) {
    TheArtItself(
        art = art,
        modifier = modifier
    )
    TitleArtistYear(
        title = stringResource(title),
        artist = stringResource(artist),
        year = stringResource(year)
    )
    ChangeArt(
        onNextClick = nextArtSpace,
        onPreviousClick = previousArtSpace
    )
}

@Composable
fun TheArtItself(
    modifier: Modifier = Modifier,
    art: Int
) {
    Surface(
        color = Color.White,
//            border = BorderStroke(color = Color.Gray, width = 0.dp),
        shape = MaterialTheme.shapes.medium,
        shadowElevation = 12.dp,
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 64.dp, top = 80.dp)

    ) {
        Image(
            painter = painterResource(art),
            contentDescription = null,
            modifier = Modifier
                .padding(32.dp)
        )

    }
}

@Composable
fun TitleArtistYear(
    modifier: Modifier = Modifier,
    title: String,
    artist: String,
    year: String
) {
    Column(
        horizontalAlignment = Alignment.Start,
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 32.dp)
            .clip(MaterialTheme.shapes.medium)
            .border(width = 1.dp, color = Color.Gray, shape = MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceTint)
    ) {
        Text(
            text = title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Thin,
            lineHeight = 28.sp,
            modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)
        )
        Text(
            text = buildAnnotatedString {
                withStyle(
                    SpanStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                ){
                    append(artist)
                }
                withStyle(
                    SpanStyle(
                        fontSize = 12.sp
                    )
                ) {
                    append(year)
                }
            },
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
        )
    }
}

@Composable
fun ChangeArt(
    modifier: Modifier = Modifier,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth()
    ) {
        Button(
            onClick = onPreviousClick,
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Previous"
            )
        }
        Spacer(Modifier.width(48.dp))
        Button(
            onClick = onNextClick,
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Next"
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ArtSpaceAppLayoutPreview() {
    ArtSpaceTheme {
        ArtSpaceAppLayout()
    }
}