package com.google.android.exoplayer2.drm;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.z0;
import com.google.common.primitives.Ints;
import defpackage.ef0;
import defpackage.km0;
import defpackage.mf;
import defpackage.p54;
import defpackage.r34;
import defpackage.x70;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements km0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9393a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    private z0.f f9394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    private i f9395c;

    @Nullable
    private x70.a d;

    @Nullable
    private String e;

    @RequiresApi(18)
    private i b(z0.f fVar) {
        x70.a aVarE = this.d;
        if (aVarE == null) {
            aVarE = new ef0.b().e(this.e);
        }
        Uri uri = fVar.f10285c;
        o oVar = new o(uri == null ? null : uri.toString(), fVar.h, aVarE);
        r34<Map.Entry<String, String>> it = fVar.e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            oVar.e(next.getKey(), next.getValue());
        }
        DefaultDrmSessionManager defaultDrmSessionManagerA = new DefaultDrmSessionManager.b().e(fVar.f10283a, n.d).b(fVar.f).c(fVar.g).d(Ints.n(fVar.j)).a(oVar);
        defaultDrmSessionManagerA.E(0, fVar.c());
        return defaultDrmSessionManagerA;
    }

    @Override // defpackage.km0
    public i a(z0 z0Var) {
        i iVar;
        mf.e(z0Var.f10272b);
        z0.f fVar = z0Var.f10272b.f10297c;
        if (fVar == null || p54.f25124a < 18) {
            return i.f9401a;
        }
        synchronized (this.f9393a) {
            if (!p54.c(fVar, this.f9394b)) {
                this.f9394b = fVar;
                this.f9395c = b(fVar);
            }
            iVar = (i) mf.e(this.f9395c);
        }
        return iVar;
    }
}
