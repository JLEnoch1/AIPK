package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.e31;
import defpackage.pn1;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class bt implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8652a = new a(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f8653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bb f8654c;
    private final bu d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }

        public final bt a(bv bvVar, ax axVar) {
            pn1.f(bvVar, "hprofSourceProvider");
            pn1.f(axVar, "hprofHeader");
            return new bt(bvVar.b(), axVar, (byte) 0);
        }
    }

    private bt(bu buVar, ax axVar) {
        this.d = buVar;
        l lVar = new l();
        this.f8653b = lVar;
        this.f8654c = new bb(axVar, lVar);
    }

    public final <T> T a(long j, long j2, e31<? super bb, ? extends T> e31Var) throws IOException {
        long j3 = j2;
        pn1.f(e31Var, "withRecordReader");
        if (!(j3 > 0)) {
            throw new IllegalArgumentException(("recordSize " + j3 + " must be > 0").toString());
        }
        long j4 = j;
        while (j3 > 0) {
            long jA = this.d.a(this.f8653b, j4, j3);
            if (!(jA > 0)) {
                throw new IllegalStateException(("Requested " + j3 + " bytes after reading " + (j4 - j) + ", got 0 bytes instead.").toString());
            }
            j4 += jA;
            j3 -= jA;
        }
        T tInvoke = e31Var.invoke(this.f8654c);
        if (this.f8653b.a() == 0) {
            return tInvoke;
        }
        throw new IllegalStateException(("Buffer not fully consumed: " + this.f8653b.a() + " bytes left").toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d.close();
    }

    public /* synthetic */ bt(bu buVar, ax axVar, byte b2) {
        this(buVar, axVar);
    }
}
