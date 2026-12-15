package com.officework.ecom.presentation

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.*
import com.officework.ecom.presentation.viewmodel.*
import com.officework.ecom.presentation.components.LoadContent
import com.officework.ecom.presentation.screens.*

@Composable
fun Routes() {
    val nav = rememberNavController()
    val back: () -> Unit = { nav.popBackStack() }
    val open: (Int) -> Unit = { nav.navigate("product/$it") }
    val search: (String) -> Unit = { nav.navigate("search/" + Uri.encode(it)) { popUpTo("home") } }
    NavHost(nav, "home", Modifier.safeDrawingPadding().imePadding()) {
        composable("home") {
            LoadContent(hiltViewModel<CatalogueViewModel>()) {
                Browse(
                    it,
                    open,
                    search,
                    onCategory = { id -> nav.navigate("category/" + Uri.encode(id)) },
                )
            }
        }
        composable("category/{category}") { entry ->
            val id = entry.arguments!!.getString("category")!!
            LoadContent(hiltViewModel<CatalogueViewModel>()) {
                Browse(it, open, search, back, id.replaceFirstChar(Char::uppercase))
            }
        }
        composable("search/{query}") { entry ->
            val term = entry.arguments!!.getString("query")!!
            LoadContent(hiltViewModel<CatalogueViewModel>()) { Browse(it, open, search, back, "Search", term) }
        }
        composable("product/{id}") { entry ->
            val id = entry.arguments!!.getString("id")!!
            LoadContent(hiltViewModel<ProductViewModel>()) { Details(it, back) { nav.navigate("enquire/$id") } }
        }
        composable("enquire/{id}") {
            val model = hiltViewModel<EnquiryViewModel>()
            val state by model.state.collectAsStateWithLifecycle()
            LoadContent(hiltViewModel<ProductViewModel>()) {
                Form(it, state, model::edit, model::send, back) { nav.popBackStack("home", false) }
            }
        }
    }
}
