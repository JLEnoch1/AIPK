package com.netease.nimlib.session;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;

/* JADX INFO: loaded from: classes4.dex */
public class w implements SessionAckInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SessionTypeEnum f16738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16740c;

    public w(SessionTypeEnum sessionTypeEnum, String str, long j) {
        this.f16739b = str;
        this.f16738a = sessionTypeEnum;
        this.f16740c = j;
    }

    public static w a(com.netease.nimlib.push.packet.b.c cVar) {
        int iD = cVar.d(1);
        return new w(iD != 1 ? iD != 2 ? SessionTypeEnum.P2P : SessionTypeEnum.SUPER_TEAM : SessionTypeEnum.Team, cVar.c(2), cVar.e(3));
    }

    @Override // com.netease.nimlib.sdk.msg.model.SessionAckInfo
    public String getSessionId() {
        return this.f16739b;
    }

    @Override // com.netease.nimlib.sdk.msg.model.SessionAckInfo
    public SessionTypeEnum getSessionType() {
        return this.f16738a;
    }

    @Override // com.netease.nimlib.sdk.msg.model.SessionAckInfo
    public long getTime() {
        return this.f16740c;
    }

    public String toString() {
        return "SessionAckInfo{sessionType=" + this.f16738a + ", sessionId='" + this.f16739b + "', time=" + this.f16740c + '}';
    }
}
