package com.baidu.b.b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.b.e.a;
import com.baidu.b.h;
import java.util.Comparator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Comparator f3681a = new com.baidu.b.b.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected C0056a f3682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a.C0058a f3683c;
    private final String d;
    private long e;

    /* JADX INFO: renamed from: com.baidu.b.b.a$a, reason: collision with other inner class name */
    public static class C0056a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f3684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.baidu.b.e.a f3685b;
    }

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a.C0058a f3686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3688c;
        private boolean d = true;

        public b(a.C0058a c0058a, String str) {
            this.f3686a = c0058a;
            this.f3687b = str;
            this.f3688c = "target-pkg-" + Base64.encodeToString(str.getBytes(), 3);
        }

        public abstract void a(JSONObject jSONObject) throws JSONException;

        public void a(boolean z) {
            this.d = z;
        }

        public boolean a() {
            String strA = this.f3686a.a(this.f3688c, true);
            if (!TextUtils.isEmpty(strA)) {
                try {
                    a(new JSONObject(strA));
                    a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        public abstract void b(JSONObject jSONObject) throws JSONException;

        public boolean b() {
            if (this.d) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    b(jSONObject);
                    this.f3686a.a(this.f3688c, jSONObject.toString(), true);
                    a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    public static class c {
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3689a;
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h.a f3690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Exception f3692c;

        public e(int i, h.a aVar, Exception exc) {
            this.f3691b = i;
            this.f3690a = aVar;
            this.f3692c = exc;
        }

        public static e a() {
            return new e(-1, null, null);
        }

        public static e a(int i) {
            return new e(i, null, null);
        }

        public static e a(h.a aVar) {
            return new e(0, aVar, null);
        }

        public boolean b() {
            return this.f3691b == 0;
        }
    }

    public a(String str, long j) {
        this.d = str;
        this.e = j;
    }

    public abstract e a(String str, d dVar);

    public String a() {
        return this.d;
    }

    public final void a(C0056a c0056a) {
        this.f3682b = c0056a;
        this.f3683c = c0056a.f3685b.b().a("cs");
    }

    public abstract void a(c cVar);

    public long b() {
        return this.e;
    }
}
