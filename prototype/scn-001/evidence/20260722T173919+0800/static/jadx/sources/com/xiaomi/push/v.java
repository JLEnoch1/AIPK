package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19853a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private File f1133a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Runnable f1134a;

    private v(Context context, File file) {
        this.f19853a = context;
        this.f1133a = file;
    }

    /* synthetic */ v(Context context, File file, w wVar) {
        this(context, file);
    }

    public static void a(Context context, File file, Runnable runnable) {
        new w(context, file, runnable).run();
    }

    protected abstract void a(Context context);

    @Override // java.lang.Runnable
    public final void run() {
        u uVarA = null;
        try {
            try {
                if (this.f1133a == null) {
                    this.f1133a = new File(this.f19853a.getFilesDir(), "default_locker");
                }
                uVarA = u.a(this.f19853a, this.f1133a);
                Runnable runnable = this.f1134a;
                if (runnable != null) {
                    runnable.run();
                }
                a(this.f19853a);
                if (uVarA == null) {
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
                if (uVarA == null) {
                    return;
                }
            }
            uVarA.a();
        } catch (Throwable th) {
            if (uVarA != null) {
                uVarA.a();
            }
            throw th;
        }
    }
}
