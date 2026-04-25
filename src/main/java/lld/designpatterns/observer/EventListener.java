package lld.designpatterns.observer;

/*
 * ==========================================
 *   OBSERVER PATTERN - Complete Example
 * ==========================================
 *
 * PROBLEM: When an order status changes, we need to notify:
 *   - Email service (send confirmation)
 *   - SMS service (send text update)
 *   - Analytics service (track metrics)
 *   - Inventory service (update stock)
 *
 * WITHOUT OBSERVER (BAD):
 *   order.updateStatus() {
 *     emailService.notify();      // Order knows about email
 *     smsService.notify();        // Order knows about SMS
 *     analyticsService.track();   // Order knows about analytics
 *   }                              // Tight coupling! Adding a new service = changing Order
 *
 * WITH OBSERVER (GOOD):
 *   order.updateStatus() {
 *     notifyAll(event);           // Order doesn't know who's listening
 *   }                              // Adding a new listener = ZERO changes to Order
 *
 * STEP 1: Define the Observer interface
 */
public interface EventListener {
    void onEvent(String eventType, String data);
}
