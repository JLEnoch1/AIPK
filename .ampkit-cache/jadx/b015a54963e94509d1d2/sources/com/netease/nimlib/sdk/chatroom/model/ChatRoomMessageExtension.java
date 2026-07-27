package com.netease.nimlib.sdk.chatroom.model;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ChatRoomMessageExtension implements Serializable {
    private String avatar;
    private String nick;
    private long roleInfoTimeTag = -1;
    private Map<String, Object> senderExtension;
    private String senderExtensionStr;

    public long getRoleInfoTimeTag() {
        return this.roleInfoTimeTag;
    }

    public String getSenderAvatar() {
        return this.avatar;
    }

    public Map<String, Object> getSenderExtension() {
        return this.senderExtension;
    }

    public String getSenderExtensionStr() {
        return this.senderExtensionStr;
    }

    public String getSenderNick() {
        return this.nick;
    }

    public void setRoleInfoTimeTag(long j) {
        this.roleInfoTimeTag = j;
    }

    public void setSenderAvatar(String str) {
        this.avatar = str;
    }

    public void setSenderExtension(Map<String, Object> map) {
        this.senderExtension = map;
    }

    public void setSenderExtensionStr(String str) {
        this.senderExtensionStr = str;
    }

    public void setSenderNick(String str) {
        this.nick = str;
    }
}
