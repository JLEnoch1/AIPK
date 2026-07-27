package com.netease.nimlib.biz;

import android.text.TextUtils;
import com.netease.nimlib.sdk.auth.OnlineClient;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientType;

/* JADX INFO: loaded from: classes4.dex */
public class f implements OnlineClient {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14729c;
    private String d;
    private String e;
    private String f;
    private String g;
    private int h;

    public void a(int i) {
        this.h = i;
    }

    public void b(int i) {
        this.f14727a = i;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(String str) {
        this.d = str;
    }

    public void e(String str) {
        this.f = str;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof f)) {
            return false;
        }
        return TextUtils.equals(this.f, ((f) obj).f);
    }

    @Override // com.netease.nimlib.sdk.auth.OnlineClient
    public String getClientIp() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.auth.OnlineClient
    public int getClientType() {
        return this.f14727a;
    }

    @Override // com.netease.nimlib.sdk.auth.OnlineClient
    public int getCustomClientType() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.auth.OnlineClient
    public String getCustomTag() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.auth.OnlineClient
    public long getLoginTime() {
        return this.f14729c;
    }

    @Override // com.netease.nimlib.sdk.auth.OnlineClient
    public String getOs() {
        return this.f14728b;
    }

    public int hashCode() {
        String str = this.f;
        return str != null ? str.hashCode() : super.hashCode();
    }

    public void a(String str) {
        this.f14728b = str;
    }

    public void b(String str) {
        this.g = str;
    }

    public void a(long j) {
        this.f14729c = j;
    }

    public com.netease.nimlib.v2.a.b.d b() {
        V2NIMLoginClientType v2NIMLoginClientType;
        int i = this.f14727a;
        if (i == 1) {
            v2NIMLoginClientType = V2NIMLoginClientType.V2NIM_LOGIN_CLIENT_TYPE_ANDROID;
        } else if (i == 2) {
            v2NIMLoginClientType = V2NIMLoginClientType.V2NIM_LOGIN_CLIENT_TYPE_IOS;
        } else if (i == 4) {
            v2NIMLoginClientType = V2NIMLoginClientType.V2NIM_LOGIN_CLIENT_TYPE_PC;
        } else if (i == 8) {
            v2NIMLoginClientType = V2NIMLoginClientType.V2NIM_LOGIN_CLIENT_TYPE_WINPHONE;
        } else if (i == 16) {
            v2NIMLoginClientType = V2NIMLoginClientType.V2NIM_LOGIN_CLIENT_TYPE_WEB;
        } else if (i == 32) {
            v2NIMLoginClientType = V2NIMLoginClientType.V2NIM_LOGIN_CLIENT_TYPE_RESTFUL;
        } else if (i == 64) {
            v2NIMLoginClientType = V2NIMLoginClientType.V2NIM_LOGIN_CLIENT_TYPE_MAC_OS;
        } else if (i != 65) {
            v2NIMLoginClientType = V2NIMLoginClientType.V2NIM_LOGIN_CLIENT_TYPE_UNKNOWN;
        } else {
            v2NIMLoginClientType = V2NIMLoginClientType.V2NIM_LOGIN_CLIENT_TYPE_HARMONY_OS;
        }
        return new com.netease.nimlib.v2.a.b.d(v2NIMLoginClientType, this.f14728b, this.f14729c, this.g, this.h, this.f, this.e, this.d, 0, 0, false, 1);
    }

    public String a() {
        return this.f;
    }

    public static f a(com.netease.nimlib.push.packet.b.c cVar) {
        f fVar = new f();
        fVar.b(cVar.d(3));
        fVar.a(cVar.c(4));
        fVar.a(cVar.e(109));
        fVar.d(cVar.c(103));
        fVar.c(cVar.c(102));
        fVar.e(cVar.c(13));
        fVar.b(cVar.c(38));
        fVar.a(cVar.d(39));
        return fVar;
    }
}
