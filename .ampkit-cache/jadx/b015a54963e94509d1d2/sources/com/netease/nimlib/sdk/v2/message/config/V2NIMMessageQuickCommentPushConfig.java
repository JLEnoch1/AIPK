package com.netease.nimlib.sdk.v2.message.config;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMMessageQuickCommentPushConfig {
    private static final boolean DEFAULT_NEED_BADGE = true;
    private static final boolean DEFAULT_PUSH_ENABLED = true;
    private final boolean needBadge;
    private final String pushContent;
    private final boolean pushEnabled;
    private final String pushPayload;
    private final String pushTitle;

    public static final class V2NIMMessageQuickCommentPushConfigBuilder {
        private String pushContent;
        private String pushPayload;
        private String pushTitle;
        private boolean pushEnabled = true;
        private boolean needBadge = true;

        private V2NIMMessageQuickCommentPushConfigBuilder() {
        }

        public static V2NIMMessageQuickCommentPushConfigBuilder builder() {
            return new V2NIMMessageQuickCommentPushConfigBuilder();
        }

        public V2NIMMessageQuickCommentPushConfig build() {
            return new V2NIMMessageQuickCommentPushConfig(this.pushEnabled, this.needBadge, this.pushTitle, this.pushContent, this.pushPayload);
        }

        public V2NIMMessageQuickCommentPushConfigBuilder withNeedBadge(boolean z) {
            this.needBadge = z;
            return this;
        }

        public V2NIMMessageQuickCommentPushConfigBuilder withPushContent(String str) {
            this.pushContent = str;
            return this;
        }

        public V2NIMMessageQuickCommentPushConfigBuilder withPushEnabled(boolean z) {
            this.pushEnabled = z;
            return this;
        }

        public V2NIMMessageQuickCommentPushConfigBuilder withPushPayload(String str) {
            this.pushPayload = str;
            return this;
        }

        public V2NIMMessageQuickCommentPushConfigBuilder withPushTitle(String str) {
            this.pushTitle = str;
            return this;
        }
    }

    public boolean getNeedBadge() {
        return this.needBadge;
    }

    public String getPushContent() {
        return this.pushContent;
    }

    public boolean getPushEnabled() {
        return this.pushEnabled;
    }

    public String getPushPayload() {
        return this.pushPayload;
    }

    public String getPushTitle() {
        return this.pushTitle;
    }

    private V2NIMMessageQuickCommentPushConfig() {
        this(true, true, null, null, null);
    }

    private V2NIMMessageQuickCommentPushConfig(boolean z, boolean z2, String str, String str2, String str3) {
        this.pushEnabled = z;
        this.needBadge = z2;
        this.pushTitle = str;
        this.pushContent = str2;
        this.pushPayload = str3;
    }
}
