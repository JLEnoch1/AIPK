package com.netease.nimlib.sdk.chatroom.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class ChatRoomTagsInfo implements Serializable {
    private String ext;
    private Boolean needNotify;
    private String notifyTargetTags;
    private String tags;

    public ChatRoomTagsInfo() {
    }

    public String getExt() {
        return this.ext;
    }

    public Boolean getNeedNotify() {
        return this.needNotify;
    }

    public String getNotifyTargetTags() {
        return this.notifyTargetTags;
    }

    public String getTags() {
        return this.tags;
    }

    public void setExt(String str) {
        this.ext = str;
    }

    public void setNeedNotify(Boolean bool) {
        this.needNotify = bool;
    }

    public void setNotifyTargetTags(String str) {
        this.notifyTargetTags = str;
    }

    public void setTags(String str) {
        this.tags = str;
    }

    public ChatRoomTagsInfo(String str, String str2, Boolean bool, String str3) {
        this.tags = str;
        this.notifyTargetTags = str2;
        this.needNotify = bool;
        this.ext = str3;
    }
}
