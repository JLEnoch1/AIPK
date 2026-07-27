package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.m;
import com.google.android.exoplayer2.drm.n;
import defpackage.cq2;
import defpackage.iw;
import defpackage.m23;
import defpackage.mf;
import defpackage.o21;
import defpackage.or;
import defpackage.p54;
import defpackage.qx2;
import defpackage.yy1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(18)
public final class n implements m {
    public static final m.c d = new m.c() { // from class: t21
        @Override // com.google.android.exoplayer2.drm.m.c
        public final m a(UUID uuid) {
            return n.A(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f9410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f9411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9412c;

    @RequiresApi(31)
    private static class a {
        @DoNotInline
        public static boolean a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        @DoNotInline
        public static void b(MediaDrm mediaDrm, byte[] bArr, qx2 qx2Var) {
            LogSessionId logSessionIdA = qx2Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            ((MediaDrm.PlaybackComponent) mf.e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
        }
    }

    private n(UUID uuid) throws UnsupportedSchemeException {
        mf.e(uuid);
        mf.b(!or.f24913b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f9410a = uuid;
        MediaDrm mediaDrm = new MediaDrm(u(uuid));
        this.f9411b = mediaDrm;
        this.f9412c = 1;
        if (or.d.equals(uuid) && B()) {
            w(mediaDrm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m A(UUID uuid) {
        try {
            return C(uuid);
        } catch (UnsupportedDrmException unused) {
            yy1.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new k();
        }
    }

    private static boolean B() {
        return "ASUS_Z00AD".equals(p54.d);
    }

    public static n C(UUID uuid) throws UnsupportedDrmException {
        try {
            return new n(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new UnsupportedDrmException(1, e);
        } catch (Exception e2) {
            throw new UnsupportedDrmException(2, e2);
        }
    }

    private static byte[] p(byte[] bArr) {
        cq2 cq2Var = new cq2(bArr);
        int iS = cq2Var.s();
        short sU = cq2Var.u();
        short sU2 = cq2Var.u();
        if (sU != 1 || sU2 != 1) {
            yy1.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sU3 = cq2Var.u();
        Charset charset = iw.e;
        String strD = cq2Var.D(sU3, charset);
        if (strD.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strD.indexOf("</DATA>");
        if (iIndexOf == -1) {
            yy1.i("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strD.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strD.substring(iIndexOf);
        int i = iS + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.putShort(sU);
        byteBufferAllocate.putShort(sU2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private static String q(String str) {
        return "<LA_URL>https://x</LA_URL>".equals(str) ? "" : (p54.f25124a == 33 && "https://default.url".equals(str)) ? "" : str;
    }

    private static byte[] r(UUID uuid, byte[] bArr) {
        return or.f24914c.equals(uuid) ? com.google.android.exoplayer2.drm.a.a(bArr) : bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] s(java.util.UUID r3, byte[] r4) {
        /*
            java.util.UUID r0 = defpackage.or.e
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L18
            byte[] r1 = defpackage.m23.e(r4, r3)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r4 = r1
        L10:
            byte[] r4 = p(r4)
            byte[] r4 = defpackage.m23.a(r0, r4)
        L18:
            int r1 = defpackage.p54.f25124a
            r2 = 23
            if (r1 >= r2) goto L26
            java.util.UUID r1 = defpackage.or.d
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L58
        L26:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5f
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = defpackage.p54.f25126c
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5f
            java.lang.String r0 = defpackage.p54.d
            java.lang.String r1 = "AFTB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
        L58:
            byte[] r3 = defpackage.m23.e(r4, r3)
            if (r3 == 0) goto L5f
            return r3
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.n.s(java.util.UUID, byte[]):byte[]");
    }

    private static String t(UUID uuid, String str) {
        return (p54.f25124a < 26 && or.f24914c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    private static UUID u(UUID uuid) {
        return (p54.f25124a >= 27 || !or.f24914c.equals(uuid)) ? uuid : or.f24913b;
    }

    private static void w(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData y(UUID uuid, List<DrmInitData.SchemeData> list) {
        boolean z;
        if (!or.d.equals(uuid)) {
            return list.get(0);
        }
        if (p54.f25124a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = list.get(0);
            int length = 0;
            for (int i = 0; i < list.size(); i++) {
                DrmInitData.SchemeData schemeData2 = list.get(i);
                byte[] bArr = (byte[]) mf.e(schemeData2.e);
                if (!p54.c(schemeData2.d, schemeData.d) || !p54.c(schemeData2.f9386c, schemeData.f9386c) || !m23.c(bArr)) {
                    z = false;
                    break;
                }
                length += bArr.length;
            }
            z = true;
            if (z) {
                byte[] bArr2 = new byte[length];
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    byte[] bArr3 = (byte[]) mf.e(list.get(i3).e);
                    int length2 = bArr3.length;
                    System.arraycopy(bArr3, 0, bArr2, i2, length2);
                    i2 += length2;
                }
                return schemeData.b(bArr2);
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            DrmInitData.SchemeData schemeData3 = list.get(i4);
            int iG = m23.g((byte[]) mf.e(schemeData3.e));
            int i5 = p54.f25124a;
            if (i5 < 23 && iG == 0) {
                return schemeData3;
            }
            if (i5 >= 23 && iG == 1) {
                return schemeData3;
            }
        }
        return list.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(m.b bVar, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        bVar.a(this, bArr, i, i2, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public Map<String, String> a(byte[] bArr) {
        return this.f9411b.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public m.d b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f9411b.getProvisionRequest();
        return new m.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.m
    public byte[] c() throws MediaDrmException {
        return this.f9411b.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.m
    public void d(byte[] bArr, byte[] bArr2) {
        this.f9411b.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public void e(@Nullable final m.b bVar) {
        this.f9411b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: u21
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                this.f26699a.z(bVar, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.m
    public void f(byte[] bArr) throws DeniedByServerException {
        this.f9411b.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public int g() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.drm.m
    public void h(byte[] bArr, qx2 qx2Var) {
        if (p54.f25124a >= 31) {
            try {
                a.b(this.f9411b, bArr, qx2Var);
            } catch (UnsupportedOperationException unused) {
                yy1.i("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.m
    public boolean j(byte[] bArr, String str) {
        if (p54.f25124a >= 31) {
            return a.a(this.f9411b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f9410a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.drm.m
    public void k(byte[] bArr) {
        this.f9411b.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.m
    @Nullable
    public byte[] l(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (or.f24914c.equals(this.f9410a)) {
            bArr2 = com.google.android.exoplayer2.drm.a.b(bArr2);
        }
        return this.f9411b.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.m
    @SuppressLint({"WrongConstant"})
    public m.a m(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i, @Nullable HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataY;
        byte[] bArrS;
        String strT;
        if (list != null) {
            schemeDataY = y(this.f9410a, list);
            bArrS = s(this.f9410a, (byte[]) mf.e(schemeDataY.e));
            strT = t(this.f9410a, schemeDataY.d);
        } else {
            schemeDataY = null;
            bArrS = null;
            strT = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f9411b.getKeyRequest(bArr, bArrS, strT, i, map);
        byte[] bArrR = r(this.f9410a, keyRequest.getData());
        String strQ = q(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strQ) && schemeDataY != null && !TextUtils.isEmpty(schemeDataY.f9386c)) {
            strQ = schemeDataY.f9386c;
        }
        return new m.a(bArrR, strQ, p54.f25124a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public synchronized void release() {
        int i = this.f9412c - 1;
        this.f9412c = i;
        if (i == 0) {
            this.f9411b.release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.m
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public o21 i(byte[] bArr) throws MediaCryptoException {
        return new o21(u(this.f9410a), bArr, p54.f25124a < 21 && or.d.equals(this.f9410a) && "L3".equals(x("securityLevel")));
    }

    public String x(String str) {
        return this.f9411b.getPropertyString(str);
    }
}
