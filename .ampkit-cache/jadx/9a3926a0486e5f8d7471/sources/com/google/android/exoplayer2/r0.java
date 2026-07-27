package com.google.android.exoplayer2;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f4160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashSet f4161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f4162c;

    static {
        String str = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 56);
        sb.append("ExoPlayerLib/2.12.1 (Linux;Android ");
        sb.append(str);
        sb.append(") ");
        sb.append("ExoPlayerLib/2.12.1");
        f4160a = sb.toString();
        f4161b = new HashSet();
        f4162c = "goog.exo.core";
    }

    public static synchronized void a(String str) {
        if (f4161b.add(str)) {
            String str2 = f4162c;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(str).length());
            sb.append(str2);
            sb.append(", ");
            sb.append(str);
            f4162c = sb.toString();
        }
    }

    public static synchronized String b() {
        return f4162c;
    }
}
