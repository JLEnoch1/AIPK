package com.google.android.exoplayer2;

import okhttp3.dnsoverhttps.DnsOverHttps;

/* JADX INFO: loaded from: classes.dex */
public class q implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2.p f4083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f4090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f4091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4092j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4093k;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q2.p f4094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4095b = 50000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4096c = 50000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4097d = 2500;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f4098e = 5000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4099f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f4100g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f4101h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f4102i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f4103j;

        public q a() {
            com.google.android.exoplayer2.util.a.g(!this.f4103j);
            this.f4103j = true;
            if (this.f4094a == null) {
                this.f4094a = new q2.p(true, DnsOverHttps.MAX_RESPONSE_SIZE);
            }
            return new q(this.f4094a, this.f4095b, this.f4096c, this.f4097d, this.f4098e, this.f4099f, this.f4100g, this.f4101h, this.f4102i);
        }

        public a b(q2.p pVar) {
            com.google.android.exoplayer2.util.a.g(!this.f4103j);
            this.f4094a = pVar;
            return this;
        }

        public a c(int i6, int i7, int i8, int i9) {
            com.google.android.exoplayer2.util.a.g(!this.f4103j);
            q.k(i8, 0, "bufferForPlaybackMs", "0");
            q.k(i9, 0, "bufferForPlaybackAfterRebufferMs", "0");
            q.k(i6, i8, "minBufferMs", "bufferForPlaybackMs");
            q.k(i6, i9, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            q.k(i7, i6, "maxBufferMs", "minBufferMs");
            this.f4095b = i6;
            this.f4096c = i7;
            this.f4097d = i8;
            this.f4098e = i9;
            return this;
        }

        public a d(boolean z5) {
            com.google.android.exoplayer2.util.a.g(!this.f4103j);
            this.f4100g = z5;
            return this;
        }
    }

    public q() {
        this(new q2.p(true, DnsOverHttps.MAX_RESPONSE_SIZE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(int i6, int i7, String str, String str2) {
        boolean z5 = i6 >= i7;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        com.google.android.exoplayer2.util.a.b(z5, sb.toString());
    }

    private static int m(int i6) {
        switch (i6) {
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
                return 131072;
            case 6:
                return 0;
            default:
                throw new IllegalArgumentException();
        }
    }

    private void n(boolean z5) {
        int i6 = this.f4088f;
        if (i6 == -1) {
            i6 = 13107200;
        }
        this.f4092j = i6;
        this.f4093k = false;
        if (z5) {
            this.f4083a.g();
        }
    }

    @Override // com.google.android.exoplayer2.v0
    public void b() {
        n(false);
    }

    @Override // com.google.android.exoplayer2.v0
    public boolean c(long j6, float f6, boolean z5) {
        long jB0 = com.google.android.exoplayer2.util.s0.b0(j6, f6);
        long j7 = z5 ? this.f4087e : this.f4086d;
        return j7 <= 0 || jB0 >= j7 || (!this.f4089g && this.f4083a.f() >= this.f4092j);
    }

    @Override // com.google.android.exoplayer2.v0
    public boolean d() {
        return this.f4091i;
    }

    @Override // com.google.android.exoplayer2.v0
    public void e() {
        n(true);
    }

    @Override // com.google.android.exoplayer2.v0
    public boolean f(long j6, long j7, float f6) {
        boolean z5 = true;
        boolean z6 = this.f4083a.f() >= this.f4092j;
        long jMin = this.f4084b;
        if (f6 > 1.0f) {
            jMin = Math.min(com.google.android.exoplayer2.util.s0.U(jMin, f6), this.f4085c);
        }
        if (j7 < Math.max(jMin, 500000L)) {
            if (!this.f4089g && z6) {
                z5 = false;
            }
            this.f4093k = z5;
            if (!z5 && j7 < 500000) {
                com.google.android.exoplayer2.util.n.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j7 >= this.f4085c || z6) {
            this.f4093k = false;
        }
        return this.f4093k;
    }

    @Override // com.google.android.exoplayer2.v0
    public q2.b g() {
        return this.f4083a;
    }

    @Override // com.google.android.exoplayer2.v0
    public void h() {
        n(true);
    }

    @Override // com.google.android.exoplayer2.v0
    public void i(n1[] n1VarArr, w1.y0 y0Var, o2.k kVar) {
        int iL = this.f4088f;
        if (iL == -1) {
            iL = l(n1VarArr, kVar);
        }
        this.f4092j = iL;
        this.f4083a.h(iL);
    }

    @Override // com.google.android.exoplayer2.v0
    public long j() {
        return this.f4090h;
    }

    protected int l(n1[] n1VarArr, o2.k kVar) {
        int iM = 0;
        for (int i6 = 0; i6 < n1VarArr.length; i6++) {
            if (kVar.a(i6) != null) {
                iM += m(n1VarArr[i6].i());
            }
        }
        return Math.max(13107200, iM);
    }

    public q(q2.p pVar) {
        this(pVar, 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected q(q2.p pVar, int i6, int i7, int i8, int i9, int i10, boolean z5, int i11, boolean z6) {
        k(i8, 0, "bufferForPlaybackMs", "0");
        k(i9, 0, "bufferForPlaybackAfterRebufferMs", "0");
        k(i6, i8, "minBufferMs", "bufferForPlaybackMs");
        k(i6, i9, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        k(i7, i6, "maxBufferMs", "minBufferMs");
        k(i11, 0, "backBufferDurationMs", "0");
        this.f4083a = pVar;
        this.f4084b = p.a(i6);
        this.f4085c = p.a(i7);
        this.f4086d = p.a(i8);
        this.f4087e = p.a(i9);
        this.f4088f = i10;
        this.f4092j = i10 == -1 ? 13107200 : i10;
        this.f4089g = z5;
        this.f4090h = p.a(i11);
        this.f4091i = z6;
    }
}
