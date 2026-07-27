package com.netease.nimlib.v2.chatroom.b;

import android.text.TextUtils;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.chatroom.params.V2NIMChatroomEnterParams;
import com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomEnterResult;
import com.netease.nimlib.v2.a.f;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16965a = com.netease.nimlib.c.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16967c;
    private final String d;
    private final V2NIMChatroomEnterParams e;
    private V2NIMSuccessCallback<V2NIMChatroomEnterResult> f;
    private V2NIMFailureCallback g;

    public d(String str, String str2, String str3, V2NIMChatroomEnterParams v2NIMChatroomEnterParams, V2NIMSuccessCallback<V2NIMChatroomEnterResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        this.f16966b = str;
        this.f16967c = str2;
        this.d = str3;
        this.e = v2NIMChatroomEnterParams;
        this.f = v2NIMSuccessCallback;
        this.g = v2NIMFailureCallback;
    }

    public String a() {
        return this.f16967c;
    }

    public String b() {
        return this.f16965a;
    }

    public String c() {
        return this.f16966b;
    }

    public String d() {
        return this.d;
    }

    @Override // com.netease.nimlib.v2.a.f
    public long e() {
        return ((long) g().getTimeout()) * 1000;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Objects.equals(this.f16967c, dVar.f16967c) && Objects.equals(this.f16965a, dVar.f16965a) && Objects.equals(this.f16966b, dVar.f16966b);
    }

    @Override // com.netease.nimlib.v2.a.f
    public int f() {
        return 0;
    }

    public V2NIMChatroomEnterParams g() {
        return this.e;
    }

    public V2NIMSuccessCallback<V2NIMChatroomEnterResult> h() {
        return this.f;
    }

    public int hashCode() {
        return Objects.hash(this.f16967c, this.f16965a, this.f16966b);
    }

    public V2NIMFailureCallback i() {
        return this.g;
    }

    public String toString() {
        return "V2ChatroomLoginInfo{account='" + this.f16967c + "', appKey='" + this.f16965a + "', roomId='" + this.f16966b + "'}";
    }

    public void a(V2NIMSuccessCallback<V2NIMChatroomEnterResult> v2NIMSuccessCallback) {
        this.f = v2NIMSuccessCallback;
    }

    public void a(V2NIMFailureCallback v2NIMFailureCallback) {
        this.g = v2NIMFailureCallback;
    }

    @Override // com.netease.nimlib.v2.a.f
    public boolean a(f fVar) {
        if (fVar == null) {
            return false;
        }
        if (!(fVar instanceof d)) {
            return true;
        }
        d dVar = (d) fVar;
        return (TextUtils.equals(dVar.a(), a()) && TextUtils.equals(dVar.b(), b()) && TextUtils.equals(dVar.c(), c()) && dVar.g().getLoginOption().getAuthType() == g().getLoginOption().getAuthType() && dVar.g().isAnonymousMode() == g().isAnonymousMode() && TextUtils.equals(dVar.g().getRoomNick(), g().getRoomNick()) && TextUtils.equals(dVar.g().getRoomAvatar(), g().getRoomAvatar())) ? false : true;
    }
}
