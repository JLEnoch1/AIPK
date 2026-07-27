package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.b0;
import defpackage.bs0;
import defpackage.nb3;
import defpackage.td3;
import defpackage.zy3;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface n extends b0 {

    public interface a extends b0.a<n> {
        void k(n nVar);
    }

    @Override // com.google.android.exoplayer2.source.b0
    boolean b();

    @Override // com.google.android.exoplayer2.source.b0
    long c();

    long d(long j, td3 td3Var);

    @Override // com.google.android.exoplayer2.source.b0
    boolean e(long j);

    @Override // com.google.android.exoplayer2.source.b0
    long g();

    @Override // com.google.android.exoplayer2.source.b0
    void h(long j);

    long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j);

    long l(long j);

    long m();

    void n(a aVar, long j);

    void r() throws IOException;

    zy3 t();

    void u(long j, boolean z);
}
