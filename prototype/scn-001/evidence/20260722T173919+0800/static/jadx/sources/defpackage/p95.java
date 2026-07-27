package defpackage;

import com.bytedance.sdk.component.utils.vl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class p95 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f25172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f25173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25174c;
    public String d;
    public String e;
    public String f;
    public String g;
    public volatile long h;

    public p95() {
    }

    public static p95 a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        p95 p95Var = new p95();
        try {
            p95Var.f25172a = wa5.j(jSONObject, "mDownloadId");
            p95Var.f25173b = wa5.j(jSONObject, "mAdId");
            p95Var.f25174c = wa5.j(jSONObject, "mExtValue");
            p95Var.d = jSONObject.optString("mPackageName");
            p95Var.e = jSONObject.optString("mAppName");
            p95Var.f = jSONObject.optString("mLogExtra");
            p95Var.g = jSONObject.optString("mFileName");
            p95Var.h = wa5.j(jSONObject, "mTimeStamp");
            return p95Var;
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mDownloadId", this.f25172a);
            jSONObject.put("mAdId", this.f25173b);
            jSONObject.put("mExtValue", this.f25174c);
            jSONObject.put("mPackageName", this.d);
            jSONObject.put("mAppName", this.e);
            jSONObject.put("mLogExtra", this.f);
            jSONObject.put("mFileName", this.g);
            jSONObject.put("mTimeStamp", this.h);
        } catch (JSONException e) {
            vl.j(e);
        }
        return jSONObject;
    }

    public p95(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        this.f25172a = j;
        this.f25173b = j2;
        this.f25174c = j3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }
}
