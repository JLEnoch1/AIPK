package com.mob.commons.cc;

import android.database.ContentObserver;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class k extends ContentObserver implements t<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f13387a;

    public k() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        if (this.f13387a != null) {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            arrayList.add(Boolean.valueOf(z));
            this.f13387a.a("onChange", arrayList);
        }
    }

    public void a(m mVar) {
        this.f13387a = mVar;
    }

    @Override // com.mob.commons.cc.t
    public boolean a(k kVar, Class<k> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof m)) {
            return false;
        }
        kVar.a((m) obj);
        return true;
    }
}
