package com.netease.nimlib.net.a.b.f;

import android.content.Context;
import com.netease.nimlib.net.a.b.c.e;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.netease.nimlib.c.b.b f15744a;

    public static void a() {
        com.netease.nimlib.c.b.b bVar = f15744a;
        if (bVar != null) {
            bVar.b();
            f15744a = null;
        }
    }

    private static com.netease.nimlib.c.b.b b() {
        if (f15744a == null) {
            f15744a = new com.netease.nimlib.c.b.b("NosUploadManager", com.netease.nimlib.c.b.b.f14873b, true);
        }
        return f15744a;
    }

    public static b a(Context context, File file, Object obj, String str, e eVar, com.netease.nimlib.net.a.b.c.b bVar) throws com.netease.nimlib.net.a.b.b.b {
        com.netease.nimlib.net.a.b.e.b.a(context, file, obj, eVar, bVar);
        b bVar2 = new b(new com.netease.nimlib.net.a.b.a.e(context, eVar.d(), eVar.e(), eVar.f(), file, obj, str, eVar), bVar);
        b().execute(bVar2);
        return bVar2;
    }
}
