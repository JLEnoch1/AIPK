package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.text.TextUtils;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.drm.z;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z.c f3754d = new z.c() { // from class: com.google.android.exoplayer2.drm.b0
        @Override // com.google.android.exoplayer2.drm.z.c
        public final z a(UUID uuid) {
            return d0.y(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f3755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f3756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3757c;

    private d0(UUID uuid) {
        com.google.android.exoplayer2.util.a.e(uuid);
        com.google.android.exoplayer2.util.a.b(!com.google.android.exoplayer2.p.f4077b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f3755a = uuid;
        MediaDrm mediaDrm = new MediaDrm(s(uuid));
        this.f3756b = mediaDrm;
        this.f3757c = 1;
        if (com.google.android.exoplayer2.p.f4079d.equals(uuid) && z()) {
            u(mediaDrm);
        }
    }

    public static d0 A(UUID uuid) throws i0 {
        try {
            return new d0(uuid);
        } catch (UnsupportedSchemeException e6) {
            throw new i0(1, e6);
        } catch (Exception e7) {
            throw new i0(2, e7);
        }
    }

    private static byte[] o(byte[] bArr) {
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(bArr);
        int iN = yVar.n();
        short sP = yVar.p();
        short sP2 = yVar.p();
        if (sP != 1 || sP2 != 1) {
            com.google.android.exoplayer2.util.n.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sP3 = yVar.p();
        Charset charset = com.google.common.base.b.f5715e;
        String strY = yVar.y(sP3, charset);
        if (strY.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strY.indexOf("</DATA>");
        if (iIndexOf == -1) {
            com.google.android.exoplayer2.util.n.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String strSubstring = strY.substring(0, iIndexOf);
        String strSubstring2 = strY.substring(iIndexOf);
        StringBuilder sb = new StringBuilder(String.valueOf(strSubstring).length() + 26 + String.valueOf(strSubstring2).length());
        sb.append(strSubstring);
        sb.append("<LA_URL>https://x</LA_URL>");
        sb.append(strSubstring2);
        String string = sb.toString();
        int i6 = iN + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i6);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i6);
        byteBufferAllocate.putShort(sP);
        byteBufferAllocate.putShort(sP2);
        byteBufferAllocate.putShort((short) (string.length() * 2));
        byteBufferAllocate.put(string.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private static byte[] p(UUID uuid, byte[] bArr) {
        return com.google.android.exoplayer2.p.f4078c.equals(uuid) ? a.a(bArr) : bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] q(UUID uuid, byte[] bArr) {
        UUID uuid2 = com.google.android.exoplayer2.p.f4080e;
        if (uuid2.equals(uuid)) {
            byte[] bArrE = i1.m.e(bArr, uuid);
            if (bArrE != null) {
                bArr = bArrE;
            }
            bArr = i1.m.a(uuid2, o(bArr));
        }
        if (s0.f4801a >= 23 || !com.google.android.exoplayer2.p.f4079d.equals(uuid)) {
            if (uuid2.equals(uuid) && "Amazon".equals(s0.f4803c)) {
                String str = s0.f4804d;
                if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                    byte[] bArrE2 = i1.m.e(bArr, uuid);
                    if (bArrE2 != null) {
                        return bArrE2;
                    }
                }
            }
        }
        return bArr;
    }

    private static String r(UUID uuid, String str) {
        return (s0.f4801a < 26 && com.google.android.exoplayer2.p.f4078c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    private static UUID s(UUID uuid) {
        return (s0.f4801a >= 27 || !com.google.android.exoplayer2.p.f4078c.equals(uuid)) ? uuid : com.google.android.exoplayer2.p.f4077b;
    }

    private static void u(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static k.b w(UUID uuid, List list) {
        boolean z5;
        if (com.google.android.exoplayer2.p.f4079d.equals(uuid)) {
            if (s0.f4801a >= 28 && list.size() > 1) {
                k.b bVar = (k.b) list.get(0);
                int length = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    k.b bVar2 = (k.b) list.get(i6);
                    byte[] bArr = (byte[]) com.google.android.exoplayer2.util.a.e(bVar2.f3837e);
                    if (!s0.c(bVar2.f3836d, bVar.f3836d) || !s0.c(bVar2.f3835c, bVar.f3835c) || !i1.m.c(bArr)) {
                        z5 = false;
                        break;
                    }
                    length += bArr.length;
                }
                z5 = true;
                if (z5) {
                    byte[] bArr2 = new byte[length];
                    int i7 = 0;
                    for (int i8 = 0; i8 < list.size(); i8++) {
                        byte[] bArr3 = (byte[]) com.google.android.exoplayer2.util.a.e(((k.b) list.get(i8)).f3837e);
                        int length2 = bArr3.length;
                        System.arraycopy(bArr3, 0, bArr2, i7, length2);
                        i7 += length2;
                    }
                    return bVar.f(bArr2);
                }
            }
            for (int i9 = 0; i9 < list.size(); i9++) {
                k.b bVar3 = (k.b) list.get(i9);
                int iG = i1.m.g((byte[]) com.google.android.exoplayer2.util.a.e(bVar3.f3837e));
                int i10 = s0.f4801a;
                if (i10 < 23 && iG == 0) {
                    return bVar3;
                }
                if (i10 >= 23 && iG == 1) {
                    return bVar3;
                }
            }
        }
        return (k.b) list.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(z.b bVar, MediaDrm mediaDrm, byte[] bArr, int i6, int i7, byte[] bArr2) {
        bVar.a(this, bArr, i6, i7, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ z y(UUID uuid) {
        try {
            return A(uuid);
        } catch (i0 unused) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 53);
            sb.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb.append(strValueOf);
            sb.append(".");
            com.google.android.exoplayer2.util.n.c("FrameworkMediaDrm", sb.toString());
            return new w();
        }
    }

    private static boolean z() {
        return "ASUS_Z00AD".equals(s0.f4804d);
    }

    @Override // com.google.android.exoplayer2.drm.z
    public synchronized void a() {
        int i6 = this.f3757c - 1;
        this.f3757c = i6;
        if (i6 == 0) {
            this.f3756b.release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.z
    public Class b() {
        return a0.class;
    }

    @Override // com.google.android.exoplayer2.drm.z
    public void c(byte[] bArr, byte[] bArr2) {
        this.f3756b.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.z
    public Map d(byte[] bArr) {
        return this.f3756b.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.z
    public void e(byte[] bArr) {
        this.f3756b.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.z
    public void f(final z.b bVar) {
        this.f3756b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: com.google.android.exoplayer2.drm.c0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i6, int i7, byte[] bArr2) {
                this.f3752a.x(bVar, mediaDrm, bArr, i6, i7, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.z
    public byte[] g(byte[] bArr, byte[] bArr2) {
        if (com.google.android.exoplayer2.p.f4078c.equals(this.f3755a)) {
            bArr2 = a.b(bArr2);
        }
        return this.f3756b.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.z
    public z.d i() {
        MediaDrm.ProvisionRequest provisionRequest = this.f3756b.getProvisionRequest();
        return new z.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.z
    public void j(byte[] bArr) throws DeniedByServerException {
        this.f3756b.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.z
    public z.a k(byte[] bArr, List list, int i6, HashMap map) throws NotProvisionedException {
        k.b bVarW;
        byte[] bArrQ;
        String strR;
        if (list != null) {
            bVarW = w(this.f3755a, list);
            bArrQ = q(this.f3755a, (byte[]) com.google.android.exoplayer2.util.a.e(bVarW.f3837e));
            strR = r(this.f3755a, bVarW.f3836d);
        } else {
            bVarW = null;
            bArrQ = null;
            strR = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f3756b.getKeyRequest(bArr, bArrQ, strR, i6, map);
        byte[] bArrP = p(this.f3755a, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        if (TextUtils.isEmpty(defaultUrl) && bVarW != null && !TextUtils.isEmpty(bVarW.f3835c)) {
            defaultUrl = bVarW.f3835c;
        }
        return new z.a(bArrP, defaultUrl);
    }

    @Override // com.google.android.exoplayer2.drm.z
    public byte[] l() {
        return this.f3756b.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.z
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public a0 h(byte[] bArr) {
        return new a0(s(this.f3755a), bArr, s0.f4801a < 21 && com.google.android.exoplayer2.p.f4079d.equals(this.f3755a) && "L3".equals(v("securityLevel")));
    }

    public String v(String str) {
        return this.f3756b.getPropertyString(str);
    }
}
