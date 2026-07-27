package com.facebook.soloader;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f9134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f9136c;

    public b(Context context, int i) {
        Context applicationContext = context.getApplicationContext();
        this.f9134a = applicationContext;
        if (applicationContext == null) {
            Log.w("SoLoader", "context.getApplicationContext returned null, holding reference to original context.");
            this.f9134a = context;
        }
        this.f9135b = i;
        this.f9136c = new c(new File(this.f9134a.getApplicationInfo().nativeLibraryDir), i);
    }

    @Override // com.facebook.soloader.g
    public int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        return this.f9136c.a(str, i, threadPolicy);
    }

    @Override // com.facebook.soloader.g
    protected void b(int i) throws IOException {
        this.f9136c.b(i);
    }

    public boolean c() throws IOException {
        try {
            File file = this.f9136c.f9137a;
            Context context = this.f9134a;
            Context contextCreatePackageContext = context.createPackageContext(context.getPackageName(), 0);
            File file2 = new File(contextCreatePackageContext.getApplicationInfo().nativeLibraryDir);
            if (file.equals(file2)) {
                return false;
            }
            Log.d("SoLoader", "Native library directory updated from " + file + " to " + file2);
            int i = this.f9135b | 1;
            this.f9135b = i;
            c cVar = new c(file2, i);
            this.f9136c = cVar;
            cVar.b(this.f9135b);
            this.f9134a = contextCreatePackageContext;
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.facebook.soloader.g
    public String toString() {
        return this.f9136c.toString();
    }
}
