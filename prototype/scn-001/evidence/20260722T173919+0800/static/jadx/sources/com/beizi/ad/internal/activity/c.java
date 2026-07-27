package com.beizi.ad.internal.activity;

import android.app.Activity;
import android.content.MutableContextWrapper;
import android.webkit.WebView;
import com.beizi.ad.AdActivity;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.internal.view.AdViewImpl;
import com.beizi.ad.internal.view.AdWebView;
import com.beizi.ad.internal.view.f;

/* JADX INFO: loaded from: classes2.dex */
public class c implements AdActivity.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f6416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AdWebView f6417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f6418c = null;

    public c(Activity activity) {
        this.f6416a = activity;
    }

    @Override // com.beizi.ad.AdActivity.a
    public void a() {
        if (AdViewImpl.getMRAIDFullscreenContainer() == null || AdViewImpl.getMRAIDFullscreenImplementation() == null) {
            this.f6416a.finish();
            return;
        }
        u.a(AdViewImpl.getMRAIDFullscreenContainer());
        this.f6416a.setContentView(AdViewImpl.getMRAIDFullscreenContainer());
        if (AdViewImpl.getMRAIDFullscreenContainer().getChildAt(0) instanceof AdWebView) {
            this.f6417b = (AdWebView) AdViewImpl.getMRAIDFullscreenContainer().getChildAt(0);
        }
        if (this.f6417b.getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) this.f6417b.getContext()).setBaseContext(this.f6416a);
        }
        f mRAIDFullscreenImplementation = AdViewImpl.getMRAIDFullscreenImplementation();
        this.f6418c = mRAIDFullscreenImplementation;
        mRAIDFullscreenImplementation.a(this.f6416a);
        if (AdViewImpl.getMRAIDFullscreenListener() != null) {
            AdViewImpl.getMRAIDFullscreenListener().a();
        }
    }

    @Override // com.beizi.ad.AdActivity.a
    public void b() {
        f fVar = this.f6418c;
        if (fVar != null) {
            fVar.a((Activity) null);
            this.f6418c.a();
        }
        this.f6418c = null;
    }

    @Override // com.beizi.ad.AdActivity.a
    public void c() {
    }

    @Override // com.beizi.ad.AdActivity.a
    public void d() {
    }

    @Override // com.beizi.ad.AdActivity.a
    public void e() {
    }

    @Override // com.beizi.ad.AdActivity.a
    public WebView f() {
        return this.f6417b;
    }
}
