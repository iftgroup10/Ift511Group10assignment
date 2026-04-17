# Polar Scoop Driver Assistant - Design Document

## 1. Technical Stack
- **Language:** Java
- **UI Framework:** Native Android (XML Layouts, Material Design Components)
- **Database:** Room Persistence Library (SQLite abstraction)
- **Architecture:** MVVM-ready (using LiveData and Room)

**Reasoning:** Java was chosen for its stability and wide industry support in legacy and modern Android systems. Room was selected to meet the local persistence requirement, providing a robust way to handle data without needing a live backend for this Proof of Concept.

## 2. Database Schema
The app uses two main tables:
- **deliveries:** 
    - `id` (Primary Key)
    - `storeName` (String)
    - `address` (String)
    - `status` (String: Pending, Delivered, Failed)
    - `failureReason` (String, Optional)
- **order_items:**
    - `id` (Primary Key)
    - `deliveryId` (Foreign Key)
    - `itemName` (String)
    - `quantity` (Integer)

## 3. UI/UX Decisions
- **Large Interaction Targets:** Buttons in the detail view are oversized (64dp height) to accommodate drivers who might be wearing gloves or carrying items.
- **Visual Cues:** Statuses are color-coded (Green for Delivered, Red for Failed) in the main list to allow for quick scanning.
- **Minimal Typing:** The only typing required is the optional failure reason; otherwise, the app is "tap-and-go."

## 4. User Flow
1. **Login:** Enter `driver` / `password`.
2. **Dashboard:** View the scrollable list of 5+ mock deliveries.
3. **Detail:** Tap a store (e.g., Sandy's Cafe) to see the inventory (e.g., 5x Vanilla Bean).
4. **Update:** Click "Mark as Delivered" to return to the list with an updated status.
