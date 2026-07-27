package defpackage;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class wi4 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f27427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27429c = 0;

    public wi4(Object[] objArr, int i) {
        this.f27427a = objArr;
        this.f27428b = i;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f27429c < this.f27428b;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        int i = this.f27429c;
        if (i >= this.f27428b) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f27427a;
        this.f27429c = i + 1;
        return objArr[i];
    }
}
