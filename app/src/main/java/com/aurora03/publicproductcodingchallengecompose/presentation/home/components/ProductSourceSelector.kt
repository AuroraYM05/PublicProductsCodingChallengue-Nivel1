package com.aurora03.publicproductcodingchallengecompose.presentation.home.components


import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aurora03.publicproductcodingchallengecompose.R
import com.aurora03.publicproductcodingchallengecompose.ui.theme.Inter
import com.aurora03.publicproductcodingchallengecompose.ui.theme.PublicProductCodingChallengeComposeTheme

@Composable
fun ProductSourceSelector(
    selectedSource: String,
    onSourceSelected: (String) -> Unit
    ){
    val selectedTabIndex = if (selectedSource == "public") 0 else 1

    PrimaryTabRow(
        selectedTabIndex = selectedTabIndex,
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.primary,
    ) {
        Tab(
            selected = selectedSource == "public",
            onClick = {
                onSourceSelected("public")
            },
            selectedContentColor = MaterialTheme.colorScheme.primary,
            unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            icon = {
                Icon(
                    painter = painterResource(R.drawable.public_img),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            },
            text = {
                Text(
                    text = "Público",
                    fontFamily = Inter,
                    fontWeight = FontWeight.SemiBold
                )
            }
        )

        Tab(
            selected = selectedSource == "personal",
            onClick = {
                onSourceSelected("personal")
            },
            selectedContentColor = MaterialTheme.colorScheme.primary,
            unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            icon = {
                Icon(
                    painter = painterResource(R.drawable.personal),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            },
            text = {
                Text(
                    text = "Personal",
                    fontFamily = Inter,
                    fontWeight = FontWeight.SemiBold
                )
            }
        )
    }
}

@Preview (showBackground = true)
@Composable
fun ProductSourceSelectorLightPreviewPublic(){
    PublicProductCodingChallengeComposeTheme(darkTheme = false) {
        ProductSourceSelector(
            selectedSource = "public",
            onSourceSelected ={}
        )
    }
}

@Preview (showBackground = true)
@Composable
fun ProductSourceSelectorLightPreviewPersonal(){
    PublicProductCodingChallengeComposeTheme(darkTheme = false) {
        ProductSourceSelector(
            selectedSource = "personal",
            onSourceSelected ={}
        )
    }
}

@Preview (showBackground = true)
@Composable
fun ProductSourceSelectorDarkPreviewPublic(){
    PublicProductCodingChallengeComposeTheme(darkTheme = true) {
        ProductSourceSelector(
            selectedSource = "public",
            onSourceSelected ={}
        )
    }
}

@Preview (showBackground = true)
@Composable
fun ProductSourceSelectorDarkPreviewPersonal(){
    PublicProductCodingChallengeComposeTheme(darkTheme = true) {
        ProductSourceSelector(
            selectedSource = "personal",
            onSourceSelected ={}
        )
    }
}

