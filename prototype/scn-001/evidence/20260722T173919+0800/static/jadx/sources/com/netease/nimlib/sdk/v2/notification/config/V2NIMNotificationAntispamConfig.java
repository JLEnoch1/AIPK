package com.netease.nimlib.sdk.v2.notification.config;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMNotificationAntispamConfig {
    public static final boolean DEFAULT_ANTISPAM_ENABLED = true;
    private final String antispamCustomNotification;
    private final boolean antispamEnabled;

    public static final class V2NIMNotificationAntispamConfigBuilder {
        private String antispamCustomNotification;
        private boolean antispamEnabled = true;

        private V2NIMNotificationAntispamConfigBuilder() {
        }

        public static V2NIMNotificationAntispamConfigBuilder builder() {
            return new V2NIMNotificationAntispamConfigBuilder();
        }

        public V2NIMNotificationAntispamConfig build() {
            return new V2NIMNotificationAntispamConfig(this.antispamEnabled, this.antispamCustomNotification);
        }

        public V2NIMNotificationAntispamConfigBuilder withAntispamCustomNotification(String str) {
            this.antispamCustomNotification = str;
            return this;
        }

        public V2NIMNotificationAntispamConfigBuilder withAntispamEnabled(boolean z) {
            this.antispamEnabled = z;
            return this;
        }
    }

    public V2NIMNotificationAntispamConfig() {
        this(true, null);
    }

    public String getAntispamCustomNotification() {
        return this.antispamCustomNotification;
    }

    public boolean isAntispamEnabled() {
        return this.antispamEnabled;
    }

    public V2NIMNotificationAntispamConfig(boolean z, String str) {
        this.antispamEnabled = z;
        this.antispamCustomNotification = str;
    }
}
