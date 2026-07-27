package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile p f19694a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f964a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f965a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, Map<String, String>> f966a = new HashMap();

    private p(Context context) {
        this.f964a = context;
    }

    public static p a(Context context) {
        if (f19694a == null) {
            synchronized (p.class) {
                if (f19694a == null) {
                    f19694a = new p(context);
                }
            }
        }
        return f19694a;
    }

    private synchronized String a(String str, String str2) {
        if (this.f966a != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Map<String, String> map = this.f966a.get(str);
                    if (map == null) {
                        return "";
                    }
                    return map.get(str2);
                } catch (Throwable unused) {
                    return "";
                }
            }
        }
        return "";
    }

    private synchronized void b(String str, String str2, String str3) {
        if (this.f966a == null) {
            this.f966a = new HashMap();
        }
        Map<String, String> map = this.f966a.get(str);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(str2, str3);
        this.f966a.put(str, map);
    }

    public synchronized String a(String str, String str2, String str3) {
        String strA = a(str, str2);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        return this.f964a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m679a(String str, String str2, String str3) {
        b(str, str2, str3);
        this.f965a.post(new q(this, str, str2, str3));
    }
}
