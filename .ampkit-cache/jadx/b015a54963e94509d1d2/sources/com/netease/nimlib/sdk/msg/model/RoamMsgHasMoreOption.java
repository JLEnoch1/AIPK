package com.netease.nimlib.sdk.msg.model;

import com.netease.nimlib.e;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class RoamMsgHasMoreOption implements Serializable {
    private final long serverId;
    private final String sessionId;
    private final SessionTypeEnum sessionType;
    private final long time;

    public RoamMsgHasMoreOption(String str, SessionTypeEnum sessionTypeEnum, long j, long j2) {
        this.sessionId = str;
        this.sessionType = sessionTypeEnum;
        this.time = j;
        this.serverId = j2;
    }

    public long getServerId() {
        return this.serverId;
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

    public String toString() {
        return String.format("{sessionId: %s, sessionType: %s, time: %s, serverId: %s}", this.sessionId, this.sessionType, Long.valueOf(this.time), Long.valueOf(this.serverId));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RoamMsgHasMoreOption(c cVar) {
        this.time = Long.parseLong(cVar.c(7));
        this.serverId = Long.parseLong(cVar.c(12));
        byte b2 = 0;
        String strC = cVar.c(0);
        String strC2 = cVar.c(1);
        String strC3 = cVar.c(2);
        switch (strC.hashCode()) {
            case 48:
                b2 = !strC.equals("0") ? (byte) -1 : (byte) 2;
                break;
            case 49:
                if (!strC.equals("1")) {
                }
                break;
            case 50:
                if (strC.equals("2")) {
                    b2 = 1;
                    break;
                }
                break;
        }
        if (b2 != 0 && b2 != 1) {
            this.sessionType = SessionTypeEnum.P2P;
            String strB = e.b();
            this.sessionId = (strB == null || !strB.equals(strC3)) ? strC3 : strC2;
        } else {
            this.sessionType = SessionTypeEnum.Team;
            this.sessionId = strC2;
        }
    }
}
