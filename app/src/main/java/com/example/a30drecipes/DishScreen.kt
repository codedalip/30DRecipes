package com.example.a30drecipes

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import com.example.a30drecipes.ui.theme._30DRecipesTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a30drecipes.data.DishesRepository.dishes
import com.example.a30drecipes.model.Dish


@Composable
fun DishList(
    dishes: List<Dish>,
    contentPadding: androidx.compose.foundation.layout.PaddingValues

){
    LazyColumn(modifier = Modifier
        .navigationBarsPadding(), contentPadding = contentPadding
    ) {
        itemsIndexed(dishes){index, dish->
            DishItem(
                dish = dish
            )
        }
    }
}

@Composable
fun DishItem(
    dish: Dish,
    modifier: Modifier = Modifier
){
    var expandedDescription by remember { mutableStateOf(false) }
    var expandedIngredients by remember { mutableStateOf(false) }
    var expandedInstruction by remember { mutableStateOf(false) }
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)) {
        Row {
            Column(modifier = Modifier.animateContentSize(animationSpec = spring(
                dampingRatio = Spring.DampingRatioLowBouncy,
                stiffness = Spring.StiffnessMedium
            ))) {
                Row (modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    DishName(dish.nameRes)
                    Spacer(modifier = Modifier.weight(1f))
                    DishDescriptionButton(
                        expanded = expandedDescription,
                        onClick = { expandedDescription = !expandedDescription }
                    )
                }
                if (expandedDescription){
                    DishDescription(dish.descriptionRes)
                    val verticalScroll  = if(expandedInstruction) {
                        Modifier
                            .horizontalScroll(
                                rememberScrollState()
                            )
                            .width(700.dp)}else Modifier.fillMaxWidth()
                   Row(modifier = verticalScroll
                       .padding(16.dp),) {
                        DishImage(dish.imageRes)
                        Spacer(modifier = Modifier.weight(1f))
                        Button(onClick = { expandedInstruction = !expandedInstruction }, modifier = Modifier
                            .rotate(90f), ){
                            Text(text = stringResource(R.string.recipe))
                        }
                        if (expandedInstruction) {
                                DishInstruction(dish.instructionsRes)

                        }
                    }
                    Button(onClick = {expandedIngredients = !expandedIngredients}, modifier = Modifier.padding(start = 25.dp, bottom = 8.dp)) {
                        Text(text= "Ingredients")
                    }
                    if(expandedIngredients){
                        DishIngredient(dish.ingredientRes)
                    }
                }
            }
        }
    }
}

@Composable
fun DishName(
    @StringRes nameRes: Int,
    modifier: Modifier = Modifier
){
    Text(
        text = stringResource(nameRes),
        style = MaterialTheme.typography.bodyLarge,
    )
}

@Composable
fun DishDescription(
    @StringRes descriptionRes: Int,
    modifier: Modifier = Modifier
){
    Text(
        text = stringResource(descriptionRes),
        style = MaterialTheme.typography.displayMedium,
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun DishIngredient(
    @StringRes ingredientsRes: Int,
    modifier: Modifier = Modifier
){
    Text(
        text = stringResource(ingredientsRes),
        style = MaterialTheme.typography.displaySmall,
        modifier = Modifier.padding(12.dp)
    )
}

@Composable
fun DishInstruction(
    @StringRes instructionRes: Int,
    modifier: Modifier = Modifier
){
    Text(
        text = stringResource(instructionRes),
        style = MaterialTheme.typography.displaySmall,
    )
}

@Composable
fun DishImage(
    @DrawableRes imageRes: Int,

    modifier: Modifier = Modifier
){
    Image(
        painter = painterResource(imageRes),
        contentDescription = stringResource(R.string.dish_image),
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp, 0.dp, 16.dp, 0.dp)),

    )
}

@Composable
private fun DishDescriptionButton(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if(expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = stringResource(R.string.see_description),
            tint = MaterialTheme.colorScheme.secondary,
            modifier = modifier.size(35.dp)
        )
    }
}

