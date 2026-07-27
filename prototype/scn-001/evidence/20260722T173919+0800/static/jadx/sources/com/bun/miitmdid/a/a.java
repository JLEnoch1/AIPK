package com.bun.miitmdid.a;

import android.content.Context;
import com.bun.miitmdid.a.a.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0177a f7933a = new C0177a();

    /* JADX INFO: renamed from: com.bun.miitmdid.a.a$a, reason: collision with other inner class name */
    public class C0177a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.bun.miitmdid.a.a.a f7934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.bun.miitmdid.a.a.b f7935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f7936c;

        public C0177a() {
        }
    }

    private a() {
    }

    public static native a a(Context context);

    private static native boolean a(a aVar, JSONObject jSONObject);

    private static native boolean b(a aVar, JSONObject jSONObject);

    private static native boolean c(a aVar, JSONObject jSONObject);

    @Override // com.bun.miitmdid.a.b
    public native String a();
}
