# Android engineering walkthrough

The application uses Kotlin, Compose, Navigation Compose, ViewModel and Firebase Authentication. CartViewModel stores items in a Compose observable list; this is in-memory state, not durable storage.

## Interview questions
- Why ViewModel? It separates UI state from composables and survives configuration changes, but not necessarily process death.
- Why Firebase Authentication? It delegates identity management to a managed service; access rules and configuration still need review.
- How would you persist orders? Define a repository interface, use durable storage and validate prices on a trusted backend.

## Exercises
- Test add, remove and clear cart operations.
- Add quantity aggregation and decimal-safe price calculations.
- Test navigation after authentication failure.
- Explain how a checkout screen differs from actual payment processing.

The original application is academic work; this documentation is AI-assisted. Build and emulator verification remain pending.
