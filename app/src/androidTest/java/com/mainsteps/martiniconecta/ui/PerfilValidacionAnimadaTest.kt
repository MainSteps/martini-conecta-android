package com.mainsteps.martiniconecta.ui

import androidx.activity.ComponentActivity
import androidx.compose.material3.Text
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mainsteps.martiniconecta.ui.components.PerfilValidacionAnimada
import com.mainsteps.martiniconecta.ui.theme.MartiniConecta_Grupo15Theme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PerfilValidacionAnimadaTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun muestraElContenidoCuandoEsVisible() {
        composeRule.setContent {
            MartiniConecta_Grupo15Theme {
                PerfilValidacionAnimada(visible = true) {
                    Text(text = "Correo no válido")
                }
            }
        }

        composeRule.onNodeWithText("Correo no válido").assertIsDisplayed()
    }

    @Test
    fun noExisteElContenidoCuandoNoEsVisible() {
        composeRule.setContent {
            MartiniConecta_Grupo15Theme {
                PerfilValidacionAnimada(visible = false) {
                    Text(text = "Correo no válido")
                }
            }
        }

        composeRule.onNodeWithText("Correo no válido").assertDoesNotExist()
    }
}
