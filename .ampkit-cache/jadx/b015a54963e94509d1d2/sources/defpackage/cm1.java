package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class cm1 extends am1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2530c;
    private int d;

    public cm1(int i, int i2, int i3) {
        this.f2528a = i3;
        this.f2529b = i2;
        boolean z = true;
        if (i3 <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.f2530c = z;
        this.d = z ? i : i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f2530c;
    }

    @Override // defpackage.am1
    public int nextInt() {
        int i = this.d;
        if (i != this.f2529b) {
            this.d = this.f2528a + i;
        } else {
            if (!this.f2530c) {
                throw new NoSuchElementException();
            }
            this.f2530c = false;
        }
        return i;
    }
}
