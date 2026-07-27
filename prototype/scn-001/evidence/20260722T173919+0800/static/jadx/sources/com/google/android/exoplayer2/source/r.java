package com.google.android.exoplayer2.source;

import android.net.Uri;
import defpackage.my2;
import defpackage.ps0;
import defpackage.qx2;
import defpackage.t70;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface r {

    public interface a {
        r a(qx2 qx2Var);
    }

    void a(long j, long j2);

    void b();

    void c(t70 t70Var, Uri uri, Map<String, List<String>> map, long j, long j2, ps0 ps0Var) throws IOException;

    long d();

    int e(my2 my2Var) throws IOException;

    void release();
}
