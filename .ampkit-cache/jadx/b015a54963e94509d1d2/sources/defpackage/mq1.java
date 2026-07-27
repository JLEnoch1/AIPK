package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.v0;
import com.luck.picture.lib.compress.Checker;
import defpackage.sd3;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class mq1 implements ns0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ps0 f24301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24302c;
    private int d;
    private int e;

    @Nullable
    private MotionPhotoMetadata g;
    private os0 h;
    private dp3 i;

    @Nullable
    private jc2 j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f24300a = new cq2(6);
    private long f = -1;

    private void b(os0 os0Var) throws IOException {
        this.f24300a.O(2);
        os0Var.o(this.f24300a.e(), 0, 2);
        os0Var.k(this.f24300a.L() - 2);
    }

    private void f() {
        h(new Metadata.Entry[0]);
        ((ps0) mf.e(this.f24301b)).s();
        this.f24301b.p(new sd3.b(-9223372036854775807L));
        this.f24302c = 6;
    }

    @Nullable
    private static MotionPhotoMetadata g(String str, long j) throws IOException {
        cc2 cc2VarA;
        if (j == -1 || (cc2VarA = bh4.a(str)) == null) {
            return null;
        }
        return cc2VarA.a(j);
    }

    private void h(Metadata.Entry... entryArr) {
        ((ps0) mf.e(this.f24301b)).f(1024, 4).d(new v0.b().M(Checker.MIME_TYPE_JPEG).Z(new Metadata(entryArr)).G());
    }

    private int i(os0 os0Var) throws IOException {
        this.f24300a.O(2);
        os0Var.o(this.f24300a.e(), 0, 2);
        return this.f24300a.L();
    }

    private void j(os0 os0Var) throws IOException {
        this.f24300a.O(2);
        os0Var.readFully(this.f24300a.e(), 0, 2);
        int iL = this.f24300a.L();
        this.d = iL;
        if (iL == 65498) {
            if (this.f != -1) {
                this.f24302c = 4;
                return;
            } else {
                f();
                return;
            }
        }
        if ((iL < 65488 || iL > 65497) && iL != 65281) {
            this.f24302c = 1;
        }
    }

    private void k(os0 os0Var) throws IOException {
        String strZ;
        if (this.d == 65505) {
            cq2 cq2Var = new cq2(this.e);
            os0Var.readFully(cq2Var.e(), 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(cq2Var.z()) && (strZ = cq2Var.z()) != null) {
                MotionPhotoMetadata motionPhotoMetadataG = g(strZ, os0Var.getLength());
                this.g = motionPhotoMetadataG;
                if (motionPhotoMetadataG != null) {
                    this.f = motionPhotoMetadataG.d;
                }
            }
        } else {
            os0Var.m(this.e);
        }
        this.f24302c = 0;
    }

    private void l(os0 os0Var) throws IOException {
        this.f24300a.O(2);
        os0Var.readFully(this.f24300a.e(), 0, 2);
        this.e = this.f24300a.L() - 2;
        this.f24302c = 2;
    }

    private void m(os0 os0Var) throws IOException {
        if (!os0Var.c(this.f24300a.e(), 0, 1, true)) {
            f();
            return;
        }
        os0Var.e();
        if (this.j == null) {
            this.j = new jc2();
        }
        dp3 dp3Var = new dp3(os0Var, this.f);
        this.i = dp3Var;
        if (!this.j.e(dp3Var)) {
            f();
        } else {
            this.j.c(new ep3(this.f, (ps0) mf.e(this.f24301b)));
            n();
        }
    }

    private void n() {
        h((Metadata.Entry) mf.e(this.g));
        this.f24302c = 5;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        if (j == 0) {
            this.f24302c = 0;
            this.j = null;
        } else if (this.f24302c == 5) {
            ((jc2) mf.e(this.j)).a(j, j2);
        }
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.f24301b = ps0Var;
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        int i = this.f24302c;
        if (i == 0) {
            j(os0Var);
            return 0;
        }
        if (i == 1) {
            l(os0Var);
            return 0;
        }
        if (i == 2) {
            k(os0Var);
            return 0;
        }
        if (i == 4) {
            long position = os0Var.getPosition();
            long j = this.f;
            if (position != j) {
                my2Var.f24436a = j;
                return 1;
            }
            m(os0Var);
            return 0;
        }
        if (i != 5) {
            if (i == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.i == null || os0Var != this.h) {
            this.h = os0Var;
            this.i = new dp3(os0Var, this.f);
        }
        int iD = ((jc2) mf.e(this.j)).d(this.i, my2Var);
        if (iD == 1) {
            my2Var.f24436a += this.f;
        }
        return iD;
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        if (i(os0Var) != 65496) {
            return false;
        }
        int i = i(os0Var);
        this.d = i;
        if (i == 65504) {
            b(os0Var);
            this.d = i(os0Var);
        }
        if (this.d != 65505) {
            return false;
        }
        os0Var.k(2);
        this.f24300a.O(6);
        os0Var.o(this.f24300a.e(), 0, 6);
        return this.f24300a.H() == 1165519206 && this.f24300a.L() == 0;
    }

    @Override // defpackage.ns0
    public void release() {
        jc2 jc2Var = this.j;
        if (jc2Var != null) {
            jc2Var.release();
        }
    }
}
