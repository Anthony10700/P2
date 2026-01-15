package com.animals.safety.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.animals.safety.R
import com.animals.safety.data.Animal
import com.animals.safety.data.Breed
import com.animals.safety.ui.theme.AimantsDanimauxTheme
import com.animals.safety.ui.theme.boxBackgroundColor
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimalDetailsScreen(
  modifier: Modifier = Modifier,
  animal: Animal,
  onBackClick: () -> Unit,
) {
  Scaffold(
    modifier = modifier,
    topBar = {
      TopAppBar(
        title = {
          Text(stringResource(id = R.string.details_fragment_label))
        },
        navigationIcon = {
          IconButton(onClick = {
            onBackClick()
          }) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = stringResource(id = R.string.contentDescription_go_back)
            )
          }
        }
      )
    },
  ) { contentPadding ->
    AnimalDetails(
      modifier = modifier.padding(contentPadding),
      animal = animal,
    )
  }
}
private val breedImages = mapOf(
    Breed.CAT to R.drawable.img_cat,
    Breed.DOG to R.drawable.img_dog,
    Breed.LAMA to R.drawable.img_lama,
    Breed.COW to R.drawable.img_cow,
)
@Composable
private fun AnimalDetails(
  modifier: Modifier = Modifier,
  animal: Animal,
){
    val imageRes = breedImages[animal.breed] ?: R.drawable.ic_launcher_background

    Column(
        modifier = modifier){
        Box(
            modifier = Modifier
                .fillMaxWidth()
        ){
            Image(
                contentScale = ContentScale.Crop,
                painter = painterResource(id = imageRes),
                contentDescription = stringResource(id = R.string.contentDescription_avatar),
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterStart)
                    .padding(0.dp)


            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = boxBackgroundColor)
                .padding(10.dp)
        ){
            Column() {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.CenterHorizontally)

                ) {
                    AnimalAttrItem(
                        modifier = Modifier.weight(1f),
                        iconResId = R.drawable.ic_age,
                        contentDescription = stringResource(id = R.string.information),
                        label = stringResource(id = R.string.value_age, animal.age)
                    )
                    AnimalAttrItem(
                        modifier = Modifier.weight(1f),
                        iconResId = R.drawable.ic_weight,
                        contentDescription = stringResource(id = R.string.breed_cat),
                        label = stringResource(id = R.string.value_weight, animal.weight)
                    )


                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()

                ) {
                    AnimalAttrItem(
                        modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                        iconResId = R.drawable.ic_height,
                        contentDescription = stringResource(id = R.string.breed_cat),
                        label = stringResource(id = R.string.value_height, animal.height)
                    )


                }
            }

        }
    }
}

@Composable
private fun AnimalAttrItem(
    iconResId: Int,
    contentDescription: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = iconResId),
            contentDescription = contentDescription,
            modifier = Modifier.size(120.dp)
        )
        Text(
            text = label,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}


@Preview(showBackground = true)
@Composable
private fun AnimalDetailsPreview() {
  AimantsDanimauxTheme(dynamicColor = false) {
    AnimalDetails(
      animal = Animal(UUID.randomUUID(),"Milou", Breed.DOG, 6, 23.2f, 42.4f),
    )
  }
}