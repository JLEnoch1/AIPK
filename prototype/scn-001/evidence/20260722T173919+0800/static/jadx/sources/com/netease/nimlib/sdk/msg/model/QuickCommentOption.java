package com.netease.nimlib.sdk.msg.model;

import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.session.j;
import java.io.Serializable;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class QuickCommentOption implements Serializable {
    private final String ext;
    private final String fromAccount;
    private final boolean needBadge;
    private final boolean needPush;
    private final String pushContent;
    private final String pushPayload;
    private final Map<String, Object> pushPayloadMap;
    private final String pushTitle;
    private final long replyType;
    private final long time;

    public QuickCommentOption(String str, long j, long j2, String str2) {
        this(str, j, j2, str2, false, false, "", "", null, "");
    }

    public static QuickCommentOption fromJson(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(String.valueOf(1));
        long jOptLong = jSONObject.optLong(String.valueOf(2));
        long jOptLong2 = jSONObject.optLong(String.valueOf(3));
        String strOptString2 = jSONObject.optString(String.valueOf(4));
        boolean z = jSONObject.optInt(String.valueOf(5)) == 1;
        boolean z2 = jSONObject.optInt(String.valueOf(6)) == 1;
        String strOptString3 = jSONObject.optString(String.valueOf(7));
        String strOptString4 = jSONObject.optString(String.valueOf(8));
        String strOptString5 = jSONObject.optString(String.valueOf(9));
        return new QuickCommentOption(strOptString, jOptLong, jOptLong2, strOptString2, z, z2, strOptString3, strOptString4, j.b(strOptString5), strOptString5);
    }

    public static QuickCommentOption fromProperty(c cVar) {
        String strC = cVar.c(1);
        long jE = cVar.e(2);
        long jE2 = cVar.e(3);
        String strC2 = cVar.c(4);
        boolean z = cVar.d(5) == 1;
        boolean z2 = cVar.d(6) == 1;
        String strC3 = cVar.c(7);
        String strC4 = cVar.c(8);
        String strC5 = cVar.c(9);
        return new QuickCommentOption(strC, jE, jE2, strC2, z, z2, strC3, strC4, j.b(strC5), strC5);
    }

    public String getExt() {
        return this.ext;
    }

    public String getFromAccount() {
        return this.fromAccount;
    }

    public String getPushContent() {
        return this.pushContent;
    }

    @Deprecated
    public Map<String, Object> getPushPayload() {
        return this.pushPayloadMap;
    }

    public String getPushPayloadV2() {
        return this.pushPayload;
    }

    public String getPushTitle() {
        return this.pushTitle;
    }

    public long getReplyType() {
        return this.replyType;
    }

    public long getTime() {
        return this.time;
    }

    public boolean isNeedBadge() {
        return this.needBadge;
    }

    public boolean isNeedPush() {
        return this.needPush;
    }

    public QuickCommentOption(String str, long j, long j2, String str2, boolean z, boolean z2, String str3, String str4, Map<String, Object> map) {
        this(str, j, j2, str2, z, z2, str3, str4, map, str4 == null ? "" : j.a(map));
    }

    public QuickCommentOption(String str, long j, long j2, String str2, boolean z, boolean z2, String str3, String str4, String str5) {
        this(str, j, j2, str2, z, z2, str3, str4, null, str5);
    }

    private QuickCommentOption(String str, long j, long j2, String str2, boolean z, boolean z2, String str3, String str4, Map<String, Object> map, String str5) {
        this.fromAccount = str;
        this.replyType = j;
        this.time = j2;
        this.ext = str2;
        this.needPush = z;
        this.needBadge = z2;
        this.pushTitle = str3;
        this.pushContent = str4;
        this.pushPayloadMap = map;
        this.pushPayload = str5;
    }
}
