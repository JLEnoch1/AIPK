package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xk implements h22 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f27781c;
    private long d;

    public xk(long j, long j2) {
        this.f27780b = j;
        this.f27781c = j2;
        f();
    }

    protected final void c() {
        long j = this.d;
        if (j < this.f27780b || j > this.f27781c) {
            throw new NoSuchElementException();
        }
    }

    protected final long d() {
        return this.d;
    }

    public boolean e() {
        return this.d > this.f27781c;
    }

    public void f() {
        this.d = this.f27780b - 1;
    }

    @Override // defpackage.h22
    public boolean next() {
        this.d++;
        return !e();
    }
}
