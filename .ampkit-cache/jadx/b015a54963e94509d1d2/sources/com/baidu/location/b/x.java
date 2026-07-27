package com.baidu.location.b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f4158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4159b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f4160c = 0;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static x f4161a = new x();
    }

    class b extends com.baidu.location.h.g {
        private boolean d = false;
        private String e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4162a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f4163b = 0;

        public b() {
            this.dB = new HashMap();
        }

        public void a(String str, long j) {
            if (this.d) {
                return;
            }
            this.d = true;
            this.e = str;
            this.f4163b = j;
            ExecutorService executorServiceC = w.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, "https://ofloc.map.baidu.com/locnu");
            } else {
                e("https://ofloc.map.baidu.com/locnu");
            }
        }

        @Override // com.baidu.location.h.g
        public void a(boolean z) {
            if (z && this.dA != null) {
                try {
                    new JSONObject(this.dA);
                    this.f4162a = true;
                } catch (Throwable unused) {
                }
            }
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
            this.d = false;
        }

        public boolean a() {
            return this.d;
        }

        @Override // com.baidu.location.h.g
        public void b() {
            String strD = com.baidu.location.h.b.a().d();
            if (strD != null) {
                strD = strD + "&gnsst=" + this.f4163b;
            }
            String strA = m.a().a(strD);
            String strReplaceAll = !TextUtils.isEmpty(strA) ? strA.trim().replaceAll("\r|\n", "") : "null";
            String strA2 = m.a().a(this.e);
            String strReplaceAll2 = TextUtils.isEmpty(strA2) ? "null" : strA2.trim().replaceAll("\r|\n", "");
            try {
                this.dB.put("info", URLEncoder.encode(strReplaceAll, "utf-8"));
                this.dB.put("enl", URLEncoder.encode(strReplaceAll2, "utf-8"));
            } catch (Exception unused) {
            }
        }
    }

    public static x a() {
        return a.f4161a;
    }

    @TargetApi(24)
    public void a(GnssNavigationMessage gnssNavigationMessage, long j) {
        s.a().a(gnssNavigationMessage, j);
        this.f4159b = System.currentTimeMillis();
        this.f4160c = j;
    }

    public void b() {
        ArrayList<String> arrayListB;
        if (this.f4159b == 0 || Math.abs(System.currentTimeMillis() - this.f4159b) >= 20000) {
            return;
        }
        if (this.f4158a == null) {
            this.f4158a = new b();
        }
        b bVar = this.f4158a;
        if (bVar == null || bVar.a() || (arrayListB = s.a().b()) == null || arrayListB.size() <= 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayListB.iterator();
        int i = 0;
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            i++;
            if (i != arrayListB.size()) {
                stringBuffer.append(";");
            }
        }
        this.f4158a.a(stringBuffer.toString(), this.f4160c);
    }
}
