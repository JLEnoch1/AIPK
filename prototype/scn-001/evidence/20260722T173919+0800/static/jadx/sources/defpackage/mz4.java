package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class mz4 {
    public static int g = 0;
    public static int h = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24442a = g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24443b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f24444c = null;
    private int d = 0;
    private String e = "";
    private String f = "";

    public mz4 a(int i) {
        this.f24442a = i;
        return this;
    }

    public boolean b() {
        return this.f24442a == h;
    }

    public int c() {
        return this.d;
    }

    public mz4 d(int i) {
        this.d = i;
        return this;
    }
}
