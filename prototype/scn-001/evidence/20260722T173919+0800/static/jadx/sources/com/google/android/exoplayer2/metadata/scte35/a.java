package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;
import defpackage.bq2;
import defpackage.cq2;
import defpackage.fa2;
import defpackage.wl3;
import defpackage.wx3;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends wl3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f9632a = new cq2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bq2 f9633b = new bq2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private wx3 f9634c;

    @Override // defpackage.wl3
    protected Metadata b(fa2 fa2Var, ByteBuffer byteBuffer) {
        wx3 wx3Var = this.f9634c;
        if (wx3Var == null || fa2Var.i != wx3Var.e()) {
            wx3 wx3Var2 = new wx3(fa2Var.e);
            this.f9634c = wx3Var2;
            wx3Var2.a(fa2Var.e - fa2Var.i);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f9632a.Q(bArrArray, iLimit);
        this.f9633b.o(bArrArray, iLimit);
        this.f9633b.r(39);
        long jH = (((long) this.f9633b.h(1)) << 32) | ((long) this.f9633b.h(32));
        this.f9633b.r(20);
        int iH = this.f9633b.h(12);
        int iH2 = this.f9633b.h(8);
        this.f9632a.T(14);
        Metadata.Entry entryA = iH2 != 0 ? iH2 != 255 ? iH2 != 4 ? iH2 != 5 ? iH2 != 6 ? null : TimeSignalCommand.a(this.f9632a, jH, this.f9634c) : SpliceInsertCommand.a(this.f9632a, jH, this.f9634c) : SpliceScheduleCommand.a(this.f9632a) : PrivateCommand.a(this.f9632a, iH, jH) : new SpliceNullCommand();
        return entryA == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entryA);
    }
}
