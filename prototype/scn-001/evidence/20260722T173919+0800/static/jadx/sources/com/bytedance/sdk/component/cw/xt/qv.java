package com.bytedance.sdk.component.cw.xt;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class qv {
    public static final qv cw;
    public static final qv j;
    private static final tl[] tl;
    public static final qv xt;
    final String[] ae;
    final String[] m;
    final boolean r;
    final boolean up;

    static {
        tl[] tlVarArr = {tl.qv, tl.jy, tl.vl, tl.ws, tl.av, tl.az, tl.ae, tl.g, tl.tl, tl.oq, tl.up, tl.m, tl.cw, tl.r, tl.xt};
        tl = tlVarArr;
        j jVarJ = new j(true).j(tlVarArr);
        gq gqVar = gq.TLS_1_0;
        qv qvVarJ = jVarJ.j(gq.TLS_1_3, gq.TLS_1_2, gq.TLS_1_1, gqVar).j(true).j();
        j = qvVarJ;
        xt = new j(qvVarJ).j(gqVar).j(true).j();
        cw = new j(false).j();
    }

    qv(j jVar) {
        this.r = jVar.j;
        this.m = jVar.xt;
        this.ae = jVar.cw;
        this.up = jVar.r;
    }

    public List<gq> cw() {
        String[] strArr = this.ae;
        if (strArr != null) {
            return gq.j(strArr);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof qv)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        qv qvVar = (qv) obj;
        boolean z = this.r;
        if (z != qvVar.r) {
            return false;
        }
        return !z || (Arrays.equals(this.m, qvVar.m) && Arrays.equals(this.ae, qvVar.ae) && this.up == qvVar.up);
    }

    public int hashCode() {
        if (this.r) {
            return ((((Arrays.hashCode(this.m) + 527) * 31) + Arrays.hashCode(this.ae)) * 31) + (!this.up ? 1 : 0);
        }
        return 17;
    }

    public boolean j() {
        return this.r;
    }

    public boolean r() {
        return this.up;
    }

    public String toString() {
        if (!this.r) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.m != null ? xt().toString() : "[all enabled]") + ", tlsVersions=" + (this.ae != null ? cw().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.up + ")";
    }

    public List<tl> xt() {
        String[] strArr = this.m;
        if (strArr != null) {
            return tl.j(strArr);
        }
        return null;
    }

    public static final class j {
        String[] cw;
        boolean j;
        boolean r;
        String[] xt;

        j(boolean z) {
            this.j = z;
        }

        public j j(tl... tlVarArr) {
            if (!this.j) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[tlVarArr.length];
            for (int i = 0; i < tlVarArr.length; i++) {
                strArr[i] = tlVarArr[i].i;
            }
            return j(strArr);
        }

        public j xt(String... strArr) {
            if (!this.j) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.cw = (String[]) strArr.clone();
            return this;
        }

        public j(qv qvVar) {
            this.j = qvVar.r;
            this.xt = qvVar.m;
            this.cw = qvVar.ae;
            this.r = qvVar.up;
        }

        public j j(String... strArr) {
            if (this.j) {
                if (strArr.length != 0) {
                    this.xt = (String[]) strArr.clone();
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public j j(gq... gqVarArr) {
            if (this.j) {
                String[] strArr = new String[gqVarArr.length];
                for (int i = 0; i < gqVarArr.length; i++) {
                    strArr[i] = gqVarArr[i].m;
                }
                return xt(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public j j(boolean z) {
            if (this.j) {
                this.r = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public qv j() {
            return new qv(this);
        }
    }

    private qv xt(SSLSocket sSLSocket, boolean z) {
        String[] strArrJ = this.m != null ? com.bytedance.sdk.component.cw.xt.j.cw.j(tl.j, sSLSocket.getEnabledCipherSuites(), this.m) : sSLSocket.getEnabledCipherSuites();
        String[] strArrJ2 = this.ae != null ? com.bytedance.sdk.component.cw.xt.j.cw.j(com.bytedance.sdk.component.cw.xt.j.cw.tl, sSLSocket.getEnabledProtocols(), this.ae) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iJ = com.bytedance.sdk.component.cw.xt.j.cw.j(tl.j, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && iJ != -1) {
            strArrJ = com.bytedance.sdk.component.cw.xt.j.cw.j(strArrJ, supportedCipherSuites[iJ]);
        }
        return new j(this).j(strArrJ).xt(strArrJ2).j();
    }

    void j(SSLSocket sSLSocket, boolean z) {
        qv qvVarXt = xt(sSLSocket, z);
        String[] strArr = qvVarXt.ae;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = qvVarXt.m;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean j(SSLSocket sSLSocket) {
        if (!this.r) {
            return false;
        }
        String[] strArr = this.ae;
        if (strArr != null && !com.bytedance.sdk.component.cw.xt.j.cw.xt(com.bytedance.sdk.component.cw.xt.j.cw.tl, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.m;
        return strArr2 == null || com.bytedance.sdk.component.cw.xt.j.cw.xt(tl.j, strArr2, sSLSocket.getEnabledCipherSuites());
    }
}
