package com.beizi.ad.internal.view;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f6913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f6914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6915c;
    private com.beizi.ad.internal.d.b d;

    d(c cVar, Long l, boolean z, com.beizi.ad.internal.d.b bVar) {
        this.f6913a = l.longValue();
        this.f6914b = cVar;
        this.f6915c = z;
        this.d = bVar;
    }

    @Override // com.beizi.ad.internal.view.e
    public long a() {
        return this.f6913a;
    }

    @Override // com.beizi.ad.internal.view.e
    public boolean b() {
        return this.f6915c;
    }

    @Override // com.beizi.ad.internal.view.e
    public com.beizi.ad.internal.d.b c() {
        return this.d;
    }

    @Override // com.beizi.ad.internal.view.e
    public View d() {
        c cVar = this.f6914b;
        if (cVar == null) {
            return null;
        }
        return cVar.getView();
    }
}
