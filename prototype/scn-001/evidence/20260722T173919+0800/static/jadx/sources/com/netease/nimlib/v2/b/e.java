package com.netease.nimlib.v2.b;

import android.content.Context;
import com.netease.nimlib.sdk.util.NIMUtil;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static e f16892c = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f16894b;

    public static e a() {
        return f16892c;
    }

    public boolean b() {
        b bVar = this.f16894b;
        return bVar != null && bVar.e();
    }

    public boolean c() {
        b bVar = this.f16894b;
        return bVar != null && bVar.e();
    }

    public synchronized void d() {
        com.netease.nimlib.log.c.b.a.d("V2NIMDatabases", String.format("close %s", this.f16894b));
        b bVar = this.f16894b;
        if (bVar != null) {
            bVar.i();
            this.f16894b = null;
        }
    }

    public synchronized b e() {
        b bVar;
        bVar = this.f16894b;
        if (bVar == null) {
            throw new IllegalStateException(String.format("V2MainDatabase is not opened. Please login first! %s %s", this, NIMUtil.getProcessName(com.netease.nimlib.c.b())));
        }
        return bVar;
    }

    public synchronized boolean a(Context context, String str) {
        this.f16893a = str;
        String str2 = com.netease.nimlib.c.f().databaseEncryptKey;
        try {
            b bVar = this.f16894b;
            if (bVar == null || !bVar.e()) {
                boolean zA = com.netease.nimlib.database.encrypt.d.a(b.a(str, false), b.a(str, true), str2);
                String strA = b.a(str, zA);
                if (!com.netease.nimlib.net.a.c.a.d(com.netease.nimlib.database.a.a.a(context, strA))) {
                    com.netease.nimlib.database.a.a(context, strA);
                }
                this.f16894b = new b(context, str, str2, zA);
                if (c() && this.f16894b.a()) {
                    if (com.netease.nimlib.c.f().enableDatabaseBackup) {
                        this.f16894b.b();
                        com.netease.nimlib.log.c.b.a.d("db", "backup main database started:" + com.netease.nimlib.database.f.a().a(context, b.a(str, zA), this.f16894b));
                    } else {
                        this.f16894b.c();
                    }
                }
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("db", "open main database error", th);
        }
        return b();
    }
}
