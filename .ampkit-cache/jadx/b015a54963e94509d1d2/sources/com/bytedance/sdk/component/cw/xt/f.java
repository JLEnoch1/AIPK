package com.bytedance.sdk.component.cw.xt;

import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends a {
    private final com.bytedance.sdk.component.cw.j.m g;
    private long jy = -1;
    private final tj oq;
    private final tj qv;
    private final List<xt> vl;
    public static final tj j = tj.j("multipart/mixed");
    public static final tj xt = tj.j("multipart/alternative");
    public static final tj cw = tj.j("multipart/digest");
    public static final tj r = tj.j("multipart/parallel");
    public static final tj up = tj.j(Headers.VALUE_APPLICATION_FORM);
    private static final byte[] m = {58, 32};
    private static final byte[] ae = {ei.k, 10};
    private static final byte[] tl = {Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX};

    public static final class j {
        private final List<xt> cw;
        private final com.bytedance.sdk.component.cw.j.m j;
        private tj xt;

        public j() {
            this(UUID.randomUUID().toString());
        }

        public j j(tj tjVar) {
            if (tjVar == null) {
                throw new NullPointerException("type == null");
            }
            if (!tjVar.j().equals("multipart")) {
                throw new IllegalArgumentException("multipart != ".concat(String.valueOf(tjVar)));
            }
            this.xt = tjVar;
            return this;
        }

        public j(String str) {
            this.xt = f.j;
            this.cw = new ArrayList();
            this.j = com.bytedance.sdk.component.cw.j.m.j(str);
        }

        public j j(String str, String str2, a aVar) {
            return j(xt.j(str, str2, aVar));
        }

        public j j(xt xtVar) {
            if (xtVar != null) {
                this.cw.add(xtVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        public f j() {
            if (!this.cw.isEmpty()) {
                return new f(this.j, this.xt, this.cw);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }

    f(com.bytedance.sdk.component.cw.j.m mVar, tj tjVar, List<xt> list) {
        this.g = mVar;
        this.oq = tjVar;
        this.qv = tj.j(tjVar + "; boundary=" + mVar.j());
        this.vl = com.bytedance.sdk.component.cw.xt.j.cw.j(list);
    }

    @Override // com.bytedance.sdk.component.cw.xt.a
    public tj j() {
        return this.qv;
    }

    @Override // com.bytedance.sdk.component.cw.xt.a
    public long xt() throws IOException {
        long j2 = this.jy;
        if (j2 != -1) {
            return j2;
        }
        long j3 = j((com.bytedance.sdk.component.cw.j.r) null, true);
        this.jy = j3;
        return j3;
    }

    @Override // com.bytedance.sdk.component.cw.xt.a
    public void j(com.bytedance.sdk.component.cw.j.r rVar) throws IOException {
        j(rVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long j(com.bytedance.sdk.component.cw.j.r rVar, boolean z) throws IOException {
        com.bytedance.sdk.component.cw.j.cw cwVar;
        if (z) {
            rVar = new com.bytedance.sdk.component.cw.j.cw();
            cwVar = rVar;
        } else {
            cwVar = 0;
        }
        int size = this.vl.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            xt xtVar = this.vl.get(i);
            w wVar = xtVar.j;
            a aVar = xtVar.xt;
            rVar.cw(tl);
            rVar.xt(this.g);
            rVar.cw(ae);
            if (wVar != null) {
                int iJ = wVar.j();
                for (int i2 = 0; i2 < iJ; i2++) {
                    rVar.xt(wVar.j(i2)).cw(m).xt(wVar.xt(i2)).cw(ae);
                }
            }
            tj tjVarJ = aVar.j();
            if (tjVarJ != null) {
                rVar.xt("Content-Type: ").xt(tjVarJ.toString()).cw(ae);
            }
            long jXt = aVar.xt();
            if (jXt != -1) {
                rVar.xt("Content-Length: ").vl(jXt).cw(ae);
            } else if (z) {
                cwVar.w();
                return -1L;
            }
            byte[] bArr = ae;
            rVar.cw(bArr);
            if (z) {
                j2 += jXt;
            } else {
                aVar.j(rVar);
            }
            rVar.cw(bArr);
        }
        byte[] bArr2 = tl;
        rVar.cw(bArr2);
        rVar.xt(this.g);
        rVar.cw(bArr2);
        rVar.cw(ae);
        if (!z) {
            return j2;
        }
        long jXt2 = j2 + cwVar.xt();
        cwVar.w();
        return jXt2;
    }

    public static final class xt {
        final w j;
        final a xt;

        private xt(w wVar, a aVar) {
            this.j = wVar;
            this.xt = aVar;
        }

        public static xt j(w wVar, a aVar) {
            if (aVar == null) {
                throw new NullPointerException("body == null");
            }
            if (wVar != null && wVar.j("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (wVar == null || wVar.j("Content-Length") == null) {
                return new xt(wVar, aVar);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }

        public static xt j(String str, String str2, a aVar) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                f.j(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    f.j(sb, str2);
                }
                return j(w.j(Headers.KEY_CONTENT_DISPOSITION, sb.toString()), aVar);
            }
            throw new NullPointerException("name == null");
        }
    }

    static StringBuilder j(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt != '\"') {
                sb.append(cCharAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
        return sb;
    }
}
