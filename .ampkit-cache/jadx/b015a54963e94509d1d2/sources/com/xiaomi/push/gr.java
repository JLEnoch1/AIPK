package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.al;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
final class gr extends al.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19543a;

    gr(Context context) {
        this.f19543a = context;
    }

    @Override // com.xiaomi.push.al.b
    public void b() {
        ArrayList arrayList;
        synchronized (gq.f586a) {
            arrayList = new ArrayList(gq.f588a);
            gq.f588a.clear();
        }
        gq.b(this.f19543a, arrayList);
    }
}
