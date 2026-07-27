package com.baidu.liantian.l;

import android.database.ContentObserver;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f3997a;

    public a(c cVar) {
        super(null);
        this.f3997a = cVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        c cVar = this.f3997a;
        if (cVar != null) {
            cVar.f4000b = cVar.f3999a.a();
        }
    }
}
