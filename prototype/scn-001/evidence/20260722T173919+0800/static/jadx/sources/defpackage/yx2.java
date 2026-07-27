package defpackage;

import com.facebook.imagepipeline.memory.d;
import com.facebook.imagepipeline.memory.e;
import com.facebook.imagepipeline.memory.f;
import com.facebook.imagepipeline.memory.g;
import com.facebook.imagepipeline.memory.i;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
public class yx2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xx2 f28546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private yn f28547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f28548c;
    private e d;
    private i e;
    private dy2 f;
    private gy2 g;
    private wq h;

    public yx2(xx2 xx2Var) {
        this.f28546a = (xx2) kz2.g(xx2Var);
    }

    private g e(int i) {
        if (i == 0) {
            return f();
        }
        if (i == 1) {
            return b();
        }
        throw new IllegalArgumentException("Invalid MemoryChunkType");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.yn a() {
        /*
            r4 = this;
            yn r0 = r4.f28547b
            if (r0 != 0) goto L94
            xx2 r0 = r4.f28546a
            java.lang.String r0 = r0.e()
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 1
            switch(r1) {
                case -1868884870: goto L32;
                case -1106578487: goto L28;
                case -404562712: goto L1e;
                case 95945896: goto L14;
                default: goto L13;
            }
        L13:
            goto L3c
        L14:
            java.lang.String r1 = "dummy"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3c
            r0 = 0
            goto L3d
        L1e:
            java.lang.String r1 = "experimental"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3c
            r0 = 1
            goto L3d
        L28:
            java.lang.String r1 = "legacy"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3c
            r0 = 3
            goto L3d
        L32:
            java.lang.String r1 = "legacy_default_params"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3c
            r0 = 2
            goto L3d
        L3c:
            r0 = -1
        L3d:
            if (r0 == 0) goto L8d
            if (r0 == r3) goto L75
            if (r0 == r2) goto L5d
            com.facebook.imagepipeline.memory.b r0 = new com.facebook.imagepipeline.memory.b
            xx2 r1 = r4.f28546a
            c72 r1 = r1.i()
            xx2 r2 = r4.f28546a
            zx2 r2 = r2.c()
            xx2 r3 = r4.f28546a
            ay2 r3 = r3.d()
            r0.<init>(r1, r2, r3)
            r4.f28547b = r0
            goto L94
        L5d:
            com.facebook.imagepipeline.memory.b r0 = new com.facebook.imagepipeline.memory.b
            xx2 r1 = r4.f28546a
            c72 r1 = r1.i()
            zx2 r2 = defpackage.vd0.a()
            xx2 r3 = r4.f28546a
            ay2 r3 = r3.d()
            r0.<init>(r1, r2, r3)
            r4.f28547b = r0
            goto L94
        L75:
            g02 r0 = new g02
            xx2 r1 = r4.f28546a
            int r1 = r1.b()
            xx2 r2 = r4.f28546a
            int r2 = r2.a()
            df2 r3 = defpackage.df2.h()
            r0.<init>(r1, r2, r3)
            r4.f28547b = r0
            goto L94
        L8d:
            nm0 r0 = new nm0
            r0.<init>()
            r4.f28547b = r0
        L94:
            yn r0 = r4.f28547b
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx2.a():yn");
    }

    public d b() {
        if (this.f28548c == null) {
            this.f28548c = new d(this.f28546a.i(), this.f28546a.g(), this.f28546a.h());
        }
        return this.f28548c;
    }

    public e c() {
        if (this.d == null) {
            this.d = new e(this.f28546a.i(), this.f28546a.f());
        }
        return this.d;
    }

    public int d() {
        return this.f28546a.f().g;
    }

    public i f() {
        if (this.e == null) {
            this.e = new i(this.f28546a.i(), this.f28546a.g(), this.f28546a.h());
        }
        return this.e;
    }

    public dy2 g() {
        return h(0);
    }

    public dy2 h(int i) {
        if (this.f == null) {
            this.f = new z62(e(i), i());
        }
        return this.f;
    }

    public gy2 i() {
        if (this.g == null) {
            this.g = new gy2(j());
        }
        return this.g;
    }

    public wq j() {
        if (this.h == null) {
            this.h = new f(this.f28546a.i(), this.f28546a.j(), this.f28546a.k());
        }
        return this.h;
    }
}
