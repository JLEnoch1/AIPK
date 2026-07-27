package com.netease.nimlib.sdk.v2.friend.param;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMFriendDeleteParams {
    private final boolean deleteAlias;

    public static final class V2NIMFriendDeleteParamsBuilder {
        private boolean deleteAlias;

        private V2NIMFriendDeleteParamsBuilder() {
        }

        public static V2NIMFriendDeleteParamsBuilder builder() {
            return new V2NIMFriendDeleteParamsBuilder();
        }

        public V2NIMFriendDeleteParams build() {
            return new V2NIMFriendDeleteParams(this.deleteAlias);
        }

        public V2NIMFriendDeleteParamsBuilder withDeleteAlias(boolean z) {
            this.deleteAlias = z;
            return this;
        }
    }

    public boolean isDeleteAlias() {
        return this.deleteAlias;
    }

    public String toString() {
        return "V2NIMFriendDeleteParams{deleteAlias=" + this.deleteAlias + '}';
    }

    private V2NIMFriendDeleteParams() {
        this(false);
    }

    private V2NIMFriendDeleteParams(boolean z) {
        this.deleteAlias = z;
    }
}
