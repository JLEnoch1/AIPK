package com.netease.nimlib.v2.q.a;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.n.b.g;
import com.netease.nimlib.n.b.j;
import com.netease.nimlib.n.e;
import com.netease.nimlib.o.w;
import com.xiaomi.mipush.sdk.Constants;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f17529a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17531c;
    private long d;
    private boolean e;
    private final a i;
    private final String j;
    private final Context k;
    private final com.netease.nimlib.v2.q.b.a l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17530b = true;
    private Handler f = com.netease.nimlib.c.b.a.c().a();
    private AtomicBoolean g = new AtomicBoolean(false);
    private final com.netease.nimlib.net.a.b.d.a h = new com.netease.nimlib.net.a.b.d.a();

    public b(Context context, String str, @NonNull com.netease.nimlib.v2.q.b.a aVar) {
        this.e = true;
        this.k = context;
        this.j = str;
        this.l = aVar;
        this.i = new a(str);
        if (Build.VERSION.SDK_INT >= 28) {
            this.e = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "isSupportHttp:" + this.e);
        } else {
            this.e = true;
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "isSupportHttp is true!");
        }
        a(true);
    }

    private void a(boolean z) {
        String[] strArrA = new String[0];
        if (this.e) {
            strArrA = this.i.a(this.k, this.l.d());
        }
        String strB = this.l.b();
        this.f17529a = new c(strArrA, !TextUtils.isEmpty(strB) ? new String[]{strB} : null);
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "load cached nos upload server addresses from SP" : "update nos upload server addresses from lbs");
        sb.append(", ip count=");
        sb.append(this.f17529a.c());
        sb.append(", default ip count=");
        sb.append(this.f17529a.b());
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z) throws Throwable {
        StringBuilder sb = new StringBuilder();
        sb.append("fetch nos upload server addresses from lbs ");
        sb.append(z ? "now" : "on background");
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", sb.toString());
        f();
        if (!this.f17530b) {
            this.f17531c = System.currentTimeMillis();
        }
        if (z) {
            return;
        }
        this.g.set(false);
    }

    private boolean f() throws Throwable {
        String strB;
        boolean zA;
        this.i.a(this.k);
        boolean z = false;
        try {
            strB = this.i.b(this.k);
            zA = !TextUtils.isEmpty(strB) ? a(strB) : false;
        } catch (Exception e) {
            e = e;
        }
        try {
            if (!TextUtils.isEmpty(strB) && zA) {
                return zA;
            }
            String strA = this.l.a();
            if (TextUtils.isEmpty(strA)) {
                return zA;
            }
            for (String str : strA.split(";")) {
                zA = a(str);
                if (zA) {
                    return zA;
                }
            }
            return zA;
        } catch (Exception e2) {
            e = e2;
            z = zA;
            com.netease.nimlib.log.c.b.a.f("NOS_LBS", "fetch nos lbs error, e=" + e.getMessage());
            e.printStackTrace();
            return z;
        }
    }

    public synchronized void b() {
        if (System.currentTimeMillis() - this.d >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            this.f17530b = true;
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "nos lbs reset all, should fetch nos lbs...");
            b(false);
            this.d = System.currentTimeMillis();
        }
    }

    public com.netease.nimlib.v2.q.b.a d() {
        return this.l;
    }

    public a e() {
        return this.i;
    }

    private String c(String str) {
        return String.format("%s?version=%s&bucketname=%s", str, "1.0", "nim");
    }

    private void b(final boolean z) {
        if (!this.e) {
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "not support http request,fetchLBS return");
            return;
        }
        if (z || this.f17530b || System.currentTimeMillis() - this.f17531c >= 3600000) {
            Runnable runnable = new Runnable() { // from class: ds4
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f20266a.c(z);
                }
            };
            if (z) {
                runnable.run();
            } else {
                if (this.g.get()) {
                    return;
                }
                this.f.post(runnable);
                this.g.set(true);
            }
        }
    }

    public com.netease.nimlib.net.a.b.d.a c() {
        return this.h;
    }

    synchronized String[] a() {
        String[] strArrA;
        strArrA = this.f17529a.a();
        boolean z = this.f17529a.c() <= 0 || strArrA.length == 0;
        if (this.f17529a.c() == 0) {
            b(z);
        }
        if (z) {
            strArrA = this.f17529a.a();
        }
        return strArrA;
    }

    private boolean a(String str) throws Throwable {
        String strC = c(str);
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", "fetch nos lbs, url=" + strC);
        com.netease.nimlib.net.a.b.c.c cVarB = b(strC);
        if (cVarB.a() == 200) {
            JSONObject jSONObjectB = cVarB.b();
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "fetch nos lbs result: " + jSONObjectB.toString());
            this.i.a(this.k, jSONObjectB);
            a(false);
            this.f17530b = false;
            return true;
        }
        com.netease.nimlib.log.c.b.a.f("NOS_LBS", "fetch nos lbs failed, code=" + cVarB.a());
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x011a: MOVE (r9 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:59:0x011a */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.netease.nimlib.net.a.b.c.c b(String str) throws Throwable {
        HttpURLConnection httpURLConnectionA;
        String str2;
        InputStream inputStream;
        InputStream inputStream2;
        int responseCode;
        Exception exc;
        String str3;
        String string;
        String strB = w.b();
        e.a(strB, g.NOS);
        InputStream inputStream3 = null;
        try {
            try {
                httpURLConnectionA = com.netease.nimlib.net.a.c.b.a(str, "GET");
                try {
                    try {
                        com.netease.nimlib.net.a.c.b.a(httpURLConnectionA, "NIM-Android-NOS-LBS-V10.2.6-beta", this.h.a(), this.h.b(), null);
                        try {
                            Map<String, List<String>> requestProperties = httpURLConnectionA.getRequestProperties();
                            if (requestProperties != null) {
                                Set<String> setKeySet = requestProperties.keySet();
                                JSONObject jSONObject = new JSONObject();
                                for (String str4 : setKeySet) {
                                    String requestProperty = httpURLConnectionA.getRequestProperty(str4);
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    jSONObject.put(str4, requestProperty);
                                }
                                string = jSONObject.toString();
                            } else {
                                string = null;
                            }
                            str3 = string;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            str3 = null;
                        }
                    } catch (Exception e) {
                        e = e;
                        str2 = null;
                        inputStream = null;
                    }
                    try {
                        responseCode = httpURLConnectionA.getResponseCode();
                        try {
                            inputStream = httpURLConnectionA.getInputStream();
                        } catch (Exception e2) {
                            inputStream = null;
                            str2 = str3;
                            exc = e2;
                        }
                        try {
                            if (inputStream != null) {
                                if (!(responseCode == 200)) {
                                    e.a(strB, j.kGet, str, responseCode, str3, null, "NosLinkLbs#doHttpQuery failed");
                                } else {
                                    e.a(strB);
                                }
                                com.netease.nimlib.net.a.b.c.c cVar = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(com.netease.nimlib.net.a.c.b.a(inputStream)), null);
                                com.netease.nimlib.net.a.c.b.b(inputStream);
                                httpURLConnectionA.disconnect();
                                return cVar;
                            }
                            com.netease.nimlib.log.c.b.a.f("NOS_LBS", "fetch nos lbs error, as http no response");
                            e.a(strB, j.kGet, str, 899, str3, null, "NosLinkLbs#doHttpQuery fetch nos lbs error, as http no response");
                            com.netease.nimlib.net.a.b.c.c cVar2 = new com.netease.nimlib.net.a.b.c.c(899, new JSONObject(), null);
                            com.netease.nimlib.net.a.c.b.b(inputStream);
                            httpURLConnectionA.disconnect();
                            return cVar2;
                        } catch (Exception e3) {
                            exc = e3;
                            str2 = str3;
                            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "fetch nos lbs error, error code=" + responseCode, exc);
                            e.a(strB, j.kGet, str, responseCode, str2, null, "NosLinkLbs#doHttpQuery exception = " + exc);
                            com.netease.nimlib.net.a.b.c.c cVar3 = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(), exc);
                            com.netease.nimlib.net.a.c.b.b(inputStream);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            return cVar3;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        inputStream = null;
                        str2 = str3;
                        responseCode = 799;
                        exc = e;
                        com.netease.nimlib.log.c.b.a.d("NOS_LBS", "fetch nos lbs error, error code=" + responseCode, exc);
                        e.a(strB, j.kGet, str, responseCode, str2, null, "NosLinkLbs#doHttpQuery exception = " + exc);
                        com.netease.nimlib.net.a.b.c.c cVar32 = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(), exc);
                        com.netease.nimlib.net.a.c.b.b(inputStream);
                        if (httpURLConnectionA != null) {
                        }
                        return cVar32;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    com.netease.nimlib.net.a.c.b.b(inputStream3);
                    if (httpURLConnectionA != null) {
                        httpURLConnectionA.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream3 = inputStream2;
            }
        } catch (Exception e5) {
            e = e5;
            str2 = null;
            httpURLConnectionA = null;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnectionA = null;
        }
    }
}
