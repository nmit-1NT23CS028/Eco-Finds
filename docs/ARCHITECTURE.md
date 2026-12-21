# Architecture and interview notes

React/Vite/TypeScript UI → same-origin Spring Boot REST API → JPA/Hibernate → H2 (quick start) or MySQL (Docker).
The REST API calls the separate FastAPI recommender over HTTP with a two-second timeout. If the AI service is not running, product comparisons fall back to category and absolute price distance. TF-IDF creates sparse weighted text vectors, and cosine similarity ranks products by vector angle. This is content-based similarity, not a measured environmental-impact rating.

Core domain: accounts, products, lifecycle events, cart entries, purchases, favorites, offers and reviews.

- Authentication: BCrypt password hashes and signed, expiring HS256 bearer JWTs. Every private endpoint checks its token explicitly; listing changes, exchanges and reviews check object ownership or purchase status. The local JWT signing secret is generated on startup unless JWT_SECRET is set. Tokens are stored in tab-scoped session storage.
- Checkout: server calculates totals from database prices; database transaction locks product rows in ID order. A buyer lock and unique request key make repeat checkout calls idempotent. No payment processor or fulfillment is integrated.
- Exchanges: accepted offers lock both products and decrement stock in one transaction; lifecycle history records a swap. This is an inventory-level exchange confirmation, not a physical delivery or an escrow service.
- Passports: URL + QR code, append-only lifecycle records at the API level, no blockchain claim. QR works from the same machine or a reachable deployment; localhost is not accessible from a different device.
- Transparency: four equally weighted fields (material, condition, evidence, detailed description); it measures information completeness. Seller statements are not independently verified.
- Claim checker: rule-based phrase highlighting. It cannot certify a product.
- Images: illustrative demo catalog, not photos of actual seller inventory. Each seller can supply their own HTTPS image URL.

Recommended production work: proper identity/role-based Spring Security filter, rate limiting, secrets rotation, stronger account verification, bounded catalog indexing and Redis cache with invalidation, secure file uploads, moderation queue/admin, notifications/WebSockets, payment and delivery integrations, external evidence review, production privacy/security review. These are intentionally not represented as completed.
