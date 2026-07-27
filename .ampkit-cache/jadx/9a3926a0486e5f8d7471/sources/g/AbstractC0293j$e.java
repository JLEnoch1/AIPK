package g;

/* JADX INFO: renamed from: g.j$e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0293j$e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f10347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f10348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f10349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected long[] f10350d;

    protected AbstractC0293j$e() {
        this.f10347a = 4;
    }

    protected AbstractC0293j$e(int i6) {
        if (i6 >= 0) {
            this.f10347a = Math.max(4, 32 - Integer.numberOfLeadingZeros(i6 - 1));
        } else {
            throw new IllegalArgumentException("Illegal Capacity: " + i6);
        }
    }

    public abstract void clear();

    public final long count() {
        int i6 = this.f10349c;
        return i6 == 0 ? this.f10348b : this.f10350d[i6] + ((long) this.f10348b);
    }
}
