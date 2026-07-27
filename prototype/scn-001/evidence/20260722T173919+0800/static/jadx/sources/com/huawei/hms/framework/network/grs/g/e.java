package com.huawei.hms.framework.network.grs.g;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static final String n = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, List<String>> f12269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f12270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12271c;
    private long d;
    private long e;
    private long f;
    private String g;
    private int h;
    private int i;
    private String j;
    private long k;
    private Exception l;
    private String m;

    public e(int i, Map<String, List<String>> map, byte[] bArr, long j) {
        this.h = 2;
        this.i = 9001;
        this.j = "";
        this.k = 0L;
        this.f12271c = i;
        this.f12269a = map;
        this.f12270b = ByteBuffer.wrap(bArr).array();
        this.d = j;
        q();
    }

    public e(Exception exc, long j) {
        this.f12271c = 0;
        this.h = 2;
        this.i = 9001;
        this.j = "";
        this.k = 0L;
        this.l = exc;
        this.d = j;
    }

    private void a(Map<String, String> map) {
        long time;
        if (map == null || map.size() <= 0) {
            Logger.w(n, "getExpireTime {headers == null} or {headers.size() <= 0}");
            return;
        }
        if (map.containsKey("Cache-Control")) {
            String str = map.get("Cache-Control");
            if (TextUtils.isEmpty(str) || !str.contains("max-age=")) {
                time = 0;
            } else {
                try {
                    time = Long.parseLong(str.substring(str.indexOf("max-age=") + 8));
                } catch (NumberFormatException e) {
                    e = e;
                    time = 0;
                }
                try {
                    Logger.v(n, "Cache-Control value{%s}", Long.valueOf(time));
                } catch (NumberFormatException e2) {
                    e = e2;
                    Logger.w(n, "getExpireTime addHeadersToResult NumberFormatException", e);
                }
            }
        } else {
            if (map.containsKey(Headers.KEY_EXPIRES)) {
                String str2 = map.get(Headers.KEY_EXPIRES);
                Logger.v(n, "expires is{%s}", str2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.ROOT);
                String str3 = map.containsKey(Headers.KEY_DATE) ? map.get(Headers.KEY_DATE) : null;
                try {
                    time = (simpleDateFormat.parse(str2).getTime() - (TextUtils.isEmpty(str3) ? new Date() : simpleDateFormat.parse(str3)).getTime()) / 1000;
                } catch (ParseException e3) {
                    Logger.w(n, "getExpireTime ParseException.", e3);
                    time = 0;
                }
            } else {
                Logger.i(n, "response headers neither contains Cache-Control nor Expires.");
            }
            time = 0;
        }
        if (time <= 0 || time > 2592000) {
            time = 86400;
        }
        long j = time * 1000;
        Logger.v(n, "convert expireTime{%s}", Long.valueOf(j));
        b(String.valueOf(j + System.currentTimeMillis()));
    }

    private void b(int i) {
        this.i = i;
    }

    private void b(String str) {
        this.j = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(java.util.Map<java.lang.String, java.lang.String> r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L45
            int r0 = r6.size()
            if (r0 > 0) goto L9
            goto L45
        L9:
            java.lang.String r0 = "Retry-After"
            boolean r1 = r6.containsKey(r0)
            if (r1 == 0) goto L2a
            java.lang.Object r6 = r6.get(r0)
            java.lang.String r6 = (java.lang.String) r6
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L2a
            long r0 = java.lang.Long.parseLong(r6)     // Catch: java.lang.NumberFormatException -> L22
            goto L2c
        L22:
            r6 = move-exception
            java.lang.String r0 = com.huawei.hms.framework.network.grs.g.e.n
            java.lang.String r1 = "getRetryAfter addHeadersToResult NumberFormatException"
            com.huawei.hms.framework.common.Logger.w(r0, r1, r6)
        L2a:
            r0 = 0
        L2c:
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            java.lang.String r6 = com.huawei.hms.framework.network.grs.g.e.n
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            r4 = 0
            r2[r4] = r3
            java.lang.String r3 = "convert retry-afterTime{%s}"
            com.huawei.hms.framework.common.Logger.v(r6, r3, r2)
            r5.c(r0)
            return
        L45:
            java.lang.String r6 = com.huawei.hms.framework.network.grs.g.e.n
            java.lang.String r0 = "getExpireTime {headers == null} or {headers.size() <= 0}"
            com.huawei.hms.framework.common.Logger.w(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.g.e.b(java.util.Map):void");
    }

    private void c(int i) {
        this.h = i;
    }

    private void c(long j) {
        this.k = j;
    }

    private void c(String str) {
    }

    private void d(String str) {
    }

    private void e(String str) {
        this.g = str;
    }

    private void n() {
        int i;
        if (!m()) {
            Logger.i(n, "GRSSDK parse server body all failed.");
            c(2);
            return;
        }
        try {
            String strByte2Str = StringUtils.byte2Str(this.f12270b);
            JSONObject jSONObject = new JSONObject(strByte2Str);
            if (jSONObject.has("isSuccess")) {
                i = jSONObject.getInt("isSuccess");
            } else if (jSONObject.has(com.taobao.agoo.a.a.b.JSON_ERRORCODE)) {
                i = jSONObject.getInt(com.taobao.agoo.a.a.b.JSON_ERRORCODE);
            } else {
                Logger.e(n, "sth. wrong because server errorcode's key.");
                i = -1;
            }
            c(i);
            boolean z = i == 0 && strByte2Str.contains("services");
            if (i != 1 && !z) {
                c(2);
                b(jSONObject.has("errorCode") ? jSONObject.getInt("errorCode") : 9001);
                c(jSONObject.has("errorDesc") ? jSONObject.getString("errorDesc") : "");
            } else {
                e(jSONObject.getJSONObject("services").toString());
                if (z) {
                    d(jSONObject.has("errorList") ? jSONObject.getString("errorList") : "");
                }
            }
        } catch (JSONException e) {
            Logger.w(n, "GrsResponse GrsResponse(String result) JSONException", e);
            c(2);
        }
    }

    private void o() {
        if (m() || l()) {
            Map<String, String> mapP = p();
            try {
                if (m()) {
                    a(mapP);
                }
                if (l()) {
                    b(mapP);
                }
            } catch (JSONException e) {
                Logger.w(n, "parseHeader catch JSONException", e);
            }
        }
    }

    private Map<String, String> p() {
        HashMap map = new HashMap(16);
        Map<String, List<String>> map2 = this.f12269a;
        if (map2 == null || map2.size() <= 0) {
            Logger.v(n, "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
            return map;
        }
        for (Map.Entry<String, List<String>> entry : this.f12269a.entrySet()) {
            map.put(entry.getKey(), entry.getValue().get(0));
        }
        return map;
    }

    private void q() {
        o();
        n();
    }

    public String a() {
        return this.j;
    }

    public void a(int i) {
    }

    public void a(long j) {
        this.f = j;
    }

    public void a(String str) {
        this.m = str;
    }

    public int b() {
        return this.f12271c;
    }

    public void b(long j) {
        this.e = j;
    }

    public int c() {
        return this.i;
    }

    public Exception d() {
        return this.l;
    }

    public int e() {
        return this.h;
    }

    public long f() {
        return this.f;
    }

    public long g() {
        return this.e;
    }

    public long h() {
        return this.d;
    }

    public String i() {
        return this.g;
    }

    public long j() {
        return this.k;
    }

    public String k() {
        return this.m;
    }

    public boolean l() {
        return this.f12271c == 503;
    }

    public boolean m() {
        return this.f12271c == 200;
    }
}
