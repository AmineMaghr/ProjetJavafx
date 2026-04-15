package net.amine.applicationecommerce.web;

import net.amine.applicationecommerce.entites.WishlistItem;
import net.amine.applicationecommerce.service.WishlistItemService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistItemController {

    private final WishlistItemService wishlistItemService;

    public WishlistItemController(WishlistItemService wishlistItemService) {
        this.wishlistItemService = wishlistItemService;
    }

    @GetMapping("/user/{userId}")
    public List<WishlistItem> getWishlist(@PathVariable Long userId) {
        return wishlistItemService.getWishlistByUser(userId);
    }

    @PostMapping
    public WishlistItem addToWishlist(@RequestBody WishlistItem item) {
        return wishlistItemService.addToWishlist(item);
    }

    @DeleteMapping
    public void removeFromWishlist(@RequestParam Long userId, @RequestParam Long productId) {
        wishlistItemService.removeFromWishlist(userId, productId);
    }
}