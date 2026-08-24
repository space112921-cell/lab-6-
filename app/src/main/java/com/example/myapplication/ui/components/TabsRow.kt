package com.example.myapplication.ui.components
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp



/*
selectedTab nos dice que pestaña esta siendo seleccionada actualmente
y tenemos tambien clickable que es para que los textos respondan al toque
*/
@Composable
fun TabsRow(
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
)
{ Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        TabText(
            text = "Para ti",
            isSelected = selectedTab == "Para ti", onClick = { onTabSelected("Para ti")
            }
        )
        TabText(
            text = "Siguiendo", isSelected = selectedTab == "Siguiendo", onClick = { onTabSelected("Siguiendo")
            }
        )
        TabText(
            text = "Destacados", isSelected = selectedTab == "Destacados", onClick = { onTabSelected("Destacados")
            }
        )
    }
}

/*
esto fue sugerencia de Chat GPT
asi no repetiamos 3 veces todo el codigo para el TabText
*/

@Composable
private fun TabText(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Text(
        text = text,
        fontWeight = if (isSelected) {
            FontWeight.Bold
        } else {
            FontWeight.Normal
        },
        modifier = Modifier.clickable {
            onClick()
        }
    )
}