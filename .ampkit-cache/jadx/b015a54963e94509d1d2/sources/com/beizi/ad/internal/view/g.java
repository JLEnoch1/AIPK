package com.beizi.ad.internal.view;

import android.graphics.Canvas;
import com.beizi.ad.internal.view.f;

/* JADX INFO: loaded from: classes2.dex */
class g extends AdWebView {
    f d;

    g(AdViewImpl adViewImpl, f fVar) {
        super(adViewImpl);
        this.f6850b = f.f6916a[f.b.STARTING_EXPANDED.ordinal()];
        this.d = fVar;
    }

    @Override // com.beizi.ad.internal.view.AdWebView
    void e() {
        super.e();
        this.d.a();
    }

    @Override // com.beizi.ad.internal.view.AdWebView, android.webkit.WebView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }
}
