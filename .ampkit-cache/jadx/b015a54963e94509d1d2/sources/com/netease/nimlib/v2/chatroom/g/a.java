package com.netease.nimlib.v2.chatroom.g;

import android.text.TextUtils;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomEnterInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMChatroomEnterInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17003c;
    private int d;

    public static a c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            a aVar = new a();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("room_nick")) {
                aVar.a(jSONObject.optString("room_nick"));
            }
            if (jSONObject.has("room_avatar")) {
                aVar.b(jSONObject.optString("room_avatar"));
            }
            aVar.a(jSONObject.optLong("enter_time"));
            aVar.a(jSONObject.optInt("client_type"));
            return aVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(String str) {
        this.f17001a = str;
    }

    public void b(String str) {
        this.f17002b = str;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomEnterInfo
    public int getClientType() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomEnterInfo
    public long getEnterTime() {
        return this.f17003c;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomEnterInfo
    public String getRoomAvatar() {
        return this.f17002b;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomEnterInfo
    public String getRoomNick() {
        return this.f17001a;
    }

    public void a(long j) {
        this.f17003c = j;
    }

    public void a(int i) {
        this.d = i;
    }
}
