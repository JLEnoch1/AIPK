package com.netease.nimlib.database;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.util.NIMUtil;
import com.netease.nimlib.session.MsgDBHelper;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static f d = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f15053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f15054c;

    public static f a() {
        return d;
    }

    public boolean b() {
        d dVar;
        b bVar = this.f15053b;
        return (bVar != null && bVar.e() && (dVar = this.f15054c) != null && dVar.e()) && (com.netease.nimlib.c.m() ? com.netease.nimlib.v2.b.e.a().b() : true);
    }

    public boolean c() {
        b bVar = this.f15053b;
        return bVar != null && bVar.e();
    }

    public boolean d() {
        d dVar = this.f15054c;
        return dVar != null && dVar.e();
    }

    public synchronized void e() {
        com.netease.nimlib.log.c.b.a.b("NimDatabases", String.format("close %s %s", this.f15053b, this.f15054c), new Throwable());
        b bVar = this.f15053b;
        if (bVar != null) {
            bVar.i();
            this.f15053b = null;
        }
        d dVar = this.f15054c;
        if (dVar != null) {
            dVar.i();
            this.f15054c = null;
        }
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.v2.b.e.a().d();
        }
    }

    public synchronized b f() {
        b bVar;
        bVar = this.f15053b;
        if (bVar == null) {
            throw new IllegalStateException(String.format("MainDatabase is not opened. Please login first! %s %s", this, NIMUtil.getProcessName(com.netease.nimlib.c.b())));
        }
        return bVar;
    }

    public synchronized d g() {
        d dVar;
        dVar = this.f15054c;
        if (dVar == null) {
            throw new IllegalStateException(String.format("MsgDatabase is not opened. Please login first! %s %s", this, NIMUtil.getProcessName(com.netease.nimlib.c.b())));
        }
        return dVar;
    }

    public String h() {
        return this.f15052a;
    }

    public synchronized boolean a(Context context, String str) {
        this.f15052a = str;
        String str2 = com.netease.nimlib.c.f().databaseEncryptKey;
        if (com.netease.nimlib.c.f().rollbackSQLCipher) {
            if (com.netease.nimlib.database.encrypt.c.a(com.netease.nimlib.c.b(), str, str2)) {
                i.a().a((l) null);
                StatusCode statusCode = StatusCode.DATA_UPGRADE;
                com.netease.nimlib.l.a(statusCode);
                com.netease.nimlib.i.c.a(statusCode);
                return false;
            }
        } else if (com.netease.nimlib.database.encrypt.d.a(com.netease.nimlib.c.b(), str, str2)) {
            i.a().a((l) null);
            StatusCode statusCode2 = StatusCode.DATA_UPGRADE;
            com.netease.nimlib.l.a(statusCode2);
            com.netease.nimlib.i.c.a(statusCode2);
            return false;
        }
        try {
            b bVar = this.f15053b;
            if (bVar == null || !bVar.e()) {
                boolean zA = com.netease.nimlib.database.encrypt.d.a(b.a(str, false), b.a(str, true), str2);
                String strA = b.a(str, zA);
                if (!com.netease.nimlib.net.a.c.a.d(com.netease.nimlib.database.a.a.a(context, strA))) {
                    a.a(context, strA);
                }
                this.f15053b = new b(context, str, str2, zA);
                if (c() && this.f15053b.a()) {
                    if (com.netease.nimlib.c.f().enableDatabaseBackup) {
                        this.f15053b.b();
                        com.netease.nimlib.log.c.b.a.d("db", "backup main database started:" + a(context, b.a(str, zA), this.f15053b));
                    } else {
                        this.f15053b.c();
                    }
                }
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("db", "open main database error", th);
        }
        try {
            d dVar = this.f15054c;
            if (dVar == null || !dVar.e()) {
                boolean zA2 = com.netease.nimlib.database.encrypt.d.a(d.a(str, false), d.a(str, true), str2);
                String strA2 = d.a(str, zA2);
                if (!com.netease.nimlib.net.a.c.a.d(com.netease.nimlib.database.a.a.a(context, strA2))) {
                    a.a(context, strA2);
                }
                this.f15054c = new d(context, str, str2, zA2);
                if (d()) {
                    com.netease.nimlib.v2.b.f.a();
                    if (com.netease.nimlib.c.f().enableRecentContactsTimeIndex) {
                        MsgDBHelper.createTimeIndex(this.f15054c);
                    } else {
                        MsgDBHelper.dropTimeIndex(this.f15054c);
                    }
                }
                if (d() && this.f15054c.a()) {
                    if (com.netease.nimlib.c.f().enableDatabaseBackup) {
                        this.f15054c.b();
                        com.netease.nimlib.log.c.b.a.d("db", "backup msg database started:" + a(context, d.a(str, zA2), this.f15054c));
                    } else {
                        this.f15054c.c();
                    }
                }
            }
        } catch (Throwable th2) {
            com.netease.nimlib.log.c.b.a.d("db", "open msg database error", th2);
        }
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.log.c.b.a.N(String.format("open v2 database, opened %s. %s %s", Boolean.valueOf(com.netease.nimlib.v2.b.e.a().a(com.netease.nimlib.c.b(), str)), com.netease.nimlib.v2.b.e.a(), NIMUtil.getProcessName(com.netease.nimlib.c.b())));
        }
        return b();
    }

    public boolean a(Context context, String str, g gVar) {
        if (!gVar.a()) {
            com.netease.nimlib.log.c.b.a.d("db", String.format("skip backup: %s not support wal", str));
            return false;
        }
        String strA = com.netease.nimlib.database.a.a.a(context, str);
        if (!com.netease.nimlib.net.a.c.a.d(strA)) {
            com.netease.nimlib.log.c.b.a.d("db", String.format("skip backup: %s is not exist", str));
            return false;
        }
        long length = new File(strA).length();
        long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes();
        if (availableBytes < 2 * length) {
            com.netease.nimlib.log.c.b.a.d("db", String.format("skip backup: %s filesize %s availableBytes %s", str, Long.valueOf(length), Long.valueOf(availableBytes)));
            return false;
        }
        try {
            return a.a(context, str, gVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("db", String.format("backup database: %s error", str), th);
            return false;
        }
    }
}
