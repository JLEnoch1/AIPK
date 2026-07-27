package com.netease.nimlib.sdk.msg.model;

import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public class SessionMsgDeleteOption {
    private String ext;
    private String sessionId;
    private SessionTypeEnum sessionType;
    private long time;

    public SessionMsgDeleteOption(String str, SessionTypeEnum sessionTypeEnum, long j, String str2) {
        this.sessionId = str;
        this.sessionType = sessionTypeEnum;
        this.time = j;
        this.ext = str2;
    }

    public static SessionMsgDeleteOption fromProperty(c cVar) {
        SessionTypeEnum sessionTypeEnum;
        String strC;
        String strC2 = cVar.c(0);
        if ("2".equals(strC2)) {
            sessionTypeEnum = SessionTypeEnum.Team;
            strC = cVar.c(3);
        } else if ("3".equals(strC2)) {
            sessionTypeEnum = SessionTypeEnum.SUPER_TEAM;
            strC = cVar.c(3);
        } else {
            sessionTypeEnum = SessionTypeEnum.P2P;
            strC = cVar.c(1);
        }
        return new SessionMsgDeleteOption(strC, sessionTypeEnum, cVar.e(6), cVar.c(7));
    }

    public String getExt() {
        return this.ext;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public SessionTypeEnum getSessionType() {
        return this.sessionType;
    }

    public long getTime() {
        return this.time;
    }
}
