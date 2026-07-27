package com.netease.nimlib.session;

import android.text.TextUtils;
import android.util.Pair;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.netease.nimlib.sdk.msg.model.RecentSession;
import com.netease.nimlib.sdk.msg.model.RevokeMsgNotification;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r implements RecentSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16730c;
    private final String d;
    private final int e;
    private RevokeMsgNotification f;

    public r(String str, long j, String str2, String str3, int i, RevokeMsgNotification revokeMsgNotification) {
        this.f16728a = str;
        this.f16729b = j;
        this.f16730c = str2;
        this.d = str3;
        this.e = i;
        this.f = revokeMsgNotification;
    }

    private Map<String, Object> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next));
            }
        } catch (JSONException unused) {
            map.put("ext", getExt());
        }
        return map;
    }

    @Override // com.netease.nimlib.sdk.msg.model.RecentSession
    public String getExt() {
        return this.f16730c;
    }

    @Override // com.netease.nimlib.sdk.msg.model.RecentSession
    public String getLastMsg() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.msg.model.RecentSession
    public int getLastMsgType() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.msg.model.RecentSession
    public RevokeMsgNotification getRevokeNotification() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.msg.model.RecentSession
    public String getSessionId() {
        return this.f16728a;
    }

    @Override // com.netease.nimlib.sdk.msg.model.RecentSession
    public long getUpdateTime() {
        return this.f16729b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    @Override // com.netease.nimlib.sdk.msg.model.RecentSession
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.util.Pair<com.netease.nimlib.sdk.msg.constant.SessionTypeEnum, java.lang.String> parseSessionId() {
        /*
            r8 = this;
            java.lang.String r0 = r8.f16728a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r1 = ""
            r2 = 0
            if (r0 == 0) goto L11
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r2, r1)
            return r0
        L11:
            java.lang.String r0 = r8.f16728a
            java.lang.String r3 = "\\|"
            java.lang.String[] r0 = r0.split(r3)
            int r3 = r0.length
            r4 = 2
            if (r3 >= r4) goto L23
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r2, r1)
            return r0
        L23:
            r1 = 0
            r3 = r0[r1]
            r3.hashCode()
            int r5 = r3.hashCode()
            r6 = 1
            r7 = -1
            switch(r5) {
                case -1718157151: goto L48;
                case 109294: goto L3d;
                case 3555933: goto L34;
                default: goto L32;
            }
        L32:
            r4 = -1
            goto L52
        L34:
            java.lang.String r1 = "team"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L52
            goto L32
        L3d:
            java.lang.String r1 = "p2p"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L46
            goto L32
        L46:
            r4 = 1
            goto L52
        L48:
            java.lang.String r4 = "super_team"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L51
            goto L32
        L51:
            r4 = 0
        L52:
            switch(r4) {
                case 0: goto L5c;
                case 1: goto L59;
                case 2: goto L56;
                default: goto L55;
            }
        L55:
            goto L5e
        L56:
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r2 = com.netease.nimlib.sdk.msg.constant.SessionTypeEnum.Team
            goto L5e
        L59:
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r2 = com.netease.nimlib.sdk.msg.constant.SessionTypeEnum.P2P
            goto L5e
        L5c:
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r2 = com.netease.nimlib.sdk.msg.constant.SessionTypeEnum.SUPER_TEAM
        L5e:
            android.util.Pair r1 = new android.util.Pair
            r0 = r0[r6]
            r1.<init>(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.session.r.parseSessionId():android.util.Pair");
    }

    @Override // com.netease.nimlib.sdk.msg.model.RecentSession
    public RecentContact toRecentContact() {
        IMMessage iMMessageCreateFromJson;
        String lastMsg = getLastMsg();
        RevokeMsgNotification revokeNotification = getRevokeNotification();
        int lastMsgType = getLastMsgType();
        q qVar = new q();
        qVar.a(getUpdateTime());
        qVar.setExtension(a(getExt()));
        Pair<SessionTypeEnum, String> sessionId = parseSessionId();
        qVar.a((String) sessionId.second);
        qVar.a((SessionTypeEnum) sessionId.first);
        qVar.a(0);
        if (lastMsgType != 1 || revokeNotification == null) {
            if (lastMsgType != 0 || lastMsg == null || (iMMessageCreateFromJson = MessageBuilder.createFromJson(lastMsg)) == null) {
                return qVar;
            }
            qVar.b(iMMessageCreateFromJson.getSenderId());
            qVar.c(iMMessageCreateFromJson.getMessageClientId());
            qVar.d(iMMessageCreateFromJson.getText());
            qVar.setMsgStatus(iMMessageCreateFromJson.getStatus());
            qVar.b(iMMessageCreateFromJson.getMessageTypeV1().getValue());
            qVar.e(iMMessageCreateFromJson.getAttachmentText());
            return qVar;
        }
        IMMessage message = revokeNotification.getMessage();
        qVar.b(revokeNotification.getRevokeAccount());
        qVar.d(this.f.getCustomInfo());
        qVar.setMsgStatus(MsgStatusEnum.success);
        qVar.b(MsgTypeEnum.text.getValue());
        if (message != null) {
            qVar.c(message.getMessageClientId());
            qVar.e(message.getAttachmentText());
            qVar.setMsgStatus(message.getStatus());
            qVar.b(message.getMessageTypeV1().getValue());
        }
        return qVar;
    }
}
