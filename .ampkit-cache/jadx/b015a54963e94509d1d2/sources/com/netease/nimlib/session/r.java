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
    */
    public Pair<SessionTypeEnum, String> parseSessionId() {
        SessionTypeEnum sessionTypeEnum = null;
        if (TextUtils.isEmpty(this.f16728a)) {
            return new Pair<>(null, "");
        }
        String[] strArrSplit = this.f16728a.split("\\|");
        if (strArrSplit.length < 2) {
            return new Pair<>(null, "");
        }
        String str = strArrSplit[0];
        str.hashCode();
        switch (str) {
            case "super_team":
                sessionTypeEnum = SessionTypeEnum.SUPER_TEAM;
                break;
            case "p2p":
                sessionTypeEnum = SessionTypeEnum.P2P;
                break;
            case "team":
                sessionTypeEnum = SessionTypeEnum.Team;
                break;
        }
        return new Pair<>(sessionTypeEnum, strArrSplit[1]);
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
