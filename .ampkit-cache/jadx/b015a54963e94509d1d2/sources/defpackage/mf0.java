package defpackage;

import androidx.media2.session.SessionCommand;
import com.google.android.exoplayer2.c2;

/* JADX INFO: loaded from: classes3.dex */
public class mf0 implements qv1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ha0 f24213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f24214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24215c;
    private final long d;
    private final long e;
    private final int f;
    private final boolean g;
    private final long h;
    private final boolean i;
    private int j;
    private boolean k;

    public mf0() {
        this(new ha0(true, 65536), SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT, SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT, 2500, 5000, -1, false, 0, false);
    }

    private static void i(int i, int i2, String str, String str2) {
        mf.b(i >= i2, str + " cannot be less than " + str2);
    }

    private static int k(int i) {
        switch (i) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    private void l(boolean z) {
        int i = this.f;
        if (i == -1) {
            i = 13107200;
        }
        this.j = i;
        this.k = false;
        if (z) {
            this.f24213a.g();
        }
    }

    @Override // defpackage.qv1
    public boolean a() {
        return this.i;
    }

    @Override // defpackage.qv1
    public long b() {
        return this.h;
    }

    @Override // defpackage.qv1
    public boolean c(long j, float f, boolean z, long j2) {
        long jF0 = p54.f0(j, f);
        long jMin = z ? this.e : this.d;
        if (j2 != -9223372036854775807L) {
            jMin = Math.min(j2 / 2, jMin);
        }
        return jMin <= 0 || jF0 >= jMin || (!this.g && this.f24213a.f() >= this.j);
    }

    @Override // defpackage.qv1
    public u5 d() {
        return this.f24213a;
    }

    @Override // defpackage.qv1
    public void e() {
        l(true);
    }

    @Override // defpackage.qv1
    public void f() {
        l(true);
    }

    @Override // defpackage.qv1
    public void g(c2[] c2VarArr, zy3 zy3Var, bs0[] bs0VarArr) {
        int iJ = this.f;
        if (iJ == -1) {
            iJ = j(c2VarArr, bs0VarArr);
        }
        this.j = iJ;
        this.f24213a.h(iJ);
    }

    @Override // defpackage.qv1
    public boolean h(long j, long j2, float f) {
        boolean z = true;
        boolean z2 = this.f24213a.f() >= this.j;
        long jMin = this.f24214b;
        if (f > 1.0f) {
            jMin = Math.min(p54.a0(jMin, f), this.f24215c);
        }
        if (j2 < Math.max(jMin, 500000L)) {
            if (!this.g && z2) {
                z = false;
            }
            this.k = z;
            if (!z && j2 < 500000) {
                yy1.i("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= this.f24215c || z2) {
            this.k = false;
        }
        return this.k;
    }

    protected int j(c2[] c2VarArr, bs0[] bs0VarArr) {
        int iK = 0;
        for (int i = 0; i < c2VarArr.length; i++) {
            if (bs0VarArr[i] != null) {
                iK += k(c2VarArr[i].f());
            }
        }
        return Math.max(13107200, iK);
    }

    @Override // defpackage.qv1
    public void onPrepared() {
        l(false);
    }

    protected mf0(ha0 ha0Var, int i, int i2, int i3, int i4, int i5, boolean z, int i6, boolean z2) {
        i(i3, 0, "bufferForPlaybackMs", "0");
        i(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        i(i, i3, "minBufferMs", "bufferForPlaybackMs");
        i(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        i(i2, i, "maxBufferMs", "minBufferMs");
        i(i6, 0, "backBufferDurationMs", "0");
        this.f24213a = ha0Var;
        this.f24214b = p54.E0(i);
        this.f24215c = p54.E0(i2);
        this.d = p54.E0(i3);
        this.e = p54.E0(i4);
        this.f = i5;
        this.j = i5 == -1 ? 13107200 : i5;
        this.g = z;
        this.h = p54.E0(i6);
        this.i = z2;
    }
}
