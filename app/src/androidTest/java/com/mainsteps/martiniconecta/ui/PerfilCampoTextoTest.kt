package com.mainsteps.martiniconecta.ui

import androidx.activity.ComponentActivity
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mainsteps.martiniconecta.ui.components.PerfilCampoTexto
import com.mainsteps.martiniconecta.ui.theme.MartiniConecta_Grupo15Theme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PerfilCampoTextoTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun muestraElTextoDeErrorCuandoElCampoEsInvalido() {
        composeRule.setContent {
            MartiniConecta_Grupo15Theme {
                PerfilCampoTexto(
                    label = "Correo",
                    valor = "ana@localhost",
                    error = "Correo no válido",
                    onValorChange = {},
                    onFocusLost = {},
                    keyboardOptions = KeyboardOptions.Default,
                    mostrarValidacion = true,
                )
            }
        }

        composeRule.onNodeWithText("Correo no válido").assertIsDisplayed()
    }

    @Test
    fun escribirLlamaAOnValorChange() {
        var valor by mutableStateOf("")
        composeRule.setContent {
            MartiniConecta_Grupo15Theme {
                PerfilCampoTexto(
                    label = "Nombre",
                    valor = valor,
                    error = null,
                    onValorChange = { valor = it },
                    onFocusLost = {},
                    keyboardOptions = KeyboardOptions.Default,
                )
            }
        }

        composeRule.onNodeWithText("Nombre").performTextInput("Ana")
        assertEquals("Ana", valor)
    }
}
