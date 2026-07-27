package defpackage;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.v0;
import defpackage.c14;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class wb1 implements sn0 {
    private static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final z44 f27350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final cq2 f27351b;

    @Nullable
    private final id2 e;
    private b f;
    private long g;
    private String h;
    private cz3 i;
    private boolean j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f27352c = new boolean[4];
    private final a d = new a(128);
    private long k = -9223372036854775807L;

    private static final class a {
        private static final byte[] f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f27353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f27354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27355c;
        public int d;
        public byte[] e;

        public a(int i) {
            this.e = new byte[i];
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.f27353a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.e;
                int length = bArr2.length;
                int i4 = this.f27355c;
                if (length < i4 + i3) {
                    this.e = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.e, this.f27355c, i3);
                this.f27355c += i3;
            }
        }

        public boolean b(int i, int i2) {
            int i3 = this.f27354b;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i == 179 || i == 181) {
                                this.f27355c -= i2;
                                this.f27353a = false;
                                return true;
                            }
                        } else if ((i & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) != 32) {
                            yy1.i("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.d = this.f27355c;
                            this.f27354b = 4;
                        }
                    } else if (i > 31) {
                        yy1.i("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f27354b = 3;
                    }
                } else if (i != 181) {
                    yy1.i("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.f27354b = 2;
                }
            } else if (i == 176) {
                this.f27354b = 1;
                this.f27353a = true;
            }
            byte[] bArr = f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f27353a = false;
            this.f27355c = 0;
            this.f27354b = 0;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final cz3 f27356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f27357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f27358c;
        private boolean d;
        private int e;
        private int f;
        private long g;
        private long h;

        public b(cz3 cz3Var) {
            this.f27356a = cz3Var;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.f27358c) {
                int i3 = this.f;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.f = i3 + (i2 - i);
                } else {
                    this.d = ((bArr[i4] & 192) >> 6) == 0;
                    this.f27358c = false;
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void b(long j, int i, boolean z) {
            if (this.e == 182 && z && this.f27357b) {
                long j2 = this.h;
                if (j2 != -9223372036854775807L) {
                    this.f27356a.b(j2, this.d ? 1 : 0, (int) (j - this.g), i, null);
                }
            }
            if (this.e != 179) {
                this.g = j;
            }
        }

        public void c(int i, long j) {
            this.e = i;
            this.d = false;
            this.f27357b = i == 182 || i == 179;
            this.f27358c = i == 182;
            this.f = 0;
            this.h = j;
        }

        public void d() {
            this.f27357b = false;
            this.f27358c = false;
            this.d = false;
            this.e = -1;
        }
    }

    wb1(@Nullable z44 z44Var) {
        this.f27350a = z44Var;
        if (z44Var != null) {
            this.e = new id2(178, 128);
            this.f27351b = new cq2();
        } else {
            this.e = null;
            this.f27351b = null;
        }
    }

    private static v0 b(a aVar, int i, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.e, aVar.f27355c);
        bq2 bq2Var = new bq2(bArrCopyOf);
        bq2Var.s(i);
        bq2Var.s(4);
        bq2Var.q();
        bq2Var.r(8);
        if (bq2Var.g()) {
            bq2Var.r(4);
            bq2Var.r(3);
        }
        int iH = bq2Var.h(4);
        float f = 1.0f;
        if (iH == 15) {
            int iH2 = bq2Var.h(8);
            int iH3 = bq2Var.h(8);
            if (iH3 == 0) {
                yy1.i("H263Reader", "Invalid aspect ratio");
            } else {
                f = iH2 / iH3;
            }
        } else {
            float[] fArr = l;
            if (iH < fArr.length) {
                f = fArr[iH];
            } else {
                yy1.i("H263Reader", "Invalid aspect ratio");
            }
        }
        if (bq2Var.g()) {
            bq2Var.r(2);
            bq2Var.r(1);
            if (bq2Var.g()) {
                bq2Var.r(15);
                bq2Var.q();
                bq2Var.r(15);
                bq2Var.q();
                bq2Var.r(15);
                bq2Var.q();
                bq2Var.r(3);
                bq2Var.r(11);
                bq2Var.q();
                bq2Var.r(15);
                bq2Var.q();
            }
        }
        if (bq2Var.h(2) != 0) {
            yy1.i("H263Reader", "Unhandled video object layer shape");
        }
        bq2Var.q();
        int iH4 = bq2Var.h(16);
        bq2Var.q();
        if (bq2Var.g()) {
            if (iH4 == 0) {
                yy1.i("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = iH4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                bq2Var.r(i2);
            }
        }
        bq2Var.q();
        int iH5 = bq2Var.h(13);
        bq2Var.q();
        int iH6 = bq2Var.h(13);
        bq2Var.q();
        bq2Var.q();
        return new v0.b().U(str).g0("video/mp4v-es").n0(iH5).S(iH6).c0(f).V(Collections.singletonList(bArrCopyOf)).G();
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) {
        mf.i(this.f);
        mf.i(this.i);
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        byte[] bArrE = cq2Var.e();
        this.g += (long) cq2Var.a();
        this.i.a(cq2Var, cq2Var.a());
        while (true) {
            int iC = jd2.c(bArrE, iF, iG, this.f27352c);
            if (iC == iG) {
                break;
            }
            int i = iC + 3;
            int i2 = cq2Var.e()[i] & 255;
            int i3 = iC - iF;
            int i4 = 0;
            if (!this.j) {
                if (i3 > 0) {
                    this.d.a(bArrE, iF, iC);
                }
                if (this.d.b(i2, i3 < 0 ? -i3 : 0)) {
                    cz3 cz3Var = this.i;
                    a aVar = this.d;
                    cz3Var.d(b(aVar, aVar.d, (String) mf.e(this.h)));
                    this.j = true;
                }
            }
            this.f.a(bArrE, iF, iC);
            id2 id2Var = this.e;
            if (id2Var != null) {
                if (i3 > 0) {
                    id2Var.a(bArrE, iF, iC);
                } else {
                    i4 = -i3;
                }
                if (this.e.b(i4)) {
                    id2 id2Var2 = this.e;
                    ((cq2) p54.j(this.f27351b)).Q(this.e.d, jd2.q(id2Var2.d, id2Var2.e));
                    ((z44) p54.j(this.f27350a)).a(this.k, this.f27351b);
                }
                if (i2 == 178 && cq2Var.e()[iC + 2] == 1) {
                    this.e.e(i2);
                }
            }
            int i5 = iG - iC;
            this.f.b(this.g - ((long) i5), i5, this.j);
            this.f.c(i2, this.k);
            iF = i;
        }
        if (!this.j) {
            this.d.a(bArrE, iF, iG);
        }
        this.f.a(bArrE, iF, iG);
        id2 id2Var3 = this.e;
        if (id2Var3 != null) {
            id2Var3.a(bArrE, iF, iG);
        }
    }

    @Override // defpackage.sn0
    public void c() {
        jd2.a(this.f27352c);
        this.d.c();
        b bVar = this.f;
        if (bVar != null) {
            bVar.d();
        }
        id2 id2Var = this.e;
        if (id2Var != null) {
            id2Var.d();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        this.h = dVar.b();
        cz3 cz3VarF = ps0Var.f(dVar.c(), 2);
        this.i = cz3VarF;
        this.f = new b(cz3VarF);
        z44 z44Var = this.f27350a;
        if (z44Var != null) {
            z44Var.b(ps0Var, dVar);
        }
    }

    @Override // defpackage.sn0
    public void e() {
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        if (j != -9223372036854775807L) {
            this.k = j;
        }
    }
}
