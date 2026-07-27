package com.netease.nimlib.session;

import com.netease.nimlib.sdk.msg.model.CollectInfo;

/* JADX INFO: loaded from: classes4.dex */
public class a implements CollectInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16641c;
    private String d;
    private String e;
    private long f;
    private long g;

    public a(com.netease.nimlib.push.packet.b.c cVar) {
        this(cVar.e(1), cVar.d(2), cVar.c(3), cVar.c(4), cVar.c(5), cVar.e(6), cVar.e(7));
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public long getCreateTime() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public String getData() {
        return this.f16641c;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public String getExt() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public long getId() {
        return this.f16639a;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public int getType() {
        return this.f16640b;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public String getUniqueId() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public long getUpdateTime() {
        return this.g;
    }

    public a(long j, int i, String str, String str2, String str3, long j2, long j3) {
        this.f16639a = j;
        this.f16640b = i;
        this.f16641c = str;
        this.d = str2;
        this.e = str3;
        this.f = j2;
        this.g = j3;
    }
}
