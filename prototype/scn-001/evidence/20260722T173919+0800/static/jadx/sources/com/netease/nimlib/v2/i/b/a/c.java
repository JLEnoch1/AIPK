package com.netease.nimlib.v2.i.b.a;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageCallAttachment;
import com.netease.nimlib.sdk.v2.message.model.V2NIMMessageCallDuration;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c implements V2NIMMessageCallAttachment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17277c;
    private List<V2NIMMessageCallDuration> d;

    public c() {
    }

    public static V2NIMMessageCallAttachment a(String str) {
        c cVar = new c();
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            ArrayList arrayList = null;
            String strOptString = jSONObject.has(RemoteMessageConst.Notification.CHANNEL_ID) ? jSONObject.optString(RemoteMessageConst.Notification.CHANNEL_ID) : null;
            int iOptInt2 = jSONObject.optInt("status");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("durations");
            if (jSONArrayOptJSONArray != null) {
                arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new V2NIMMessageCallDuration(jSONObjectOptJSONObject.optString("accid"), jSONObjectOptJSONObject.optInt("duration")));
                    }
                }
            }
            cVar.f17275a = iOptInt;
            cVar.f17276b = strOptString;
            cVar.f17277c = iOptInt2;
            cVar.d = arrayList;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.f("V2NIMMessageCallAttachment", "fromJson exception, e=" + th.getMessage());
        }
        return cVar;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageCallAttachment
    public String getChannelId() {
        return this.f17276b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageCallAttachment
    public List<V2NIMMessageCallDuration> getDurations() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.f17275a);
            jSONObject.put(RemoteMessageConst.Notification.CHANNEL_ID, this.f17276b);
            jSONObject.put("status", this.f17277c);
            JSONArray jSONArray = new JSONArray();
            List<V2NIMMessageCallDuration> list = this.d;
            if (list != null) {
                for (V2NIMMessageCallDuration v2NIMMessageCallDuration : list) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("accid", v2NIMMessageCallDuration.getAccountId());
                    jSONObject2.put("duration", v2NIMMessageCallDuration.getDuration());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("durations", jSONArray);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.f("V2NIMMessageCallAttachment", "getRaw exception, e=" + th.getMessage());
        }
        return jSONObject.toString();
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageCallAttachment
    public int getStatus() {
        return this.f17277c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageCallAttachment
    public int getType() {
        return this.f17275a;
    }

    public c(int i, String str, int i2, List<V2NIMMessageCallDuration> list) {
        this.f17275a = i;
        this.f17276b = str;
        this.f17277c = i2;
        this.d = list;
    }
}
