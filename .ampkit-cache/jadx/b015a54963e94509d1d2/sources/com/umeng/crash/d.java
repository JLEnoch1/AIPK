package com.umeng.crash;

import android.os.Process;
import com.umeng.crash.f;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
final class d implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f18868c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f.b f18869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Thread.UncaughtExceptionHandler f18870b;

    private d() {
    }

    static d a() {
        return f18868c;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        UCrash.a().c("UCrash.Java", "uncaughtException time: " + new Date());
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f18870b;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        try {
            f.b bVar = this.f18869a;
            if (bVar == null) {
                UCrash.a().d("UCrash.Java", "config null.");
            } else {
                f.a aVar = bVar.f18874a;
                if (aVar == null) {
                    UCrash.a().d("UCrash.Java", "callback null.");
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    BufferedOutputStream bufferedOutputStream = null;
                    try {
                        i iVarA = i.a();
                        if (iVarA.f18879b && iVarA.f18878a.l) {
                            try {
                                UCrashJNI.onJavaCrashed();
                            } catch (Throwable th2) {
                                UCrash.a().a("UCrash.Native", "notifyJavaCrashed failed", th2);
                            }
                        }
                        c cVarA = c.a();
                        String strA = k.a(jCurrentTimeMillis, "_java.log");
                        File file = new File(cVarA.f18865c, strA);
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file, false));
                        try {
                            k.a(bufferedOutputStream2, m.a("java", jCurrentTimeMillis, strA));
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, m.i());
                            String str = cVarA.f;
                            StringWriter stringWriter = new StringWriter();
                            th.printStackTrace(new PrintWriter(stringWriter));
                            String str2 = String.format(Locale.US, "Process Name: '%s'\nThread Name: '%s'\nBack traces starts.\n%sBack traces ends.\n", str, thread.getName(), stringWriter);
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, str2);
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, m.f());
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, m.h());
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, m.e());
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, m.g());
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, m.a(this.f18869a.e));
                            if (this.f18869a.e) {
                                k.a(bufferedOutputStream2, m.b(thread.getName()));
                            }
                            if (this.f18869a.f) {
                                k.a((OutputStream) bufferedOutputStream2);
                                k.a(bufferedOutputStream2, m.c());
                            }
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, m.j());
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, m.k());
                            k.a((OutputStream) bufferedOutputStream2);
                            k.a(bufferedOutputStream2, m.m());
                            if (this.f18869a.d) {
                                k.a((OutputStream) bufferedOutputStream2);
                                k.a(bufferedOutputStream2, m.b());
                            }
                            aVar.a("java", bufferedOutputStream2);
                            bufferedOutputStream2.flush();
                            aVar.a("java", file.getPath());
                            k.a((Closeable) bufferedOutputStream2);
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream = bufferedOutputStream2;
                            try {
                                UCrash.a().a("UCrash.Java", "java crash failed", th);
                                k.a((Closeable) bufferedOutputStream);
                            } catch (Throwable th4) {
                                k.a((Closeable) bufferedOutputStream);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            }
        } catch (Throwable th6) {
            UCrash.a().a("UCrash.Java", "handleException failed", th6);
        }
        f.b bVar2 = this.f18869a;
        if (bVar2 == null || !bVar2.f18876c) {
            e.a().b();
            Process.killProcess(Process.myPid());
            System.exit(10);
        } else {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f18870b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
        }
    }
}
