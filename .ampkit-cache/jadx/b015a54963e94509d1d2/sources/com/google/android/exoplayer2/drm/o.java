package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.m;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.a;
import com.google.common.collect.ImmutableMap;
import defpackage.mf;
import defpackage.mp3;
import defpackage.or;
import defpackage.p54;
import defpackage.x70;
import defpackage.z70;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x70.a f9413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f9414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9415c;
    private final Map<String, String> d;

    public o(@Nullable String str, boolean z, x70.a aVar) {
        mf.a((z && TextUtils.isEmpty(str)) ? false : true);
        this.f9413a = aVar;
        this.f9414b = str;
        this.f9415c = z;
        this.d = new HashMap();
    }

    private static byte[] c(x70.a aVar, String str, @Nullable byte[] bArr, Map<String, String> map) throws MediaDrmCallbackException {
        mp3 mp3Var = new mp3(aVar.a());
        com.google.android.exoplayer2.upstream.a aVarA = new a.b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i = 0;
        com.google.android.exoplayer2.upstream.a aVarA2 = aVarA;
        while (true) {
            try {
                z70 z70Var = new z70(mp3Var, aVarA2);
                try {
                    return p54.c1(z70Var);
                } catch (HttpDataSource$InvalidResponseCodeException e) {
                    String strD = d(e, i);
                    if (strD == null) {
                        throw e;
                    }
                    i++;
                    aVarA2 = aVarA2.a().j(strD).a();
                } finally {
                    p54.n(z70Var);
                }
            } catch (Exception e2) {
                throw new MediaDrmCallbackException(aVarA, (Uri) mf.e(mp3Var.p()), mp3Var.d(), mp3Var.h(), e2);
            }
        }
    }

    @Nullable
    private static String d(HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException, int i) {
        Map<String, List<String>> map;
        List<String> list;
        int i2 = httpDataSource$InvalidResponseCodeException.responseCode;
        if (!((i2 == 307 || i2 == 308) && i < 5) || (map = httpDataSource$InvalidResponseCodeException.headerFields) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // com.google.android.exoplayer2.drm.p
    public byte[] a(UUID uuid, m.d dVar) throws MediaDrmCallbackException {
        return c(this.f9413a, dVar.b() + "&signedRequest=" + p54.D(dVar.a()), null, Collections.emptyMap());
    }

    @Override // com.google.android.exoplayer2.drm.p
    public byte[] b(UUID uuid, m.a aVar) throws MediaDrmCallbackException {
        String strB = aVar.b();
        if (this.f9415c || TextUtils.isEmpty(strB)) {
            strB = this.f9414b;
        }
        if (TextUtils.isEmpty(strB)) {
            throw new MediaDrmCallbackException(new a.b().i(Uri.EMPTY).a(), Uri.EMPTY, ImmutableMap.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = or.e;
        map.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : or.f24914c.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.d) {
            map.putAll(this.d);
        }
        return c(this.f9413a, strB, aVar.a(), map);
    }

    public void e(String str, String str2) {
        mf.e(str);
        mf.e(str2);
        synchronized (this.d) {
            this.d.put(str, str2);
        }
    }
}
