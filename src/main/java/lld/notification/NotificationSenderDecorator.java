package lld.notification;

/**
 * DECORATOR PATTERN: wraps a sender and adds behavior before/after delegating.
 */
public abstract class NotificationSenderDecorator implements NotificationSender {
    protected final NotificationSender wrapped;

    protected NotificationSenderDecorator(NotificationSender wrapped) {
        this.wrapped = wrapped;
    }
}
