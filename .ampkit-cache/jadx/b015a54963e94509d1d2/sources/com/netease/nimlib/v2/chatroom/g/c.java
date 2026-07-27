package com.netease.nimlib.v2.chatroom.g;

import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomQueueLevelMode;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c implements V2NIMChatroomInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17009c;
    private String d;
    private boolean e;
    private String f;
    private V2NIMChatroomQueueLevelMode g;
    private String h;
    private int i;
    private boolean j;

    public void a(String str) {
        this.f17007a = str;
    }

    public void b(String str) {
        this.f17008b = str;
    }

    public void c(String str) {
        this.f17009c = str;
    }

    public void d(String str) {
        this.d = str;
    }

    public void e(String str) {
        this.f = str;
    }

    public void f(String str) {
        this.h = str;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public String getAnnouncement() {
        return this.f17009c;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public String getCreatorAccountId() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public String getLiveUrl() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public int getOnlineUserCount() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public V2NIMChatroomQueueLevelMode getQueueLevelMode() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public String getRoomId() {
        return this.f17007a;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public String getRoomName() {
        return this.f17008b;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public String getServerExtension() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public boolean isChatBanned() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo
    public boolean isValidRoom() {
        return this.e;
    }

    public String toString() {
        return "V2NIMChatroomInfoImpl{roomId='" + this.f17007a + "', roomName='" + this.f17008b + "', announcement='" + this.f17009c + "', liveUrl='" + this.d + "', isValidRoom=" + this.e + ", serverExtension='" + this.f + "', queueLevelMode=" + this.g + ", creatorAccountId='" + this.h + "', onlineUserCount=" + this.i + ", chatBanned=" + this.j + '}';
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void b(boolean z) {
        this.j = z;
    }

    public void a(V2NIMChatroomQueueLevelMode v2NIMChatroomQueueLevelMode) {
        this.g = v2NIMChatroomQueueLevelMode;
    }

    public void a(int i) {
        this.i = i;
    }

    public static c a(com.netease.nimlib.push.packet.b.c cVar) {
        c cVar2 = new c();
        cVar2.a(cVar.c(1));
        cVar2.b(cVar.c(3));
        cVar2.c(cVar.c(4));
        cVar2.d(cVar.c(5));
        cVar2.f(cVar.c(100));
        cVar2.a(cVar.d(9) > 0);
        cVar2.e(cVar.c(12));
        cVar2.a(cVar.d(101));
        cVar2.b(cVar.d(102) > 0);
        cVar2.a(V2NIMChatroomQueueLevelMode.typeOfValue(cVar.d(16)));
        return cVar2;
    }

    public static c a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        c cVar = new c();
        try {
            if (jSONObject.has("roomName")) {
                cVar.b(jSONObject.optString("roomName"));
            }
            if (jSONObject.has("announcement")) {
                cVar.c(jSONObject.optString("announcement"));
            }
            if (jSONObject.has("liveUrl")) {
                cVar.d(jSONObject.optString("liveUrl"));
            }
            if (jSONObject.has("extension")) {
                cVar.e(jSONObject.optString("extension"));
            }
            if (jSONObject.has("queueLevel")) {
                cVar.a(V2NIMChatroomQueueLevelMode.typeOfValue(jSONObject.optInt("queueLevel")));
            }
        } catch (Throwable unused) {
            com.netease.nimlib.log.c.b.a.f("V2NIMChatroomInfoImpl", "fromNotification error, json=" + jSONObject);
        }
        return cVar;
    }
}
