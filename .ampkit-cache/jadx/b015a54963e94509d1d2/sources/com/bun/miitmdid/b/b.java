package com.bun.miitmdid.b;

import android.content.Context;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static boolean j = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f7940b;
    private AsyncTask i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7939a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f7941c = null;
    private Object d = null;
    private Map<String, String> e = new HashMap();
    private Map<String, String> f = new HashMap();
    private Map<String, String> g = new HashMap();
    private String h = "GET";

    /* JADX INFO: renamed from: com.bun.miitmdid.b.b$1, reason: invalid class name */
    class AnonymousClass1 extends AsyncTask<Void, Void, C0178b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b f7942a;

        AnonymousClass1() {
            this.f7942a = b.this;
        }

        protected native C0178b a(Void... voidArr);

        protected native void a(C0178b c0178b);

        @Override // android.os.AsyncTask
        protected native /* synthetic */ C0178b doInBackground(Void[] voidArr);

        @Override // android.os.AsyncTask
        protected native /* synthetic */ void onPostExecute(C0178b c0178b);
    }

    public interface a {
        void a(Exception exc, int i, String str);
    }

    /* JADX INFO: renamed from: com.bun.miitmdid.b.b$b, reason: collision with other inner class name */
    private class C0178b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7946c;
        private Exception d;

        public C0178b(String str, Exception exc, int i) {
            this.f7945b = str;
            this.d = exc;
            this.f7946c = i;
        }

        static native /* synthetic */ Exception a(C0178b c0178b);

        static native /* synthetic */ int b(C0178b c0178b);

        static native /* synthetic */ String c(C0178b c0178b);
    }

    private b(Context context) {
        this.f7940b = null;
        this.f7940b = context;
    }

    public static native b a(@NonNull Context context);

    static native /* synthetic */ String a(b bVar);

    private native void a(HttpURLConnection httpURLConnection);

    static native /* synthetic */ C0178b b(b bVar);

    private native String b();

    private static native void b(@NonNull String str);

    private native C0178b c();

    static native /* synthetic */ C0178b c(b bVar);

    static native /* synthetic */ a d(b bVar);

    private native C0178b d();

    public native b a();

    public native b a(a aVar);

    public native b a(Object obj);

    public native b a(@NonNull String str);

    public native b a(@NonNull String str, @NonNull String str2);

    public native b a(Map<String, String> map);
}
