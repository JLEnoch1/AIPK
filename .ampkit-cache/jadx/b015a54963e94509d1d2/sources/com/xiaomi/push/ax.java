package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ax implements ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ax f19290a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f280a = aw.f19289a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ar f281a;

    private ax(Context context) {
        this.f281a = aw.a(context);
        com.xiaomi.channel.commonutils.logger.b.m148a("create id manager is: " + this.f280a);
    }

    public static ax a(Context context) {
        if (f19290a == null) {
            synchronized (ax.class) {
                if (f19290a == null) {
                    f19290a = new ax(context.getApplicationContext());
                }
            }
        }
        return f19290a;
    }

    private String a(String str) {
        return str == null ? "" : str;
    }

    private String b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.length() > 5 ? str.substring(str.length() - 5) : str;
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a */
    public String mo227a() {
        return a(this.f281a.mo227a());
    }

    public void a(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String strMo227a = mo227a();
        if (!TextUtils.isEmpty(strMo227a)) {
            map.put("udid", strMo227a);
        }
        String strMo229b = mo229b();
        if (!TextUtils.isEmpty(strMo229b)) {
            map.put("oaid", strMo229b);
        }
        String strC = c();
        if (!TextUtils.isEmpty(strC)) {
            map.put("vaid", strC);
        }
        String strD = d();
        if (!TextUtils.isEmpty(strD)) {
            map.put("aaid", strD);
        }
        map.put("oaid_type", String.valueOf(this.f280a));
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a */
    public boolean mo228a() {
        return this.f281a.mo228a();
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: b */
    public String mo229b() {
        return a(this.f281a.mo229b());
    }

    @Override // com.xiaomi.push.ar
    public String c() {
        return a(this.f281a.c());
    }

    @Override // com.xiaomi.push.ar
    public String d() {
        return a(this.f281a.d());
    }

    public String e() {
        return "t:" + this.f280a + " s:" + mo228a() + " d:" + b(mo227a()) + " | " + b(mo229b()) + " | " + b(c()) + " | " + b(d());
    }
}
