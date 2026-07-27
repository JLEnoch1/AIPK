package com.netease.nimlib.sdk.chatroom.model;

import com.netease.nimlib.sdk.StatusCode;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class ChatRoomStatusChangeData implements Serializable {
    public final String roomId;
    public final StatusCode status;

    public ChatRoomStatusChangeData(StatusCode statusCode, String str) {
        this.status = statusCode;
        this.roomId = str;
    }
}
