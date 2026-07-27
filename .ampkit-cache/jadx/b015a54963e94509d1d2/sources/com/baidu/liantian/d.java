package com.baidu.liantian;

import android.content.Context;
import android.os.FileObserver;
import anet.channel.entity.EventType;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d extends FileObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3926c;
    private Context d;

    public d(Context context, int i, String str, String str2) {
        super(str, EventType.ALL);
        try {
            this.f3924a = str;
            this.f3925b = str2;
            this.f3926c = i;
            this.d = context;
            new File(this.f3924a).exists();
            b.a();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        if (i == 2 || i == 4 || i == 64 || i == 128 || i == 512 || i == 1024 || i == 2048) {
            try {
                new Thread() { // from class: com.baidu.liantian.d.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            super.run();
                            b.a();
                            synchronized (d.class) {
                                if (!com.baidu.liantian.g.e.c(d.this.f3924a)) {
                                    b.a();
                                    com.baidu.liantian.g.e.a(d.this.f3925b, d.this.f3924a);
                                    com.baidu.liantian.g.e.a(d.this.f3924a, true);
                                    c.a(new File(d.this.f3924a));
                                    c.a(d.this.d, d.this.f3926c, new File(d.this.f3924a), new File(d.this.f3925b));
                                    d.this.f3924a.toString();
                                    b.a();
                                    com.baidu.liantian.a.a.a(d.this.d).b(d.this.f3926c, -1);
                                }
                            }
                        } catch (Throwable unused) {
                            com.baidu.liantian.g.e.a();
                        }
                    }
                }.start();
            } catch (Throwable unused) {
                com.baidu.liantian.g.e.a();
            }
        }
    }

    public final boolean a() {
        try {
            File file = new File(this.f3925b);
            if (file.exists()) {
                return file.delete();
            }
            return false;
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return false;
        }
    }
}
