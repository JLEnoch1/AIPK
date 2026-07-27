package com.bytedance.sdk.component.cw.xt.j.cw;

import com.bytedance.sdk.component.cw.xt.a;
import com.bytedance.sdk.component.cw.xt.jy;
import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.s;
import com.bytedance.sdk.component.cw.xt.tj;
import java.io.IOException;
import java.util.List;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements kt {
    private final jy j;

    public j(jy jyVar) {
        this.j = jyVar;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt
    public p j(kt.j jVar) throws IOException {
        s sVarJ = jVar.j();
        s.j jVarM = sVarJ.m();
        a aVarR = sVarJ.r();
        if (aVarR != null) {
            tj tjVarJ = aVarR.j();
            if (tjVarJ != null) {
                jVarM.j("Content-Type", tjVarJ.toString());
            }
            long jXt = aVarR.xt();
            if (jXt != -1) {
                jVarM.j("Content-Length", Long.toString(jXt));
                jVarM.xt("Transfer-Encoding");
            } else {
                jVarM.j("Transfer-Encoding", "chunked");
                jVarM.xt("Content-Length");
            }
        }
        boolean z = false;
        if (sVarJ.j("Host") == null) {
            jVarM.j("Host", com.bytedance.sdk.component.cw.xt.j.cw.j(sVarJ.j(), false));
        }
        if (sVarJ.j("Connection") == null) {
            jVarM.j("Connection", "Keep-Alive");
        }
        if (sVarJ.j("Accept-Encoding") == null && sVarJ.j(Headers.KEY_RANGE) == null) {
            jVarM.j("Accept-Encoding", "gzip");
            z = true;
        }
        List<com.bytedance.sdk.component.cw.xt.vl> listJ = this.j.j(sVarJ.j());
        if (!listJ.isEmpty()) {
            jVarM.j("Cookie", j(listJ));
        }
        if (sVarJ.j("User-Agent") == null) {
            jVarM.j("User-Agent", com.bytedance.sdk.component.cw.xt.j.r.j());
        }
        p pVarJ = jVar.j(jVarM.j());
        up.j(this.j, sVarJ.j(), pVarJ.ae());
        p.j jVarJ = pVarJ.g().j(sVarJ);
        if (z && "gzip".equalsIgnoreCase(pVarJ.j("Content-Encoding")) && up.cw(pVarJ)) {
            com.bytedance.sdk.component.cw.j.oq oqVar = new com.bytedance.sdk.component.cw.j.oq(pVarJ.tl().cw());
            jVarJ.j(pVarJ.ae().xt().xt("Content-Encoding").xt("Content-Length").j());
            jVarJ.j(new tl(pVarJ.j("Content-Type"), -1L, com.bytedance.sdk.component.cw.j.vl.j(oqVar)));
        }
        return jVarJ.j();
    }

    private String j(List<com.bytedance.sdk.component.cw.xt.vl> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            com.bytedance.sdk.component.cw.xt.vl vlVar = list.get(i);
            sb.append(vlVar.j());
            sb.append('=');
            sb.append(vlVar.xt());
        }
        return sb.toString();
    }
}
