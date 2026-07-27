package com.facebook.soloader;

import android.os.StrictMode;
import android.util.Log;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final File f9137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f9138b;

    public c(File file, int i) {
        this.f9137a = file;
        this.f9138b = i;
    }

    private static String[] c(File file) throws IOException {
        boolean z = SoLoader.f9128a;
        if (z) {
            Api18TraceUtils.a("SoLoader.getElfDependencies[" + file.getName() + "]");
        }
        try {
            String[] strArrA = MinElf.a(file);
            if (z) {
                Api18TraceUtils.b();
            }
            return strArrA;
        } catch (Throwable th) {
            if (SoLoader.f9128a) {
                Api18TraceUtils.b();
            }
            throw th;
        }
    }

    private void d(File file, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        String[] strArrC = c(file);
        Log.d("SoLoader", "Loading lib dependencies: " + Arrays.toString(strArrC));
        for (String str : strArrC) {
            if (!str.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                SoLoader.j(str, i | 1, threadPolicy);
            }
        }
    }

    @Override // com.facebook.soloader.g
    public int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        return e(str, i, this.f9137a, threadPolicy);
    }

    protected int e(String str, int i, File file, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        File file2 = new File(file, str);
        if (!file2.exists()) {
            Log.d("SoLoader", str + " not found on " + file.getCanonicalPath());
            return 0;
        }
        Log.d("SoLoader", str + " found on " + file.getCanonicalPath());
        if ((i & 1) != 0 && (this.f9138b & 2) != 0) {
            Log.d("SoLoader", str + " loaded implicitly");
            return 2;
        }
        if ((this.f9138b & 1) != 0) {
            d(file2, i, threadPolicy);
        } else {
            Log.d("SoLoader", "Not resolving dependencies for " + str);
        }
        try {
            SoLoader.f9129b.a(file2.getAbsolutePath(), i);
            return 1;
        } catch (UnsatisfiedLinkError e) {
            if (!e.getMessage().contains("bad ELF magic")) {
                throw e;
            }
            Log.d("SoLoader", "Corrupted lib file detected");
            return 3;
        }
    }

    @Override // com.facebook.soloader.g
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.f9137a.getCanonicalPath());
        } catch (IOException unused) {
            name = this.f9137a.getName();
        }
        return getClass().getName() + "[root = " + name + " flags = " + this.f9138b + ']';
    }
}
