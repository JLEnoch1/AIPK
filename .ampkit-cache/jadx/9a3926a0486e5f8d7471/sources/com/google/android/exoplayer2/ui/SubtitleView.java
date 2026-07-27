package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.util.s0;
import e2.b;
import e2.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f4625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e2.a f4626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f4628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f4629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f4632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f4633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f4634k;

    interface a {
        void a(List list, e2.a aVar, float f6, int i6, float f7);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4625b = Collections.emptyList();
        this.f4626c = e2.a.f9633g;
        this.f4627d = 0;
        this.f4628e = 0.0533f;
        this.f4629f = 0.08f;
        this.f4630g = true;
        this.f4631h = true;
        com.google.android.exoplayer2.ui.a aVar = new com.google.android.exoplayer2.ui.a(context, attributeSet);
        this.f4633j = aVar;
        this.f4634k = aVar;
        addView(aVar);
        this.f4632i = 1;
    }

    private e2.b a(e2.b bVar) {
        CharSequence charSequence = bVar.f9641a;
        if (!this.f4630g) {
            b.C0158b c0158bB = bVar.a().o(-3.4028235E38f, Integer.MIN_VALUE).b();
            if (charSequence != null) {
                c0158bB.m(charSequence.toString());
            }
            return c0158bB.a();
        }
        if (this.f4631h || charSequence == null) {
            return bVar;
        }
        b.C0158b c0158bO = bVar.a().o(-3.4028235E38f, Integer.MIN_VALUE);
        if (charSequence instanceof Spanned) {
            SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
            for (AbsoluteSizeSpan absoluteSizeSpan : (AbsoluteSizeSpan[]) spannableStringValueOf.getSpans(0, spannableStringValueOf.length(), AbsoluteSizeSpan.class)) {
                spannableStringValueOf.removeSpan(absoluteSizeSpan);
            }
            for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) spannableStringValueOf.getSpans(0, spannableStringValueOf.length(), RelativeSizeSpan.class)) {
                spannableStringValueOf.removeSpan(relativeSizeSpan);
            }
            c0158bO.m(spannableStringValueOf);
        }
        return c0158bO.a();
    }

    private void c(int i6, float f6) {
        this.f4627d = i6;
        this.f4628e = f6;
        d();
    }

    private void d() {
        this.f4633j.a(getCuesWithStylingPreferencesApplied(), this.f4626c, this.f4628e, this.f4627d, this.f4629f);
    }

    private List<e2.b> getCuesWithStylingPreferencesApplied() {
        if (this.f4630g && this.f4631h) {
            return this.f4625b;
        }
        ArrayList arrayList = new ArrayList(this.f4625b.size());
        for (int i6 = 0; i6 < this.f4625b.size(); i6++) {
            arrayList.add(a((e2.b) this.f4625b.get(i6)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (s0.f4801a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private e2.a getUserCaptionStyle() {
        if (s0.f4801a < 19 || isInEditMode()) {
            return e2.a.f9633g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? e2.a.f9633g : e2.a.a(captioningManager.getUserStyle());
    }

    private <T extends View & a> void setView(T t5) {
        removeView(this.f4634k);
        View view = this.f4634k;
        if (view instanceof h) {
            ((h) view).g();
        }
        this.f4634k = t5;
        this.f4633j = t5;
        addView(t5);
    }

    public void b(float f6, boolean z5) {
        c(z5 ? 1 : 0, f6);
    }

    @Override // e2.l
    public void n(List list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z5) {
        this.f4631h = z5;
        d();
    }

    public void setApplyEmbeddedStyles(boolean z5) {
        this.f4630g = z5;
        d();
    }

    public void setBottomPaddingFraction(float f6) {
        this.f4629f = f6;
        d();
    }

    public void setCues(List<e2.b> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f4625b = list;
        d();
    }

    public void setFractionalTextSize(float f6) {
        b(f6, false);
    }

    public void setStyle(e2.a aVar) {
        this.f4626c = aVar;
        d();
    }

    public void setViewType(int i6) {
        KeyEvent.Callback aVar;
        if (this.f4632i == i6) {
            return;
        }
        if (i6 == 1) {
            aVar = new com.google.android.exoplayer2.ui.a(getContext());
        } else {
            if (i6 != 2) {
                throw new IllegalArgumentException();
            }
            aVar = new h(getContext());
        }
        setView(aVar);
        this.f4632i = i6;
    }
}
