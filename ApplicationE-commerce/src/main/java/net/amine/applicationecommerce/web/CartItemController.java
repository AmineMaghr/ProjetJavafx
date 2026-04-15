package net.amine.applicationecommerce.web;

import net.amine.applicationecommerce.entites.CartItem;
import net.amine.applicationecommerce.service.CartItemService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cart-items")
public class CartItemController {

    private final CartItemService cartItemService;

    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    @GetMapping("/cart/{cartId}")
    public List<CartItem> getItemsByCart(@PathVariable Long cartId) {
        return cartItemService.getItemsByCart(cartId);
    }

    @PostMapping
    public CartItem addItem(@RequestBody CartItem item) {
        return cartItemService.addItem(item);
    }

    @PutMapping("/{itemId}")
    public CartItem updateItem(@PathVariable Long itemId, @RequestParam int quantity) {
        return cartItemService.updateItemQuantity(itemId, quantity);
    }

    @DeleteMapping("/{itemId}")
    public void removeItem(@PathVariable Long itemId) {
        cartItemService.removeItem(itemId);
    }
}
