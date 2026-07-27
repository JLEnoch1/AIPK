package com.bytedance.sdk.component.g.cw;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.ws;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private Context ae;
    private j cw;
    private int mi;
    private boolean r;
    private r tl;
    private xt up;
    private long xt = 0;
    private boolean m = false;
    private int g = 0;
    private long oq = 19700101000L;
    private int qv = 0;
    private HashMap<String, Integer> vl = new HashMap<>();
    private HashMap<String, Integer> jy = new HashMap<>();
    private int ws = 0;
    private HashMap<String, Integer> az = new HashMap<>();
    private HashMap<String, Integer> av = new HashMap<>();
    private boolean i = true;
    private Map<String, Integer> w = new HashMap();
    Handler j = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.sdk.component.g.cw.up.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            up.this.xt(message.arg1 != 0);
        }
    };

    private up() {
    }

    private void g() {
        SharedPreferences sharedPreferencesXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.ae, j(), 0);
        this.g = sharedPreferencesXt.getInt("tnc_probe_cmd", 0);
        this.oq = sharedPreferencesXt.getLong("tnc_probe_version", 19700101000L);
    }

    private boolean j(int i) {
        return i >= 200 && i < 400;
    }

    private void oq() {
        com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "resetTNCControlState");
        this.qv = 0;
        this.vl.clear();
        this.jy.clear();
        this.ws = 0;
        this.az.clear();
        this.av.clear();
    }

    public Map<String, String> ae() {
        cw cwVarM = m();
        if (cwVarM != null) {
            return cwVarM.r;
        }
        return null;
    }

    public boolean cw() {
        return this.r;
    }

    public cw m() {
        r rVar = this.tl;
        if (rVar != null) {
            return rVar.cw();
        }
        return null;
    }

    public xt r() {
        return this.up;
    }

    public r tl() {
        return this.tl;
    }

    public void up() {
        this.w.clear();
    }

    public j xt() {
        return this.cw;
    }

    private void cw(String str) {
        if (!TextUtils.isEmpty(str) && this.w.containsKey(str)) {
            this.w.put(str, 0);
        }
    }

    private boolean r(String str) {
        Map<String, String> mapAe = ae();
        if (mapAe == null) {
            return false;
        }
        String str2 = mapAe.get(str);
        if (TextUtils.isEmpty(str2) || this.w.get(str2) == null || this.w.get(str2).intValue() < 3) {
            return false;
        }
        com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleHostMapping, TNC host faild num over limit: ".concat(String.valueOf(str)));
        return true;
    }

    private void xt(String str) {
        Map<String, String> mapAe;
        if (TextUtils.isEmpty(str) || (mapAe = ae()) == null || !mapAe.containsValue(str)) {
            return;
        }
        if (this.w.get(str) == null) {
            this.w.put(str, 1);
        } else {
            this.w.put(str, Integer.valueOf(this.w.get(str).intValue() + 1));
        }
    }

    public String j() {
        return "ttnet_tnc_config" + this.mi;
    }

    public void j(boolean z) {
        this.r = z;
    }

    public void j(xt xtVar) {
        this.up = xtVar;
    }

    public synchronized void j(Context context, boolean z) {
        if (!this.m) {
            this.ae = context;
            this.i = z;
            this.tl = new r(context, z, this.mi);
            if (z) {
                g();
            }
            com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "initTnc, isMainProc: " + z + " probeCmd: " + this.g + " probeVersion: " + this.oq);
            this.cw = ae.j().j(this.mi, this.ae);
            this.m = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(boolean z) {
        cw cwVarM = m();
        if (cwVarM == null) {
            return;
        }
        com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "doUpdateRemote, ".concat(String.valueOf(z)));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && this.xt + (((long) cwVarM.qv) * 1000) > jElapsedRealtime) {
            com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "doUpdateRemote, time limit");
        } else {
            this.xt = jElapsedRealtime;
            ae.j().j(this.mi, this.ae).cw();
        }
    }

    public String j(String str) {
        String protocol;
        URL url;
        if (!TextUtils.isEmpty(str) && !str.contains("/network/get_network") && !str.contains("/get_domains/v4") && !str.contains("/ies/speed")) {
            String host = null;
            try {
                url = new URL(str);
                protocol = url.getProtocol();
            } catch (Throwable th) {
                th = th;
                protocol = null;
            }
            try {
                host = url.getHost();
            } catch (Throwable th2) {
                th = th2;
                vl.j(th);
            }
            if (!TextUtils.isEmpty(protocol) && (("http".equals(protocol) || "https".equals(protocol)) && !TextUtils.isEmpty(host))) {
                if (r(host)) {
                    com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleHostMapping, TNC host faild num over limit: ".concat(String.valueOf(host)));
                    return str;
                }
                Map<String, String> mapAe = ae();
                if (mapAe != null && mapAe.containsKey(host)) {
                    String str2 = mapAe.get(host);
                    if (TextUtils.isEmpty(str2)) {
                        return str;
                    }
                    com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleHostMapping, match, origin: ".concat(str));
                    String str3 = protocol + HttpConstant.SCHEME_SPLIT + host;
                    String str4 = protocol + HttpConstant.SCHEME_SPLIT + str2;
                    if (str.startsWith(str3)) {
                        str = str.replaceFirst(str3, str4);
                    }
                    com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleHostMapping, target: ".concat(String.valueOf(str)));
                    return str;
                }
                com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleHostMapping, nomatch: ".concat(String.valueOf(host)));
            }
        }
        return str;
    }

    public up(int i) {
        this.mi = i;
    }

    private boolean xt(int i) {
        if (i < 100 || i >= 1000) {
            return true;
        }
        cw cwVarM = m();
        return (cwVarM == null || TextUtils.isEmpty(cwVarM.jy) || !cwVarM.jy.contains(String.valueOf(i))) ? false : true;
    }

    public synchronized void j(ws wsVar, av avVar) {
        URL urlJ;
        if (wsVar == null || avVar == null) {
            return;
        }
        if (this.i) {
            if (com.bytedance.sdk.component.g.r.m.j(this.ae)) {
                try {
                    urlJ = wsVar.xt().j();
                } catch (Exception unused) {
                    urlJ = null;
                }
                if (urlJ == null) {
                    return;
                }
                String protocol = urlJ.getProtocol();
                String host = urlJ.getHost();
                String path = urlJ.getPath();
                String strJ = j(wsVar);
                int iCw = avVar.cw();
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    if (TextUtils.isEmpty(strJ)) {
                        return;
                    }
                    com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "onResponse, url: " + protocol + HttpConstant.SCHEME_SPLIT + host + "#" + strJ + "#" + iCw);
                    cw cwVarM = m();
                    if (cwVarM != null && cwVarM.xt) {
                        j(avVar, host);
                    }
                    if (cwVarM == null) {
                        return;
                    }
                    com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "onResponse, url matched: " + protocol + HttpConstant.SCHEME_SPLIT + host + "#" + strJ + "#" + iCw + " " + this.qv + "#" + this.vl.size() + "#" + this.jy.size() + " " + this.ws + "#" + this.az.size() + "#" + this.av.size());
                    if (iCw > 0) {
                        if (j(iCw)) {
                            if (this.qv > 0 || this.ws > 0) {
                                oq();
                            }
                            cw(host);
                            return;
                        }
                        if (!xt(iCw)) {
                            this.ws++;
                            this.az.put(path, 0);
                            this.av.put(strJ, 0);
                            if (this.ws >= cwVarM.tl && this.az.size() >= cwVarM.g && this.av.size() >= cwVarM.oq) {
                                com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "onResponse, url doUpdate: " + protocol + HttpConstant.SCHEME_SPLIT + host + "#" + strJ + "#" + iCw);
                                j(false, 0L);
                                oq();
                            }
                            xt(host);
                        }
                    }
                }
            }
        }
    }

    private String j(ws wsVar) {
        if (wsVar == null || wsVar.xt() == null || wsVar.xt().j() == null) {
            return "";
        }
        try {
            return InetAddress.getByName(wsVar.xt().j().getHost()).getHostAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    public synchronized void j(ws wsVar, Exception exc) {
        URL urlJ;
        if (wsVar != null) {
            if (wsVar.xt() != null && exc != null) {
                if (this.i) {
                    if (com.bytedance.sdk.component.g.r.m.j(this.ae)) {
                        try {
                            urlJ = wsVar.xt().j();
                        } catch (Exception unused) {
                            urlJ = null;
                        }
                        if (urlJ == null) {
                            return;
                        }
                        String protocol = urlJ.getProtocol();
                        String host = urlJ.getHost();
                        String path = urlJ.getPath();
                        String strJ = j(wsVar);
                        if ("http".equals(protocol) || "https".equals(protocol)) {
                            cw cwVarM = m();
                            if (cwVarM == null) {
                                return;
                            }
                            com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "onError, url matched: " + protocol + HttpConstant.SCHEME_SPLIT + host + "#" + strJ + "# " + this.qv + "#" + this.vl.size() + "#" + this.jy.size() + " " + this.ws + "#" + this.az.size() + "#" + this.av.size());
                            this.qv = this.qv + 1;
                            this.vl.put(path, 0);
                            this.jy.put(strJ, 0);
                            if (this.qv >= cwVarM.up && this.vl.size() >= cwVarM.m && this.jy.size() >= cwVarM.ae) {
                                com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "onError, url doUpate: " + protocol + HttpConstant.SCHEME_SPLIT + host + "#" + strJ);
                                j(false, 0L);
                                oq();
                            }
                            xt(host);
                        }
                    }
                }
            }
        }
    }

    private void j(av avVar, String str) {
        int i;
        long j;
        cw cwVarM;
        if (avVar != null && this.i) {
            String strJ = avVar.j("tnc-cmd", null);
            if (TextUtils.isEmpty(strJ)) {
                com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleTncProbe, no probeProto, ".concat(String.valueOf(str)));
                return;
            }
            String[] strArrSplit = strJ.split("@");
            if (strArrSplit != null && strArrSplit.length == 2) {
                try {
                    i = Integer.parseInt(strArrSplit[0]);
                    try {
                        j = Long.parseLong(strArrSplit[1]);
                    } catch (Throwable th) {
                        th = th;
                        vl.j(th);
                        com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleTncProbe, probeProto except, ".concat(String.valueOf(str)));
                        j = 0;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 0;
                }
                com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleTncProbe, local: " + this.g + "@" + this.oq + " svr: " + i + "@" + j + " " + str);
                if (j <= this.oq) {
                    return;
                }
                this.g = i;
                this.oq = j;
                com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.ae, j(), 0).edit().putInt("tnc_probe_cmd", i).putLong("tnc_probe_version", j).apply();
                if (this.g != 10000 || (cwVarM = m()) == null) {
                    return;
                }
                Random random = new Random(System.currentTimeMillis());
                int i2 = cwVarM.vl;
                long jNextInt = i2 > 0 ? ((long) random.nextInt(i2)) * 1000 : 0L;
                com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleTncProbe, updateConfig delay: " + jNextInt + " " + str);
                j(true, jNextInt);
                return;
            }
            com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "handleTncProbe, probeProto err, ".concat(String.valueOf(str)));
        }
    }

    private void j(boolean z, long j) {
        if (this.j.hasMessages(10000)) {
            return;
        }
        Message messageObtainMessage = this.j.obtainMessage();
        messageObtainMessage.what = 10000;
        messageObtainMessage.arg1 = z ? 1 : 0;
        if (j > 0) {
            this.j.sendMessageDelayed(messageObtainMessage, j);
        } else {
            this.j.sendMessage(messageObtainMessage);
        }
    }
}
