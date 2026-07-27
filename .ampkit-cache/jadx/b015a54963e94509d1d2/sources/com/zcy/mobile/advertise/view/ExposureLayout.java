package com.zcy.mobile.advertise.view;

import android.content.Context;
import android.widget.FrameLayout;
import com.sun.jna.Callback;
import com.umeng.analytics.pro.f;
import defpackage.c31;
import defpackage.hf1;
import defpackage.js0;
import defpackage.pn1;
import defpackage.ut1;
import kotlin.b;

/* JADX INFO: loaded from: classes5.dex */
public final class ExposureLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ut1 f19883a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposureLayout(Context context) {
        super(context);
        pn1.f(context, f.X);
        this.f19883a = b.a(new c31<js0>() { // from class: com.zcy.mobile.advertise.view.ExposureLayout$mExposureHandler$2
            {
                super(0);
            }

            @Override // defpackage.c31
            public final js0 invoke() {
                return new js0(this.this$0);
            }
        });
    }

    private final js0 getMExposureHandler() {
        return (js0) this.f19883a.getValue();
    }

    public final void a() {
        getMExposureHandler().e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMExposureHandler().a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMExposureHandler().b();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        getMExposureHandler().c(z);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        getMExposureHandler().d(z);
    }

    public final void setExposureCallback(hf1 hf1Var) {
        pn1.f(hf1Var, Callback.METHOD_NAME);
        getMExposureHandler().f(hf1Var);
    }

    public final void setShowRatio(float f) {
        getMExposureHandler().g(f);
    }

    public final void setTimeLimit(int i) {
        getMExposureHandler().h(i);
    }
}
