package com.beizi.ad.internal.d;

import android.view.View;
import com.beizi.ad.internal.h.u;

/* JADX INFO: loaded from: classes2.dex */
public class e implements com.beizi.ad.internal.view.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f6470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f6471b;

    e(b bVar) {
        this.f6471b = bVar;
    }

    void a(View view) {
        this.f6470a = view;
    }

    @Override // com.beizi.ad.internal.view.c
    public void destroy() {
        this.f6471b.b();
        u.a(this.f6470a);
    }

    @Override // com.beizi.ad.internal.view.c
    public boolean failed() {
        return this.f6471b.g;
    }

    @Override // com.beizi.ad.internal.view.c
    public int getCreativeHeight() {
        View view = this.f6470a;
        if (view != null) {
            return view.getHeight();
        }
        return -1;
    }

    @Override // com.beizi.ad.internal.view.c
    public int getCreativeWidth() {
        View view = this.f6470a;
        if (view != null) {
            return view.getWidth();
        }
        return -1;
    }

    @Override // com.beizi.ad.internal.view.c
    public int getRefreshInterval() {
        return 0;
    }

    @Override // com.beizi.ad.internal.view.c
    public View getView() {
        return this.f6470a;
    }

    @Override // com.beizi.ad.internal.view.c
    public void onDestroy() {
        this.f6471b.i();
        destroy();
    }

    @Override // com.beizi.ad.internal.view.c
    public void onPause() {
        this.f6471b.j();
    }

    @Override // com.beizi.ad.internal.view.c
    public void onResume() {
        this.f6471b.k();
    }

    @Override // com.beizi.ad.internal.view.c
    public void visible() {
    }

    public b a() {
        return this.f6471b;
    }
}
