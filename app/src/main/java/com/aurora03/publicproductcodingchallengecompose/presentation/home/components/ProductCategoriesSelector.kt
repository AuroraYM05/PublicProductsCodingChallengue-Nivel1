package com.aurora03.publicproductcodingchallengecompose.presentation.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aurora03.publicproductcodingchallengecompose.R
import com.aurora03.publicproductcodingchallengecompose.domain.model.Categories
import com.aurora03.publicproductcodingchallengecompose.ui.theme.Inter
import com.aurora03.publicproductcodingchallengecompose.ui.theme.PublicProductCodingChallengeComposeTheme
import kotlin.coroutines.coroutineContext

@Composable
fun ProductCategoriesSelector(
    //Recibe la lista de categorias
    categories: List<Categories>,
    //Recibe el Id de la categoria seleccionada
    selectedCategoryId: String?,
    //Comunica la categoria seleccionada
    onCategorySelected: (String?) -> Unit
){
    var expanded by remember { mutableStateOf(false) }
    val selectedCategory = categories.find { category ->
        category.id == selectedCategoryId
    }
    val selectedLabel = if (selectedCategory == null){
        stringResource(R.string.name_title)
    }else{
        selectedCategory.name
    }

    Box(
        modifier = Modifier
            .padding(start = 8.dp, end = 8.dp)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(16.dp)
            )
            .background(
                MaterialTheme.colorScheme.background,
                shape = RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.CenterEnd,
    ){
        Box{
            Row(
                modifier = Modifier
                    .clickable { expanded = true }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.category),
                    contentDescription = stringResource(R.string.arrow_down_description),
                    modifier = Modifier.size(20.dp)
                        .padding(start = 8.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                
                Text(
                    text = selectedLabel,
                    fontFamily = Inter,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 8.dp, end = 8.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant

                )
                Icon(
                    painter = painterResource(R.drawable.arrow_down),
                    contentDescription = stringResource(R.string.arrow_down_description),
                    modifier = Modifier.size(30.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            DropdownMenu(
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outline,
                        shape = RoundedCornerShape(16.dp)
                    ),
                expanded = expanded,
                onDismissRequest = { expanded = false },
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.surface,
            ) {
                DropdownMenuItem(
                    text = {
                        Text(stringResource(R.string.category_null))
                    },
                    //Muestra la palomita si esta opcion se encuentra seleccionada
                    trailingIcon = {
                        if (selectedCategoryId == null) {
                            Icon(
                                painter = painterResource(R.drawable.check_small),
                                contentDescription = stringResource(R.string.check_small_description),
                                modifier = Modifier.size(30.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    //
                    onClick = {
                        //Envia el valor correspondiente a esta opción
                        onCategorySelected(null)
                        expanded = false
                    }
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 6.dp),
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outline
                )

                categories.forEach { category ->
                    DropdownMenuItem(
                        text = {
                            Text(category.name)
                        },
                        //Muestra la palomita si esta opcion se encuentra seleccionada
                        trailingIcon = {
                            if (selectedCategoryId == category.id) {
                                Icon(
                                    painter = painterResource(R.drawable.check_small),
                                    contentDescription = stringResource(R.string.check_small_description),
                                    modifier = Modifier.size(30.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        },
                        //
                        onClick = {
                            //Envia el valor correspondiente a esta opción
                            onCategorySelected(category.id)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductCategoriesSelectorDarkPreview(){
    PublicProductCodingChallengeComposeTheme(darkTheme = true) {
        ProductCategoriesSelector(
            categories = emptyList(),
            selectedCategoryId = null,
            onCategorySelected = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProductCategoriesSelectorLightPreview(){
    PublicProductCodingChallengeComposeTheme(darkTheme = false) {
        ProductCategoriesSelector(
            categories = emptyList(),
            selectedCategoryId = null,
            onCategorySelected = {}
        )
    }
}