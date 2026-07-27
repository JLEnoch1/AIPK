package com.netease.nimlib.sdk.avsignalling.model;

import com.netease.nimlib.o.l;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MemberInfo implements Serializable {
    private String accountId;
    private long expireTime;
    private long joinTime;
    private long uid;

    public MemberInfo(JSONObject jSONObject) throws JSONException {
        this.accountId = l.e(jSONObject, "1");
        this.uid = l.b(jSONObject, "2");
        this.joinTime = l.b(jSONObject, "3");
        this.expireTime = l.b(jSONObject, "4");
    }

    public String getAccountId() {
        return this.accountId;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    public long getUid() {
        return this.uid;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("accountId", this.accountId);
            jSONObject.put("uid", this.uid);
            jSONObject.put("joinTime", this.joinTime);
            jSONObject.put("expireTime", this.expireTime);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }
}
