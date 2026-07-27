package com.netease.nimlib.v2.q.c;

import android.content.Context;
import com.netease.nimlib.net.a.b.c.e;
import com.netease.nimlib.v2.q.a.d;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.c.b.b f17557a;

    public b a(com.netease.nimlib.v2.q.a.b bVar, Context context, File file, Object obj, String str, e eVar, com.netease.nimlib.net.a.b.c.b bVar2) throws com.netease.nimlib.net.a.b.b.b {
        com.netease.nimlib.net.a.b.e.b.a(context, file, obj, eVar, bVar2);
        b bVar3 = new b(new d(bVar, context, eVar.d(), eVar.e(), eVar.f(), file, obj, str, eVar), bVar2);
        a().execute(bVar3);
        return bVar3;
    }

    private com.netease.nimlib.c.b.b a() {
        if (this.f17557a == null) {
            this.f17557a = new com.netease.nimlib.c.b.b("V2NosUploadExecutor", com.netease.nimlib.c.b.b.f14873b, true);
        }
        return this.f17557a;
    }
}
