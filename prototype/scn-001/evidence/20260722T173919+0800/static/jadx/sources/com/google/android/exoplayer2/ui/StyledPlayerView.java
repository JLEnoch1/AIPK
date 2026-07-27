package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.google.android.exoplayer2.y1;
import com.google.common.collect.ImmutableList;
import defpackage.ip0;
import defpackage.mf;
import defpackage.w74;
import defpackage.z4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public class StyledPlayerView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final AspectRatioFrameLayout f10090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final View f10091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final View f10092c;
    private final boolean d;

    @Nullable
    private final ImageView e;

    @Nullable
    private final SubtitleView f;

    @Nullable
    private final View g;

    @Nullable
    private final TextView h;

    @Nullable
    private final StyledPlayerControlView i;

    @Nullable
    private final FrameLayout j;

    @Nullable
    private final FrameLayout k;

    @Nullable
    private y1 l;
    private boolean m;
    private boolean n;

    @Nullable
    private Drawable o;
    private int p;
    private boolean q;

    @Nullable
    private CharSequence r;
    private int s;
    private boolean t;
    private boolean u;
    private boolean v;
    private int w;
    private boolean x;

    private static void a(TextureView textureView, int i) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i != 0) {
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            matrix.postRotate(i, f, f2);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f, f2);
        }
        textureView.setTransform(matrix);
    }

    private void b() {
        View view = this.f10091b;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private void d() {
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
            this.e.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    private boolean f(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    private boolean g() {
        y1 y1Var = this.l;
        return y1Var != null && y1Var.c() && this.l.z();
    }

    private void h(boolean z) {
        if (!(g() && this.u) && v()) {
            boolean z2 = this.i.i() && this.i.getShowTimeoutMs() <= 0;
            boolean zL = l();
            if (z || z2 || zL) {
                n(zL);
            }
        }
    }

    @RequiresNonNull({"artworkView"})
    private boolean j(a1 a1Var) {
        byte[] bArr = a1Var.j;
        if (bArr == null) {
            return false;
        }
        return k(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    @RequiresNonNull({"artworkView"})
    private boolean k(@Nullable Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                i(this.f10090a, intrinsicWidth / intrinsicHeight);
                this.e.setImageDrawable(drawable);
                this.e.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private boolean l() {
        y1 y1Var = this.l;
        if (y1Var == null) {
            return true;
        }
        int playbackState = y1Var.getPlaybackState();
        return this.t && !this.l.s().u() && (playbackState == 1 || playbackState == 4 || !((y1) mf.e(this.l)).z());
    }

    private void n(boolean z) {
        if (v()) {
            this.i.setShowTimeoutMs(z ? 0 : this.s);
            this.i.n();
        }
    }

    private boolean o() {
        if (v() && this.l != null) {
            if (!this.i.i()) {
                h(true);
                return true;
            }
            if (this.v) {
                this.i.g();
                return true;
            }
        }
        return false;
    }

    private void p() {
        y1 y1Var = this.l;
        w74 videoSize = y1Var != null ? y1Var.getVideoSize() : w74.e;
        int i = videoSize.f27313a;
        int i2 = videoSize.f27314b;
        int i3 = videoSize.f27315c;
        float f = (i2 == 0 || i == 0) ? 0.0f : (i * videoSize.d) / i2;
        View view = this.f10092c;
        if (view instanceof TextureView) {
            if (f > 0.0f && (i3 == 90 || i3 == 270)) {
                f = 1.0f / f;
            }
            if (this.w != 0) {
                view.removeOnLayoutChangeListener(null);
            }
            this.w = i3;
            if (i3 != 0) {
                this.f10092c.addOnLayoutChangeListener(null);
            }
            a((TextureView) this.f10092c, this.w);
        }
        i(this.f10090a, this.d ? 0.0f : f);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void q() {
        /*
            r4 = this;
            android.view.View r0 = r4.g
            if (r0 == 0) goto L2b
            com.google.android.exoplayer2.y1 r0 = r4.l
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r0.getPlaybackState()
            r2 = 2
            if (r0 != r2) goto L20
            int r0 = r4.p
            r3 = 1
            if (r0 == r2) goto L21
            if (r0 != r3) goto L20
            com.google.android.exoplayer2.y1 r0 = r4.l
            boolean r0 = r0.z()
            if (r0 == 0) goto L20
            goto L21
        L20:
            r3 = 0
        L21:
            android.view.View r0 = r4.g
            if (r3 == 0) goto L26
            goto L28
        L26:
            r1 = 8
        L28:
            r0.setVisibility(r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.StyledPlayerView.q():void");
    }

    private void r() {
        StyledPlayerControlView styledPlayerControlView = this.i;
        if (styledPlayerControlView == null || !this.m) {
            setContentDescription(null);
        } else if (styledPlayerControlView.i()) {
            setContentDescription(this.v ? getResources().getString(R.string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    private void s() {
        TextView textView = this.h;
        if (textView != null) {
            CharSequence charSequence = this.r;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.h.setVisibility(0);
            } else {
                y1 y1Var = this.l;
                if (y1Var != null) {
                    y1Var.j();
                }
                this.h.setVisibility(8);
            }
        }
    }

    private void t(boolean z) {
        y1 y1Var = this.l;
        if (y1Var == null || y1Var.getCurrentTracksInfo().getTrackGroupInfos().isEmpty()) {
            if (this.q) {
                return;
            }
            d();
            b();
            return;
        }
        if (z && !this.q) {
            b();
        }
        if (y1Var.getCurrentTracksInfo().isTypeSelected(2)) {
            d();
            return;
        }
        b();
        if (u() && (j(y1Var.Q()) || k(this.o))) {
            return;
        }
        d();
    }

    @EnsuresNonNullIf(expression = {"artworkView"}, result = true)
    private boolean u() {
        if (!this.n) {
            return false;
        }
        mf.i(this.e);
        return true;
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    private boolean v() {
        if (!this.m) {
            return false;
        }
        mf.i(this.i);
        return true;
    }

    public boolean c(KeyEvent keyEvent) {
        return v() && this.i.c(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        y1 y1Var = this.l;
        if (y1Var != null && y1Var.c()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zF = f(keyEvent.getKeyCode());
        if (zF && v() && !this.i.i()) {
            h(true);
            return true;
        }
        if (c(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            h(true);
            return true;
        }
        if (zF && v()) {
            h(true);
        }
        return false;
    }

    public void e() {
        StyledPlayerControlView styledPlayerControlView = this.i;
        if (styledPlayerControlView != null) {
            styledPlayerControlView.g();
        }
    }

    public List<z4> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            arrayList.add(new z4(frameLayout, 4, "Transparent overlay does not impact viewability"));
        }
        StyledPlayerControlView styledPlayerControlView = this.i;
        if (styledPlayerControlView != null) {
            arrayList.add(new z4(styledPlayerControlView, 1));
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) mf.j(this.j, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.t;
    }

    public boolean getControllerHideOnTouch() {
        return this.v;
    }

    public int getControllerShowTimeoutMs() {
        return this.s;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.o;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.k;
    }

    @Nullable
    public y1 getPlayer() {
        return this.l;
    }

    public int getResizeMode() {
        mf.i(this.f10090a);
        return this.f10090a.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f;
    }

    public boolean getUseArtwork() {
        return this.n;
    }

    public boolean getUseController() {
        return this.m;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f10092c;
    }

    protected void i(@Nullable AspectRatioFrameLayout aspectRatioFrameLayout, float f) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    public void m() {
        n(l());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!v() || this.l == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.x = true;
            return true;
        }
        if (action != 1 || !this.x) {
            return false;
        }
        this.x = false;
        return performClick();
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!v() || this.l == null) {
            return false;
        }
        h(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return o();
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.b bVar) {
        mf.i(this.f10090a);
        this.f10090a.setAspectRatioListener(bVar);
    }

    public void setControllerAutoShow(boolean z) {
        this.t = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.u = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        mf.i(this.i);
        this.v = z;
        r();
    }

    public void setControllerOnFullScreenModeChangedListener(@Nullable StyledPlayerControlView.a aVar) {
        mf.i(this.i);
        this.i.setOnFullScreenModeChangedListener(aVar);
    }

    public void setControllerShowTimeoutMs(int i) {
        mf.i(this.i);
        this.s = i;
        if (this.i.i()) {
            m();
        }
    }

    public void setControllerVisibilityListener(@Nullable StyledPlayerControlView.c cVar) {
        mf.i(this.i);
        if (cVar == null || cVar == null) {
            return;
        }
        this.i.a(cVar);
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        mf.g(this.h != null);
        this.r = charSequence;
        s();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.o != drawable) {
            this.o = drawable;
            t(false);
        }
    }

    public void setErrorMessageProvider(@Nullable ip0<? super PlaybackException> ip0Var) {
        if (ip0Var != null) {
            s();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.q != z) {
            this.q = z;
            t(false);
        }
    }

    public void setPlayer(@Nullable y1 y1Var) {
        mf.g(Looper.myLooper() == Looper.getMainLooper());
        mf.a(y1Var == null || y1Var.t() == Looper.getMainLooper());
        y1 y1Var2 = this.l;
        if (y1Var2 == y1Var) {
            return;
        }
        if (y1Var2 != null) {
            y1Var2.g(null);
            View view = this.f10092c;
            if (view instanceof TextureView) {
                y1Var2.D((TextureView) view);
            } else if (view instanceof SurfaceView) {
                y1Var2.L((SurfaceView) view);
            }
        }
        SubtitleView subtitleView = this.f;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.l = y1Var;
        if (v()) {
            this.i.setPlayer(y1Var);
        }
        q();
        s();
        t(true);
        if (y1Var == null) {
            e();
            return;
        }
        if (y1Var.p(27)) {
            View view2 = this.f10092c;
            if (view2 instanceof TextureView) {
                y1Var.v((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                y1Var.h((SurfaceView) view2);
            }
            p();
        }
        if (this.f != null && y1Var.p(28)) {
            this.f.setCues(y1Var.getCurrentCues());
        }
        y1Var.I(null);
        h(false);
    }

    public void setRepeatToggleModes(int i) {
        mf.i(this.i);
        this.i.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        mf.i(this.f10090a);
        this.f10090a.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.p != i) {
            this.p = i;
            q();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        mf.i(this.i);
        this.i.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        mf.i(this.i);
        this.i.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        mf.i(this.i);
        this.i.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        mf.i(this.i);
        this.i.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        mf.i(this.i);
        this.i.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        mf.i(this.i);
        this.i.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        mf.i(this.i);
        this.i.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        mf.i(this.i);
        this.i.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f10091b;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        mf.g((z && this.e == null) ? false : true);
        if (this.n != z) {
            this.n = z;
            t(false);
        }
    }

    public void setUseController(boolean z) {
        mf.g((z && this.i == null) ? false : true);
        if (this.m == z) {
            return;
        }
        this.m = z;
        if (v()) {
            this.i.setPlayer(this.l);
        } else {
            StyledPlayerControlView styledPlayerControlView = this.i;
            if (styledPlayerControlView != null) {
                styledPlayerControlView.g();
                this.i.setPlayer(null);
            }
        }
        r();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f10092c;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }
}
