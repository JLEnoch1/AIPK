package com.netease.nimlib.j.d;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nimlib.i.l;
import com.netease.nimlib.o.p;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.migration.processor.IMsgExportProcessor;
import com.netease.nimlib.sdk.migration.processor.IMsgMigrationProgress;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements Runnable {
    private static String f = "AbsMigrationTask";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile boolean f15272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    File f15273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f15274c;
    l d;
    final ArrayList<File> e;
    private Handler g;
    private IMsgMigrationProgress h;
    private boolean i;

    a(l lVar, IMsgMigrationProgress iMsgMigrationProgress, String str, boolean z) {
        ArrayList<File> arrayList = new ArrayList<>();
        this.e = arrayList;
        f = str;
        this.d = lVar;
        this.i = z;
        if (!p.b(com.netease.nimlib.c.b())) {
            a(TTAdConstant.VIDEO_COVER_URL_CODE);
            return;
        }
        String str2 = (iMsgMigrationProgress instanceof IMsgExportProcessor ? "msg_export_origin_" : "msg_import_origin_") + w.b();
        com.netease.nimlib.o.b.b bVar = com.netease.nimlib.o.b.b.TYPE_FILE;
        String strA = com.netease.nimlib.o.b.c.a(str2, bVar);
        if (!com.netease.nimlib.o.b.c.a(bVar)) {
            a(-50);
            return;
        }
        this.g = new Handler(Looper.getMainLooper());
        this.h = iMsgMigrationProgress;
        File file = new File(strA);
        this.f15273b = file;
        if (!file.getParentFile().exists()) {
            this.f15273b.getParentFile().mkdirs();
        }
        arrayList.add(this.f15273b);
    }

    private void c() {
        if (this.i) {
            for (File file : this.e) {
                if (file.exists()) {
                    file.delete();
                }
            }
        }
    }

    public boolean b() {
        return this.f15272a;
    }

    public void a() {
        this.f15272a = true;
        c();
    }

    protected void a(Throwable th, String str, int i) {
        if (this.f15272a) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d(f, str, th);
        th.printStackTrace();
        a(i);
    }

    boolean a(File file) {
        return file == null || !file.exists() || file.length() <= 0;
    }

    void a(final int i, final int i2, boolean z) {
        if (z) {
            this.h.progressUpdate(i, i2);
        } else {
            this.g.post(new Runnable() { // from class: com.netease.nimlib.j.d.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.h.progressUpdate(i, i2);
                }
            });
        }
    }

    void a(int i) {
        if (this.f15272a) {
            return;
        }
        this.f15272a = true;
        c();
        com.netease.nimlib.j.b.a().b(this.d);
        this.d.a(i).o();
    }
}
