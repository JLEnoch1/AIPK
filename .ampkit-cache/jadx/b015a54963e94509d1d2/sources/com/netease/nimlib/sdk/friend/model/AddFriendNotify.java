package com.netease.nimlib.sdk.friend.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class AddFriendNotify implements Serializable {
    private String account;
    private Event event;
    private String msg;
    private String serverExt;

    public enum Event {
        RECV_ADD_FRIEND_DIRECT((byte) 1),
        RECV_ADD_FRIEND_VERIFY_REQUEST((byte) 2),
        RECV_AGREE_ADD_FRIEND((byte) 3),
        RECV_REJECT_ADD_FRIEND((byte) 4);

        private byte value;

        Event(byte b2) {
            this.value = b2;
        }

        public static Event eventOfValue(byte b2) {
            for (Event event : values()) {
                if (event.getValue() == b2) {
                    return event;
                }
            }
            return null;
        }

        public byte getValue() {
            return this.value;
        }
    }

    public AddFriendNotify(String str, Event event) {
        this.account = str;
        this.event = event;
    }

    public String getAccount() {
        return this.account;
    }

    public Event getEvent() {
        return this.event;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getServerExt() {
        return this.serverExt;
    }

    public AddFriendNotify(String str, Event event, String str2) {
        this.account = str;
        this.event = event;
        this.msg = str2;
    }

    public AddFriendNotify(String str, Event event, String str2, String str3) {
        this.account = str;
        this.event = event;
        this.msg = str2;
        this.serverExt = str3;
    }
}
