package defpackage;

import defpackage.rd4;

/* JADX INFO: loaded from: classes4.dex */
public class a23 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<?> f1157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1158c;
    public final boolean d;
    public final String e;

    public a23(int i, Class<?> cls, String str, boolean z, String str2) {
        this.f1156a = i;
        this.f1157b = cls;
        this.f1158c = str;
        this.d = z;
        this.e = str2;
    }

    public rd4 a(Object obj) {
        return new rd4.b(this, "=?", obj);
    }
}
