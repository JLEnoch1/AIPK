package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.i2;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.x1;
import com.google.android.exoplayer2.y1;
import com.google.android.exoplayer2.z0;
import defpackage.h60;
import defpackage.l60;
import defpackage.nx2;
import defpackage.p54;
import defpackage.w74;
import defpackage.wu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SubtitleView extends FrameLayout implements y1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<h60> f10093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private wu f10094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10095c;
    private float d;
    private float e;
    private boolean f;
    private boolean g;
    private int h;
    private a i;
    private View j;

    interface a {
        void update(List<h60> list, wu wuVar, float f, int i, float f2);
    }

    public SubtitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10093a = Collections.emptyList();
        this.f10094b = wu.g;
        this.f10095c = 0;
        this.d = 0.0533f;
        this.e = 0.08f;
        this.f = true;
        this.g = true;
        com.google.android.exoplayer2.ui.a aVar = new com.google.android.exoplayer2.ui.a(context);
        this.i = aVar;
        this.j = aVar;
        addView(aVar);
        this.h = 1;
    }

    private List<h60> getCuesWithStylingPreferencesApplied() {
        if (this.f && this.g) {
            return this.f10093a;
        }
        ArrayList arrayList = new ArrayList(this.f10093a.size());
        for (int i = 0; i < this.f10093a.size(); i++) {
            arrayList.add(s(this.f10093a.get(i)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (p54.f25124a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private wu getUserCaptionStyle() {
        if (p54.f25124a < 19 || isInEditMode()) {
            return wu.g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? wu.g : wu.a(captioningManager.getUserStyle());
    }

    private h60 s(h60 h60Var) {
        h60.b bVarB = h60Var.b();
        if (!this.f) {
            j.e(bVarB);
        } else if (!this.g) {
            j.f(bVarB);
        }
        return bVarB.a();
    }

    private <T extends View & a> void setView(T t) {
        removeView(this.j);
        View view = this.j;
        if (view instanceof l) {
            ((l) view).f();
        }
        this.j = t;
        this.i = t;
        addView(t);
    }

    private void w(int i, float f) {
        this.f10095c = i;
        this.d = f;
        x();
    }

    private void x() {
        this.i.update(getCuesWithStylingPreferencesApplied(), this.f10094b, this.d, this.f10095c, this.e);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onAudioAttributesChanged(com.google.android.exoplayer2.audio.a aVar) {
        nx2.a(this, aVar);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onAvailableCommandsChanged(y1.b bVar) {
        nx2.c(this, bVar);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onCues(List<h60> list) {
        setCues(list);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onCues(l60 l60Var) {
        nx2.d(this, l60Var);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onDeviceInfoChanged(com.google.android.exoplayer2.j jVar) {
        nx2.f(this, jVar);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        nx2.g(this, i, z);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onEvents(y1 y1Var, y1.c cVar) {
        nx2.h(this, y1Var, cVar);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onIsLoadingChanged(boolean z) {
        nx2.i(this, z);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onIsPlayingChanged(boolean z) {
        nx2.j(this, z);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onLoadingChanged(boolean z) {
        nx2.k(this, z);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onMediaItemTransition(z0 z0Var, int i) {
        nx2.m(this, z0Var, i);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onMediaMetadataChanged(a1 a1Var) {
        nx2.n(this, a1Var);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onMetadata(Metadata metadata) {
        nx2.o(this, metadata);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        nx2.p(this, z, i);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onPlaybackParametersChanged(x1 x1Var) {
        nx2.q(this, x1Var);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onPlaybackStateChanged(int i) {
        nx2.r(this, i);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        nx2.s(this, i);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onPlayerError(PlaybackException playbackException) {
        nx2.t(this, playbackException);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
        nx2.u(this, playbackException);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        nx2.v(this, z, i);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onPositionDiscontinuity(int i) {
        nx2.x(this, i);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onPositionDiscontinuity(y1.e eVar, y1.e eVar2, int i) {
        nx2.y(this, eVar, eVar2, i);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onRenderedFirstFrame() {
        nx2.z(this);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onRepeatModeChanged(int i) {
        nx2.A(this, i);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onSeekProcessed() {
        nx2.D(this);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        nx2.F(this, z);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        nx2.G(this, i, i2);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onTimelineChanged(h2 h2Var, int i) {
        nx2.H(this, h2Var, i);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onTracksChanged(i2 i2Var) {
        nx2.J(this, i2Var);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onVideoSizeChanged(w74 w74Var) {
        nx2.K(this, w74Var);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public /* synthetic */ void onVolumeChanged(float f) {
        nx2.L(this, f);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.g = z;
        x();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f = z;
        x();
    }

    public void setBottomPaddingFraction(float f) {
        this.e = f;
        x();
    }

    public void setCues(@Nullable List<h60> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f10093a = list;
        x();
    }

    public void setFractionalTextSize(float f) {
        t(f, false);
    }

    public void setStyle(wu wuVar) {
        this.f10094b = wuVar;
        x();
    }

    public void setViewType(int i) {
        if (this.h == i) {
            return;
        }
        if (i == 1) {
            setView(new com.google.android.exoplayer2.ui.a(getContext()));
        } else {
            if (i != 2) {
                throw new IllegalArgumentException();
            }
            setView(new l(getContext()));
        }
        this.h = i;
    }

    public void t(float f, boolean z) {
        w(z ? 1 : 0, f);
    }
}
