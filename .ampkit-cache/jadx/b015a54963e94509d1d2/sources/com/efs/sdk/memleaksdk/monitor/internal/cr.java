package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.av;
import defpackage.pn1;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes3.dex */
public final class cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final au f8758a;

    public cr(au auVar) {
        pn1.f(auVar, "graph");
        this.f8758a = auVar;
    }

    public final int a(long j) {
        aw awVar;
        av avVarA = this.f8758a.a(j);
        Long lValueOf = null;
        if (avVarA instanceof av.c) {
            av.c cVar = (av.c) avVarA;
            if (!pn1.a(cVar.h(), "java.lang.String")) {
                return cVar.i().g();
            }
            at atVarB = cVar.b("java.lang.String", "value");
            if (atVarB != null && (awVar = atVarB.f8516c) != null) {
                lValueOf = awVar.d();
            }
            return cVar.i().g() + (lValueOf != null ? a(lValueOf.longValue()) : 0);
        }
        if (!(avVarA instanceof av.d)) {
            if (avVarA instanceof av.e) {
                return ((av.e) avVarA).f();
            }
            if (avVarA instanceof av.b) {
                return avVarA.c();
            }
            throw new NoWhenBranchMatchedException();
        }
        av.d dVar = (av.d) avVarA;
        if (!cp.a(dVar)) {
            return dVar.g();
        }
        long[] jArr = dVar.b().f8566a;
        int length = jArr.length * this.f8758a.a();
        int length2 = jArr.length;
        int i = 0;
        while (true) {
            if (i >= length2) {
                break;
            }
            long j2 = jArr[i];
            if (j2 != 0) {
                lValueOf = Long.valueOf(j2);
                break;
            }
            i++;
        }
        if (lValueOf == null) {
            return length;
        }
        int iA = a(lValueOf.longValue());
        int i2 = 0;
        for (long j3 : jArr) {
            if (j3 != 0) {
                i2++;
            }
        }
        return length + (iA * i2);
    }
}
