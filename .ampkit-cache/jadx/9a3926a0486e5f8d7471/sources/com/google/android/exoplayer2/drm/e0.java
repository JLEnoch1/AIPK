package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.drm.z;
import com.google.android.exoplayer2.util.s0;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import q2.a0;
import q2.o;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.b f3759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f3762d = new HashMap();

    public e0(String str, boolean z5, a0.b bVar) {
        this.f3759a = bVar;
        this.f3760b = str;
        this.f3761c = z5;
    }

    private static byte[] c(a0.b bVar, String str, byte[] bArr, Map map) throws h0 {
        q2.g0 g0Var = new q2.g0(bVar.a());
        q2.o oVarA = new o.b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i6 = 0;
        q2.o oVarA2 = oVarA;
        while (true) {
            try {
                q2.n nVar = new q2.n(g0Var, oVarA2);
                try {
                    return s0.Q0(nVar);
                } catch (a0.e e6) {
                    String strD = d(e6, i6);
                    if (strD == null) {
                        throw e6;
                    }
                    i6++;
                    oVarA2 = oVarA2.a().j(strD).a();
                } finally {
                    s0.n(nVar);
                }
            } catch (Exception e7) {
                throw new h0(oVarA, (Uri) com.google.android.exoplayer2.util.a.e(g0Var.r()), g0Var.f(), g0Var.q(), e7);
            }
        }
    }

    private static String d(a0.e eVar, int i6) {
        Map<String, List<String>> map;
        List<String> list;
        int i7 = eVar.responseCode;
        if (!((i7 == 307 || i7 == 308) && i6 < 5) || (map = eVar.headerFields) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // com.google.android.exoplayer2.drm.g0
    public byte[] a(UUID uuid, z.a aVar) {
        String strB = aVar.b();
        if (this.f3761c || TextUtils.isEmpty(strB)) {
            strB = this.f3760b;
        }
        HashMap map = new HashMap();
        UUID uuid2 = com.google.android.exoplayer2.p.f4080e;
        map.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : com.google.android.exoplayer2.p.f4078c.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f3762d) {
            map.putAll(this.f3762d);
        }
        return c(this.f3759a, strB, aVar.a(), map);
    }

    @Override // com.google.android.exoplayer2.drm.g0
    public byte[] b(UUID uuid, z.d dVar) {
        String strB = dVar.b();
        String strE = s0.E(dVar.a());
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 15 + String.valueOf(strE).length());
        sb.append(strB);
        sb.append("&signedRequest=");
        sb.append(strE);
        return c(this.f3759a, sb.toString(), null, Collections.emptyMap());
    }

    public void e(String str, String str2) {
        com.google.android.exoplayer2.util.a.e(str);
        com.google.android.exoplayer2.util.a.e(str2);
        synchronized (this.f3762d) {
            this.f3762d.put(str, str2);
        }
    }
}
