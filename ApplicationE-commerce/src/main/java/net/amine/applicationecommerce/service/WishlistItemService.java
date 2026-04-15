package net.amine.applicationecommerce.service;

import net.amine.applicationecommerce.entites.WishlistItem;
import net.amine.applicationecommerce.repository.WishlistItemRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WishlistItemService {

    private final WishlistItemRepository wishlistItemRepository;

    public WishlistItemService(WishlistItemRepository wishlistItemRepository) {
        this.wishlistItemRepository = wishlistItemRepository;
    }

    public List<WishlistItem> getWishlistByUser(Long userId) {
        return wishlistItemRepository.findByUserId(userId);
    }

    public WishlistItem addToWishlist(WishlistItem item) {
        if (!wishlistItemRepository.existsByUserIdAndProductId(item.getUser().getId(), item.getProduct().getId())) {
            return wishlistItemRepository.save(item);
        }
        return null; // déjà dans la wishlist
    }

    public void removeFromWishlist(Long userId, Long productId) {
        wishlistItemRepository.deleteByUserIdAndProductId(userId, productId);
    }
}