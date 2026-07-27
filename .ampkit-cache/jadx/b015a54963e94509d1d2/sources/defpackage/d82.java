package defpackage;

import android.text.TextUtils;
import org.json.JSONObject;
import xyz.adscope.amps.report.AMPSReportConstants;

/* JADX INFO: loaded from: classes4.dex */
public class d82 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f20052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20053c;
    private String d;
    private String e;
    private String f;
    private long g;

    public d82() {
        this.f20051a = 4096;
        this.g = System.currentTimeMillis();
    }

    public d82(int i, String str, String str2, String str3, String str4, String str5) {
        this.f20051a = 4096;
        this.g = System.currentTimeMillis();
        f(i);
        a(str);
        c(str2);
        e(str3);
        b(str4);
        d(str5);
    }

    public d82(String str, String str2, String str3) {
        this(4096, str, null, null, str2, str3);
    }

    public void a(String str) {
        this.f20052b = str;
    }

    public void b(String str) {
        this.f20053c = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.f = str;
    }

    public void e(String str) {
        this.e = str;
    }

    public void f(int i) {
        this.f20051a = i;
    }

    public String g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("messageType", Integer.valueOf(this.f20051a));
            jSONObject.putOpt("eventID", this.f20053c);
            jSONObject.putOpt("appPackage", this.f20052b);
            jSONObject.putOpt(AMPSReportConstants.EVENT_TIME_KEY, Long.valueOf(this.g));
            if (!TextUtils.isEmpty(this.d)) {
                jSONObject.putOpt("globalID", this.d);
            }
            if (!TextUtils.isEmpty(this.e)) {
                jSONObject.putOpt("taskID", this.e);
            }
            if (!TextUtils.isEmpty(this.f)) {
                jSONObject.putOpt("property", this.f);
            }
        } catch (Exception e) {
            dy4.b(e.getLocalizedMessage());
        }
        return jSONObject.toString();
    }

    public int getType() {
        return this.f20051a;
    }
}
