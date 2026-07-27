package com.netease.nimlib.sdk.v2.notification.config;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMNotificationConfig {
    public static final boolean DEFAULT_OFFLINE_ENABLED = true;
    public static final boolean DEFAULT_UNREAD_ENABLED = true;
    private final boolean offlineEnabled;
    private final boolean unreadEnabled;

    public static final class V2NIMNotificationConfigBuilder {
        private boolean offlineEnabled = true;
        private boolean unreadEnabled = true;

        private V2NIMNotificationConfigBuilder() {
        }

        public static V2NIMNotificationConfigBuilder builder() {
            return new V2NIMNotificationConfigBuilder();
        }

        public V2NIMNotificationConfig build() {
            return new V2NIMNotificationConfig(this.offlineEnabled, this.unreadEnabled);
        }

        public V2NIMNotificationConfigBuilder withOfflineEnabled(boolean z) {
            this.offlineEnabled = z;
            return this;
        }

        public V2NIMNotificationConfigBuilder withUnreadEnabled(boolean z) {
            this.unreadEnabled = z;
            return this;
        }
    }

    public boolean isOfflineEnabled() {
        return this.offlineEnabled;
    }

    public boolean isUnreadEnabled() {
        return this.unreadEnabled;
    }

    private V2NIMNotificationConfig(boolean z, boolean z2) {
        this.offlineEnabled = z;
        this.unreadEnabled = z2;
    }
}
