package com.icinfo.hxcertcore.netapi;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONArray;
import com.icinfo.fastjson.JSONObject;
import com.taobao.agoo.a.a.b;
import defpackage.ko4;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class HttpResponseBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12947c;
    public Boolean d;
    public String e;
    public String f;
    public String g;
    public String h;
    public JSONArray i;
    public String j;
    public String k;

    public static HttpResponseBase a(String str) {
        HttpResponseBase httpResponseBase = new HttpResponseBase();
        if (str == null || str.contains("timeout")) {
            httpResponseBase.d = Boolean.FALSE;
            httpResponseBase.e = "1";
            httpResponseBase.f12947c = "网络连接异常！";
            return httpResponseBase;
        }
        JSONObject object = JSON.parseObject(str);
        httpResponseBase.e = object.getString("code");
        httpResponseBase.f12946b = object.getString("msg");
        httpResponseBase.f = object.getString("data");
        httpResponseBase.f12947c = object.getString("msg");
        httpResponseBase.d = object.getBoolean(b.JSON_SUCCESS);
        httpResponseBase.g = object.getString("value");
        Object obj = object.get("rslt");
        if (obj == null) {
            obj = "";
        }
        httpResponseBase.h = (String) obj;
        httpResponseBase.i = object.getJSONArray("toBeDecryptData");
        Object obj2 = object.get("errorCode");
        httpResponseBase.f12945a = (String) (obj2 != null ? obj2 : "");
        httpResponseBase.f12947c = object.getString(MediationConstant.KEY_ERROR_MSG);
        httpResponseBase.j = object.getString("signCert");
        httpResponseBase.k = object.getString("certContent");
        return httpResponseBase;
    }

    public String toString() {
        StringBuilder sbA = ko4.a("HttpResponseBase{errorCode='");
        sbA.append(this.f12945a);
        sbA.append('\'');
        sbA.append(", msg='");
        sbA.append(this.f12946b);
        sbA.append('\'');
        sbA.append(", description='");
        sbA.append((String) null);
        sbA.append('\'');
        sbA.append(", errors=");
        sbA.append(Arrays.toString((Object[]) null));
        sbA.append(", msgType='");
        sbA.append((String) null);
        sbA.append('\'');
        sbA.append(", errormsg='");
        sbA.append(this.f12947c);
        sbA.append('\'');
        sbA.append(", success=");
        sbA.append(this.d);
        sbA.append(", code='");
        sbA.append(this.e);
        sbA.append('\'');
        sbA.append(", data='");
        sbA.append(this.f);
        sbA.append('\'');
        sbA.append(", value='");
        sbA.append(this.g);
        sbA.append('\'');
        sbA.append(", rslt='");
        sbA.append(this.h);
        sbA.append('\'');
        sbA.append(", toBeDecryptData=");
        sbA.append(this.i);
        sbA.append(", requestResult='");
        sbA.append((String) null);
        sbA.append('\'');
        sbA.append(", signCert='");
        sbA.append(this.j);
        sbA.append('\'');
        sbA.append(", certContent='");
        sbA.append(this.k);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}
