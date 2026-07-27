package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.w0;
import com.google.android.exoplayer2.y1;
import defpackage.mf;
import defpackage.p54;
import defpackage.zr0;
import java.util.Arrays;
import java.util.Formatter;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class StyledPlayerControlView extends FrameLayout {
    private static final float[] R;
    private final float A;

    @Nullable
    private y1 B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private int G;
    private int H;
    private int I;
    private long[] J;
    private boolean[] K;
    private long[] L;
    private boolean[] M;
    private long N;
    private Resources O;

    @Nullable
    private ImageView P;

    @Nullable
    private ImageView Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<c> f10087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final View f10088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final View f10089c;

    @Nullable
    private final View d;

    @Nullable
    private final View e;

    @Nullable
    private final View f;

    @Nullable
    private final TextView g;

    @Nullable
    private final TextView h;

    @Nullable
    private final ImageView i;

    @Nullable
    private final ImageView j;

    @Nullable
    private final View k;

    @Nullable
    private final TextView l;

    @Nullable
    private final TextView m;

    @Nullable
    private final k n;
    private final StringBuilder o;
    private final Formatter p;
    private final h2.b q;
    private final h2.d r;
    private final Runnable s;
    private final Drawable t;
    private final Drawable u;
    private final Drawable v;
    private final String w;
    private final String x;
    private final String y;
    private final float z;

    public interface a {
    }

    public interface b {
    }

    public interface c {
    }

    static {
        zr0.a("goog.exo.ui");
        R = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    private void A() {
        h();
        throw null;
    }

    private static boolean b(h2 h2Var, h2.d dVar) {
        if (h2Var.t() > 100) {
            return false;
        }
        int iT = h2Var.t();
        for (int i = 0; i < iT; i++) {
            if (h2Var.r(i, dVar).n == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    private void d(y1 y1Var) {
        y1Var.pause();
    }

    private void e(y1 y1Var) {
        int playbackState = y1Var.getPlaybackState();
        if (playbackState == 1) {
            y1Var.prepare();
        } else if (playbackState == 4) {
            l(y1Var, y1Var.getCurrentMediaItemIndex(), -9223372036854775807L);
        }
        y1Var.play();
    }

    private void f(y1 y1Var) {
        int playbackState = y1Var.getPlaybackState();
        if (playbackState == 1 || playbackState == 4 || !y1Var.z()) {
            e(y1Var);
        } else {
            d(y1Var);
        }
    }

    private void h() {
        throw null;
    }

    @SuppressLint({"InlinedApi"})
    private static boolean j(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    private void l(y1 y1Var, int i, long j) {
        y1Var.x(i, j);
    }

    private boolean m() {
        y1 y1Var = this.B;
        return (y1Var == null || y1Var.getPlaybackState() == 4 || this.B.getPlaybackState() == 1 || !this.B.z()) ? false : true;
    }

    private void p(boolean z, @Nullable View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.z : this.A);
    }

    private void q() {
        y1 y1Var = this.B;
        int iG = (int) ((y1Var != null ? y1Var.G() : 15000L) / 1000);
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(String.valueOf(iG));
        }
        View view = this.e;
        if (view != null) {
            view.setContentDescription(this.O.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, iG, Integer.valueOf(iG)));
        }
    }

    private static void r(@Nullable View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    private void s() {
        boolean zP;
        boolean zP2;
        boolean zP3;
        boolean zP4;
        boolean zP5;
        if (k() && this.C) {
            y1 y1Var = this.B;
            if (y1Var != null) {
                zP = y1Var.p(5);
                zP3 = y1Var.p(7);
                zP4 = y1Var.p(11);
                zP5 = y1Var.p(12);
                zP2 = y1Var.p(9);
            } else {
                zP = false;
                zP2 = false;
                zP3 = false;
                zP4 = false;
                zP5 = false;
            }
            if (zP4) {
                x();
            }
            if (zP5) {
                q();
            }
            p(zP3, this.f10088b);
            p(zP4, this.f);
            p(zP5, this.e);
            p(zP2, this.f10089c);
            k kVar = this.n;
            if (kVar != null) {
                kVar.setEnabled(zP);
            }
        }
    }

    private void setPlaybackSpeed(float f) {
        y1 y1Var = this.B;
        if (y1Var == null) {
            return;
        }
        y1Var.d(y1Var.b().d(f));
    }

    private void t() {
        if (k() && this.C && this.d != null) {
            if (m()) {
                ((ImageView) this.d).setImageDrawable(this.O.getDrawable(R.drawable.exo_styled_controls_pause));
                this.d.setContentDescription(this.O.getString(R.string.exo_controls_pause_description));
            } else {
                ((ImageView) this.d).setImageDrawable(this.O.getDrawable(R.drawable.exo_styled_controls_play));
                this.d.setContentDescription(this.O.getString(R.string.exo_controls_play_description));
            }
        }
    }

    private void u() {
        y1 y1Var = this.B;
        if (y1Var == null) {
            return;
        }
        float f = y1Var.b().f10256a;
        throw null;
    }

    private void v() {
        long jH;
        long jN;
        if (k() && this.C) {
            y1 y1Var = this.B;
            if (y1Var != null) {
                jH = this.N + y1Var.H();
                jN = this.N + y1Var.N();
            } else {
                jH = 0;
                jN = 0;
            }
            TextView textView = this.m;
            if (textView != null && !this.F) {
                textView.setText(p54.h0(this.o, this.p, jH));
            }
            k kVar = this.n;
            if (kVar != null) {
                kVar.setPosition(jH);
                this.n.setBufferedPosition(jN);
            }
            removeCallbacks(this.s);
            int playbackState = y1Var == null ? 1 : y1Var.getPlaybackState();
            if (y1Var == null || !y1Var.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.s, 1000L);
                return;
            }
            k kVar2 = this.n;
            long jMin = Math.min(kVar2 != null ? kVar2.getPreferredUpdateDelay() : 1000L, 1000 - (jH % 1000));
            float f = y1Var.b().f10256a;
            postDelayed(this.s, p54.r(f > 0.0f ? (long) (jMin / f) : 1000L, this.H, 1000L));
        }
    }

    private void w() {
        ImageView imageView;
        if (k() && this.C && (imageView = this.i) != null) {
            if (this.I == 0) {
                p(false, imageView);
                return;
            }
            y1 y1Var = this.B;
            if (y1Var == null) {
                p(false, imageView);
                this.i.setImageDrawable(this.t);
                this.i.setContentDescription(this.w);
                return;
            }
            p(true, imageView);
            int repeatMode = y1Var.getRepeatMode();
            if (repeatMode == 0) {
                this.i.setImageDrawable(this.t);
                this.i.setContentDescription(this.w);
            } else if (repeatMode == 1) {
                this.i.setImageDrawable(this.u);
                this.i.setContentDescription(this.x);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                this.i.setImageDrawable(this.v);
                this.i.setContentDescription(this.y);
            }
        }
    }

    private void x() {
        y1 y1Var = this.B;
        int iR = (int) ((y1Var != null ? y1Var.R() : PushUIConfig.dismissTime) / 1000);
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(String.valueOf(iR));
        }
        View view = this.f;
        if (view != null) {
            view.setContentDescription(this.O.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, iR, Integer.valueOf(iR)));
        }
    }

    private void y() {
        if (k() && this.C && this.j != null) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void z() {
        int i;
        h2.d dVar;
        long jQ;
        y1 y1Var = this.B;
        if (y1Var == null) {
            return;
        }
        boolean z = true;
        this.E = this.D && b(y1Var.s(), this.r);
        long j = 0;
        this.N = 0L;
        h2 h2VarS = y1Var.s();
        if (h2VarS.u()) {
            i = 0;
        } else {
            int currentMediaItemIndex = y1Var.getCurrentMediaItemIndex();
            boolean z2 = this.E;
            int i2 = z2 ? 0 : currentMediaItemIndex;
            int iT = z2 ? h2VarS.t() - 1 : currentMediaItemIndex;
            long j2 = 0;
            i = 0;
            while (true) {
                if (i2 > iT) {
                    break;
                }
                if (i2 == currentMediaItemIndex) {
                    this.N = p54.i1(j2);
                }
                h2VarS.r(i2, this.r);
                h2.d dVar2 = this.r;
                if (dVar2.n == -9223372036854775807L) {
                    mf.g(this.E ^ z);
                    break;
                }
                int i3 = dVar2.o;
                while (true) {
                    dVar = this.r;
                    if (i3 <= dVar.p) {
                        h2VarS.j(i3, this.q);
                        int iF = this.q.f();
                        for (int iR = this.q.r(); iR < iF; iR++) {
                            long jI = this.q.i(iR);
                            if (jI == Long.MIN_VALUE) {
                                long j3 = this.q.d;
                                if (j3 != -9223372036854775807L) {
                                    jI = j3;
                                    jQ = jI + this.q.q();
                                    if (jQ < 0) {
                                        long[] jArr = this.J;
                                        if (i == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.J = Arrays.copyOf(jArr, length);
                                            this.K = Arrays.copyOf(this.K, length);
                                        }
                                        this.J[i] = p54.i1(j2 + jQ);
                                        this.K[i] = this.q.s(iR);
                                        i++;
                                    }
                                }
                            } else {
                                jQ = jI + this.q.q();
                                if (jQ < 0) {
                                }
                            }
                        }
                        i3++;
                    }
                }
                j2 += dVar.n;
                i2++;
                z = true;
            }
            j = j2;
        }
        long jI1 = p54.i1(j);
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(p54.h0(this.o, this.p, jI1));
        }
        k kVar = this.n;
        if (kVar != null) {
            kVar.setDuration(jI1);
            int length2 = this.L.length;
            int i4 = i + length2;
            long[] jArr2 = this.J;
            if (i4 > jArr2.length) {
                this.J = Arrays.copyOf(jArr2, i4);
                this.K = Arrays.copyOf(this.K, i4);
            }
            System.arraycopy(this.L, 0, this.J, i, length2);
            System.arraycopy(this.M, 0, this.K, i, length2);
            this.n.a(this.J, this.K, i4);
        }
        v();
    }

    public void a(c cVar) {
        mf.e(cVar);
        this.f10087a.add(cVar);
    }

    public boolean c(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        y1 y1Var = this.B;
        if (y1Var == null || !j(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (y1Var.getPlaybackState() == 4) {
                return true;
            }
            y1Var.O();
            return true;
        }
        if (keyCode == 89) {
            y1Var.P();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            f(y1Var);
            return true;
        }
        if (keyCode == 87) {
            y1Var.u();
            return true;
        }
        if (keyCode == 88) {
            y1Var.i();
            return true;
        }
        if (keyCode == 126) {
            e(y1Var);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        d(y1Var);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return c(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public void g() {
        throw null;
    }

    @Nullable
    public y1 getPlayer() {
        return this.B;
    }

    public int getRepeatToggleModes() {
        return this.I;
    }

    public boolean getShowShuffleButton() {
        throw null;
    }

    public boolean getShowSubtitleButton() {
        throw null;
    }

    public int getShowTimeoutMs() {
        return this.G;
    }

    public boolean getShowVrButton() {
        throw null;
    }

    public boolean i() {
        throw null;
    }

    public boolean k() {
        return getVisibility() == 0;
    }

    public void n() {
        throw null;
    }

    void o() {
        t();
        s();
        w();
        y();
        A();
        u();
        z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        throw null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        throw null;
    }

    public void setAnimationEnabled(boolean z) {
        throw null;
    }

    public void setOnFullScreenModeChangedListener(@Nullable a aVar) {
        r(this.P, aVar != null);
        r(this.Q, aVar != null);
    }

    public void setPlayer(@Nullable y1 y1Var) {
        boolean z = true;
        mf.g(Looper.myLooper() == Looper.getMainLooper());
        if (y1Var != null && y1Var.t() != Looper.getMainLooper()) {
            z = false;
        }
        mf.a(z);
        y1 y1Var2 = this.B;
        if (y1Var2 == y1Var) {
            return;
        }
        if (y1Var2 != null) {
            y1Var2.g(null);
        }
        this.B = y1Var;
        if (y1Var != null) {
            y1Var.I(null);
        }
        if (y1Var instanceof w0) {
            ((w0) y1Var).T();
        }
        o();
    }

    public void setProgressUpdateListener(@Nullable b bVar) {
    }

    public void setRepeatToggleModes(int i) {
        this.I = i;
        y1 y1Var = this.B;
        if (y1Var != null) {
            int repeatMode = y1Var.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.B.setRepeatMode(0);
            } else if (i == 1 && repeatMode == 2) {
                this.B.setRepeatMode(1);
            } else if (i == 2 && repeatMode == 1) {
                this.B.setRepeatMode(2);
            }
        }
        throw null;
    }

    public void setShowFastForwardButton(boolean z) {
        throw null;
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.D = z;
        z();
    }

    public void setShowNextButton(boolean z) {
        throw null;
    }

    public void setShowPreviousButton(boolean z) {
        throw null;
    }

    public void setShowRewindButton(boolean z) {
        throw null;
    }

    public void setShowShuffleButton(boolean z) {
        throw null;
    }

    public void setShowSubtitleButton(boolean z) {
        throw null;
    }

    public void setShowTimeoutMs(int i) {
        this.G = i;
        if (i()) {
            throw null;
        }
    }

    public void setShowVrButton(boolean z) {
        throw null;
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.H = p54.q(i, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            p(onClickListener != null, this.k);
        }
    }
}
