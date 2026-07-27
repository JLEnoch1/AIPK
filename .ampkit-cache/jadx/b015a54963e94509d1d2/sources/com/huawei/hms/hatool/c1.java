package com.huawei.hms.hatool;

import com.taobao.accs.common.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c1 extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12313b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12314c = "";
    public String d = "";
    public String e = "";
    public String f = "";
    public String g;

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("androidid", this.f12371a);
        jSONObject.put("oaid", this.g);
        jSONObject.put("uuid", this.f);
        jSONObject.put("upid", this.e);
        jSONObject.put(Constants.KEY_IMEI, this.f12313b);
        jSONObject.put("sn", this.f12314c);
        jSONObject.put("udid", this.d);
        return jSONObject;
    }

    public void b(String str) {
        this.f12313b = str;
    }

    public void c(String str) {
        this.g = str;
    }

    public void d(String str) {
        this.f12314c = str;
    }

    public void e(String str) {
        this.d = str;
    }

    public void f(String str) {
        this.e = str;
    }

    public void g(String str) {
        this.f = str;
    }
}
