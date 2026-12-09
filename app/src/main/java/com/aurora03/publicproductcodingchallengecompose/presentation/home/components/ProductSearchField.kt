package com.aurora03.publicproductcodingchallengecompose.presentation.home.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aurora03.publicproductcodingchallengecompose.R
import com.aurora03.publicproductcodingchallengecompose.ui.theme.Inter
import com.aurora03.publicproductcodingchallengecompose.ui.theme.PublicProductCodingChallengeComposeTheme

@Composable
fun ProductSearchField(
    searchQuery: String, //Texto que se muestra actualmente en el campo
    onSearchQueryChange: (String) -> Unit, //Sirve para comunicar el nuevo texto a la pantalla.
    onSearch: () -> Unit //Comunica que se confirmo la busqueda
){
    OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, end = 8.dp)
            .border(
                shape = RoundedCornerShape(16.dp),
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline
            ),
        shape = RoundedCornerShape(16.dp),
        placeholder = {
            Text(text = stringResource(R.string.txt_search),
                fontFamily = Inter,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = stringResource(R.string.icon_search_description),
                tint = MaterialTheme.colorScheme.onSecondary

            )
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search
        ),
        keyboardActions = KeyboardActions(
            onSearch = {
                onSearch()
            }
        )
    )
}

@Preview(showBackground = true)
@Composable
fun ProductSearchFieldDark(){
    PublicProductCodingChallengeComposeTheme(darkTheme = true) {
        ProductSearchField(
            searchQuery = "",
            onSearchQueryChange = {},
            onSearch = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProductSearchFieldLight(){
    PublicProductCodingChallengeComposeTheme(darkTheme = false) {
        ProductSearchField(
            searchQuery = "",
            onSearchQueryChange = {},
            onSearch = {}
        )
    }
}