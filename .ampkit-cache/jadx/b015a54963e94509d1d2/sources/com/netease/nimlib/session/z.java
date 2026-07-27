package com.netease.nimlib.session;

import android.util.Pair;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.StickTopSessionInfo;

/* JADX INFO: loaded from: classes4.dex */
public class z implements StickTopSessionInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SessionTypeEnum f16748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16749c;
    private final long d;
    private final long e;

    public z(com.netease.nimlib.push.packet.b.c cVar) {
        Pair<SessionTypeEnum, String> pairC = j.c(cVar.c(1));
        this.f16747a = (String) pairC.second;
        this.f16748b = (SessionTypeEnum) pairC.first;
        this.f16749c = cVar.c(2);
        this.d = cVar.e(3);
        this.e = cVar.e(4);
    }

    @Override // com.netease.nimlib.sdk.msg.model.StickTopSessionInfo
    public long getCreateTime() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.msg.model.StickTopSessionInfo
    public String getExt() {
        return this.f16749c;
    }

    @Override // com.netease.nimlib.sdk.msg.model.StickTopSessionInfo
    public String getSessionId() {
        return this.f16747a;
    }

    @Override // com.netease.nimlib.sdk.msg.model.StickTopSessionInfo
    public SessionTypeEnum getSessionType() {
        return this.f16748b;
    }

    @Override // com.netease.nimlib.sdk.msg.model.StickTopSessionInfo
    public long getUpdateTime() {
        return this.e;
    }

    public z(String str, SessionTypeEnum sessionTypeEnum, String str2, long j, long j2) {
        this.f16747a = str;
        this.f16748b = sessionTypeEnum;
        this.f16749c = str2;
        this.d = j;
        this.e = j2;
    }
}
