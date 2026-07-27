package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.az.m;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class ad5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, String> f1250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, String> f1251b;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static ad5 f1252a = new ad5();
    }

    private String a(String str) {
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            String lastPathSegment = uri.getLastPathSegment();
            if (!TextUtils.equals("https", scheme) || !lastPathSegment.endsWith(".apk")) {
                return null;
            }
            this.f1250a.put(str, lastPathSegment);
            return lastPathSegment;
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    public static ad5 d() {
        return b.f1252a;
    }

    public String b(dz4 dz4Var) {
        String strA = a(dz4Var.j());
        if (strA == null || TextUtils.isEmpty(strA)) {
            return null;
        }
        String strUp = m.up(strA + dz4Var.s());
        this.f1251b.put(dz4Var.j(), strUp);
        return strUp;
    }

    public String c(String str) {
        if (TextUtils.isEmpty(str) || this.f1251b.isEmpty() || !this.f1251b.containsKey(str)) {
            return null;
        }
        String strA = a(str);
        if (this.f1250a.containsValue(strA)) {
            for (Map.Entry<String, String> entry : this.f1250a.entrySet()) {
                if (TextUtils.equals(entry.getValue(), strA)) {
                    String str2 = this.f1251b.get(entry.getKey());
                    this.f1251b.put(str, str2);
                    if (!this.f1250a.containsKey(str)) {
                        this.f1250a.put(str, strA);
                    }
                    return str2;
                }
            }
        }
        return this.f1251b.get(str);
    }

    public void e(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || this.f1251b.containsKey(str2)) {
            return;
        }
        this.f1251b.put(str2, str);
    }

    public void f(String str) {
        Iterator<Map.Entry<String, String>> it = this.f1251b.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            if (TextUtils.equals(next.getValue(), str)) {
                it.remove();
                this.f1250a.remove(next.getKey());
            }
        }
    }

    private ad5() {
        this.f1250a = new ConcurrentHashMap<>();
        this.f1251b = new ConcurrentHashMap<>();
    }
}
