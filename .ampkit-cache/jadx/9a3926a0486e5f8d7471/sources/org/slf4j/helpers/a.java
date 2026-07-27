package org.slf4j.helpers;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f12705d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Throwable f12707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f12708c;

    public a(String str) {
        this(str, null, null);
    }

    public String a() {
        return this.f12706a;
    }

    public Throwable b() {
        return this.f12707b;
    }

    public a(String str, Object[] objArr, Throwable th) {
        this.f12706a = str;
        this.f12707b = th;
        this.f12708c = objArr;
    }
}
