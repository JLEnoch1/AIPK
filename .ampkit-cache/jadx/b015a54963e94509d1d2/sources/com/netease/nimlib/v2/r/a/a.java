package com.netease.nimlib.v2.r.a;

import com.netease.nimlib.sdk.v2.user.V2NIMUser;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMUser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17562c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final int h;
    private final String i;
    private final long j;
    private final long k;

    private a() {
        this("", "", "", "", "", "", "", 0, "", 0L, 0L);
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public String getAccountId() {
        return this.f17560a;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public String getAvatar() {
        return this.f17562c;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public String getBirthday() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public long getCreateTime() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public String getEmail() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public int getGender() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public String getMobile() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public String getName() {
        return this.f17561b;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public String getServerExtension() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public String getSign() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.user.V2NIMUser
    public long getUpdateTime() {
        return this.k;
    }

    public String toString() {
        return "V2NIMUserImpl{accountId='" + this.f17560a + "', name='" + this.f17561b + "', avatar='" + this.f17562c + "', sign='" + this.d + "', email='" + this.e + "', birthday='" + this.f + "', mobile='" + this.g + "', gender=" + this.h + ", serverExtension='" + this.i + "', createTime=" + this.j + ", updateTime=" + this.k + '}';
    }

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, long j, long j2) {
        this.f17560a = str;
        this.f17561b = str2;
        this.f17562c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = i;
        this.i = str8;
        this.j = j;
        this.k = j2;
    }
}
