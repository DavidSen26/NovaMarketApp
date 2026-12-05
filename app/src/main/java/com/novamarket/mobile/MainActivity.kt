
package com.novamarket.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.novamarket.mobile.ui.products.ProductosScreen
import com.novamarket.mobile.ui.products.ProductosViewModel
import com.novamarket.mobile.ui.theme.NovaMarketTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NovaMarketTheme {
                val productosViewModel: ProductosViewModel = viewModel()

                ProductosScreen(
                    viewModel = productosViewModel
                )
            }
        }
    }
}
