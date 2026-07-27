package com.bytedance.sdk.component.tl.xt.r.j;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.sdk.component.tl.j.xt {
    private long ae;
    private byte cw;
    private String g;
    protected JSONObject j;
    private long m;
    private byte oq;
    private String qv;
    private byte r;
    private String tl;
    private long up;
    private int vl;
    private xt xt;

    public j(String str, JSONObject jSONObject) {
        this.g = str;
        this.j = jSONObject;
    }

    public static com.bytedance.sdk.component.tl.j.xt r(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            int iOptInt2 = jSONObject.optInt(RemoteMessageConst.Notification.PRIORITY);
            j jVar = new j();
            jVar.j((byte) iOptInt);
            jVar.xt((byte) iOptInt2);
            jVar.j(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
            jVar.j(jSONObject.optString("localId"));
            jVar.xt(jSONObject.optString("genTime"));
            jVar.j(jSONObject.optInt("channel"));
            return jVar;
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public synchronized JSONObject ae() {
        xt xtVar;
        if (this.j == null && (xtVar = this.xt) != null) {
            this.j = xtVar.j(oq());
        }
        return this.j;
    }

    public void cw(String str) {
        this.qv = str;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public long g() {
        return this.m;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public xt j() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public String m() {
        if (TextUtils.isEmpty(this.g)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.g);
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, ae());
            jSONObject.put("genTime", qv());
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, (int) this.r);
            jSONObject.put("type", (int) this.cw);
            jSONObject.put("channel", this.vl);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public String oq() {
        return this.qv;
    }

    public String qv() {
        return this.tl;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public long tl() {
        return this.up;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public byte up() {
        return this.r;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public byte xt() {
        return this.oq;
    }

    public void cw(byte b2) {
        this.oq = b2;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public void j(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public void xt(String str) {
        this.tl = str;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public String cw() {
        return this.g;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public void j(byte b2) {
        this.cw = b2;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public void xt(long j) {
        this.m = j;
    }

    public j(String str, xt xtVar) {
        this.g = str;
        this.xt = xtVar;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public void cw(long j) {
        this.ae = j;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public void j(String str) {
        this.g = str;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public void xt(byte b2) {
        this.r = b2;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public void j(long j) {
        this.up = j;
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public void j(int i) {
        this.vl = i;
    }

    private j() {
    }

    @Override // com.bytedance.sdk.component.tl.j.xt
    public byte r() {
        return this.cw;
    }
}
