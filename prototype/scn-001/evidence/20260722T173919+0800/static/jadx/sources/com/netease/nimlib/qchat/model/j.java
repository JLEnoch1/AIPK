package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatClient;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientType;

/* JADX INFO: loaded from: classes4.dex */
public class j implements QChatClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16573c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private int i;
    private int j;
    private int k;

    public void a(int i) {
        this.f16571a = i;
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(String str) {
        this.f = str;
    }

    public void e(String str) {
        this.g = str;
    }

    public void f(String str) {
        this.h = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatClient
    public String getClientIp() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatClient
    public String getClientPort() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatClient
    public int getClientType() {
        return this.f16571a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatClient
    public int getCustomClientType() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatClient
    public String getCustomTag() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatClient
    public String getDeviceId() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatClient
    public long getLoginTime() {
        return this.f16573c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatClient
    public String getOs() {
        return this.f16572b;
    }

    public void a(String str) {
        this.f16572b = str;
    }

    public void b(int i) {
        this.i = i;
    }

    public void c(int i) {
        this.j = i;
    }

    public void d(int i) {
        this.k = i;
    }

    public void a(long j) {
        this.f16573c = j;
    }

    public int b() {
        return this.k;
    }

    public com.netease.nimlib.v2.a.b.d c() {
        int i;
        try {
            i = Integer.parseInt(this.e);
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("QChatClientImpl", "toV2Client Exception: clientPort " + this.e, e);
            i = 0;
        }
        return new com.netease.nimlib.v2.a.b.d(V2NIMLoginClientType.typeOfValue(this.f16571a), this.f16572b, this.f16573c, this.h, this.i, this.g, this.f, this.d, i, this.j, this.k == 1, 2);
    }

    public int a() {
        return this.j;
    }

    public static j a(com.netease.nimlib.push.packet.b.c cVar) {
        j jVar = new j();
        jVar.a(cVar.d(6));
        jVar.a(cVar.c(30));
        jVar.a(cVar.e(105));
        jVar.b(cVar.c(103));
        jVar.c(cVar.c(104));
        jVar.d(cVar.c(102));
        jVar.e(cVar.c(8));
        jVar.f(cVar.c(12));
        jVar.b(cVar.d(13));
        jVar.c(cVar.d(100));
        jVar.d(cVar.d(101));
        return jVar;
    }
}
