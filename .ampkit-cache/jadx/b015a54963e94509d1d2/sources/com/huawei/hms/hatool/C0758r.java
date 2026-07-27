package com.huawei.hms.hatool;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.huawei.secure.android.common.encrypt.aes.AesCbc;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C0758r implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<q> f12387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f12388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f12389c;
    public s d;
    public String e = "";
    public String f;

    public C0758r(String str) {
        this.f = str;
    }

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        String str;
        List<q> list = this.f12387a;
        if (list == null || list.size() == 0) {
            str = "Not have actionEvent to send";
        } else if (this.f12388b == null || this.f12389c == null || this.d == null) {
            str = "model in wrong format";
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", this.f12388b.a());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectA = this.d.a();
            jSONObjectA.put("properties", this.f12389c.a());
            try {
                jSONObjectA.put("events_global_properties", new JSONObject(this.e));
            } catch (JSONException unused) {
                jSONObjectA.put("events_global_properties", this.e);
            }
            jSONObject2.put("events_common", jSONObjectA);
            JSONArray jSONArray = new JSONArray();
            Iterator<q> it = this.f12387a.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA2 = it.next().a();
                if (jSONObjectA2 != null) {
                    jSONArray.put(jSONObjectA2);
                } else {
                    y.e("hmsSdk", "custom event is empty,delete this event");
                }
            }
            jSONObject2.put(com.umeng.analytics.pro.f.ax, jSONArray);
            try {
                String strByteArray2HexStr = HexUtil.byteArray2HexStr(AesCbc.encrypt(r0.a(jSONObject2.toString().getBytes("UTF-8")), HexUtil.hexStr2ByteArray(this.f)));
                if (TextUtils.isEmpty(strByteArray2HexStr)) {
                    y.e("hmsSdk", "eventInfo encrypt failed,report over!");
                    return null;
                }
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, strByteArray2HexStr);
                return jSONObject;
            } catch (UnsupportedEncodingException unused2) {
                str = "getBitZip(): Unsupported coding : utf-8";
            }
        }
        y.e("hmsSdk", str);
        return null;
    }

    public void a(c1 c1Var) {
        this.d = c1Var;
    }

    public void a(o oVar) {
        this.f12388b = oVar;
    }

    public void a(p pVar) {
        this.f12389c = pVar;
    }

    public void a(String str) {
        if (str != null) {
            this.e = str;
        }
    }

    public void a(List<q> list) {
        this.f12387a = list;
    }
}
