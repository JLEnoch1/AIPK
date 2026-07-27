package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.hw;
import defpackage.k14;
import defpackage.lr4;
import defpackage.pn1;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class ax {
    public static final a d = new a(0 == true ? 1 : 0);
    private static final Map<String, bd> f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f8535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bd f8536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8537c;
    private final long e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }

        public final ax a(n nVar) throws IOException {
            pn1.f(nVar, "source");
            if (!(!nVar.b())) {
                throw new IllegalArgumentException("Source has no available bytes");
            }
            String strA = nVar.a(nVar.a((byte) 0));
            bd bdVar = (bd) ax.f.get(strA);
            if (bdVar != null) {
                nVar.c(1L);
                return new ax(nVar.f(), bdVar, nVar.e());
            }
            throw new IllegalStateException(("Unsupported Hprof version [" + strA + "] not in supported list " + ax.f.keySet()).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        bd[] bdVarArrValues = bd.values();
        ArrayList arrayList = new ArrayList(bdVarArrValues.length);
        for (bd bdVar : bdVarArrValues) {
            arrayList.add(k14.a(bdVar.e, bdVar));
        }
        f = b0.r(arrayList);
    }

    public ax() {
        this(0L, null, 0, 7);
    }

    public ax(long j, bd bdVar, int i) {
        pn1.f(bdVar, "version");
        this.e = j;
        this.f8536b = bdVar;
        this.f8537c = i;
        String str = bdVar.e;
        Charset charset = hw.f22010b;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str.getBytes(charset);
        pn1.e(bytes, "(this as java.lang.String).getBytes(charset)");
        this.f8535a = bytes.length + 1 + 4 + 8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax)) {
            return false;
        }
        ax axVar = (ax) obj;
        return this.e == axVar.e && pn1.a(this.f8536b, axVar.f8536b) && this.f8537c == axVar.f8537c;
    }

    public int hashCode() {
        int iA = lr4.a(this.e) * 31;
        bd bdVar = this.f8536b;
        return ((iA + (bdVar != null ? bdVar.hashCode() : 0)) * 31) + this.f8537c;
    }

    public String toString() {
        return "HprofHeader(heapDumpTimestamp=" + this.e + ", version=" + this.f8536b + ", identifierByteSize=" + this.f8537c + ")";
    }

    public /* synthetic */ ax(long j, bd bdVar, int i, int i2) {
        this((i2 & 1) != 0 ? System.currentTimeMillis() : j, (i2 & 2) != 0 ? bd.ANDROID : bdVar, (i2 & 4) != 0 ? 4 : i);
    }
}
