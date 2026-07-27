package com.netease.nimlib.plugin.interact;

import com.netease.nimlib.biz.g.d;

/* JADX INFO: loaded from: classes4.dex */
public interface IChatRoomInteract extends a {
    void addSendTask(d dVar, String str);

    String getAppKeyByRoomId(String str);

    String getRoomIdByAppKey(String str);

    boolean independent(String str);

    void sendRequest(String str, com.netease.nimlib.biz.d.a aVar);
}
