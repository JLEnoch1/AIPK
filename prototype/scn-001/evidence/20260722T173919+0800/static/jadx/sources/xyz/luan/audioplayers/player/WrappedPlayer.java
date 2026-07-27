package xyz.luan.audioplayers.player;

import android.content.Context;
import android.media.AudioManager;
import com.umeng.analytics.pro.f;
import defpackage.eh;
import defpackage.en3;
import defpackage.fn3;
import defpackage.hn3;
import defpackage.np0;
import defpackage.p83;
import defpackage.pn1;
import defpackage.px2;
import defpackage.q11;
import defpackage.q52;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import xyz.luan.audioplayers.AudioplayersPlugin;
import xyz.luan.audioplayers.PlayerMode;
import xyz.luan.audioplayers.ReleaseMode;

/* JADX INFO: loaded from: classes6.dex */
public final class WrappedPlayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioplayersPlugin f28238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final np0 f28239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private eh f28240c;
    private final en3 d;
    private px2 e;
    private hn3 f;
    private float g;
    private float h;
    private float i;
    private ReleaseMode j;
    private PlayerMode k;
    private boolean l;
    private boolean m;
    private boolean n;
    private int o;
    private final q11 p;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28241a;

        static {
            int[] iArr = new int[PlayerMode.values().length];
            try {
                iArr[PlayerMode.MEDIA_PLAYER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerMode.LOW_LATENCY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28241a = iArr;
        }
    }

    public WrappedPlayer(AudioplayersPlugin audioplayersPlugin, np0 np0Var, eh ehVar, en3 en3Var) {
        pn1.f(audioplayersPlugin, "ref");
        pn1.f(np0Var, "eventHandler");
        pn1.f(ehVar, f.X);
        pn1.f(en3Var, "soundPoolManager");
        this.f28238a = audioplayersPlugin;
        this.f28239b = np0Var;
        this.f28240c = ehVar;
        this.d = en3Var;
        this.g = 1.0f;
        this.i = 1.0f;
        this.j = ReleaseMode.RELEASE;
        this.k = PlayerMode.MEDIA_PLAYER;
        this.l = true;
        this.o = -1;
        this.p = new q11(this);
    }

    private final void M(px2 px2Var, float f, float f2) {
        px2Var.setVolume(Math.min(1.0f, 1.0f - f2) * f, Math.min(1.0f, f2 + 1.0f) * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (this.n || this.l) {
            return;
        }
        px2 px2Var = this.e;
        this.n = true;
        if (px2Var == null) {
            s();
        } else if (this.m) {
            px2Var.start();
            this.f28238a.C();
        }
    }

    private final void c(px2 px2Var) {
        px2Var.e(this.i);
        M(px2Var, this.g, this.h);
        px2Var.setLooping(u());
        px2Var.prepare();
    }

    private final px2 d() {
        int i = a.f28241a[this.k.ordinal()];
        if (i == 1) {
            return new q52(this);
        }
        if (i == 2) {
            return new fn3(this, this.d);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final px2 k() {
        px2 px2Var = this.e;
        if (this.l || px2Var == null) {
            px2 px2VarD = d();
            this.e = px2VarD;
            this.l = false;
            return px2VarD;
        }
        if (!this.m) {
            return px2Var;
        }
        px2Var.reset();
        H(false);
        return px2Var;
    }

    private final void s() {
        px2 px2VarD = d();
        this.e = px2VarD;
        hn3 hn3Var = this.f;
        if (hn3Var != null) {
            px2VarD.b(hn3Var);
            c(px2VarD);
        }
    }

    private final int v() {
        Object objM788constructorimpl;
        try {
            Result.a aVar = Result.Companion;
            px2 px2Var = this.e;
            Integer currentPosition = px2Var != null ? px2Var.getCurrentPosition() : null;
            if (currentPosition != null && currentPosition.intValue() == 0) {
                currentPosition = null;
            }
            objM788constructorimpl = Result.m788constructorimpl(currentPosition);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        Integer num = (Integer) (Result.m794isFailureimpl(objM788constructorimpl) ? null : objM788constructorimpl);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final void A() {
        this.f28238a.H(this);
    }

    public final void B() {
        px2 px2Var;
        if (this.n) {
            this.n = false;
            if (!this.m || (px2Var = this.e) == null) {
                return;
            }
            px2Var.pause();
        }
    }

    public final void C() {
        this.p.f(new WrappedPlayer$play$1(this));
    }

    public final void D() {
        px2 px2Var;
        this.p.e();
        if (this.l) {
            return;
        }
        if (this.n && (px2Var = this.e) != null) {
            px2Var.stop();
        }
        K(null);
        this.e = null;
    }

    public final void E(int i) {
        if (this.m) {
            px2 px2Var = this.e;
            boolean z = false;
            if (px2Var != null && px2Var.d()) {
                z = true;
            }
            if (!z) {
                px2 px2Var2 = this.e;
                if (px2Var2 != null) {
                    px2Var2.seekTo(i);
                }
                i = -1;
            }
        }
        this.o = i;
    }

    public final void F(float f) {
        px2 px2Var;
        if (this.h == f) {
            return;
        }
        this.h = f;
        if (this.l || (px2Var = this.e) == null) {
            return;
        }
        M(px2Var, this.g, f);
    }

    public final void G(PlayerMode playerMode) {
        pn1.f(playerMode, "value");
        if (this.k != playerMode) {
            this.k = playerMode;
            px2 px2Var = this.e;
            if (px2Var != null) {
                this.o = v();
                H(false);
                px2Var.release();
            }
            s();
        }
    }

    public final void H(boolean z) {
        if (this.m != z) {
            this.m = z;
            this.f28238a.F(this, z);
        }
    }

    public final void I(float f) {
        if (this.i == f) {
            return;
        }
        this.i = f;
        px2 px2Var = this.e;
        if (px2Var != null) {
            px2Var.e(f);
        }
    }

    public final void J(ReleaseMode releaseMode) {
        px2 px2Var;
        pn1.f(releaseMode, "value");
        if (this.j != releaseMode) {
            this.j = releaseMode;
            if (this.l || (px2Var = this.e) == null) {
                return;
            }
            px2Var.setLooping(u());
        }
    }

    public final void K(hn3 hn3Var) {
        if (pn1.a(this.f, hn3Var)) {
            this.f28238a.F(this, true);
            return;
        }
        this.f = hn3Var;
        if (hn3Var != null) {
            px2 px2VarK = k();
            px2VarK.b(hn3Var);
            c(px2VarK);
            return;
        }
        this.l = true;
        H(false);
        this.n = false;
        px2 px2Var = this.e;
        if (px2Var != null) {
            px2Var.release();
        }
    }

    public final void L(float f) {
        px2 px2Var;
        if (this.g == f) {
            return;
        }
        this.g = f;
        if (this.l || (px2Var = this.e) == null) {
            return;
        }
        M(px2Var, f, this.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N() {
        /*
            r3 = this;
            q11 r0 = r3.p
            r0.e()
            boolean r0 = r3.l
            if (r0 == 0) goto La
            return
        La:
            xyz.luan.audioplayers.ReleaseMode r0 = r3.j
            xyz.luan.audioplayers.ReleaseMode r1 = xyz.luan.audioplayers.ReleaseMode.RELEASE
            if (r0 == r1) goto L3d
            r3.B()
            boolean r0 = r3.m
            if (r0 == 0) goto L40
            px2 r0 = r3.e
            r1 = 0
            if (r0 == 0) goto L24
            boolean r0 = r0.d()
            r2 = 1
            if (r0 != r2) goto L24
            goto L25
        L24:
            r2 = 0
        L25:
            if (r2 == 0) goto L39
            px2 r0 = r3.e
            if (r0 == 0) goto L2e
            r0.stop()
        L2e:
            r3.H(r1)
            px2 r0 = r3.e
            if (r0 == 0) goto L40
            r0.prepare()
            goto L40
        L39:
            r3.E(r1)
            goto L40
        L3d:
            r3.D()
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xyz.luan.audioplayers.player.WrappedPlayer.N():void");
    }

    public final void O(eh ehVar) {
        pn1.f(ehVar, "audioContext");
        if (pn1.a(this.f28240c, ehVar)) {
            return;
        }
        if (this.f28240c.d() != null && ehVar.d() == null) {
            this.p.e();
        }
        this.f28240c = eh.c(ehVar, false, false, 0, 0, null, 0, 63, null);
        g().setMode(this.f28240c.e());
        g().setSpeakerphoneOn(this.f28240c.g());
        px2 px2Var = this.e;
        if (px2Var != null) {
            px2Var.stop();
            H(false);
            px2Var.a(this.f28240c);
            hn3 hn3Var = this.f;
            if (hn3Var != null) {
                px2Var.b(hn3Var);
                c(px2Var);
            }
        }
    }

    public final void e() {
        D();
        this.f28239b.a();
    }

    public final Context f() {
        return this.f28238a.o();
    }

    public final AudioManager g() {
        return this.f28238a.p();
    }

    public final eh getContext() {
        return this.f28240c;
    }

    public final Integer h() {
        px2 px2Var;
        if (!this.m || (px2Var = this.e) == null) {
            return null;
        }
        return px2Var.getCurrentPosition();
    }

    public final Integer i() {
        px2 px2Var;
        if (!this.m || (px2Var = this.e) == null) {
            return null;
        }
        return px2Var.getDuration();
    }

    public final np0 j() {
        return this.f28239b;
    }

    public final boolean l() {
        return this.n;
    }

    public final boolean m() {
        return this.m;
    }

    public final float n() {
        return this.i;
    }

    public final hn3 o() {
        return this.f;
    }

    public final float p() {
        return this.g;
    }

    public final void q(String str, String str2, Object obj) {
        this.f28238a.w(this, str, str2, obj);
    }

    public final void r(String str) {
        pn1.f(str, "message");
        this.f28238a.D(this, str);
    }

    public final boolean t() {
        if (!this.n || !this.m) {
            return false;
        }
        px2 px2Var = this.e;
        return px2Var != null && px2Var.c();
    }

    public final boolean u() {
        return this.j == ReleaseMode.LOOP;
    }

    public final void w(int i) {
    }

    public final void x() {
        if (this.j != ReleaseMode.LOOP) {
            N();
        }
        this.f28238a.s(this);
    }

    public final boolean y(int i, int i2) {
        String str;
        String str2;
        H(false);
        if (i == 100) {
            str = "MEDIA_ERROR_SERVER_DIED";
        } else {
            str = "MEDIA_ERROR_UNKNOWN {what:" + i + '}';
        }
        if (i2 == Integer.MIN_VALUE) {
            str2 = "MEDIA_ERROR_SYSTEM";
        } else if (i2 == -1010) {
            str2 = "MEDIA_ERROR_UNSUPPORTED";
        } else if (i2 == -1007) {
            str2 = "MEDIA_ERROR_MALFORMED";
        } else if (i2 == -1004) {
            str2 = "MEDIA_ERROR_IO";
        } else if (i2 != -110) {
            str2 = "MEDIA_ERROR_UNKNOWN {extra:" + i2 + '}';
        } else {
            str2 = "MEDIA_ERROR_TIMED_OUT";
        }
        q(str, str2, null);
        return false;
    }

    public final void z() {
        px2 px2Var;
        H(true);
        this.f28238a.u(this);
        if (this.n) {
            px2 px2Var2 = this.e;
            if (px2Var2 != null) {
                px2Var2.start();
            }
            this.f28238a.C();
        }
        if (this.o >= 0) {
            px2 px2Var3 = this.e;
            if ((px2Var3 != null && px2Var3.d()) || (px2Var = this.e) == null) {
                return;
            }
            px2Var.seekTo(this.o);
        }
    }
}
