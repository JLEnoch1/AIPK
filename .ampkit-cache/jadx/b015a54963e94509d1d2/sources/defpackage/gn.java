package defpackage;

import android.graphics.Bitmap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public class gn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy
    private int f21608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy
    private long f21609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21610c;
    private final int d;
    private final p73<Bitmap> e;

    class a implements p73<Bitmap> {
        a() {
        }

        @Override // defpackage.p73
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void release(Bitmap bitmap) {
            try {
                gn.this.a(bitmap);
            } finally {
                bitmap.recycle();
            }
        }
    }

    public gn(int i, int i2) {
        kz2.b(i > 0);
        kz2.b(i2 > 0);
        this.f21610c = i;
        this.d = i2;
        this.e = new a();
    }

    public synchronized void a(Bitmap bitmap) {
        int iE = go.e(bitmap);
        kz2.c(this.f21608a > 0, "No bitmaps registered.");
        long j = iE;
        kz2.d(j <= this.f21609b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(iE), Long.valueOf(this.f21609b));
        this.f21609b -= j;
        this.f21608a--;
    }

    public synchronized int b() {
        return this.f21608a;
    }

    public synchronized int c() {
        return this.f21610c;
    }

    public synchronized int d() {
        return this.d;
    }

    public p73<Bitmap> e() {
        return this.e;
    }

    public synchronized long f() {
        return this.f21609b;
    }

    public synchronized boolean g(Bitmap bitmap) {
        int iE = go.e(bitmap);
        int i = this.f21608a;
        if (i < this.f21610c) {
            long j = this.f21609b;
            long j2 = iE;
            if (j + j2 <= this.d) {
                this.f21608a = i + 1;
                this.f21609b = j + j2;
                return true;
            }
        }
        return false;
    }
}
