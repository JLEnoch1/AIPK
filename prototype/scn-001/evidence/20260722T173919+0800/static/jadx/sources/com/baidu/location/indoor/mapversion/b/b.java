package com.baidu.location.indoor.mapversion.b;

import android.content.Context;
import java.io.File;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f4551a;
    private String f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f4552b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4553c = null;
    private boolean d = false;
    private boolean e = false;
    private String g = "";
    private double h = 7.0d;
    private Map<String, C0081b> i = Collections.synchronizedMap(new HashMap());

    public interface a {
    }

    /* JADX INFO: renamed from: com.baidu.location.indoor.mapversion.b.b$b, reason: collision with other inner class name */
    public static class C0081b implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f4556c;
        public double d;
        public double e;
        public double f;
        public String g;
    }

    private b(Context context) {
        this.f = "slr";
        this.f = new File(context.getCacheDir(), this.f).getAbsolutePath();
    }

    public static synchronized b a() {
        return f4551a;
    }

    public static b a(Context context) {
        if (f4551a == null) {
            f4551a = new b(context);
        }
        return f4551a;
    }

    public boolean b() {
        return this.e;
    }

    public boolean c() {
        return this.g.equals("on");
    }

    public Map<String, C0081b> d() {
        return this.i;
    }
}
