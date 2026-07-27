package com.netease.nimlib.v2.a.b;

import com.netease.nimlib.push.e;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientType;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class d implements e, V2NIMLoginClient, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMLoginClientType f16852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16854c;
    private final String d;
    private final int e;
    private final String f;
    private final String g;
    private final String h;
    private final int i;
    private final int j;
    private final boolean k;
    private int l;

    public d(V2NIMLoginClientType v2NIMLoginClientType, String str, long j, String str2, int i, String str3, String str4, String str5, int i2, int i3, boolean z, int i4) {
        this.f16852a = v2NIMLoginClientType;
        this.f16853b = str;
        this.f16854c = j;
        this.d = str2;
        this.e = i;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = i2;
        this.j = i3;
        this.k = z;
        this.l = i4;
    }

    @Override // com.netease.nimlib.push.e
    public int a() {
        return g() ? 1 : 0;
    }

    @Override // com.netease.nimlib.push.e
    public String b() {
        return getClientId();
    }

    @Override // com.netease.nimlib.push.e
    public int c() {
        return this.j;
    }

    @Override // com.netease.nimlib.push.e
    public String d() {
        return f();
    }

    @Override // com.netease.nimlib.push.e
    public String e() {
        return null;
    }

    public String f() {
        return this.g;
    }

    public boolean g() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient
    public String getClientId() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient
    public int getCustomClientType() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient
    public String getCustomTag() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient
    public String getOs() {
        return this.f16853b;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient
    public long getTimestamp() {
        return this.f16854c;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient
    public V2NIMLoginClientType getType() {
        return this.f16852a;
    }

    public int h() {
        return this.l;
    }

    public String toString() {
        return "V2NIMLoginClientImpl{type=" + this.f16852a + ", os='" + this.f16853b + "', timestamp=" + this.f16854c + ", customTag='" + this.d + "', customClientType=" + this.e + ", deviceId='" + this.f + "', consid='" + this.g + "', clientIP='" + this.h + "', clientPort=" + this.i + ", pushType=" + this.j + ", hasTokenPreviously=" + this.k + ", loginType=" + this.l + '}';
    }

    public void a(int i) {
        this.l = i;
    }

    public static d a(com.netease.nimlib.push.packet.b.c cVar) {
        String strC = cVar.c(9);
        long jE = cVar.e(7);
        String strC2 = cVar.g(8) ? cVar.c(8) : null;
        int iD = cVar.g(6) ? cVar.d(6) : -1;
        String strC3 = cVar.c(1);
        String strC4 = cVar.c(2);
        String strC5 = cVar.c(3);
        int iD2 = cVar.d(4);
        int iD3 = cVar.d(5);
        int iD4 = cVar.g(10) ? cVar.d(10) : -1;
        int iD5 = cVar.g(11) ? cVar.d(11) : -1;
        return new d(V2NIMLoginClientType.typeOfValue(iD3), strC, jE, strC2, iD, strC3, strC4, strC5, iD2, iD4, iD5 == 1, cVar.g(12) ? cVar.d(12) : 3);
    }
}
