package com.netease.nimlib.sdk.v2.chatroom.provider;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMChatroomLinkProvider extends Serializable {
    List<String> getLinkAddress(String str, String str2);
}
