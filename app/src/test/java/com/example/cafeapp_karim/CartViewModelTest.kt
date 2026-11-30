package com.example.cafeapp_karim

import Viewmodel.CartViewModel
import com.example.cafeapp_karim.data.CartItem
import org.junit.Assert.*
import org.junit.Test

class CartViewModelTest {
    private val coffee = CartItem("Coffee", "2.50")
    private val cake = CartItem("Cake", "3.00")

    @Test fun newCartIsEmpty() {
        assertTrue(CartViewModel().cartItems.isEmpty())
    }

    @Test fun addingItemsPreservesOrder() {
        val cart = CartViewModel()
        cart.addToCart(coffee)
        cart.addToCart(cake)
        assertEquals(listOf(coffee, cake), cart.cartItems.toList())
    }

    @Test fun removingOneDuplicatePreservesOtherItems() {
        val cart = CartViewModel()
        cart.addToCart(coffee)
        cart.addToCart(coffee)
        cart.addToCart(cake)
        cart.removeFromCart(coffee)
        assertEquals(listOf(coffee, cake), cart.cartItems.toList())
    }

    @Test fun removingAbsentItemDoesNotChangeCart() {
        val cart = CartViewModel()
        cart.addToCart(coffee)
        cart.removeFromCart(cake)
        assertEquals(listOf(coffee), cart.cartItems.toList())
    }

    @Test fun clearingCartIsIdempotent() {
        val cart = CartViewModel()
        cart.addToCart(coffee)
        cart.clearCart()
        cart.clearCart()
        assertTrue(cart.cartItems.isEmpty())
    }
}
