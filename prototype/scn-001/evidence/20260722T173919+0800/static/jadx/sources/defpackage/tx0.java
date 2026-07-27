package defpackage;

import com.bykv.vk.component.ttvideo.player.C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class tx0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26616c;
    private boolean d;
    private int f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f26614a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f26615b = new a();
    private long e = -9223372036854775807L;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f26617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f26618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f26619c;
        private long d;
        private long e;
        private long f;
        private final boolean[] g = new boolean[15];
        private int h;

        private static int c(long j) {
            return (int) (j % 15);
        }

        public long a() {
            long j = this.e;
            if (j == 0) {
                return 0L;
            }
            return this.f / j;
        }

        public long b() {
            return this.f;
        }

        public boolean d() {
            long j = this.d;
            if (j == 0) {
                return false;
            }
            return this.g[c(j - 1)];
        }

        public boolean e() {
            return this.d > 15 && this.h == 0;
        }

        public void f(long j) {
            long j2 = this.d;
            if (j2 == 0) {
                this.f26617a = j;
            } else if (j2 == 1) {
                long j3 = j - this.f26617a;
                this.f26618b = j3;
                this.f = j3;
                this.e = 1L;
            } else {
                long j4 = j - this.f26619c;
                int iC = c(j2);
                if (Math.abs(j4 - this.f26618b) <= C.MICROS_PER_SECOND) {
                    this.e++;
                    this.f += j4;
                    boolean[] zArr = this.g;
                    if (zArr[iC]) {
                        zArr[iC] = false;
                        this.h--;
                    }
                } else {
                    boolean[] zArr2 = this.g;
                    if (!zArr2[iC]) {
                        zArr2[iC] = true;
                        this.h++;
                    }
                }
            }
            this.d++;
            this.f26619c = j;
        }

        public void g() {
            this.d = 0L;
            this.e = 0L;
            this.f = 0L;
            this.h = 0;
            Arrays.fill(this.g, false);
        }
    }

    public long a() {
        if (e()) {
            return this.f26614a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (e()) {
            return (float) (1.0E9d / this.f26614a.a());
        }
        return -1.0f;
    }

    public int c() {
        return this.f;
    }

    public long d() {
        if (e()) {
            return this.f26614a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f26614a.e();
    }

    public void f(long j) {
        this.f26614a.f(j);
        if (this.f26614a.e() && !this.d) {
            this.f26616c = false;
        } else if (this.e != -9223372036854775807L) {
            if (!this.f26616c || this.f26615b.d()) {
                this.f26615b.g();
                this.f26615b.f(this.e);
            }
            this.f26616c = true;
            this.f26615b.f(j);
        }
        if (this.f26616c && this.f26615b.e()) {
            a aVar = this.f26614a;
            this.f26614a = this.f26615b;
            this.f26615b = aVar;
            this.f26616c = false;
            this.d = false;
        }
        this.e = j;
        this.f = this.f26614a.e() ? 0 : this.f + 1;
    }

    public void g() {
        this.f26614a.g();
        this.f26615b.g();
        this.f26616c = false;
        this.e = -9223372036854775807L;
        this.f = 0;
    }
}
