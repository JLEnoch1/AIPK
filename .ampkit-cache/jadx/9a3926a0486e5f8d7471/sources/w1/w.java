package w1;

import android.net.Uri;
import com.google.android.exoplayer2.drm.i;
import com.google.android.exoplayer2.w0;
import java.util.Map;
import q2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a0.b f14490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14491b;

    public com.google.android.exoplayer2.drm.v a(com.google.android.exoplayer2.w0 w0Var) {
        com.google.android.exoplayer2.util.a.e(w0Var.f4830b);
        w0.d dVar = w0Var.f4830b.f4870c;
        if (dVar == null || dVar.f4861b == null || com.google.android.exoplayer2.util.s0.f4801a < 18) {
            return com.google.android.exoplayer2.drm.u.c();
        }
        a0.b vVar = this.f14490a;
        if (vVar == null) {
            String str = this.f14491b;
            if (str == null) {
                str = com.google.android.exoplayer2.r0.f4160a;
            }
            vVar = new q2.v(str);
        }
        com.google.android.exoplayer2.drm.e0 e0Var = new com.google.android.exoplayer2.drm.e0(((Uri) com.google.android.exoplayer2.util.s0.j(dVar.f4861b)).toString(), dVar.f4865f, vVar);
        for (Map.Entry entry : dVar.f4862c.entrySet()) {
            e0Var.e((String) entry.getKey(), (String) entry.getValue());
        }
        com.google.android.exoplayer2.drm.i iVarA = new i.b().e(dVar.f4860a, com.google.android.exoplayer2.drm.d0.f3754d).b(dVar.f4863d).c(dVar.f4864e).d(com.google.common.primitives.b.h(dVar.f4866g)).a(e0Var);
        iVarA.u(0, dVar.a());
        return iVarA;
    }
}
