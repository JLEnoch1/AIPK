package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import defpackage.o70;
import defpackage.vq1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    @NonNull
    public static i a(@NonNull List<k> list) {
        return new d(list);
    }

    @NonNull
    public static o70 b() {
        return new vq1().g(b.f9204a).h(true).f();
    }

    @NonNull
    public abstract List<k> c();
}
