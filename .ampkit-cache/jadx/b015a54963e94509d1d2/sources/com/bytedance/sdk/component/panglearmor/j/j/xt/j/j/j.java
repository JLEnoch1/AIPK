package com.bytedance.sdk.component.panglearmor.j.j.xt.j.j;

import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.component.panglearmor.j.xt.xt;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static List<com.bytedance.sdk.component.panglearmor.j.xt.j> j(xt xtVar, com.bytedance.sdk.component.panglearmor.j.j.cw.xt xtVar2) throws Exception {
        return j(com.bytedance.sdk.component.panglearmor.j.j.xt.j.j.j(xtVar, xtVar2, 1896449818).j);
    }

    @DungeonFlag
    private static com.bytedance.sdk.component.panglearmor.j.xt.j xt(ByteBuffer byteBuffer) throws Exception {
        ByteBuffer byteBufferJ = com.bytedance.sdk.component.panglearmor.j.j.xt.j.j.j(byteBuffer);
        byteBufferJ.get(new byte[byteBufferJ.remaining()]);
        byteBufferJ.flip();
        byteBufferJ.position(0);
        com.bytedance.sdk.component.panglearmor.j.j.xt.j.j.j(byteBufferJ);
        byte[] bArrXt = com.bytedance.sdk.component.panglearmor.j.j.xt.j.j.xt(com.bytedance.sdk.component.panglearmor.j.j.xt.j.j.j(byteBufferJ));
        try {
            return new com.bytedance.sdk.component.panglearmor.j.xt.j(String.valueOf(((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArrXt))).getSubjectDN()), bArrXt);
        } catch (Exception unused) {
            return null;
        }
    }

    public static List<com.bytedance.sdk.component.panglearmor.j.xt.j> j(ByteBuffer byteBuffer) {
        try {
            ByteBuffer byteBufferJ = com.bytedance.sdk.component.panglearmor.j.j.xt.j.j.j(byteBuffer);
            if (!byteBufferJ.hasRemaining()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            while (byteBufferJ.hasRemaining()) {
                try {
                    arrayList.add(xt(com.bytedance.sdk.component.panglearmor.j.j.xt.j.j.j(byteBufferJ)));
                } catch (Exception unused) {
                    return null;
                }
            }
            return arrayList;
        } catch (Exception unused2) {
            return null;
        }
    }
}
