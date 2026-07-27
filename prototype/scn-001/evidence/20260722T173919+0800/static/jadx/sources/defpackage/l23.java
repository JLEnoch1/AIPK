package defpackage;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.core.view.InputDeviceCompat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ParserException;
import defpackage.c14;
import defpackage.sd3;
import java.io.IOException;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l23 implements ns0 {
    public static final ts0 l = new ts0() { // from class: k23
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return l23.f();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wx3 f23785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<a> f23786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f23787c;
    private final j23 d;
    private boolean e;
    private boolean f;
    private boolean g;
    private long h;

    @Nullable
    private i23 i;
    private ps0 j;
    private boolean k;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final sn0 f23788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final wx3 f23789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final bq2 f23790c = new bq2(new byte[64]);
        private boolean d;
        private boolean e;
        private boolean f;
        private int g;
        private long h;

        public a(sn0 sn0Var, wx3 wx3Var) {
            this.f23788a = sn0Var;
            this.f23789b = wx3Var;
        }

        private void b() {
            this.f23790c.r(8);
            this.d = this.f23790c.g();
            this.e = this.f23790c.g();
            this.f23790c.r(6);
            this.g = this.f23790c.h(8);
        }

        private void c() {
            this.h = 0L;
            if (this.d) {
                this.f23790c.r(4);
                long jH = ((long) this.f23790c.h(3)) << 30;
                this.f23790c.r(1);
                long jH2 = jH | ((long) (this.f23790c.h(15) << 15));
                this.f23790c.r(1);
                long jH3 = jH2 | ((long) this.f23790c.h(15));
                this.f23790c.r(1);
                if (!this.f && this.e) {
                    this.f23790c.r(4);
                    long jH4 = ((long) this.f23790c.h(3)) << 30;
                    this.f23790c.r(1);
                    long jH5 = jH4 | ((long) (this.f23790c.h(15) << 15));
                    this.f23790c.r(1);
                    long jH6 = jH5 | ((long) this.f23790c.h(15));
                    this.f23790c.r(1);
                    this.f23789b.b(jH6);
                    this.f = true;
                }
                this.h = this.f23789b.b(jH3);
            }
        }

        public void a(cq2 cq2Var) throws ParserException {
            cq2Var.j(this.f23790c.f2211a, 0, 3);
            this.f23790c.p(0);
            b();
            cq2Var.j(this.f23790c.f2211a, 0, this.g);
            this.f23790c.p(0);
            c();
            this.f23788a.f(this.h, 4);
            this.f23788a.a(cq2Var);
            this.f23788a.e();
        }

        public void d() {
            this.f = false;
            this.f23788a.c();
        }
    }

    public l23() {
        this(new wx3(0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] f() {
        return new ns0[]{new l23()};
    }

    @RequiresNonNull({"output"})
    private void g(long j) {
        if (this.k) {
            return;
        }
        this.k = true;
        if (this.d.c() == -9223372036854775807L) {
            this.j.p(new sd3.b(this.d.c()));
            return;
        }
        i23 i23Var = new i23(this.d.d(), this.d.c(), j);
        this.i = i23Var;
        this.j.p(i23Var.b());
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        boolean z = this.f23785a.e() == -9223372036854775807L;
        if (!z) {
            long jC = this.f23785a.c();
            z = (jC == -9223372036854775807L || jC == 0 || jC == j2) ? false : true;
        }
        if (z) {
            this.f23785a.g(j2);
        }
        i23 i23Var = this.i;
        if (i23Var != null) {
            i23Var.h(j2);
        }
        for (int i = 0; i < this.f23786b.size(); i++) {
            this.f23786b.valueAt(i).d();
        }
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.j = ps0Var;
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        sn0 vb1Var;
        mf.i(this.j);
        long length = os0Var.getLength();
        if ((length != -1) && !this.d.e()) {
            return this.d.g(os0Var, my2Var);
        }
        g(length);
        i23 i23Var = this.i;
        if (i23Var != null && i23Var.d()) {
            return this.i.c(os0Var, my2Var);
        }
        os0Var.e();
        long jI = length != -1 ? length - os0Var.i() : -1L;
        if ((jI != -1 && jI < 4) || !os0Var.c(this.f23787c.e(), 0, 4, true)) {
            return -1;
        }
        this.f23787c.S(0);
        int iO = this.f23787c.o();
        if (iO == 441) {
            return -1;
        }
        if (iO == 442) {
            os0Var.o(this.f23787c.e(), 0, 10);
            this.f23787c.S(9);
            os0Var.m((this.f23787c.F() & 7) + 14);
            return 0;
        }
        if (iO == 443) {
            os0Var.o(this.f23787c.e(), 0, 2);
            this.f23787c.S(0);
            os0Var.m(this.f23787c.L() + 6);
            return 0;
        }
        if (((iO & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            os0Var.m(1);
            return 0;
        }
        int i = iO & 255;
        a aVar = this.f23786b.get(i);
        if (!this.e) {
            if (aVar == null) {
                if (i == 189) {
                    vb1Var = new t0();
                    this.f = true;
                    this.h = os0Var.getPosition();
                } else if ((i & 224) == 192) {
                    vb1Var = new mc2();
                    this.f = true;
                    this.h = os0Var.getPosition();
                } else if ((i & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) == 224) {
                    vb1Var = new vb1();
                    this.g = true;
                    this.h = os0Var.getPosition();
                } else {
                    vb1Var = null;
                }
                if (vb1Var != null) {
                    vb1Var.d(this.j, new c14.d(i, 256));
                    aVar = new a(vb1Var, this.f23785a);
                    this.f23786b.put(i, aVar);
                }
            }
            if (os0Var.getPosition() > ((this.f && this.g) ? this.h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : 1048576L)) {
                this.e = true;
                this.j.s();
            }
        }
        os0Var.o(this.f23787c.e(), 0, 2);
        this.f23787c.S(0);
        int iL = this.f23787c.L() + 6;
        if (aVar == null) {
            os0Var.m(iL);
        } else {
            this.f23787c.O(iL);
            os0Var.readFully(this.f23787c.e(), 0, iL);
            this.f23787c.S(6);
            aVar.a(this.f23787c);
            cq2 cq2Var = this.f23787c;
            cq2Var.R(cq2Var.b());
        }
        return 0;
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        byte[] bArr = new byte[14];
        os0Var.o(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        os0Var.k(bArr[13] & 7);
        os0Var.o(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // defpackage.ns0
    public void release() {
    }

    public l23(wx3 wx3Var) {
        this.f23785a = wx3Var;
        this.f23787c = new cq2(4096);
        this.f23786b = new SparseArray<>();
        this.d = new j23();
    }
}
