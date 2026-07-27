package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import defpackage.om;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final om f11843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f11844b;

    j(om omVar) {
        this.f11843a = omVar;
        this.f11844b = new r(omVar);
    }

    public static j a(om omVar) {
        if (omVar.c(1)) {
            return new g(omVar);
        }
        if (!omVar.c(2)) {
            return new k(omVar);
        }
        int iG = r.g(omVar, 1, 4);
        if (iG == 4) {
            return new a(omVar);
        }
        if (iG == 5) {
            return new b(omVar);
        }
        int iG2 = r.g(omVar, 1, 5);
        if (iG2 == 12) {
            return new c(omVar);
        }
        if (iG2 == 13) {
            return new d(omVar);
        }
        switch (r.g(omVar, 1, 7)) {
            case 56:
                return new e(omVar, "310", AgooConstants.ACK_BODY_NULL);
            case 57:
                return new e(omVar, "320", AgooConstants.ACK_BODY_NULL);
            case 58:
                return new e(omVar, "310", AgooConstants.ACK_FLAG_NULL);
            case 59:
                return new e(omVar, "320", AgooConstants.ACK_FLAG_NULL);
            case 60:
                return new e(omVar, "310", AgooConstants.ACK_PACK_ERROR);
            case 61:
                return new e(omVar, "320", AgooConstants.ACK_PACK_ERROR);
            case 62:
                return new e(omVar, "310", "17");
            case 63:
                return new e(omVar, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: " + omVar);
        }
    }

    protected final r b() {
        return this.f11844b;
    }

    protected final om c() {
        return this.f11843a;
    }

    public abstract String d() throws NotFoundException, FormatException;
}
