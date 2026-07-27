package com.netease.nimlib.sdk.v2.chatroom.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMChatroomEnterInfo extends Serializable {
    int getClientType();

    long getEnterTime();

    String getRoomAvatar();

    String getRoomNick();
}
