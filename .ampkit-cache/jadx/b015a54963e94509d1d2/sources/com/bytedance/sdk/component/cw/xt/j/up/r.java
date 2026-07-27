package com.bytedance.sdk.component.cw.xt.j.up;

import com.baidu.platform.comapi.map.MapController;
import com.builttoroam.flutter_device_calendar.common.ErrorCodes;
import com.bytedance.sdk.component.cw.j.mi;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
final class r {
    static final cw[] j;
    static final Map<com.bytedance.sdk.component.cw.j.m, Integer> xt;

    static final class j {
        private final int ae;
        int cw;
        cw[] j;
        private final com.bytedance.sdk.component.cw.j.up m;
        int r;
        private int tl;
        private final List<cw> up;
        int xt;

        j(int i, mi miVar) {
            this(i, i, miVar);
        }

        private void ae() throws IOException {
            j(-1, new cw(r.j(cw()), cw()));
        }

        private int cw(int i) {
            return this.xt + 1 + i;
        }

        private int j(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.j.length;
                while (true) {
                    length--;
                    i2 = this.xt;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.j[length].g;
                    i -= i4;
                    this.r -= i4;
                    this.cw--;
                    i3++;
                }
                cw[] cwVarArr = this.j;
                System.arraycopy(cwVarArr, i2 + 1, cwVarArr, i2 + 1 + i3, this.cw);
                this.xt += i3;
            }
            return i3;
        }

        private void m() throws IOException {
            this.up.add(new cw(r.j(cw()), cw()));
        }

        private void r() {
            int i = this.tl;
            int i2 = this.r;
            if (i < i2) {
                if (i == 0) {
                    up();
                } else {
                    j(i2 - i);
                }
            }
        }

        private int tl() throws IOException {
            return this.m.tl() & 255;
        }

        private void up() {
            Arrays.fill(this.j, (Object) null);
            this.xt = this.j.length - 1;
            this.cw = 0;
            this.r = 0;
        }

        public List<cw> xt() {
            ArrayList arrayList = new ArrayList(this.up);
            this.up.clear();
            return arrayList;
        }

        j(int i, int i2, mi miVar) {
            this.up = new ArrayList();
            this.j = new cw[8];
            this.xt = r0.length - 1;
            this.cw = 0;
            this.r = 0;
            this.ae = i;
            this.tl = i2;
            this.m = com.bytedance.sdk.component.cw.j.vl.j(miVar);
        }

        com.bytedance.sdk.component.cw.j.m cw() throws IOException {
            int iTl = tl();
            boolean z = (iTl & 128) == 128;
            int iJ = j(iTl, 127);
            return z ? com.bytedance.sdk.component.cw.j.m.j(qv.j().j(this.m.ae(iJ))) : this.m.cw(iJ);
        }

        private void xt(int i) throws IOException {
            if (ae(i)) {
                this.up.add(r.j[i]);
                return;
            }
            int iCw = cw(i - r.j.length);
            if (iCw >= 0) {
                cw[] cwVarArr = this.j;
                if (iCw <= cwVarArr.length - 1) {
                    this.up.add(cwVarArr[iCw]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private boolean ae(int i) {
            return i >= 0 && i <= r.j.length - 1;
        }

        private com.bytedance.sdk.component.cw.j.m m(int i) {
            if (ae(i)) {
                return r.j[i].ae;
            }
            return this.j[cw(i - r.j.length)].ae;
        }

        private void r(int i) throws IOException {
            this.up.add(new cw(m(i), cw()));
        }

        private void up(int i) throws IOException {
            j(-1, new cw(m(i), cw()));
        }

        void j() throws IOException {
            while (!this.m.up()) {
                int iTl = this.m.tl() & 255;
                if (iTl == 128) {
                    throw new IOException("index == 0");
                }
                if ((iTl & 128) == 128) {
                    xt(j(iTl, 127) - 1);
                } else if (iTl == 64) {
                    ae();
                } else if ((iTl & 64) == 64) {
                    up(j(iTl, 63) - 1);
                } else if ((iTl & 32) == 32) {
                    int iJ = j(iTl, 31);
                    this.tl = iJ;
                    if (iJ >= 0 && iJ <= this.ae) {
                        r();
                    } else {
                        throw new IOException("Invalid dynamic table size update " + this.tl);
                    }
                } else if (iTl != 16 && iTl != 0) {
                    r(j(iTl, 15) - 1);
                } else {
                    m();
                }
            }
        }

        private void j(int i, cw cwVar) {
            this.up.add(cwVar);
            int i2 = cwVar.g;
            if (i != -1) {
                i2 -= this.j[cw(i)].g;
            }
            int i3 = this.tl;
            if (i2 > i3) {
                up();
                return;
            }
            int iJ = j((this.r + i2) - i3);
            if (i == -1) {
                int i4 = this.cw + 1;
                cw[] cwVarArr = this.j;
                if (i4 > cwVarArr.length) {
                    cw[] cwVarArr2 = new cw[cwVarArr.length * 2];
                    System.arraycopy(cwVarArr, 0, cwVarArr2, cwVarArr.length, cwVarArr.length);
                    this.xt = this.j.length - 1;
                    this.j = cwVarArr2;
                }
                int i5 = this.xt;
                this.xt = i5 - 1;
                this.j[i5] = cwVar;
                this.cw++;
            } else {
                this.j[i + cw(i) + iJ] = cwVar;
            }
            this.r += i2;
        }

        int j(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iTl = tl();
                if ((iTl & 128) == 0) {
                    return i2 + (iTl << i4);
                }
                i2 += (iTl & 127) << i4;
                i4 += 7;
            }
        }
    }

    static final class xt {
        private final com.bytedance.sdk.component.cw.j.cw ae;
        cw[] cw;
        private int g;
        int j;
        int m;
        private boolean oq;
        int r;
        private final boolean tl;
        int up;
        int xt;

        xt(com.bytedance.sdk.component.cw.j.cw cwVar) {
            this(4096, true, cwVar);
        }

        private void j() {
            Arrays.fill(this.cw, (Object) null);
            this.r = this.cw.length - 1;
            this.up = 0;
            this.m = 0;
        }

        private int xt(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.cw.length;
                while (true) {
                    length--;
                    i2 = this.r;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.cw[length].g;
                    i -= i4;
                    this.m -= i4;
                    this.up--;
                    i3++;
                }
                cw[] cwVarArr = this.cw;
                System.arraycopy(cwVarArr, i2 + 1, cwVarArr, i2 + 1 + i3, this.up);
                cw[] cwVarArr2 = this.cw;
                int i5 = this.r;
                Arrays.fill(cwVarArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.r += i3;
            }
            return i3;
        }

        xt(int i, boolean z, com.bytedance.sdk.component.cw.j.cw cwVar) {
            this.g = Integer.MAX_VALUE;
            this.cw = new cw[8];
            this.r = r0.length - 1;
            this.up = 0;
            this.m = 0;
            this.j = i;
            this.xt = i;
            this.tl = z;
            this.ae = cwVar;
        }

        private void j(cw cwVar) {
            int i = cwVar.g;
            int i2 = this.xt;
            if (i > i2) {
                j();
                return;
            }
            xt((this.m + i) - i2);
            int i3 = this.up + 1;
            cw[] cwVarArr = this.cw;
            if (i3 > cwVarArr.length) {
                cw[] cwVarArr2 = new cw[cwVarArr.length * 2];
                System.arraycopy(cwVarArr, 0, cwVarArr2, cwVarArr.length, cwVarArr.length);
                this.r = this.cw.length - 1;
                this.cw = cwVarArr2;
            }
            int i4 = this.r;
            this.r = i4 - 1;
            this.cw[i4] = cwVar;
            this.up++;
            this.m += i;
        }

        private void xt() {
            int i = this.xt;
            int i2 = this.m;
            if (i < i2) {
                if (i == 0) {
                    j();
                } else {
                    xt(i2 - i);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void j(List<cw> list) throws IOException {
            int length;
            int length2;
            if (this.oq) {
                int i = this.g;
                if (i < this.xt) {
                    j(i, 31, 32);
                }
                this.oq = false;
                this.g = Integer.MAX_VALUE;
                j(this.xt, 31, 32);
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                cw cwVar = list.get(i2);
                com.bytedance.sdk.component.cw.j.m mVarM = cwVar.ae.m();
                com.bytedance.sdk.component.cw.j.m mVar = cwVar.tl;
                Integer num = r.xt.get(mVarM);
                if (num != null) {
                    length = num.intValue() + 1;
                    if (length <= 1 || length >= 8) {
                        length2 = length;
                        length = -1;
                    } else {
                        cw[] cwVarArr = r.j;
                        if (com.bytedance.sdk.component.cw.xt.j.cw.j(cwVarArr[length - 1].tl, mVar)) {
                            length2 = length;
                        } else if (com.bytedance.sdk.component.cw.xt.j.cw.j(cwVarArr[length].tl, mVar)) {
                            length2 = length;
                            length++;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length == -1) {
                    int i3 = this.r + 1;
                    int length3 = this.cw.length;
                    while (true) {
                        if (i3 >= length3) {
                            break;
                        }
                        if (com.bytedance.sdk.component.cw.xt.j.cw.j(this.cw[i3].ae, mVarM)) {
                            if (com.bytedance.sdk.component.cw.xt.j.cw.j(this.cw[i3].tl, mVar)) {
                                length = r.j.length + (i3 - this.r);
                                break;
                            } else if (length2 == -1) {
                                length2 = (i3 - this.r) + r.j.length;
                            }
                        }
                        i3++;
                    }
                }
                if (length != -1) {
                    j(length, 127, 128);
                } else if (length2 == -1) {
                    this.ae.g(64);
                    j(mVarM);
                    j(mVar);
                    j(cwVar);
                } else if (mVarM.j(cw.j) && !cw.m.equals(mVarM)) {
                    j(length2, 15, 0);
                    j(mVar);
                } else {
                    j(length2, 63, 64);
                    j(mVar);
                    j(cwVar);
                }
            }
        }

        void j(int i, int i2, int i3) {
            if (i < i2) {
                this.ae.g(i | i3);
                return;
            }
            this.ae.g(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.ae.g(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.ae.g(i4);
        }

        void j(com.bytedance.sdk.component.cw.j.m mVar) throws IOException {
            if (this.tl && qv.j().j(mVar) < mVar.ae()) {
                com.bytedance.sdk.component.cw.j.cw cwVar = new com.bytedance.sdk.component.cw.j.cw();
                qv.j().j(mVar, cwVar);
                com.bytedance.sdk.component.cw.j.m mVarWs = cwVar.ws();
                j(mVarWs.ae(), 127, 128);
                this.ae.xt(mVarWs);
                return;
            }
            j(mVar.ae(), 127, 0);
            this.ae.xt(mVar);
        }

        void j(int i) {
            this.j = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.xt;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.g = Math.min(this.g, iMin);
            }
            this.oq = true;
            this.xt = iMin;
            xt();
        }
    }

    static {
        com.bytedance.sdk.component.cw.j.m mVar = cw.cw;
        com.bytedance.sdk.component.cw.j.m mVar2 = cw.r;
        com.bytedance.sdk.component.cw.j.m mVar3 = cw.up;
        com.bytedance.sdk.component.cw.j.m mVar4 = cw.xt;
        j = new cw[]{new cw(cw.m, ""), new cw(mVar, "GET"), new cw(mVar, "POST"), new cw(mVar2, HXBridgeUtil.SPLIT_MARK), new cw(mVar2, "/index.html"), new cw(mVar3, "http"), new cw(mVar3, "https"), new cw(mVar4, "200"), new cw(mVar4, "204"), new cw(mVar4, "206"), new cw(mVar4, "304"), new cw(mVar4, ErrorCodes.INVALID_ARGUMENT), new cw(mVar4, ErrorCodes.NOT_FOUND), new cw(mVar4, ErrorCodes.GENERIC_ERROR), new cw("accept-charset", ""), new cw("accept-encoding", Headers.VALUE_ACCEPT_ENCODING), new cw("accept-language", ""), new cw("accept-ranges", ""), new cw("accept", ""), new cw("access-control-allow-origin", ""), new cw("age", ""), new cw("allow", ""), new cw("authorization", ""), new cw("cache-control", ""), new cw("content-disposition", ""), new cw("content-encoding", ""), new cw("content-language", ""), new cw("content-length", ""), new cw("content-location", ""), new cw("content-range", ""), new cw("content-type", ""), new cw("cookie", ""), new cw("date", ""), new cw("etag", ""), new cw("expect", ""), new cw("expires", ""), new cw(RemoteMessageConst.FROM, ""), new cw(Constants.KEY_HOST, ""), new cw("if-match", ""), new cw("if-modified-since", ""), new cw("if-none-match", ""), new cw("if-range", ""), new cw("if-unmodified-since", ""), new cw("last-modified", ""), new cw("link", ""), new cw(MapController.LOCATION_LAYER_TAG, ""), new cw("max-forwards", ""), new cw("proxy-authenticate", ""), new cw("proxy-authorization", ""), new cw("range", ""), new cw("referer", ""), new cw("refresh", ""), new cw("retry-after", ""), new cw("server", ""), new cw("set-cookie", ""), new cw("strict-transport-security", ""), new cw("transfer-encoding", ""), new cw("user-agent", ""), new cw("vary", ""), new cw("via", ""), new cw("www-authenticate", "")};
        xt = j();
    }

    private static Map<com.bytedance.sdk.component.cw.j.m, Integer> j() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(j.length);
        int i = 0;
        while (true) {
            cw[] cwVarArr = j;
            if (i >= cwVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cwVarArr[i].ae)) {
                linkedHashMap.put(cwVarArr[i].ae, Integer.valueOf(i));
            }
            i++;
        }
    }

    static com.bytedance.sdk.component.cw.j.m j(com.bytedance.sdk.component.cw.j.m mVar) throws IOException {
        int iAe = mVar.ae();
        for (int i = 0; i < iAe; i++) {
            byte bJ = mVar.j(i);
            if (bJ >= 65 && bJ <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + mVar.j());
            }
        }
        return mVar;
    }
}
