package defpackage;

import kotlin.collections.j;

/* JADX INFO: loaded from: classes5.dex */
public class ff<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f20786a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20788c;

    private final void b() {
        Object[] objArr = this.f20786a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        j.g(objArr, objArr2, 0, this.f20787b, 0, 10, null);
        Object[] objArr3 = this.f20786a;
        int length2 = objArr3.length;
        int i = this.f20787b;
        j.g(objArr3, objArr2, length2 - i, 0, i, 4, null);
        this.f20786a = objArr2;
        this.f20787b = 0;
        this.f20788c = length;
    }

    public final void a(T t) {
        Object[] objArr = this.f20786a;
        int i = this.f20788c;
        objArr[i] = t;
        int length = (objArr.length - 1) & (i + 1);
        this.f20788c = length;
        if (length == this.f20787b) {
            b();
        }
    }

    public final boolean c() {
        return this.f20787b == this.f20788c;
    }

    public final T d() {
        int i = this.f20787b;
        if (i == this.f20788c) {
            return null;
        }
        Object[] objArr = this.f20786a;
        T t = (T) objArr[i];
        objArr[i] = null;
        this.f20787b = (i + 1) & (objArr.length - 1);
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
