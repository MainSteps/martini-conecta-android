package com.mainsteps.martiniconecta.ui

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mainsteps.martiniconecta.model.Contenido
import com.mainsteps.martiniconecta.model.Dificultad
import com.mainsteps.martiniconecta.model.Division
import com.mainsteps.martiniconecta.model.Ingrediente
import com.mainsteps.martiniconecta.ui.screens.FavoritosScreen
import com.mainsteps.martiniconecta.ui.theme.MartiniConecta_Grupo15Theme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FavoritosScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun muestraLosTitulosDeLosFavoritos() {
        composeRule.setContent {
            MartiniConecta_Grupo15Theme {
                FavoritosScreen(
                    favoritos = listOf(
                        receta(id = "medialunas-mantequilla", titulo = "Medialunas de hojaldre"),
                        receta(id = "helado-vainilla", titulo = "Helado de vainilla"),
                    ),
                    onOpenDetail = {},
                )
            }
        }

        composeRule.onNodeWithText("Medialunas de hojaldre").assertIsDisplayed()
        composeRule.onNodeWithText("Helado de vainilla").assertIsDisplayed()
        composeRule.onNodeWithText("Todavía no tienes favoritos").assertDoesNotExist()
    }

    @Test
    fun elClicEnUnaRecetaLlamaAOnOpenDetailConSuId() {
        var idAbierto: String? = null
        composeRule.setContent {
            MartiniConecta_Grupo15Theme {
                FavoritosScreen(
                    favoritos = listOf(
                        receta(id = "medialunas-mantequilla", titulo = "Medialunas de hojaldre"),
                        receta(id = "helado-vainilla", titulo = "Helado de vainilla"),
                    ),
                    onOpenDetail = { idAbierto = it },
                )
            }
        }

        composeRule.onNodeWithText("Helado de vainilla").performClick()
        assertEquals("helado-vainilla", idAbierto)
    }

    @Test
    fun conLaListaVaciaMuestraElEstadoVacio() {
        composeRule.setContent {
            MartiniConecta_Grupo15Theme {
                FavoritosScreen(
                    favoritos = emptyList(),
                    onOpenDetail = {},
                )
            }
        }

        composeRule.onNodeWithText("Todavía no tienes favoritos").assertIsDisplayed()
        composeRule.onNodeWithText(
            "Abre una receta y toca Agregar a favoritos para verla aquí.",
        ).assertIsDisplayed()
        composeRule.onNodeWithText("Medialunas de hojaldre").assertDoesNotExist()
    }
}

private fun receta(id: String, titulo: String): Contenido {
    return Contenido(
        id = id,
        titulo = titulo,
        descripcion = "Receta de ejemplo para la prueba.",
        division = Division.PANADERIA_PASTELERIA,
        categoria = "Bollería",
        dificultad = Dificultad.BASICO,
        productosMartini = listOf("Margarina Gran Master"),
        rindePorciones = 8,
        ingredientes = listOf(Ingrediente("Harina", 500.0, "g")),
        pasos = listOf("Mezcla y hornea."),
        imagenResId = 0,
        esVegano = false,
    )
}
