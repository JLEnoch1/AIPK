package com.bytedance.sdk.component.cw.xt.j.j;

import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.s;
import com.bytedance.sdk.component.cw.xt.w;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public final class cw {
    public final s j;
    public final p xt;

    cw(s sVar, p pVar) {
        this.j = sVar;
        this.xt = pVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.vl().r() == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean j(com.bytedance.sdk.component.cw.xt.p r3, com.bytedance.sdk.component.cw.xt.s r4) {
        /*
            int r0 = r3.cw()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L59
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L59
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L59
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L59
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L59
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L59
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L59
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L59
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L59
            switch(r0) {
                case 300: goto L59;
                case 301: goto L59;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L58
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.j(r0)
            if (r0 != 0) goto L59
            com.bytedance.sdk.component.cw.xt.r r0 = r3.vl()
            int r0 = r0.cw()
            r1 = -1
            if (r0 != r1) goto L59
            com.bytedance.sdk.component.cw.xt.r r0 = r3.vl()
            boolean r0 = r0.up()
            if (r0 != 0) goto L59
            com.bytedance.sdk.component.cw.xt.r r0 = r3.vl()
            boolean r0 = r0.r()
            if (r0 != 0) goto L59
        L58:
            return r2
        L59:
            com.bytedance.sdk.component.cw.xt.r r3 = r3.vl()
            boolean r3 = r3.xt()
            if (r3 != 0) goto L6f
            com.bytedance.sdk.component.cw.xt.r r3 = r4.ae()
            boolean r3 = r3.xt()
            if (r3 != 0) goto L6f
            r3 = 1
            return r3
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cw.xt.j.j.cw.j(com.bytedance.sdk.component.cw.xt.p, com.bytedance.sdk.component.cw.xt.s):boolean");
    }

    public static class j {
        private String ae;
        final p cw;
        private long g;
        final long j;
        private Date m;
        private long oq;
        private String qv;
        private Date r;
        private Date tl;
        private String up;
        private int vl;
        final s xt;

        public j(long j, s sVar, p pVar) {
            this.vl = -1;
            this.j = j;
            this.xt = sVar;
            this.cw = pVar;
            if (pVar != null) {
                this.g = pVar.jy();
                this.oq = pVar.ws();
                w wVarAe = pVar.ae();
                int iJ = wVarAe.j();
                for (int i = 0; i < iJ; i++) {
                    String strJ = wVarAe.j(i);
                    String strXt = wVarAe.xt(i);
                    if (Headers.KEY_DATE.equalsIgnoreCase(strJ)) {
                        this.r = com.bytedance.sdk.component.cw.xt.j.cw.r.j(strXt);
                        this.up = strXt;
                    } else if (Headers.KEY_EXPIRES.equalsIgnoreCase(strJ)) {
                        this.tl = com.bytedance.sdk.component.cw.xt.j.cw.r.j(strXt);
                    } else if (Headers.KEY_LAST_MODIFIED.equalsIgnoreCase(strJ)) {
                        this.m = com.bytedance.sdk.component.cw.xt.j.cw.r.j(strXt);
                        this.ae = strXt;
                    } else if ("ETag".equalsIgnoreCase(strJ)) {
                        this.qv = strXt;
                    } else if ("Age".equalsIgnoreCase(strJ)) {
                        this.vl = com.bytedance.sdk.component.cw.xt.j.cw.up.xt(strXt, -1);
                    }
                }
            }
        }

        private long cw() {
            if (this.cw.vl().cw() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.cw());
            }
            if (this.tl != null) {
                Date date = this.r;
                long time = this.tl.getTime() - (date != null ? date.getTime() : this.oq);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.m != null && this.cw.j().j().query() == null) {
                Date date2 = this.r;
                long time2 = (date2 != null ? date2.getTime() : this.g) - this.m.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        private long r() {
            Date date = this.r;
            long jMax = date != null ? Math.max(0L, this.oq - date.getTime()) : 0L;
            int i = this.vl;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.oq;
            return jMax + (j - this.g) + (this.j - j);
        }

        private boolean up() {
            return this.cw.vl().cw() == -1 && this.tl == null;
        }

        private cw xt() {
            String str;
            if (this.cw == null) {
                return new cw(this.xt, null);
            }
            if (this.xt.tl() && this.cw.m() == null) {
                return new cw(this.xt, null);
            }
            if (!cw.j(this.cw, this.xt)) {
                return new cw(this.xt, null);
            }
            com.bytedance.sdk.component.cw.xt.r rVarAe = this.xt.ae();
            if (rVarAe.j() || j(this.xt)) {
                return new cw(this.xt, null);
            }
            com.bytedance.sdk.component.cw.xt.r rVarVl = this.cw.vl();
            if (rVarVl.oq()) {
                return new cw(null, this.cw);
            }
            long jR = r();
            long jCw = cw();
            if (rVarAe.cw() != -1) {
                jCw = Math.min(jCw, TimeUnit.SECONDS.toMillis(rVarAe.cw()));
            }
            long millis = 0;
            long millis2 = rVarAe.tl() != -1 ? TimeUnit.SECONDS.toMillis(rVarAe.tl()) : 0L;
            if (!rVarVl.m() && rVarAe.ae() != -1) {
                millis = TimeUnit.SECONDS.toMillis(rVarAe.ae());
            }
            if (!rVarVl.j()) {
                long j = millis2 + jR;
                if (j < millis + jCw) {
                    p.j jVarG = this.cw.g();
                    if (j >= jCw) {
                        jVarG.j("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jR > 86400000 && up()) {
                        jVarG.j("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new cw(null, jVarG.j());
                }
            }
            String str2 = this.qv;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.m != null) {
                    str2 = this.ae;
                } else {
                    if (this.r == null) {
                        return new cw(this.xt, null);
                    }
                    str2 = this.up;
                }
                str = "If-Modified-Since";
            }
            w.j jVarXt = this.xt.cw().xt();
            com.bytedance.sdk.component.cw.xt.j.j.j.j(jVarXt, str, str2);
            return new cw(this.xt.m().j(jVarXt.j()).j(), this.cw);
        }

        public cw j() {
            cw cwVarXt = xt();
            return (cwVarXt.j == null || !this.xt.ae().g()) ? cwVarXt : new cw(null, null);
        }

        private static boolean j(s sVar) {
            return (sVar.j("If-Modified-Since") == null && sVar.j("If-None-Match") == null) ? false : true;
        }
    }
}
