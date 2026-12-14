package com.mainsteps.martiniconecta.ui

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mainsteps.martiniconecta.ui.components.EmptyState
import com.mainsteps.martiniconecta.ui.theme.MartiniConecta_Grupo15Theme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class EmptyStateTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun muestraTituloYMensaje() {
        composeRule.setContent {
            MartiniConecta_Grupo15Theme {
                EmptyState(
                    title = "Sin recetas",
                    message = "No hay recetas en esta división.",
                )
            }
        }

        composeRule.onNodeWithText("Sin recetas").assertIsDisplayed()
        composeRule.onNodeWithText("No hay recetas en esta división.").assertIsDisplayed()
    }

    @Test
    fun conAccionElBotonApareceYSuClicLlamaAOnAction() {
        var clics = 0
        composeRule.setContent {
            MartiniConecta_Grupo15Theme {
                EmptyState(
                    title = "Sin recetas",
                    message = "No hay recetas en esta división.",
                    actionLabel = "Ver todo",
                    onAction = { clics++ },
                )
            }
        }

        composeRule.onNodeWithText("Ver todo").assertIsDisplayed().performClick()
        assertEquals(1, clics)
    }
}
