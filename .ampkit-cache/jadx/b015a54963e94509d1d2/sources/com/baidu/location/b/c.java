package com.baidu.location.b;

import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.baidu.location.Jni;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.flowcontrol.FlowControl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.baidu.location.h.g {
    private static c dK;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4049a;
    public int aA;
    public int aB;
    public int aC;
    public int aD;
    public int aE;
    public int aF;
    public float aG;
    public int aH;
    public int aI;
    public int aJ;
    public int aK;
    public int aL;
    public int aM;
    public int aN;
    public int aO;
    public int aP;
    public int aQ;
    public int aR;
    public int aS;
    public int aT;
    public int aU;
    public float aV;
    public float aW;
    public float aX;
    public int aY;
    public float aZ;
    public int aa;
    public int ab;
    public int ac;
    public int ad;
    public float ae;
    public float af;
    public float ag;
    public float ah;
    public float ai;
    public float aj;
    public float ak;
    public float al;
    public float am;
    public boolean an;
    public int ao;
    public int ap;
    public int aq;
    public int ar;
    public int as;
    public int at;
    public int au;
    public int av;
    public int aw;
    public float ax;
    public int ay;
    public int az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4050b;
    public boolean bA;
    public boolean bB;
    public int bC;
    public String bD;
    public double bE;
    public boolean bF;
    public int bG;
    public double bH;
    public boolean bI;
    public int bJ;
    public int bK;
    public int bL;
    public int bM;
    public int bN;
    public double bO;
    public double bP;
    public int bQ;
    public int bR;
    public int bS;
    public String bT;
    public int bU;
    public String bV;
    public int bW;
    public int bX;
    public int bY;
    public String bZ;
    public float ba;
    public float[] bb;
    public float[] bc;
    public float[] bd;
    public float[] be;
    public float[] bf;
    public float[] bg;
    public int bh;
    public int bi;
    public boolean bj;
    public int bk;
    public float bl;
    public int bm;
    public float bn;
    public float bo;
    public float bp;
    public boolean bq;

    /* JADX INFO: renamed from: br, reason: collision with root package name */
    public int f4051br;
    public int bs;
    public float bt;
    public long bu;
    public boolean bv;
    public boolean bw;
    public String bx;
    public boolean by;
    public boolean bz;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4052c;
    public int cA;
    public int cB;
    public int cC;
    public int cD;
    public double cE;
    public int cF;
    public long cG;
    public int cH;
    public int cI;
    public float cJ;
    public float cK;
    public int cL;
    public int cM;
    public int cN;
    public int cO;
    public int cP;
    public int cQ;
    public int cR;
    public int cS;
    public int cT;
    public String cU;
    public int cV;
    public int cW;
    public int cX;
    public int cY;
    public int cZ;
    public int ca;
    public int cb;
    public int cc;
    public int cd;
    public int ce;
    public int cf;
    public String cg;
    public String ch;
    public String ci;
    public String cj;
    public int ck;
    public int cl;
    public int cm;

    /* JADX INFO: renamed from: cn, reason: collision with root package name */
    public int f4053cn;
    public int co;
    public int cp;
    public int cq;
    public int cr;
    public String cs;
    public int ct;
    public int cu;
    public int cv;
    public int cw;
    public int cx;
    public int cy;
    public int cz;
    public boolean d;
    private long dL;
    private Handler dM;
    private String dN;
    private double dO;
    private double dP;
    private ArrayList<ArrayList<Float>> dQ;
    private ArrayList<ArrayList<Double>> dR;
    public int da;
    public int db;
    public int dc;
    public int dd;

    /* JADX INFO: renamed from: de, reason: collision with root package name */
    public int f4054de;
    public int df;
    public int dg;
    public int dh;
    public int di;
    public int dj;
    public int dk;
    public int dl;
    public int dm;
    public int dn;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f144do;
    public int dp;
    public int dq;
    public int dr;
    public int ds;
    public String dt;
    public int du;
    public int dv;
    public int dw;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int[] v;
    public int w;
    public float x;
    public float y;
    public int z;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f4056a = new c();
    }

    private c() {
        this.f4049a = false;
        this.dL = 0L;
        this.dM = null;
        this.dN = null;
        this.f4050b = true;
        this.f4052c = true;
        this.d = true;
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = true;
        this.i = 1800;
        this.j = 10;
        this.k = 600;
        this.l = 1000;
        this.m = 400;
        this.n = 400;
        this.o = 10;
        this.p = 30;
        this.q = 25;
        this.r = 50;
        this.s = 40;
        this.t = 200;
        this.u = 0;
        this.v = null;
        this.w = 0;
        this.x = 1.0f;
        this.y = 0.1f;
        this.z = 15;
        this.A = 1000;
        this.B = 100;
        this.C = 40;
        this.D = 30;
        this.E = 20;
        this.F = 50;
        this.G = 60;
        this.H = 200;
        this.I = 0;
        this.J = 500;
        this.K = true;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = true;
        this.P = 300;
        this.Q = true;
        this.R = true;
        this.S = -1;
        this.dO = 0.0d;
        this.dP = 0.0d;
        this.T = 30.0f;
        this.U = 100.0f;
        this.V = 1000.0f;
        this.W = 30.0f;
        this.X = 100.0f;
        this.Y = 1000.0f;
        this.Z = 0.0f;
        this.aa = 30;
        this.ab = 200;
        this.ac = 30;
        this.ad = 30;
        this.ae = 0.8f;
        this.af = 500.0f;
        this.ag = 100.0f;
        this.ah = 1000.0f;
        this.ai = 500.0f;
        this.aj = 1000.0f;
        this.ak = 500.0f;
        this.al = 1000.0f;
        this.am = 500.0f;
        this.an = false;
        this.ao = 1;
        this.ap = 1;
        this.aq = 3;
        this.ar = 300;
        this.as = 1000;
        this.at = 1;
        this.au = 30000;
        this.av = 0;
        this.aw = 0;
        this.ax = 1.0f;
        this.ay = 0;
        this.az = 0;
        this.aA = 0;
        this.aB = 0;
        this.aC = 0;
        this.aD = 0;
        this.aE = 30;
        this.aF = 30;
        this.aG = 1.0f;
        this.aH = 30;
        this.aI = 1;
        this.aJ = 1;
        this.aK = 1;
        this.aL = 120;
        this.aM = 0;
        this.aN = 0;
        this.aO = 0;
        this.aP = 0;
        this.aQ = 0;
        this.aR = 0;
        this.aS = 0;
        this.aT = 1;
        this.aU = 3;
        this.aV = 0.4f;
        this.aW = 0.01f;
        this.aX = 0.4f;
        this.aY = 5;
        this.aZ = 0.0f;
        this.ba = 0.0f;
        this.bb = new float[]{0.0f};
        this.bc = new float[]{0.0f};
        this.bd = new float[]{0.0f};
        this.be = new float[]{0.0f};
        this.bf = new float[]{0.0f};
        this.bg = new float[]{0.0f};
        this.bh = 0;
        this.bi = 1;
        this.bj = true;
        this.bk = 1;
        this.bl = 4.0f;
        this.bm = 300;
        this.bn = 0.9f;
        this.bo = 1000.0f;
        this.bp = 4.0f;
        this.bq = true;
        this.f4051br = 1;
        this.bs = 0;
        this.bt = 0.0f;
        this.bu = 72L;
        this.dQ = null;
        this.dR = null;
        this.bv = false;
        this.bw = false;
        this.bx = "";
        this.by = false;
        this.bz = false;
        this.bA = false;
        this.bB = false;
        this.bC = -1;
        this.bD = "NULL";
        this.bE = 1.0d;
        this.bF = false;
        this.bG = 0;
        this.bH = 1.0d;
        this.bI = false;
        this.bJ = 0;
        this.bK = 29;
        this.bL = 0;
        this.bM = -1;
        this.bN = 1;
        this.bO = 2005.0d;
        this.bP = 2021.0d;
        this.bQ = 0;
        this.bR = 0;
        this.bS = 0;
        this.bT = "";
        this.bU = 0;
        this.bV = "";
        this.bW = 0;
        this.bX = 10;
        this.bY = 4000;
        this.bZ = "1,1,300,4,30,10,5,10";
        this.ca = 1;
        this.cb = 1;
        this.cc = 1;
        this.cd = 1;
        this.ce = 1;
        this.cf = 1;
        this.cg = "";
        this.ch = "";
        this.ci = "";
        this.cj = "";
        this.ck = 1;
        this.cl = 1;
        this.cm = 1;
        this.f4053cn = 5;
        this.co = 5;
        this.cp = 0;
        this.cq = 0;
        this.cr = 300;
        this.cs = "25,10,4";
        this.ct = 1;
        this.cu = 1;
        this.cv = 100;
        this.cw = 25;
        this.cx = 10;
        this.cy = 4;
        this.cz = 15;
        this.cA = 2;
        this.cB = 1;
        this.cC = 0;
        this.cD = 0;
        this.cE = 3.3d;
        this.cF = 1;
        this.cG = 30000L;
        this.cH = 0;
        this.cI = 1;
        this.cJ = 0.8f;
        this.cK = 0.2f;
        this.cL = 0;
        this.cM = 0;
        this.cN = 0;
        this.cO = 1;
        this.cP = 1;
        this.cQ = 0;
        this.cR = 1;
        this.cS = 500;
        this.cT = 15;
        this.cU = null;
        this.cV = 1;
        this.cW = 0;
        this.cX = 0;
        this.cY = 2000;
        this.cZ = 1;
        this.da = 0;
        this.db = -1;
        this.dc = 1;
        this.dd = 1;
        this.f4054de = TTAdConstant.STYLE_SIZE_RADIO_3_2;
        this.df = 1;
        this.dg = 30;
        this.dh = 64;
        this.di = 1;
        this.dj = 0;
        this.dk = 60000;
        this.dl = 1;
        this.dm = 0;
        this.dn = 1;
        this.f144do = 200;
        this.dp = 5;
        this.dq = 5;
        this.dr = 1;
        this.ds = 1;
        this.dt = "10|3|10|20|20";
        this.du = 2000;
        this.dv = 2000;
        this.dw = 5000;
        this.dL = r.a().a("vdrtt", 0L);
        this.dN = r.a().a("mapcity", (String) null);
    }

    public static c a() {
        return a.f4056a;
    }

    private void d() {
        String[] strArrSplit = "1|0|300|80|2|300|80|2|100|40|30|3|8|4050|5|5|0.1|1|1|0|0.325|0.15|3|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|2|0|20|10|60|2|100|2|10|1|20|0|0.2|0|0|0.5|0|1|1000|10|1|40|5|10|5|0.8|1|5.0|50|6.0|2.0|4.0|1|1|0|0|1|0.5|1|0.0|1|200|100|1|8|5|25|20|1|70.0|110.0|300|1|15|1.0".split("\\|");
        this.bb = new float[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                this.bb[i] = Float.parseFloat(strArrSplit[i]);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    private void e() {
        String[] strArrSplit = "1|0.05|60|45|2|300|80|2|100|40|30|3|8|4050|5|5|0.1|1|1|0|0.325|0|0|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|1|0.2|0|0|0.5|0|1|1000|10|1|40|5|10|5|0.8|1|5|50|6|2|4|1|1|0|0|1|0.5|1|0|1|200|100|1".split("\\|");
        this.bc = new float[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                this.bc[i] = Float.parseFloat(strArrSplit[i]);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    private void f() {
        String[] strArrSplit = "1|0.05|200|80|1|300|80|2|100|40|30|3|8|4050|5|30|0.1|1|1|0|0.325|0|0|0.5|1|5|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|0".split("\\|");
        this.bd = new float[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                this.bd[i] = Float.parseFloat(strArrSplit[i]);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    private void g() {
        String[] strArrSplit = "1|0.05|30|25|1|15|80|2|100|40|30|3|8|4050|10|7|0.1|1|1|0.1|0.325|0|0|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|0|1|1|0|1".split("\\|");
        this.be = new float[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                this.be[i] = Float.parseFloat(strArrSplit[i]);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    private void h() {
        String[] strArrSplit = "1|10000|90|5|3|3|85|87|5|10|15|8|5|5".split("\\|");
        this.bf = new float[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                this.bf[i] = Float.parseFloat(strArrSplit[i]);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    private void i() {
        String[] strArrSplit = "1|0.05|60|45|2|300|80|2|100|40|30|3|8|4050|5|5|0.1|1|1|0|0.325|0|0|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|1|0.2|0|0|0.5|0|1|1000|10|1|40|5|10|5|0.8|1|5|50|6|2|4|1|1|0|0|1|0.5|1|0|1|200|100|1".split("\\|");
        this.bg = new float[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                this.bg[i] = Float.parseFloat(strArrSplit[i]);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    public void a(double d, double d2) {
        this.dO = d;
        this.dP = d2;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.dN = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    @Override // com.baidu.location.h.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(boolean z) {
        String str;
        if (z && (str = this.dA) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("data")) {
                    String string = jSONObject.getString("data");
                    r.a().b("vdrconfig", "");
                    r.a().b("vdrconfig_gz", string);
                    b(true);
                } else if (!this.f4049a) {
                    c();
                    this.f4049a = true;
                }
            } catch (Exception unused) {
                if (!this.f4049a) {
                }
            }
        } else if (!this.f4049a) {
            c();
            this.f4049a = true;
        }
        Map<String, Object> map = this.dB;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.baidu.location.h.g
    public void b() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.521f);
        stringBuffer.append("&stp=1");
        if (com.baidu.location.h.b.a().f4369c == null) {
            stringBuffer.append("&im=");
            str = com.baidu.location.h.b.a().f4367a;
        } else {
            stringBuffer.append("&cu=");
            str = com.baidu.location.h.b.a().f4369c;
        }
        stringBuffer.append(str);
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&abtest=1");
        stringBuffer.append("&fixa9=2");
        stringBuffer.append("&sv=");
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 10) {
            strSubstring = strSubstring.substring(0, 10);
        }
        stringBuffer.append(strSubstring);
        stringBuffer.append("&os=");
        int i = Build.VERSION.SDK_INT;
        stringBuffer.append(i);
        stringBuffer.append("&pack=");
        stringBuffer.append(com.baidu.location.h.b.e);
        stringBuffer.append("&city=");
        stringBuffer.append(this.dN);
        stringBuffer.append("&locmode=");
        stringBuffer.append(com.baidu.location.h.i.c(com.baidu.location.f.getServiceContext()));
        stringBuffer.append("&locper=");
        stringBuffer.append(com.baidu.location.h.i.a(com.baidu.location.f.getServiceContext(), "android.permission.ACCESS_FINE_LOCATION"));
        if (this.dP > 0.10000000149011612d && this.dO > 0.10000000149011612d) {
            stringBuffer.append("&x=");
            stringBuffer.append(this.dP);
            stringBuffer.append("&y=");
            stringBuffer.append(this.dO);
        }
        stringBuffer.append("&selftest=");
        stringBuffer.append(0);
        if (i > 25) {
            stringBuffer.append("&rpmmc=");
            stringBuffer.append("0");
        }
        if (this.dB == null) {
            this.dB = new HashMap();
        }
        Map<String, Object> map = this.dB;
        if (map != null) {
            map.clear();
            this.dB.put("it", Jni.en1(stringBuffer.toString()));
            this.dB.put("qt", "vdr");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:535:0x0ad5 A[Catch: Exception -> 0x1350, TryCatch #0 {Exception -> 0x1350, blocks: (B:12:0x0061, B:14:0x006c, B:16:0x0072, B:17:0x0075, B:18:0x0078, B:22:0x0084, B:24:0x0092, B:26:0x009e, B:28:0x00a4, B:30:0x00ac, B:31:0x00be, B:33:0x00c4, B:34:0x00cc, B:36:0x00d4, B:37:0x00dd, B:39:0x00e5, B:40:0x00ee, B:42:0x00f6, B:43:0x00ff, B:45:0x0107, B:46:0x0111, B:48:0x0119, B:49:0x0123, B:51:0x012b, B:52:0x0134, B:54:0x013c, B:55:0x0145, B:57:0x014d, B:58:0x0156, B:60:0x015e, B:61:0x0168, B:63:0x0171, B:64:0x0179, B:66:0x0181, B:68:0x018a, B:69:0x018e, B:70:0x0193, B:72:0x019b, B:191:0x041a, B:193:0x0422, B:194:0x0427, B:196:0x042f, B:197:0x0434, B:199:0x043c, B:200:0x0441, B:202:0x0449, B:203:0x0451, B:205:0x0459, B:206:0x0461, B:208:0x0469, B:209:0x0471, B:211:0x0479, B:212:0x0481, B:214:0x048a, B:216:0x0493, B:217:0x0497, B:218:0x049a, B:220:0x04a3, B:222:0x04ac, B:223:0x04b0, B:224:0x04b3, B:226:0x04bc, B:228:0x04c5, B:229:0x04c9, B:230:0x04cc, B:232:0x04d4, B:234:0x04dc, B:235:0x04e0, B:236:0x04e3, B:238:0x04ec, B:240:0x04f5, B:241:0x04f9, B:242:0x04fc, B:244:0x0504, B:245:0x050f, B:247:0x0518, B:249:0x0521, B:250:0x0525, B:251:0x0528, B:253:0x0531, B:255:0x053a, B:256:0x053e, B:257:0x0541, B:259:0x054a, B:261:0x0553, B:262:0x0557, B:263:0x055a, B:265:0x0562, B:266:0x056a, B:268:0x0572, B:269:0x057a, B:271:0x0582, B:272:0x058b, B:274:0x0593, B:275:0x059b, B:277:0x05a3, B:278:0x05ac, B:280:0x05b4, B:281:0x05bd, B:283:0x05c5, B:284:0x05ce, B:286:0x05d7, B:288:0x05e0, B:289:0x05e4, B:290:0x05e7, B:292:0x05ef, B:294:0x05f7, B:295:0x05fb, B:296:0x05fe, B:298:0x0607, B:300:0x0610, B:301:0x0614, B:302:0x0617, B:304:0x061f, B:306:0x0627, B:307:0x062b, B:308:0x062e, B:310:0x0637, B:312:0x0640, B:313:0x0644, B:314:0x0647, B:316:0x0650, B:318:0x0659, B:319:0x065d, B:320:0x0660, B:322:0x0669, B:324:0x0672, B:325:0x0676, B:326:0x0679, B:328:0x0682, B:329:0x068b, B:331:0x0694, B:332:0x069d, B:334:0x06a5, B:335:0x06ad, B:337:0x06b6, B:338:0x06bf, B:340:0x06c8, B:341:0x06d1, B:343:0x06da, B:344:0x06e4, B:346:0x06ed, B:347:0x06f7, B:349:0x0700, B:350:0x070a, B:352:0x0713, B:353:0x071d, B:355:0x0726, B:356:0x0730, B:358:0x0739, B:359:0x0743, B:361:0x074c, B:362:0x0756, B:364:0x075f, B:365:0x0769, B:367:0x0772, B:368:0x077c, B:370:0x0782, B:371:0x0788, B:373:0x0791, B:374:0x079b, B:376:0x07a4, B:377:0x07ae, B:379:0x07b4, B:380:0x07ba, B:382:0x07c0, B:383:0x07c6, B:385:0x07cf, B:386:0x07d8, B:388:0x07de, B:389:0x07e4, B:391:0x07ed, B:392:0x07f6, B:394:0x07ff, B:395:0x0808, B:397:0x0811, B:398:0x081a, B:400:0x0820, B:401:0x0826, B:403:0x082c, B:404:0x0832, B:406:0x083a, B:407:0x0840, B:409:0x0848, B:410:0x084e, B:412:0x0856, B:413:0x085c, B:415:0x0864, B:416:0x086a, B:418:0x0872, B:419:0x087a, B:421:0x0882, B:422:0x088a, B:424:0x0893, B:425:0x089c, B:427:0x08a5, B:428:0x08ae, B:430:0x08b6, B:431:0x08be, B:433:0x08c6, B:434:0x08ce, B:436:0x08d6, B:437:0x08de, B:439:0x08e6, B:440:0x08ee, B:442:0x08f6, B:444:0x0904, B:446:0x090d, B:447:0x0917, B:449:0x091f, B:450:0x0927, B:452:0x092f, B:453:0x0937, B:455:0x093f, B:456:0x0947, B:458:0x094f, B:459:0x0957, B:461:0x095f, B:462:0x0968, B:464:0x0970, B:465:0x0979, B:467:0x0981, B:468:0x098a, B:470:0x0992, B:471:0x099a, B:473:0x09a2, B:474:0x09aa, B:476:0x09b2, B:477:0x09ba, B:479:0x09c2, B:480:0x09ca, B:483:0x09db, B:486:0x09ec, B:489:0x09fd, B:492:0x0a0e, B:494:0x0a16, B:496:0x0a24, B:497:0x0a26, B:500:0x0a37, B:503:0x0a48, B:505:0x0a50, B:507:0x0a5c, B:509:0x0a62, B:510:0x0a72, B:512:0x0a75, B:517:0x0a85, B:520:0x0a9b, B:522:0x0aa3, B:524:0x0aaf, B:526:0x0ab5, B:527:0x0abf, B:529:0x0ac2, B:534:0x0ad2, B:536:0x0ad8, B:538:0x0ae0, B:540:0x0aec, B:542:0x0af2, B:543:0x0afc, B:545:0x0aff, B:550:0x0b0f, B:552:0x0b15, B:554:0x0b1d, B:556:0x0b29, B:558:0x0b2f, B:559:0x0b39, B:561:0x0b3c, B:566:0x0b4c, B:568:0x0b52, B:570:0x0b5a, B:572:0x0b66, B:574:0x0b6c, B:575:0x0b76, B:577:0x0b79, B:582:0x0b89, B:584:0x0b8f, B:586:0x0b97, B:588:0x0ba3, B:590:0x0ba9, B:591:0x0bb3, B:593:0x0bb6, B:598:0x0bc6, B:600:0x0bcc, B:602:0x0bd5, B:604:0x0bde, B:606:0x0be4, B:608:0x0bf2, B:612:0x0c15, B:614:0x0c1d, B:616:0x0c29, B:617:0x0c2f, B:619:0x0c35, B:620:0x0c3b, B:622:0x0c41, B:623:0x0c47, B:625:0x0c4d, B:626:0x0c53, B:628:0x0c59, B:629:0x0c5f, B:631:0x0c65, B:632:0x0c6b, B:634:0x0c71, B:635:0x0c77, B:637:0x0c7f, B:638:0x0c85, B:640:0x0c8d, B:641:0x0c93, B:643:0x0c9b, B:644:0x0ca1, B:646:0x0ca9, B:648:0x0cb7, B:649:0x0cc0, B:651:0x0cc8, B:652:0x0cd1, B:654:0x0cd9, B:655:0x0ce2, B:657:0x0cea, B:658:0x0cf3, B:660:0x0cfb, B:661:0x0d04, B:663:0x0d0c, B:664:0x0d15, B:666:0x0d1d, B:667:0x0d26, B:669:0x0d2e, B:670:0x0d36, B:672:0x0d3f, B:673:0x0d48, B:687:0x0db0, B:709:0x0e44, B:711:0x0e4c, B:712:0x0e54, B:714:0x0e5c, B:715:0x0e64, B:717:0x0e6c, B:718:0x0e74, B:720:0x0e7c, B:721:0x0e84, B:723:0x0e8c, B:724:0x0e94, B:726:0x0e9c, B:727:0x0ea4, B:729:0x0eac, B:730:0x0eb4, B:732:0x0ebc, B:733:0x0ec4, B:735:0x0ecc, B:736:0x0ed4, B:738:0x0edc, B:739:0x0ee5, B:741:0x0eed, B:742:0x0ef5, B:744:0x0efd, B:745:0x0f05, B:747:0x0f0d, B:748:0x0f15, B:750:0x0f1d, B:751:0x0f25, B:753:0x0f2d, B:754:0x0f35, B:756:0x0f3d, B:757:0x0f45, B:759:0x0f4d, B:760:0x0f55, B:762:0x0f5d, B:763:0x0f65, B:765:0x0f6d, B:766:0x0f76, B:768:0x0f7e, B:769:0x0f86, B:771:0x0f8e, B:772:0x0f96, B:774:0x0f9e, B:775:0x0fa7, B:777:0x0faf, B:778:0x0fb9, B:780:0x0fc1, B:781:0x0fca, B:783:0x0fd2, B:784:0x0fdc, B:786:0x0fe4, B:787:0x0fee, B:789:0x0ff6, B:790:0x0ffe, B:792:0x1006, B:793:0x100e, B:795:0x1016, B:796:0x101e, B:798:0x1026, B:799:0x102e, B:801:0x1036, B:802:0x103f, B:804:0x1047, B:805:0x1051, B:807:0x1059, B:808:0x1062, B:810:0x106a, B:811:0x1073, B:813:0x107b, B:814:0x1084, B:816:0x108c, B:822:0x10c8, B:824:0x10d0, B:825:0x10da, B:827:0x10e2, B:828:0x10ea, B:830:0x10f2, B:831:0x10fb, B:833:0x1103, B:834:0x110d, B:836:0x1115, B:837:0x111e, B:839:0x1126, B:840:0x112e, B:842:0x1136, B:843:0x113f, B:845:0x1147, B:846:0x114f, B:848:0x1157, B:849:0x1161, B:851:0x1169, B:852:0x1172, B:854:0x117a, B:855:0x1183, B:857:0x118b, B:858:0x1199, B:860:0x11a1, B:861:0x11af, B:863:0x11b8, B:864:0x11c2, B:866:0x11ca, B:867:0x11d2, B:869:0x11da, B:870:0x11e2, B:872:0x11eb, B:873:0x11f4, B:875:0x11fc, B:876:0x1204, B:878:0x120c, B:879:0x1215, B:881:0x121e, B:882:0x1228, B:884:0x1230, B:885:0x123a, B:887:0x1242, B:888:0x124c, B:890:0x1254, B:891:0x125d, B:893:0x1265, B:894:0x126e, B:896:0x1276, B:897:0x1281, B:899:0x1289, B:900:0x1291, B:902:0x1299, B:903:0x12a1, B:905:0x12a9, B:906:0x12b1, B:908:0x12b9, B:909:0x12c1, B:911:0x12c9, B:913:0x12d5, B:915:0x12dd, B:916:0x12ef, B:918:0x12f7, B:919:0x12ff, B:921:0x1307, B:922:0x130f, B:924:0x1317, B:925:0x131f, B:927:0x1327, B:928:0x132f, B:930:0x1337, B:931:0x133f, B:933:0x1347, B:708:0x0e41, B:686:0x0dad, B:597:0x0bc3, B:599:0x0bc9, B:581:0x0b86, B:583:0x0b8c, B:565:0x0b49, B:567:0x0b4f, B:549:0x0b0c, B:551:0x0b12, B:533:0x0acf, B:535:0x0ad5, B:516:0x0a82, B:518:0x0a88, B:519:0x0a92, B:190:0x0417, B:675:0x0d51, B:677:0x0d5f, B:679:0x0d6b, B:681:0x0d9c, B:682:0x0da3, B:689:0x0db8, B:691:0x0dc5, B:693:0x0dcb, B:695:0x0dd4, B:697:0x0ddd, B:699:0x0de6, B:701:0x0def, B:703:0x0e30, B:704:0x0e37), top: B:948:0x0061, inners: #1, #4, #6, #7, #11, #14, #18, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0b12 A[Catch: Exception -> 0x1350, TryCatch #0 {Exception -> 0x1350, blocks: (B:12:0x0061, B:14:0x006c, B:16:0x0072, B:17:0x0075, B:18:0x0078, B:22:0x0084, B:24:0x0092, B:26:0x009e, B:28:0x00a4, B:30:0x00ac, B:31:0x00be, B:33:0x00c4, B:34:0x00cc, B:36:0x00d4, B:37:0x00dd, B:39:0x00e5, B:40:0x00ee, B:42:0x00f6, B:43:0x00ff, B:45:0x0107, B:46:0x0111, B:48:0x0119, B:49:0x0123, B:51:0x012b, B:52:0x0134, B:54:0x013c, B:55:0x0145, B:57:0x014d, B:58:0x0156, B:60:0x015e, B:61:0x0168, B:63:0x0171, B:64:0x0179, B:66:0x0181, B:68:0x018a, B:69:0x018e, B:70:0x0193, B:72:0x019b, B:191:0x041a, B:193:0x0422, B:194:0x0427, B:196:0x042f, B:197:0x0434, B:199:0x043c, B:200:0x0441, B:202:0x0449, B:203:0x0451, B:205:0x0459, B:206:0x0461, B:208:0x0469, B:209:0x0471, B:211:0x0479, B:212:0x0481, B:214:0x048a, B:216:0x0493, B:217:0x0497, B:218:0x049a, B:220:0x04a3, B:222:0x04ac, B:223:0x04b0, B:224:0x04b3, B:226:0x04bc, B:228:0x04c5, B:229:0x04c9, B:230:0x04cc, B:232:0x04d4, B:234:0x04dc, B:235:0x04e0, B:236:0x04e3, B:238:0x04ec, B:240:0x04f5, B:241:0x04f9, B:242:0x04fc, B:244:0x0504, B:245:0x050f, B:247:0x0518, B:249:0x0521, B:250:0x0525, B:251:0x0528, B:253:0x0531, B:255:0x053a, B:256:0x053e, B:257:0x0541, B:259:0x054a, B:261:0x0553, B:262:0x0557, B:263:0x055a, B:265:0x0562, B:266:0x056a, B:268:0x0572, B:269:0x057a, B:271:0x0582, B:272:0x058b, B:274:0x0593, B:275:0x059b, B:277:0x05a3, B:278:0x05ac, B:280:0x05b4, B:281:0x05bd, B:283:0x05c5, B:284:0x05ce, B:286:0x05d7, B:288:0x05e0, B:289:0x05e4, B:290:0x05e7, B:292:0x05ef, B:294:0x05f7, B:295:0x05fb, B:296:0x05fe, B:298:0x0607, B:300:0x0610, B:301:0x0614, B:302:0x0617, B:304:0x061f, B:306:0x0627, B:307:0x062b, B:308:0x062e, B:310:0x0637, B:312:0x0640, B:313:0x0644, B:314:0x0647, B:316:0x0650, B:318:0x0659, B:319:0x065d, B:320:0x0660, B:322:0x0669, B:324:0x0672, B:325:0x0676, B:326:0x0679, B:328:0x0682, B:329:0x068b, B:331:0x0694, B:332:0x069d, B:334:0x06a5, B:335:0x06ad, B:337:0x06b6, B:338:0x06bf, B:340:0x06c8, B:341:0x06d1, B:343:0x06da, B:344:0x06e4, B:346:0x06ed, B:347:0x06f7, B:349:0x0700, B:350:0x070a, B:352:0x0713, B:353:0x071d, B:355:0x0726, B:356:0x0730, B:358:0x0739, B:359:0x0743, B:361:0x074c, B:362:0x0756, B:364:0x075f, B:365:0x0769, B:367:0x0772, B:368:0x077c, B:370:0x0782, B:371:0x0788, B:373:0x0791, B:374:0x079b, B:376:0x07a4, B:377:0x07ae, B:379:0x07b4, B:380:0x07ba, B:382:0x07c0, B:383:0x07c6, B:385:0x07cf, B:386:0x07d8, B:388:0x07de, B:389:0x07e4, B:391:0x07ed, B:392:0x07f6, B:394:0x07ff, B:395:0x0808, B:397:0x0811, B:398:0x081a, B:400:0x0820, B:401:0x0826, B:403:0x082c, B:404:0x0832, B:406:0x083a, B:407:0x0840, B:409:0x0848, B:410:0x084e, B:412:0x0856, B:413:0x085c, B:415:0x0864, B:416:0x086a, B:418:0x0872, B:419:0x087a, B:421:0x0882, B:422:0x088a, B:424:0x0893, B:425:0x089c, B:427:0x08a5, B:428:0x08ae, B:430:0x08b6, B:431:0x08be, B:433:0x08c6, B:434:0x08ce, B:436:0x08d6, B:437:0x08de, B:439:0x08e6, B:440:0x08ee, B:442:0x08f6, B:444:0x0904, B:446:0x090d, B:447:0x0917, B:449:0x091f, B:450:0x0927, B:452:0x092f, B:453:0x0937, B:455:0x093f, B:456:0x0947, B:458:0x094f, B:459:0x0957, B:461:0x095f, B:462:0x0968, B:464:0x0970, B:465:0x0979, B:467:0x0981, B:468:0x098a, B:470:0x0992, B:471:0x099a, B:473:0x09a2, B:474:0x09aa, B:476:0x09b2, B:477:0x09ba, B:479:0x09c2, B:480:0x09ca, B:483:0x09db, B:486:0x09ec, B:489:0x09fd, B:492:0x0a0e, B:494:0x0a16, B:496:0x0a24, B:497:0x0a26, B:500:0x0a37, B:503:0x0a48, B:505:0x0a50, B:507:0x0a5c, B:509:0x0a62, B:510:0x0a72, B:512:0x0a75, B:517:0x0a85, B:520:0x0a9b, B:522:0x0aa3, B:524:0x0aaf, B:526:0x0ab5, B:527:0x0abf, B:529:0x0ac2, B:534:0x0ad2, B:536:0x0ad8, B:538:0x0ae0, B:540:0x0aec, B:542:0x0af2, B:543:0x0afc, B:545:0x0aff, B:550:0x0b0f, B:552:0x0b15, B:554:0x0b1d, B:556:0x0b29, B:558:0x0b2f, B:559:0x0b39, B:561:0x0b3c, B:566:0x0b4c, B:568:0x0b52, B:570:0x0b5a, B:572:0x0b66, B:574:0x0b6c, B:575:0x0b76, B:577:0x0b79, B:582:0x0b89, B:584:0x0b8f, B:586:0x0b97, B:588:0x0ba3, B:590:0x0ba9, B:591:0x0bb3, B:593:0x0bb6, B:598:0x0bc6, B:600:0x0bcc, B:602:0x0bd5, B:604:0x0bde, B:606:0x0be4, B:608:0x0bf2, B:612:0x0c15, B:614:0x0c1d, B:616:0x0c29, B:617:0x0c2f, B:619:0x0c35, B:620:0x0c3b, B:622:0x0c41, B:623:0x0c47, B:625:0x0c4d, B:626:0x0c53, B:628:0x0c59, B:629:0x0c5f, B:631:0x0c65, B:632:0x0c6b, B:634:0x0c71, B:635:0x0c77, B:637:0x0c7f, B:638:0x0c85, B:640:0x0c8d, B:641:0x0c93, B:643:0x0c9b, B:644:0x0ca1, B:646:0x0ca9, B:648:0x0cb7, B:649:0x0cc0, B:651:0x0cc8, B:652:0x0cd1, B:654:0x0cd9, B:655:0x0ce2, B:657:0x0cea, B:658:0x0cf3, B:660:0x0cfb, B:661:0x0d04, B:663:0x0d0c, B:664:0x0d15, B:666:0x0d1d, B:667:0x0d26, B:669:0x0d2e, B:670:0x0d36, B:672:0x0d3f, B:673:0x0d48, B:687:0x0db0, B:709:0x0e44, B:711:0x0e4c, B:712:0x0e54, B:714:0x0e5c, B:715:0x0e64, B:717:0x0e6c, B:718:0x0e74, B:720:0x0e7c, B:721:0x0e84, B:723:0x0e8c, B:724:0x0e94, B:726:0x0e9c, B:727:0x0ea4, B:729:0x0eac, B:730:0x0eb4, B:732:0x0ebc, B:733:0x0ec4, B:735:0x0ecc, B:736:0x0ed4, B:738:0x0edc, B:739:0x0ee5, B:741:0x0eed, B:742:0x0ef5, B:744:0x0efd, B:745:0x0f05, B:747:0x0f0d, B:748:0x0f15, B:750:0x0f1d, B:751:0x0f25, B:753:0x0f2d, B:754:0x0f35, B:756:0x0f3d, B:757:0x0f45, B:759:0x0f4d, B:760:0x0f55, B:762:0x0f5d, B:763:0x0f65, B:765:0x0f6d, B:766:0x0f76, B:768:0x0f7e, B:769:0x0f86, B:771:0x0f8e, B:772:0x0f96, B:774:0x0f9e, B:775:0x0fa7, B:777:0x0faf, B:778:0x0fb9, B:780:0x0fc1, B:781:0x0fca, B:783:0x0fd2, B:784:0x0fdc, B:786:0x0fe4, B:787:0x0fee, B:789:0x0ff6, B:790:0x0ffe, B:792:0x1006, B:793:0x100e, B:795:0x1016, B:796:0x101e, B:798:0x1026, B:799:0x102e, B:801:0x1036, B:802:0x103f, B:804:0x1047, B:805:0x1051, B:807:0x1059, B:808:0x1062, B:810:0x106a, B:811:0x1073, B:813:0x107b, B:814:0x1084, B:816:0x108c, B:822:0x10c8, B:824:0x10d0, B:825:0x10da, B:827:0x10e2, B:828:0x10ea, B:830:0x10f2, B:831:0x10fb, B:833:0x1103, B:834:0x110d, B:836:0x1115, B:837:0x111e, B:839:0x1126, B:840:0x112e, B:842:0x1136, B:843:0x113f, B:845:0x1147, B:846:0x114f, B:848:0x1157, B:849:0x1161, B:851:0x1169, B:852:0x1172, B:854:0x117a, B:855:0x1183, B:857:0x118b, B:858:0x1199, B:860:0x11a1, B:861:0x11af, B:863:0x11b8, B:864:0x11c2, B:866:0x11ca, B:867:0x11d2, B:869:0x11da, B:870:0x11e2, B:872:0x11eb, B:873:0x11f4, B:875:0x11fc, B:876:0x1204, B:878:0x120c, B:879:0x1215, B:881:0x121e, B:882:0x1228, B:884:0x1230, B:885:0x123a, B:887:0x1242, B:888:0x124c, B:890:0x1254, B:891:0x125d, B:893:0x1265, B:894:0x126e, B:896:0x1276, B:897:0x1281, B:899:0x1289, B:900:0x1291, B:902:0x1299, B:903:0x12a1, B:905:0x12a9, B:906:0x12b1, B:908:0x12b9, B:909:0x12c1, B:911:0x12c9, B:913:0x12d5, B:915:0x12dd, B:916:0x12ef, B:918:0x12f7, B:919:0x12ff, B:921:0x1307, B:922:0x130f, B:924:0x1317, B:925:0x131f, B:927:0x1327, B:928:0x132f, B:930:0x1337, B:931:0x133f, B:933:0x1347, B:708:0x0e41, B:686:0x0dad, B:597:0x0bc3, B:599:0x0bc9, B:581:0x0b86, B:583:0x0b8c, B:565:0x0b49, B:567:0x0b4f, B:549:0x0b0c, B:551:0x0b12, B:533:0x0acf, B:535:0x0ad5, B:516:0x0a82, B:518:0x0a88, B:519:0x0a92, B:190:0x0417, B:675:0x0d51, B:677:0x0d5f, B:679:0x0d6b, B:681:0x0d9c, B:682:0x0da3, B:689:0x0db8, B:691:0x0dc5, B:693:0x0dcb, B:695:0x0dd4, B:697:0x0ddd, B:699:0x0de6, B:701:0x0def, B:703:0x0e30, B:704:0x0e37), top: B:948:0x0061, inners: #1, #4, #6, #7, #11, #14, #18, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0b4f A[Catch: Exception -> 0x1350, TryCatch #0 {Exception -> 0x1350, blocks: (B:12:0x0061, B:14:0x006c, B:16:0x0072, B:17:0x0075, B:18:0x0078, B:22:0x0084, B:24:0x0092, B:26:0x009e, B:28:0x00a4, B:30:0x00ac, B:31:0x00be, B:33:0x00c4, B:34:0x00cc, B:36:0x00d4, B:37:0x00dd, B:39:0x00e5, B:40:0x00ee, B:42:0x00f6, B:43:0x00ff, B:45:0x0107, B:46:0x0111, B:48:0x0119, B:49:0x0123, B:51:0x012b, B:52:0x0134, B:54:0x013c, B:55:0x0145, B:57:0x014d, B:58:0x0156, B:60:0x015e, B:61:0x0168, B:63:0x0171, B:64:0x0179, B:66:0x0181, B:68:0x018a, B:69:0x018e, B:70:0x0193, B:72:0x019b, B:191:0x041a, B:193:0x0422, B:194:0x0427, B:196:0x042f, B:197:0x0434, B:199:0x043c, B:200:0x0441, B:202:0x0449, B:203:0x0451, B:205:0x0459, B:206:0x0461, B:208:0x0469, B:209:0x0471, B:211:0x0479, B:212:0x0481, B:214:0x048a, B:216:0x0493, B:217:0x0497, B:218:0x049a, B:220:0x04a3, B:222:0x04ac, B:223:0x04b0, B:224:0x04b3, B:226:0x04bc, B:228:0x04c5, B:229:0x04c9, B:230:0x04cc, B:232:0x04d4, B:234:0x04dc, B:235:0x04e0, B:236:0x04e3, B:238:0x04ec, B:240:0x04f5, B:241:0x04f9, B:242:0x04fc, B:244:0x0504, B:245:0x050f, B:247:0x0518, B:249:0x0521, B:250:0x0525, B:251:0x0528, B:253:0x0531, B:255:0x053a, B:256:0x053e, B:257:0x0541, B:259:0x054a, B:261:0x0553, B:262:0x0557, B:263:0x055a, B:265:0x0562, B:266:0x056a, B:268:0x0572, B:269:0x057a, B:271:0x0582, B:272:0x058b, B:274:0x0593, B:275:0x059b, B:277:0x05a3, B:278:0x05ac, B:280:0x05b4, B:281:0x05bd, B:283:0x05c5, B:284:0x05ce, B:286:0x05d7, B:288:0x05e0, B:289:0x05e4, B:290:0x05e7, B:292:0x05ef, B:294:0x05f7, B:295:0x05fb, B:296:0x05fe, B:298:0x0607, B:300:0x0610, B:301:0x0614, B:302:0x0617, B:304:0x061f, B:306:0x0627, B:307:0x062b, B:308:0x062e, B:310:0x0637, B:312:0x0640, B:313:0x0644, B:314:0x0647, B:316:0x0650, B:318:0x0659, B:319:0x065d, B:320:0x0660, B:322:0x0669, B:324:0x0672, B:325:0x0676, B:326:0x0679, B:328:0x0682, B:329:0x068b, B:331:0x0694, B:332:0x069d, B:334:0x06a5, B:335:0x06ad, B:337:0x06b6, B:338:0x06bf, B:340:0x06c8, B:341:0x06d1, B:343:0x06da, B:344:0x06e4, B:346:0x06ed, B:347:0x06f7, B:349:0x0700, B:350:0x070a, B:352:0x0713, B:353:0x071d, B:355:0x0726, B:356:0x0730, B:358:0x0739, B:359:0x0743, B:361:0x074c, B:362:0x0756, B:364:0x075f, B:365:0x0769, B:367:0x0772, B:368:0x077c, B:370:0x0782, B:371:0x0788, B:373:0x0791, B:374:0x079b, B:376:0x07a4, B:377:0x07ae, B:379:0x07b4, B:380:0x07ba, B:382:0x07c0, B:383:0x07c6, B:385:0x07cf, B:386:0x07d8, B:388:0x07de, B:389:0x07e4, B:391:0x07ed, B:392:0x07f6, B:394:0x07ff, B:395:0x0808, B:397:0x0811, B:398:0x081a, B:400:0x0820, B:401:0x0826, B:403:0x082c, B:404:0x0832, B:406:0x083a, B:407:0x0840, B:409:0x0848, B:410:0x084e, B:412:0x0856, B:413:0x085c, B:415:0x0864, B:416:0x086a, B:418:0x0872, B:419:0x087a, B:421:0x0882, B:422:0x088a, B:424:0x0893, B:425:0x089c, B:427:0x08a5, B:428:0x08ae, B:430:0x08b6, B:431:0x08be, B:433:0x08c6, B:434:0x08ce, B:436:0x08d6, B:437:0x08de, B:439:0x08e6, B:440:0x08ee, B:442:0x08f6, B:444:0x0904, B:446:0x090d, B:447:0x0917, B:449:0x091f, B:450:0x0927, B:452:0x092f, B:453:0x0937, B:455:0x093f, B:456:0x0947, B:458:0x094f, B:459:0x0957, B:461:0x095f, B:462:0x0968, B:464:0x0970, B:465:0x0979, B:467:0x0981, B:468:0x098a, B:470:0x0992, B:471:0x099a, B:473:0x09a2, B:474:0x09aa, B:476:0x09b2, B:477:0x09ba, B:479:0x09c2, B:480:0x09ca, B:483:0x09db, B:486:0x09ec, B:489:0x09fd, B:492:0x0a0e, B:494:0x0a16, B:496:0x0a24, B:497:0x0a26, B:500:0x0a37, B:503:0x0a48, B:505:0x0a50, B:507:0x0a5c, B:509:0x0a62, B:510:0x0a72, B:512:0x0a75, B:517:0x0a85, B:520:0x0a9b, B:522:0x0aa3, B:524:0x0aaf, B:526:0x0ab5, B:527:0x0abf, B:529:0x0ac2, B:534:0x0ad2, B:536:0x0ad8, B:538:0x0ae0, B:540:0x0aec, B:542:0x0af2, B:543:0x0afc, B:545:0x0aff, B:550:0x0b0f, B:552:0x0b15, B:554:0x0b1d, B:556:0x0b29, B:558:0x0b2f, B:559:0x0b39, B:561:0x0b3c, B:566:0x0b4c, B:568:0x0b52, B:570:0x0b5a, B:572:0x0b66, B:574:0x0b6c, B:575:0x0b76, B:577:0x0b79, B:582:0x0b89, B:584:0x0b8f, B:586:0x0b97, B:588:0x0ba3, B:590:0x0ba9, B:591:0x0bb3, B:593:0x0bb6, B:598:0x0bc6, B:600:0x0bcc, B:602:0x0bd5, B:604:0x0bde, B:606:0x0be4, B:608:0x0bf2, B:612:0x0c15, B:614:0x0c1d, B:616:0x0c29, B:617:0x0c2f, B:619:0x0c35, B:620:0x0c3b, B:622:0x0c41, B:623:0x0c47, B:625:0x0c4d, B:626:0x0c53, B:628:0x0c59, B:629:0x0c5f, B:631:0x0c65, B:632:0x0c6b, B:634:0x0c71, B:635:0x0c77, B:637:0x0c7f, B:638:0x0c85, B:640:0x0c8d, B:641:0x0c93, B:643:0x0c9b, B:644:0x0ca1, B:646:0x0ca9, B:648:0x0cb7, B:649:0x0cc0, B:651:0x0cc8, B:652:0x0cd1, B:654:0x0cd9, B:655:0x0ce2, B:657:0x0cea, B:658:0x0cf3, B:660:0x0cfb, B:661:0x0d04, B:663:0x0d0c, B:664:0x0d15, B:666:0x0d1d, B:667:0x0d26, B:669:0x0d2e, B:670:0x0d36, B:672:0x0d3f, B:673:0x0d48, B:687:0x0db0, B:709:0x0e44, B:711:0x0e4c, B:712:0x0e54, B:714:0x0e5c, B:715:0x0e64, B:717:0x0e6c, B:718:0x0e74, B:720:0x0e7c, B:721:0x0e84, B:723:0x0e8c, B:724:0x0e94, B:726:0x0e9c, B:727:0x0ea4, B:729:0x0eac, B:730:0x0eb4, B:732:0x0ebc, B:733:0x0ec4, B:735:0x0ecc, B:736:0x0ed4, B:738:0x0edc, B:739:0x0ee5, B:741:0x0eed, B:742:0x0ef5, B:744:0x0efd, B:745:0x0f05, B:747:0x0f0d, B:748:0x0f15, B:750:0x0f1d, B:751:0x0f25, B:753:0x0f2d, B:754:0x0f35, B:756:0x0f3d, B:757:0x0f45, B:759:0x0f4d, B:760:0x0f55, B:762:0x0f5d, B:763:0x0f65, B:765:0x0f6d, B:766:0x0f76, B:768:0x0f7e, B:769:0x0f86, B:771:0x0f8e, B:772:0x0f96, B:774:0x0f9e, B:775:0x0fa7, B:777:0x0faf, B:778:0x0fb9, B:780:0x0fc1, B:781:0x0fca, B:783:0x0fd2, B:784:0x0fdc, B:786:0x0fe4, B:787:0x0fee, B:789:0x0ff6, B:790:0x0ffe, B:792:0x1006, B:793:0x100e, B:795:0x1016, B:796:0x101e, B:798:0x1026, B:799:0x102e, B:801:0x1036, B:802:0x103f, B:804:0x1047, B:805:0x1051, B:807:0x1059, B:808:0x1062, B:810:0x106a, B:811:0x1073, B:813:0x107b, B:814:0x1084, B:816:0x108c, B:822:0x10c8, B:824:0x10d0, B:825:0x10da, B:827:0x10e2, B:828:0x10ea, B:830:0x10f2, B:831:0x10fb, B:833:0x1103, B:834:0x110d, B:836:0x1115, B:837:0x111e, B:839:0x1126, B:840:0x112e, B:842:0x1136, B:843:0x113f, B:845:0x1147, B:846:0x114f, B:848:0x1157, B:849:0x1161, B:851:0x1169, B:852:0x1172, B:854:0x117a, B:855:0x1183, B:857:0x118b, B:858:0x1199, B:860:0x11a1, B:861:0x11af, B:863:0x11b8, B:864:0x11c2, B:866:0x11ca, B:867:0x11d2, B:869:0x11da, B:870:0x11e2, B:872:0x11eb, B:873:0x11f4, B:875:0x11fc, B:876:0x1204, B:878:0x120c, B:879:0x1215, B:881:0x121e, B:882:0x1228, B:884:0x1230, B:885:0x123a, B:887:0x1242, B:888:0x124c, B:890:0x1254, B:891:0x125d, B:893:0x1265, B:894:0x126e, B:896:0x1276, B:897:0x1281, B:899:0x1289, B:900:0x1291, B:902:0x1299, B:903:0x12a1, B:905:0x12a9, B:906:0x12b1, B:908:0x12b9, B:909:0x12c1, B:911:0x12c9, B:913:0x12d5, B:915:0x12dd, B:916:0x12ef, B:918:0x12f7, B:919:0x12ff, B:921:0x1307, B:922:0x130f, B:924:0x1317, B:925:0x131f, B:927:0x1327, B:928:0x132f, B:930:0x1337, B:931:0x133f, B:933:0x1347, B:708:0x0e41, B:686:0x0dad, B:597:0x0bc3, B:599:0x0bc9, B:581:0x0b86, B:583:0x0b8c, B:565:0x0b49, B:567:0x0b4f, B:549:0x0b0c, B:551:0x0b12, B:533:0x0acf, B:535:0x0ad5, B:516:0x0a82, B:518:0x0a88, B:519:0x0a92, B:190:0x0417, B:675:0x0d51, B:677:0x0d5f, B:679:0x0d6b, B:681:0x0d9c, B:682:0x0da3, B:689:0x0db8, B:691:0x0dc5, B:693:0x0dcb, B:695:0x0dd4, B:697:0x0ddd, B:699:0x0de6, B:701:0x0def, B:703:0x0e30, B:704:0x0e37), top: B:948:0x0061, inners: #1, #4, #6, #7, #11, #14, #18, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0b8c A[Catch: Exception -> 0x1350, TryCatch #0 {Exception -> 0x1350, blocks: (B:12:0x0061, B:14:0x006c, B:16:0x0072, B:17:0x0075, B:18:0x0078, B:22:0x0084, B:24:0x0092, B:26:0x009e, B:28:0x00a4, B:30:0x00ac, B:31:0x00be, B:33:0x00c4, B:34:0x00cc, B:36:0x00d4, B:37:0x00dd, B:39:0x00e5, B:40:0x00ee, B:42:0x00f6, B:43:0x00ff, B:45:0x0107, B:46:0x0111, B:48:0x0119, B:49:0x0123, B:51:0x012b, B:52:0x0134, B:54:0x013c, B:55:0x0145, B:57:0x014d, B:58:0x0156, B:60:0x015e, B:61:0x0168, B:63:0x0171, B:64:0x0179, B:66:0x0181, B:68:0x018a, B:69:0x018e, B:70:0x0193, B:72:0x019b, B:191:0x041a, B:193:0x0422, B:194:0x0427, B:196:0x042f, B:197:0x0434, B:199:0x043c, B:200:0x0441, B:202:0x0449, B:203:0x0451, B:205:0x0459, B:206:0x0461, B:208:0x0469, B:209:0x0471, B:211:0x0479, B:212:0x0481, B:214:0x048a, B:216:0x0493, B:217:0x0497, B:218:0x049a, B:220:0x04a3, B:222:0x04ac, B:223:0x04b0, B:224:0x04b3, B:226:0x04bc, B:228:0x04c5, B:229:0x04c9, B:230:0x04cc, B:232:0x04d4, B:234:0x04dc, B:235:0x04e0, B:236:0x04e3, B:238:0x04ec, B:240:0x04f5, B:241:0x04f9, B:242:0x04fc, B:244:0x0504, B:245:0x050f, B:247:0x0518, B:249:0x0521, B:250:0x0525, B:251:0x0528, B:253:0x0531, B:255:0x053a, B:256:0x053e, B:257:0x0541, B:259:0x054a, B:261:0x0553, B:262:0x0557, B:263:0x055a, B:265:0x0562, B:266:0x056a, B:268:0x0572, B:269:0x057a, B:271:0x0582, B:272:0x058b, B:274:0x0593, B:275:0x059b, B:277:0x05a3, B:278:0x05ac, B:280:0x05b4, B:281:0x05bd, B:283:0x05c5, B:284:0x05ce, B:286:0x05d7, B:288:0x05e0, B:289:0x05e4, B:290:0x05e7, B:292:0x05ef, B:294:0x05f7, B:295:0x05fb, B:296:0x05fe, B:298:0x0607, B:300:0x0610, B:301:0x0614, B:302:0x0617, B:304:0x061f, B:306:0x0627, B:307:0x062b, B:308:0x062e, B:310:0x0637, B:312:0x0640, B:313:0x0644, B:314:0x0647, B:316:0x0650, B:318:0x0659, B:319:0x065d, B:320:0x0660, B:322:0x0669, B:324:0x0672, B:325:0x0676, B:326:0x0679, B:328:0x0682, B:329:0x068b, B:331:0x0694, B:332:0x069d, B:334:0x06a5, B:335:0x06ad, B:337:0x06b6, B:338:0x06bf, B:340:0x06c8, B:341:0x06d1, B:343:0x06da, B:344:0x06e4, B:346:0x06ed, B:347:0x06f7, B:349:0x0700, B:350:0x070a, B:352:0x0713, B:353:0x071d, B:355:0x0726, B:356:0x0730, B:358:0x0739, B:359:0x0743, B:361:0x074c, B:362:0x0756, B:364:0x075f, B:365:0x0769, B:367:0x0772, B:368:0x077c, B:370:0x0782, B:371:0x0788, B:373:0x0791, B:374:0x079b, B:376:0x07a4, B:377:0x07ae, B:379:0x07b4, B:380:0x07ba, B:382:0x07c0, B:383:0x07c6, B:385:0x07cf, B:386:0x07d8, B:388:0x07de, B:389:0x07e4, B:391:0x07ed, B:392:0x07f6, B:394:0x07ff, B:395:0x0808, B:397:0x0811, B:398:0x081a, B:400:0x0820, B:401:0x0826, B:403:0x082c, B:404:0x0832, B:406:0x083a, B:407:0x0840, B:409:0x0848, B:410:0x084e, B:412:0x0856, B:413:0x085c, B:415:0x0864, B:416:0x086a, B:418:0x0872, B:419:0x087a, B:421:0x0882, B:422:0x088a, B:424:0x0893, B:425:0x089c, B:427:0x08a5, B:428:0x08ae, B:430:0x08b6, B:431:0x08be, B:433:0x08c6, B:434:0x08ce, B:436:0x08d6, B:437:0x08de, B:439:0x08e6, B:440:0x08ee, B:442:0x08f6, B:444:0x0904, B:446:0x090d, B:447:0x0917, B:449:0x091f, B:450:0x0927, B:452:0x092f, B:453:0x0937, B:455:0x093f, B:456:0x0947, B:458:0x094f, B:459:0x0957, B:461:0x095f, B:462:0x0968, B:464:0x0970, B:465:0x0979, B:467:0x0981, B:468:0x098a, B:470:0x0992, B:471:0x099a, B:473:0x09a2, B:474:0x09aa, B:476:0x09b2, B:477:0x09ba, B:479:0x09c2, B:480:0x09ca, B:483:0x09db, B:486:0x09ec, B:489:0x09fd, B:492:0x0a0e, B:494:0x0a16, B:496:0x0a24, B:497:0x0a26, B:500:0x0a37, B:503:0x0a48, B:505:0x0a50, B:507:0x0a5c, B:509:0x0a62, B:510:0x0a72, B:512:0x0a75, B:517:0x0a85, B:520:0x0a9b, B:522:0x0aa3, B:524:0x0aaf, B:526:0x0ab5, B:527:0x0abf, B:529:0x0ac2, B:534:0x0ad2, B:536:0x0ad8, B:538:0x0ae0, B:540:0x0aec, B:542:0x0af2, B:543:0x0afc, B:545:0x0aff, B:550:0x0b0f, B:552:0x0b15, B:554:0x0b1d, B:556:0x0b29, B:558:0x0b2f, B:559:0x0b39, B:561:0x0b3c, B:566:0x0b4c, B:568:0x0b52, B:570:0x0b5a, B:572:0x0b66, B:574:0x0b6c, B:575:0x0b76, B:577:0x0b79, B:582:0x0b89, B:584:0x0b8f, B:586:0x0b97, B:588:0x0ba3, B:590:0x0ba9, B:591:0x0bb3, B:593:0x0bb6, B:598:0x0bc6, B:600:0x0bcc, B:602:0x0bd5, B:604:0x0bde, B:606:0x0be4, B:608:0x0bf2, B:612:0x0c15, B:614:0x0c1d, B:616:0x0c29, B:617:0x0c2f, B:619:0x0c35, B:620:0x0c3b, B:622:0x0c41, B:623:0x0c47, B:625:0x0c4d, B:626:0x0c53, B:628:0x0c59, B:629:0x0c5f, B:631:0x0c65, B:632:0x0c6b, B:634:0x0c71, B:635:0x0c77, B:637:0x0c7f, B:638:0x0c85, B:640:0x0c8d, B:641:0x0c93, B:643:0x0c9b, B:644:0x0ca1, B:646:0x0ca9, B:648:0x0cb7, B:649:0x0cc0, B:651:0x0cc8, B:652:0x0cd1, B:654:0x0cd9, B:655:0x0ce2, B:657:0x0cea, B:658:0x0cf3, B:660:0x0cfb, B:661:0x0d04, B:663:0x0d0c, B:664:0x0d15, B:666:0x0d1d, B:667:0x0d26, B:669:0x0d2e, B:670:0x0d36, B:672:0x0d3f, B:673:0x0d48, B:687:0x0db0, B:709:0x0e44, B:711:0x0e4c, B:712:0x0e54, B:714:0x0e5c, B:715:0x0e64, B:717:0x0e6c, B:718:0x0e74, B:720:0x0e7c, B:721:0x0e84, B:723:0x0e8c, B:724:0x0e94, B:726:0x0e9c, B:727:0x0ea4, B:729:0x0eac, B:730:0x0eb4, B:732:0x0ebc, B:733:0x0ec4, B:735:0x0ecc, B:736:0x0ed4, B:738:0x0edc, B:739:0x0ee5, B:741:0x0eed, B:742:0x0ef5, B:744:0x0efd, B:745:0x0f05, B:747:0x0f0d, B:748:0x0f15, B:750:0x0f1d, B:751:0x0f25, B:753:0x0f2d, B:754:0x0f35, B:756:0x0f3d, B:757:0x0f45, B:759:0x0f4d, B:760:0x0f55, B:762:0x0f5d, B:763:0x0f65, B:765:0x0f6d, B:766:0x0f76, B:768:0x0f7e, B:769:0x0f86, B:771:0x0f8e, B:772:0x0f96, B:774:0x0f9e, B:775:0x0fa7, B:777:0x0faf, B:778:0x0fb9, B:780:0x0fc1, B:781:0x0fca, B:783:0x0fd2, B:784:0x0fdc, B:786:0x0fe4, B:787:0x0fee, B:789:0x0ff6, B:790:0x0ffe, B:792:0x1006, B:793:0x100e, B:795:0x1016, B:796:0x101e, B:798:0x1026, B:799:0x102e, B:801:0x1036, B:802:0x103f, B:804:0x1047, B:805:0x1051, B:807:0x1059, B:808:0x1062, B:810:0x106a, B:811:0x1073, B:813:0x107b, B:814:0x1084, B:816:0x108c, B:822:0x10c8, B:824:0x10d0, B:825:0x10da, B:827:0x10e2, B:828:0x10ea, B:830:0x10f2, B:831:0x10fb, B:833:0x1103, B:834:0x110d, B:836:0x1115, B:837:0x111e, B:839:0x1126, B:840:0x112e, B:842:0x1136, B:843:0x113f, B:845:0x1147, B:846:0x114f, B:848:0x1157, B:849:0x1161, B:851:0x1169, B:852:0x1172, B:854:0x117a, B:855:0x1183, B:857:0x118b, B:858:0x1199, B:860:0x11a1, B:861:0x11af, B:863:0x11b8, B:864:0x11c2, B:866:0x11ca, B:867:0x11d2, B:869:0x11da, B:870:0x11e2, B:872:0x11eb, B:873:0x11f4, B:875:0x11fc, B:876:0x1204, B:878:0x120c, B:879:0x1215, B:881:0x121e, B:882:0x1228, B:884:0x1230, B:885:0x123a, B:887:0x1242, B:888:0x124c, B:890:0x1254, B:891:0x125d, B:893:0x1265, B:894:0x126e, B:896:0x1276, B:897:0x1281, B:899:0x1289, B:900:0x1291, B:902:0x1299, B:903:0x12a1, B:905:0x12a9, B:906:0x12b1, B:908:0x12b9, B:909:0x12c1, B:911:0x12c9, B:913:0x12d5, B:915:0x12dd, B:916:0x12ef, B:918:0x12f7, B:919:0x12ff, B:921:0x1307, B:922:0x130f, B:924:0x1317, B:925:0x131f, B:927:0x1327, B:928:0x132f, B:930:0x1337, B:931:0x133f, B:933:0x1347, B:708:0x0e41, B:686:0x0dad, B:597:0x0bc3, B:599:0x0bc9, B:581:0x0b86, B:583:0x0b8c, B:565:0x0b49, B:567:0x0b4f, B:549:0x0b0c, B:551:0x0b12, B:533:0x0acf, B:535:0x0ad5, B:516:0x0a82, B:518:0x0a88, B:519:0x0a92, B:190:0x0417, B:675:0x0d51, B:677:0x0d5f, B:679:0x0d6b, B:681:0x0d9c, B:682:0x0da3, B:689:0x0db8, B:691:0x0dc5, B:693:0x0dcb, B:695:0x0dd4, B:697:0x0ddd, B:699:0x0de6, B:701:0x0def, B:703:0x0e30, B:704:0x0e37), top: B:948:0x0061, inners: #1, #4, #6, #7, #11, #14, #18, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0bc9 A[Catch: Exception -> 0x1350, TryCatch #0 {Exception -> 0x1350, blocks: (B:12:0x0061, B:14:0x006c, B:16:0x0072, B:17:0x0075, B:18:0x0078, B:22:0x0084, B:24:0x0092, B:26:0x009e, B:28:0x00a4, B:30:0x00ac, B:31:0x00be, B:33:0x00c4, B:34:0x00cc, B:36:0x00d4, B:37:0x00dd, B:39:0x00e5, B:40:0x00ee, B:42:0x00f6, B:43:0x00ff, B:45:0x0107, B:46:0x0111, B:48:0x0119, B:49:0x0123, B:51:0x012b, B:52:0x0134, B:54:0x013c, B:55:0x0145, B:57:0x014d, B:58:0x0156, B:60:0x015e, B:61:0x0168, B:63:0x0171, B:64:0x0179, B:66:0x0181, B:68:0x018a, B:69:0x018e, B:70:0x0193, B:72:0x019b, B:191:0x041a, B:193:0x0422, B:194:0x0427, B:196:0x042f, B:197:0x0434, B:199:0x043c, B:200:0x0441, B:202:0x0449, B:203:0x0451, B:205:0x0459, B:206:0x0461, B:208:0x0469, B:209:0x0471, B:211:0x0479, B:212:0x0481, B:214:0x048a, B:216:0x0493, B:217:0x0497, B:218:0x049a, B:220:0x04a3, B:222:0x04ac, B:223:0x04b0, B:224:0x04b3, B:226:0x04bc, B:228:0x04c5, B:229:0x04c9, B:230:0x04cc, B:232:0x04d4, B:234:0x04dc, B:235:0x04e0, B:236:0x04e3, B:238:0x04ec, B:240:0x04f5, B:241:0x04f9, B:242:0x04fc, B:244:0x0504, B:245:0x050f, B:247:0x0518, B:249:0x0521, B:250:0x0525, B:251:0x0528, B:253:0x0531, B:255:0x053a, B:256:0x053e, B:257:0x0541, B:259:0x054a, B:261:0x0553, B:262:0x0557, B:263:0x055a, B:265:0x0562, B:266:0x056a, B:268:0x0572, B:269:0x057a, B:271:0x0582, B:272:0x058b, B:274:0x0593, B:275:0x059b, B:277:0x05a3, B:278:0x05ac, B:280:0x05b4, B:281:0x05bd, B:283:0x05c5, B:284:0x05ce, B:286:0x05d7, B:288:0x05e0, B:289:0x05e4, B:290:0x05e7, B:292:0x05ef, B:294:0x05f7, B:295:0x05fb, B:296:0x05fe, B:298:0x0607, B:300:0x0610, B:301:0x0614, B:302:0x0617, B:304:0x061f, B:306:0x0627, B:307:0x062b, B:308:0x062e, B:310:0x0637, B:312:0x0640, B:313:0x0644, B:314:0x0647, B:316:0x0650, B:318:0x0659, B:319:0x065d, B:320:0x0660, B:322:0x0669, B:324:0x0672, B:325:0x0676, B:326:0x0679, B:328:0x0682, B:329:0x068b, B:331:0x0694, B:332:0x069d, B:334:0x06a5, B:335:0x06ad, B:337:0x06b6, B:338:0x06bf, B:340:0x06c8, B:341:0x06d1, B:343:0x06da, B:344:0x06e4, B:346:0x06ed, B:347:0x06f7, B:349:0x0700, B:350:0x070a, B:352:0x0713, B:353:0x071d, B:355:0x0726, B:356:0x0730, B:358:0x0739, B:359:0x0743, B:361:0x074c, B:362:0x0756, B:364:0x075f, B:365:0x0769, B:367:0x0772, B:368:0x077c, B:370:0x0782, B:371:0x0788, B:373:0x0791, B:374:0x079b, B:376:0x07a4, B:377:0x07ae, B:379:0x07b4, B:380:0x07ba, B:382:0x07c0, B:383:0x07c6, B:385:0x07cf, B:386:0x07d8, B:388:0x07de, B:389:0x07e4, B:391:0x07ed, B:392:0x07f6, B:394:0x07ff, B:395:0x0808, B:397:0x0811, B:398:0x081a, B:400:0x0820, B:401:0x0826, B:403:0x082c, B:404:0x0832, B:406:0x083a, B:407:0x0840, B:409:0x0848, B:410:0x084e, B:412:0x0856, B:413:0x085c, B:415:0x0864, B:416:0x086a, B:418:0x0872, B:419:0x087a, B:421:0x0882, B:422:0x088a, B:424:0x0893, B:425:0x089c, B:427:0x08a5, B:428:0x08ae, B:430:0x08b6, B:431:0x08be, B:433:0x08c6, B:434:0x08ce, B:436:0x08d6, B:437:0x08de, B:439:0x08e6, B:440:0x08ee, B:442:0x08f6, B:444:0x0904, B:446:0x090d, B:447:0x0917, B:449:0x091f, B:450:0x0927, B:452:0x092f, B:453:0x0937, B:455:0x093f, B:456:0x0947, B:458:0x094f, B:459:0x0957, B:461:0x095f, B:462:0x0968, B:464:0x0970, B:465:0x0979, B:467:0x0981, B:468:0x098a, B:470:0x0992, B:471:0x099a, B:473:0x09a2, B:474:0x09aa, B:476:0x09b2, B:477:0x09ba, B:479:0x09c2, B:480:0x09ca, B:483:0x09db, B:486:0x09ec, B:489:0x09fd, B:492:0x0a0e, B:494:0x0a16, B:496:0x0a24, B:497:0x0a26, B:500:0x0a37, B:503:0x0a48, B:505:0x0a50, B:507:0x0a5c, B:509:0x0a62, B:510:0x0a72, B:512:0x0a75, B:517:0x0a85, B:520:0x0a9b, B:522:0x0aa3, B:524:0x0aaf, B:526:0x0ab5, B:527:0x0abf, B:529:0x0ac2, B:534:0x0ad2, B:536:0x0ad8, B:538:0x0ae0, B:540:0x0aec, B:542:0x0af2, B:543:0x0afc, B:545:0x0aff, B:550:0x0b0f, B:552:0x0b15, B:554:0x0b1d, B:556:0x0b29, B:558:0x0b2f, B:559:0x0b39, B:561:0x0b3c, B:566:0x0b4c, B:568:0x0b52, B:570:0x0b5a, B:572:0x0b66, B:574:0x0b6c, B:575:0x0b76, B:577:0x0b79, B:582:0x0b89, B:584:0x0b8f, B:586:0x0b97, B:588:0x0ba3, B:590:0x0ba9, B:591:0x0bb3, B:593:0x0bb6, B:598:0x0bc6, B:600:0x0bcc, B:602:0x0bd5, B:604:0x0bde, B:606:0x0be4, B:608:0x0bf2, B:612:0x0c15, B:614:0x0c1d, B:616:0x0c29, B:617:0x0c2f, B:619:0x0c35, B:620:0x0c3b, B:622:0x0c41, B:623:0x0c47, B:625:0x0c4d, B:626:0x0c53, B:628:0x0c59, B:629:0x0c5f, B:631:0x0c65, B:632:0x0c6b, B:634:0x0c71, B:635:0x0c77, B:637:0x0c7f, B:638:0x0c85, B:640:0x0c8d, B:641:0x0c93, B:643:0x0c9b, B:644:0x0ca1, B:646:0x0ca9, B:648:0x0cb7, B:649:0x0cc0, B:651:0x0cc8, B:652:0x0cd1, B:654:0x0cd9, B:655:0x0ce2, B:657:0x0cea, B:658:0x0cf3, B:660:0x0cfb, B:661:0x0d04, B:663:0x0d0c, B:664:0x0d15, B:666:0x0d1d, B:667:0x0d26, B:669:0x0d2e, B:670:0x0d36, B:672:0x0d3f, B:673:0x0d48, B:687:0x0db0, B:709:0x0e44, B:711:0x0e4c, B:712:0x0e54, B:714:0x0e5c, B:715:0x0e64, B:717:0x0e6c, B:718:0x0e74, B:720:0x0e7c, B:721:0x0e84, B:723:0x0e8c, B:724:0x0e94, B:726:0x0e9c, B:727:0x0ea4, B:729:0x0eac, B:730:0x0eb4, B:732:0x0ebc, B:733:0x0ec4, B:735:0x0ecc, B:736:0x0ed4, B:738:0x0edc, B:739:0x0ee5, B:741:0x0eed, B:742:0x0ef5, B:744:0x0efd, B:745:0x0f05, B:747:0x0f0d, B:748:0x0f15, B:750:0x0f1d, B:751:0x0f25, B:753:0x0f2d, B:754:0x0f35, B:756:0x0f3d, B:757:0x0f45, B:759:0x0f4d, B:760:0x0f55, B:762:0x0f5d, B:763:0x0f65, B:765:0x0f6d, B:766:0x0f76, B:768:0x0f7e, B:769:0x0f86, B:771:0x0f8e, B:772:0x0f96, B:774:0x0f9e, B:775:0x0fa7, B:777:0x0faf, B:778:0x0fb9, B:780:0x0fc1, B:781:0x0fca, B:783:0x0fd2, B:784:0x0fdc, B:786:0x0fe4, B:787:0x0fee, B:789:0x0ff6, B:790:0x0ffe, B:792:0x1006, B:793:0x100e, B:795:0x1016, B:796:0x101e, B:798:0x1026, B:799:0x102e, B:801:0x1036, B:802:0x103f, B:804:0x1047, B:805:0x1051, B:807:0x1059, B:808:0x1062, B:810:0x106a, B:811:0x1073, B:813:0x107b, B:814:0x1084, B:816:0x108c, B:822:0x10c8, B:824:0x10d0, B:825:0x10da, B:827:0x10e2, B:828:0x10ea, B:830:0x10f2, B:831:0x10fb, B:833:0x1103, B:834:0x110d, B:836:0x1115, B:837:0x111e, B:839:0x1126, B:840:0x112e, B:842:0x1136, B:843:0x113f, B:845:0x1147, B:846:0x114f, B:848:0x1157, B:849:0x1161, B:851:0x1169, B:852:0x1172, B:854:0x117a, B:855:0x1183, B:857:0x118b, B:858:0x1199, B:860:0x11a1, B:861:0x11af, B:863:0x11b8, B:864:0x11c2, B:866:0x11ca, B:867:0x11d2, B:869:0x11da, B:870:0x11e2, B:872:0x11eb, B:873:0x11f4, B:875:0x11fc, B:876:0x1204, B:878:0x120c, B:879:0x1215, B:881:0x121e, B:882:0x1228, B:884:0x1230, B:885:0x123a, B:887:0x1242, B:888:0x124c, B:890:0x1254, B:891:0x125d, B:893:0x1265, B:894:0x126e, B:896:0x1276, B:897:0x1281, B:899:0x1289, B:900:0x1291, B:902:0x1299, B:903:0x12a1, B:905:0x12a9, B:906:0x12b1, B:908:0x12b9, B:909:0x12c1, B:911:0x12c9, B:913:0x12d5, B:915:0x12dd, B:916:0x12ef, B:918:0x12f7, B:919:0x12ff, B:921:0x1307, B:922:0x130f, B:924:0x1317, B:925:0x131f, B:927:0x1327, B:928:0x132f, B:930:0x1337, B:931:0x133f, B:933:0x1347, B:708:0x0e41, B:686:0x0dad, B:597:0x0bc3, B:599:0x0bc9, B:581:0x0b86, B:583:0x0b8c, B:565:0x0b49, B:567:0x0b4f, B:549:0x0b0c, B:551:0x0b12, B:533:0x0acf, B:535:0x0ad5, B:516:0x0a82, B:518:0x0a88, B:519:0x0a92, B:190:0x0417, B:675:0x0d51, B:677:0x0d5f, B:679:0x0d6b, B:681:0x0d9c, B:682:0x0da3, B:689:0x0db8, B:691:0x0dc5, B:693:0x0dcb, B:695:0x0dd4, B:697:0x0ddd, B:699:0x0de6, B:701:0x0def, B:703:0x0e30, B:704:0x0e37), top: B:948:0x0061, inners: #1, #4, #6, #7, #11, #14, #18, #20 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(boolean z) {
        String str;
        Exception exc;
        String str2;
        String str3;
        String str4;
        String str5;
        String string;
        String string2;
        String strA = r.a().a("vdrconfig_gz", "");
        if (!TextUtils.isEmpty(strA)) {
            try {
                byte[] bArrB = com.baidu.location.h.i.b(Base64.decode(strA, 0));
                if (bArrB != null) {
                    strA = new String(bArrB, "UTF-8");
                }
            } catch (Exception unused) {
                strA = null;
            }
        }
        if (strA == null || strA.length() <= 1) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strA);
            if (jSONObject.has("ison")) {
                if (jSONObject.getInt("ison") > 0) {
                    this.f4050b = true;
                } else {
                    this.f4050b = false;
                }
            }
            if (jSONObject.has("hysV2")) {
                this.cV = jSONObject.optInt("hysV2", 1);
                if (jSONObject.has("hdyfms")) {
                    String strOptString = jSONObject.optString("hdyfms");
                    if (!"".equals(strOptString) && strOptString.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                        String[] strArrSplit = strOptString.split("\\|");
                        if (strArrSplit.length >= 2) {
                            this.cW = Integer.parseInt(strArrSplit[0]);
                            this.cX = Integer.parseInt(strArrSplit[1]);
                        }
                    }
                }
            }
            if (jSONObject.has("hdynwot")) {
                this.cY = jSONObject.optInt("hdynwot", 2000);
            }
            if (jSONObject.has("hyp")) {
                this.cU = jSONObject.optString("hyp", null);
            }
            if (jSONObject.has("navilane")) {
                this.cQ = jSONObject.optInt("navilane", 0);
            }
            if (jSONObject.has("navilane_dr")) {
                this.cR = jSONObject.optInt("navilane_dr", 0);
            }
            if (jSONObject.has("navilane_uat")) {
                this.cT = jSONObject.optInt("navilane_uat", 15);
            }
            if (jSONObject.has("navilane_dr_para")) {
                this.cS = jSONObject.optInt("navilane_dr_para", 500);
            }
            if (jSONObject.has("bmsrco")) {
                this.cc = jSONObject.optInt("bmsrco", 1);
            }
            if (jSONObject.has("bhyco")) {
                this.cd = jSONObject.optInt("bhyco", 1);
            }
            if (jSONObject.has("rcapso")) {
                this.ce = jSONObject.optInt("rcapso", 1);
            }
            if (jSONObject.has("rcpgn")) {
                this.cz = jSONObject.optInt("rcpgn", 15);
            }
            if (jSONObject.has("rcjlgt")) {
                this.cA = jSONObject.optInt("rcjlgt", 3);
            }
            if (jSONObject.has("splprs")) {
                int iOptInt = jSONObject.optInt("splprs", -1);
                if (iOptInt < 0) {
                    this.da = 0;
                } else {
                    this.da = 1;
                    this.db = iOptInt;
                }
            }
            if (jSONObject.has("cbds")) {
                this.dc = jSONObject.optInt("cbds");
            }
            try {
                if (jSONObject.has("hploc")) {
                    String string3 = jSONObject.getString("hploc");
                    if (!TextUtils.isEmpty(string3) && string3.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                        String[] strArrSplit2 = string3.split("\\|");
                        if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                            if (strArrSplit2[0].equals("RMS")) {
                                this.by = true;
                            } else if (strArrSplit2[0].equals("BMS")) {
                                this.bA = true;
                            } else if (strArrSplit2[0].equals("HMS")) {
                                this.bv = true;
                            } else if (strArrSplit2[0].equals("HPMS")) {
                                this.bB = true;
                            } else if (strArrSplit2[0].equals("HMS,BMS")) {
                                this.bw = true;
                            }
                            if (this.by || this.bA || this.bv || this.bB || this.bw) {
                                if (strArrSplit2[1].equals(FlowControl.SERVICE_ALL)) {
                                    this.bL = 1;
                                } else if (strArrSplit2[1].equals("NAVI")) {
                                    this.bL = 2;
                                }
                            }
                            this.bx = string3 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.by + Constants.ACCEPT_TIME_SEPARATOR_SP + this.bB + Constants.ACCEPT_TIME_SEPARATOR_SP + this.bv + Constants.ACCEPT_TIME_SEPARATOR_SP + this.bA + Constants.ACCEPT_TIME_SEPARATOR_SP + this.bw + Constants.ACCEPT_TIME_SEPARATOR_SP + this.bL;
                        }
                        Log.i("baidu_location_service", "CloudConfig hplocation config = hms " + this.bv + "; rms " + this.by + "; baidurtk " + this.bA + " ; hdlocationuse = " + this.bL);
                    }
                }
                if (jSONObject.has("hdlnp")) {
                    this.dd = jSONObject.optInt("hdlnp", 1);
                }
                if (jSONObject.has("hdlnpt")) {
                    this.f4054de = jSONObject.optInt("hdlnpt", TTAdConstant.STYLE_SIZE_RADIO_3_2);
                }
                if (jSONObject.has("viaduct") && (string2 = jSONObject.getString("viaduct")) != null && "RY".equals(string2)) {
                    this.bz = true;
                }
            } catch (Exception unused2) {
            }
            try {
                if (jSONObject.has("cfms")) {
                    jSONObject.getJSONArray("cfms");
                }
            } catch (Exception unused3) {
            }
            try {
                if (jSONObject.has("traf_ctrl_value")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("traf_ctrl_value");
                    if (jSONObjectOptJSONObject.has("subway_switch")) {
                        try {
                            this.bC = jSONObjectOptJSONObject.optInt("subway_switch");
                        } catch (Exception e) {
                            exc = e;
                            str = "\\|";
                            exc.printStackTrace();
                        }
                    }
                    if (jSONObjectOptJSONObject.has("subway_paramter")) {
                        this.bD = jSONObjectOptJSONObject.optString("subway_paramter");
                    }
                    if (jSONObjectOptJSONObject.has("sub_col_prob")) {
                        this.bE = jSONObjectOptJSONObject.optDouble("sub_col_prob");
                        str = "\\|";
                        try {
                            if (new Random().nextDouble() > this.bE) {
                                this.bF = true;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            exc = e;
                            exc.printStackTrace();
                        }
                    } else {
                        str = "\\|";
                    }
                    if (jSONObjectOptJSONObject.has("sub_col_onland")) {
                        this.bJ = jSONObjectOptJSONObject.optInt("sub_col_onland");
                    }
                    if (jSONObjectOptJSONObject.has("press_col_switch")) {
                        this.bG = jSONObjectOptJSONObject.optInt("press_col_switch");
                    }
                    if (jSONObjectOptJSONObject.has("press_col_prob")) {
                        this.bH = jSONObjectOptJSONObject.optDouble("press_col_prob");
                        if (new Random().nextDouble() > this.bH) {
                            this.bI = true;
                        } else {
                            this.bI = false;
                        }
                    }
                    if (jSONObjectOptJSONObject.has("traffic_switch")) {
                        this.bS = jSONObjectOptJSONObject.optInt("traffic_switch");
                    }
                    if (jSONObjectOptJSONObject.has("traffic_paramter")) {
                        this.bT = jSONObjectOptJSONObject.optString("traffic_paramter");
                    }
                    if (jSONObjectOptJSONObject.has("gps_checker_switch_android")) {
                        this.bU = jSONObjectOptJSONObject.optInt("gps_checker_switch_android");
                    }
                    if (jSONObjectOptJSONObject.has("gps_checker_params_android")) {
                        this.bV = jSONObjectOptJSONObject.optString("gps_checker_params_android");
                    }
                    if (jSONObjectOptJSONObject.has(com.taobao.accs.common.Constants.KEY_MODEL)) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(com.taobao.accs.common.Constants.KEY_MODEL);
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject2.has("name")) {
                                jSONObjectOptJSONObject2.optString("name");
                            }
                        }
                    }
                } else {
                    str = "\\|";
                }
            } catch (Exception e3) {
                e = e3;
                str = "\\|";
            }
            if (jSONObject.has("rpmp_indoor_model")) {
                jSONObject.optString("rpmp_indoor_model");
            }
            if (jSONObject.has("rpmp_indoor_md5")) {
                jSONObject.optString("rpmp_indoor_md5");
            }
            if (jSONObject.has("rpmp_indoor_ver")) {
                jSONObject.optString("rpmp_indoor_ver");
            }
            if (jSONObject.has("rpmp_indoor_switch")) {
                this.cf = jSONObject.optInt("rpmp_indoor_switch");
            }
            if (jSONObject.has("ipbos")) {
                this.ck = jSONObject.optInt("ipbos");
            }
            if (jSONObject.has("cell_scan_ver")) {
                this.bK = jSONObject.optInt("cell_scan_ver");
            }
            if (jSONObject.has("tvurnd")) {
                this.cp = jSONObject.optInt("tvurnd");
            }
            if (jSONObject.has("vo_t")) {
                if (jSONObject.getInt("vo_t") > 0) {
                    this.e = true;
                } else {
                    this.e = false;
                }
            }
            if (jSONObject.has("vo_ep")) {
                if (jSONObject.getInt("vo_ep") > 0) {
                    this.h = true;
                } else {
                    this.h = false;
                }
            }
            if (jSONObject.has("vo_sl")) {
                if (jSONObject.getInt("vo_sl") > 0) {
                    this.d = true;
                } else {
                    this.d = false;
                }
            }
            if (jSONObject.has("nvso")) {
                if (jSONObject.getInt("nvso") > 0) {
                    this.g = true;
                } else {
                    this.g = false;
                }
            }
            if (jSONObject.has("vo_d")) {
                if (jSONObject.getInt("vo_d") > 0) {
                    this.f = true;
                } else {
                    this.f = false;
                }
            }
            if (jSONObject.has("grrct")) {
                this.bu = jSONObject.optInt("grrct", 72);
            }
            if (jSONObject.has("vnrlon")) {
                if (jSONObject.getInt("vnrlon") > 0) {
                    this.K = true;
                } else {
                    this.K = false;
                }
            }
            if (jSONObject.has("vlogon")) {
                if (jSONObject.getInt("vlogon") > 0) {
                    this.L = true;
                } else {
                    this.L = false;
                }
            }
            if (jSONObject.has("vrtlog")) {
                if (jSONObject.getInt("vrtlog") > 0) {
                    this.bj = true;
                } else {
                    this.bj = false;
                }
            }
            if (jSONObject.has("tbs")) {
                this.bk = jSONObject.getInt("tbs");
            }
            if (jSONObject.has("rls")) {
                this.f4051br = jSONObject.getInt("rls");
            }
            if (jSONObject.has("sdth")) {
                this.bl = (float) jSONObject.getDouble("sdth");
            }
            if (jSONObject.has("couth")) {
                this.bm = jSONObject.getInt("couth");
            }
            if (jSONObject.has("accth")) {
                this.bn = (float) jSONObject.getDouble("accth");
            }
            if (jSONObject.has("lenth")) {
                this.bo = (float) jSONObject.getDouble("lenth");
            }
            if (jSONObject.has("seth")) {
                this.bp = (float) jSONObject.getDouble("seth");
            }
            if (jSONObject.has("vcso")) {
                if (jSONObject.getInt("vcso") > 0) {
                    this.M = true;
                } else {
                    this.M = false;
                }
            }
            if (jSONObject.has("laeso")) {
                if (jSONObject.getInt("laeso") > 0) {
                    this.R = true;
                } else {
                    this.R = false;
                }
            }
            if (jSONObject.has("vdro")) {
                if (jSONObject.getInt("vdro") > 0) {
                    this.N = true;
                } else {
                    this.N = false;
                }
            }
            if (jSONObject.has("snco")) {
                if (jSONObject.getInt("snco") > 0) {
                    this.O = true;
                } else {
                    this.O = false;
                }
            }
            if (jSONObject.has("vnmlo")) {
                if (jSONObject.getInt("vnmlo") > 0) {
                    this.Q = true;
                } else {
                    this.Q = false;
                }
            }
            if (jSONObject.has("vtcrf")) {
                if (jSONObject.getInt("vtcrf") > 0) {
                    this.bq = true;
                } else {
                    this.bq = false;
                }
            }
            if (jSONObject.has("vnsl")) {
                if (jSONObject.getInt("vnsl") > 0) {
                    this.an = true;
                } else {
                    this.an = false;
                }
            }
            if (jSONObject.has("vt_max_drift")) {
                this.i = jSONObject.getInt("vt_max_drift");
            }
            if (jSONObject.has("wnsgrs")) {
                this.bi = jSONObject.getInt("wnsgrs");
            }
            if (jSONObject.has("snct")) {
                this.P = jSONObject.getInt("snct");
            }
            if (jSONObject.has("vd_cross")) {
                this.j = jSONObject.getInt("vd_cross");
            }
            if (jSONObject.has("vpan")) {
                this.J = jSONObject.getInt("vpan");
            }
            if (jSONObject.has("yw")) {
                this.ae = (float) jSONObject.getDouble("yw");
            }
            if (jSONObject.has("yd1")) {
                this.af = (float) jSONObject.getDouble("yd1");
            }
            if (jSONObject.has("yd2")) {
                this.ag = (float) jSONObject.getDouble("yd2");
            }
            if (jSONObject.has("yd3")) {
                this.ah = (float) jSONObject.getDouble("yd3");
            }
            if (jSONObject.has("yd4")) {
                this.ai = (float) jSONObject.getDouble("yd4");
            }
            if (jSONObject.has("yd5")) {
                this.aj = (float) jSONObject.getDouble("yd5");
            }
            if (jSONObject.has("yd6")) {
                this.ak = (float) jSONObject.getDouble("yd6");
            }
            if (jSONObject.has("yd7")) {
                this.al = (float) jSONObject.getDouble("yd7");
            }
            if (jSONObject.has("yd8")) {
                this.am = (float) jSONObject.getDouble("yd8");
            }
            if (jSONObject.has("vt")) {
                this.k = jSONObject.getInt("vt");
            }
            if (jSONObject.has("vwnp")) {
                this.x = (float) jSONObject.getDouble("vwnp");
            }
            if (jSONObject.has("vtpct")) {
                this.y = (float) jSONObject.getDouble("vtpct");
            }
            if (jSONObject.has("vr")) {
                this.l = jSONObject.getInt("vr");
            }
            if (jSONObject.has("vl")) {
                this.m = jSONObject.getInt("vl");
            }
            if (jSONObject.has("vg")) {
                this.n = jSONObject.getInt("vg");
            }
            if (jSONObject.has("vds")) {
                this.o = jSONObject.getInt("vds");
            }
            if (jSONObject.has("vnt1")) {
                this.ac = jSONObject.getInt("vnt1");
            }
            if (jSONObject.has("vnt2")) {
                this.ad = jSONObject.getInt("vnt2");
            }
            if (jSONObject.has("vndis")) {
                this.ab = jSONObject.getInt("vndis");
            }
            if (jSONObject.has("vir")) {
                this.p = jSONObject.getInt("vir");
            }
            if (jSONObject.has("vzo")) {
                this.q = jSONObject.getInt("vzo");
            }
            if (jSONObject.has("vte")) {
                this.r = jSONObject.getInt("vte");
            }
            if (jSONObject.has("vgs")) {
                this.s = jSONObject.getInt("vgs");
            }
            if (jSONObject.has("vdt")) {
                this.t = jSONObject.getInt("vdt");
            }
            if (jSONObject.has("voc")) {
                this.u = jSONObject.getInt("voc");
            }
            if (jSONObject.has("gdco")) {
                this.aJ = jSONObject.getInt("gdco");
            }
            if (jSONObject.has("sopt")) {
                this.aK = jSONObject.getInt("sopt");
            }
            if (jSONObject.has("vsd")) {
                this.w = jSONObject.getInt("vsd");
            }
            if (jSONObject.has("vtast")) {
                this.aL = jSONObject.getInt("vtast");
            }
            if (jSONObject.has("otd")) {
                this.aM = jSONObject.getInt("otd");
            }
            if (jSONObject.has("atrf")) {
                this.aN = jSONObject.getInt("atrf");
            }
            if (jSONObject.has("mdin")) {
                this.aO = jSONObject.getInt("mdin");
            }
            if (jSONObject.has("dmd")) {
                this.aP = jSONObject.getInt("dmd");
            }
            if (jSONObject.has("tunnel_vl")) {
                str2 = "voc";
                this.ba = (float) jSONObject.getDouble("tunnel_vl");
            } else {
                str2 = "voc";
            }
            if (jSONObject.has("vtarm")) {
                this.aZ = (float) jSONObject.getDouble("vtarm");
            }
            if (jSONObject.has("pms")) {
                this.aQ = jSONObject.getInt("pms");
            }
            if (jSONObject.has("ipblo")) {
                this.aT = jSONObject.getInt("ipblo");
            }
            if (jSONObject.has("ipbwn")) {
                this.aU = jSONObject.getInt("ipbwn");
            }
            if (jSONObject.has("ipbdalp")) {
                this.aY = jSONObject.getInt("ipbdalp");
            }
            if (jSONObject.has("ipbalp")) {
                this.aV = (float) jSONObject.getDouble("ipbalp");
            }
            if (jSONObject.has("ipbmt")) {
                this.aW = (float) jSONObject.getDouble("ipbmt");
            }
            if (jSONObject.has("ipbmth")) {
                this.aX = (float) jSONObject.getDouble("ipbmth");
            }
            if (jSONObject.has("ews")) {
                this.bh = jSONObject.getInt("ews");
            }
            if (jSONObject.has("mds")) {
                this.aR = jSONObject.getInt("mds");
            }
            if (jSONObject.has("nps")) {
                this.aS = jSONObject.getInt("nps");
            }
            if (jSONObject.has("raws")) {
                this.bs = jSONObject.getInt("raws");
            }
            if (jSONObject.has("rawp")) {
                try {
                    this.bt = (float) jSONObject.optDouble("rawp");
                } catch (Exception unused4) {
                }
            }
            if (jSONObject.has("tspp")) {
                try {
                    this.bQ = jSONObject.optInt("tspp", 0);
                } catch (Exception unused5) {
                }
            }
            if (jSONObject.has("ircbms")) {
                try {
                    this.bR = jSONObject.optInt("ircbms", 0);
                } catch (Exception unused6) {
                }
            }
            if (jSONObject.has("dbds")) {
                try {
                    this.bM = jSONObject.optInt("dbds", -1);
                } catch (Exception unused7) {
                }
            }
            if (jSONObject.has("spic")) {
                String strOptString2 = jSONObject.optString("spic", this.bZ);
                if (!TextUtils.isEmpty(strOptString2)) {
                    this.bZ = strOptString2;
                }
            }
            if (jSONObject.has("total_spic")) {
                try {
                    this.ca = jSONObject.optInt("total_spic", 0);
                } catch (Exception unused8) {
                }
            }
            if (jSONObject.has("total_spic_2")) {
                try {
                    this.cb = jSONObject.optInt("total_spic_2", 0);
                } catch (Exception unused9) {
                }
            }
            if (jSONObject.has("cfgs_params_mode0_new")) {
                String string4 = jSONObject.getString("cfgs_params_mode0_new");
                if (TextUtils.isEmpty(string4) || !string4.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                    str3 = "vgs";
                    str4 = "vdt";
                    str5 = str;
                    d();
                } else {
                    str5 = str;
                    String[] strArrSplit3 = string4.split(str5);
                    str4 = "vdt";
                    this.bb = new float[strArrSplit3.length];
                    str3 = "vgs";
                    for (int i2 = 0; i2 < strArrSplit3.length; i2++) {
                        try {
                            this.bb[i2] = Float.parseFloat(strArrSplit3[i2]);
                        } catch (NumberFormatException e4) {
                            e4.printStackTrace();
                        }
                    }
                }
            } else {
                str3 = "vgs";
                str4 = "vdt";
                str5 = str;
                d();
            }
            if (jSONObject.has("cfgs_params_mode1")) {
                String string5 = jSONObject.getString("cfgs_params_mode1");
                if (TextUtils.isEmpty(string5) || !string5.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                    e();
                } else {
                    String[] strArrSplit4 = string5.split(str5);
                    this.bc = new float[strArrSplit4.length];
                    for (int i3 = 0; i3 < strArrSplit4.length; i3++) {
                        try {
                            this.bc[i3] = Float.parseFloat(strArrSplit4[i3]);
                        } catch (NumberFormatException e5) {
                            e5.printStackTrace();
                        }
                    }
                }
            }
            if (jSONObject.has("cfgs_params_mode2")) {
                String string6 = jSONObject.getString("cfgs_params_mode2");
                if (TextUtils.isEmpty(string6) || !string6.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                    f();
                } else {
                    String[] strArrSplit5 = string6.split(str5);
                    this.bd = new float[strArrSplit5.length];
                    for (int i4 = 0; i4 < strArrSplit5.length; i4++) {
                        try {
                            this.bd[i4] = Float.parseFloat(strArrSplit5[i4]);
                        } catch (NumberFormatException e6) {
                            e6.printStackTrace();
                        }
                    }
                }
            }
            if (jSONObject.has("cfgs_params_mode4")) {
                String string7 = jSONObject.getString("cfgs_params_mode4");
                if (TextUtils.isEmpty(string7) || !string7.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                    g();
                } else {
                    String[] strArrSplit6 = string7.split(str5);
                    this.be = new float[strArrSplit6.length];
                    for (int i5 = 0; i5 < strArrSplit6.length; i5++) {
                        try {
                            this.be[i5] = Float.parseFloat(strArrSplit6[i5]);
                        } catch (NumberFormatException e7) {
                            e7.printStackTrace();
                        }
                    }
                }
            }
            if (jSONObject.has("cfgs_params_mode5")) {
                String string8 = jSONObject.getString("cfgs_params_mode5");
                if (TextUtils.isEmpty(string8) || !string8.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                    h();
                } else {
                    String[] strArrSplit7 = string8.split(str5);
                    this.bf = new float[strArrSplit7.length];
                    for (int i6 = 0; i6 < strArrSplit7.length; i6++) {
                        try {
                            this.bf[i6] = Float.parseFloat(strArrSplit7[i6]);
                        } catch (NumberFormatException e8) {
                            e8.printStackTrace();
                        }
                    }
                }
            }
            if (jSONObject.has("cfgs_params_mode6")) {
                String string9 = jSONObject.getString("cfgs_params_mode6");
                if (TextUtils.isEmpty(string9) || !string9.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                    i();
                } else {
                    String[] strArrSplit8 = string9.split(str5);
                    this.bg = new float[strArrSplit8.length];
                    for (int i7 = 0; i7 < strArrSplit8.length; i7++) {
                        try {
                            this.bg[i7] = Float.parseFloat(strArrSplit8[i7]);
                        } catch (NumberFormatException e9) {
                            e9.printStackTrace();
                        }
                    }
                }
            }
            if (jSONObject.has("vsc") && (string = jSONObject.getString("vsc")) != null && string.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                String[] strArrSplit9 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                this.v = new int[strArrSplit9.length];
                int length = strArrSplit9.length;
                int i8 = 0;
                int i9 = 0;
                while (i8 < length) {
                    String str6 = strArrSplit9[i8];
                    String[] strArr = strArrSplit9;
                    this.v[i9] = 0;
                    if (str6.length() > 0) {
                        try {
                            this.v[i9] = Integer.valueOf(str6).intValue();
                        } catch (Throwable unused10) {
                        }
                    }
                    i9++;
                    i8++;
                    strArrSplit9 = strArr;
                }
            }
            if (jSONObject.has("d")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("d");
                if (jSONObject2.has("vt")) {
                    this.z = jSONObject2.getInt("vt");
                }
                if (jSONObject2.has("vr")) {
                    this.A = jSONObject2.getInt("vr");
                }
                if (jSONObject2.has("vl")) {
                    this.B = jSONObject2.getInt("vl");
                }
                if (jSONObject2.has("vds")) {
                    this.C = jSONObject2.getInt("vds");
                }
                if (jSONObject2.has("vir")) {
                    this.D = jSONObject2.getInt("vir");
                }
                if (jSONObject2.has("vzo")) {
                    this.E = jSONObject2.getInt("vzo");
                }
                if (jSONObject2.has("vte")) {
                    this.F = jSONObject2.getInt("vte");
                }
                String str7 = str3;
                if (jSONObject2.has(str7)) {
                    this.G = jSONObject2.getInt(str7);
                }
                String str8 = str4;
                if (jSONObject2.has(str8)) {
                    this.H = jSONObject2.getInt(str8);
                }
                String str9 = str2;
                if (jSONObject2.has(str9)) {
                    this.I = jSONObject2.getInt(str9);
                }
            }
            if (jSONObject.has(LiveConfigKey.AUDIO)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(LiveConfigKey.AUDIO);
                if (jSONObject3.has("rn0")) {
                    this.T = (float) jSONObject3.getDouble("rn0");
                }
                if (jSONObject3.has("rn1")) {
                    this.U = (float) jSONObject3.getDouble("rn1");
                }
                if (jSONObject3.has("rn2")) {
                    this.V = (float) jSONObject3.getDouble("rn2");
                }
                if (jSONObject3.has("rv0")) {
                    this.W = (float) jSONObject3.getDouble("rv0");
                }
                if (jSONObject3.has("rv1")) {
                    this.X = (float) jSONObject3.getDouble("rv1");
                }
                if (jSONObject3.has("rv2")) {
                    this.Y = (float) jSONObject3.getDouble("rv2");
                }
                if (jSONObject3.has("rvb")) {
                    this.Z = (float) jSONObject3.getDouble("rvb");
                }
                if (jSONObject3.has("swt")) {
                    this.aa = jSONObject3.getInt("swt");
                }
            }
            if (jSONObject.has("vcr")) {
                this.S = jSONObject.getInt("vcr");
            }
            if (jSONObject.has("vgrids")) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("vgrids");
                    int length2 = jSONArray.length();
                    for (int i10 = 0; i10 < length2; i10++) {
                        String[] strArrSplit10 = jSONArray.getString(i10).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        if (strArrSplit10.length == 4) {
                            ArrayList<Float> arrayList = new ArrayList<>();
                            arrayList.add(Float.valueOf(strArrSplit10[0]));
                            arrayList.add(Float.valueOf(strArrSplit10[1]));
                            arrayList.add(Float.valueOf(strArrSplit10[2]));
                            arrayList.add(Float.valueOf(strArrSplit10[3]));
                            if (this.dQ == null) {
                                this.dQ = new ArrayList<>();
                            }
                            this.dQ.add(arrayList);
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            if (jSONObject.has("net_vdr_polygon")) {
                try {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("net_vdr_polygon");
                    int length3 = jSONArray2.length();
                    for (int i11 = 0; i11 < length3; i11++) {
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i11);
                        if (jSONObject4 != null && jSONObject4.has("x1") && jSONObject4.has("x2") && jSONObject4.has("y1") && jSONObject4.has("y2")) {
                            ArrayList<Double> arrayList2 = new ArrayList<>();
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("x1")));
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("y1")));
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("x2")));
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("y2")));
                            if (this.dR == null) {
                                this.dR = new ArrayList<>();
                            }
                            this.dR.add(arrayList2);
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (jSONObject.has("pps")) {
                    this.ao = jSONObject.getInt("pps");
                }
                if (jSONObject.has("ppsw")) {
                    this.ap = jSONObject.getInt("ppsw");
                }
                if (jSONObject.has("ppsv")) {
                    this.aq = jSONObject.getInt("ppsv");
                }
                if (jSONObject.has("ppsmt")) {
                    this.ar = jSONObject.getInt("ppsmt");
                }
                if (jSONObject.has("ppst")) {
                    this.as = jSONObject.getInt("ppst");
                }
                if (jSONObject.has("spef")) {
                    this.at = jSONObject.getInt("spef");
                }
                if (jSONObject.has("ppsut")) {
                    this.au = jSONObject.getInt("ppsut");
                }
                if (jSONObject.has("csps")) {
                    this.av = jSONObject.getInt("csps");
                }
                if (jSONObject.has("cspd")) {
                    this.aw = jSONObject.getInt("cspd");
                }
                if (jSONObject.has("cspr")) {
                    this.ax = (float) jSONObject.getDouble("cspr");
                }
                if (jSONObject.has("ntb")) {
                    this.ay = jSONObject.getInt("ntb");
                }
                if (jSONObject.has("hcs")) {
                    this.az = jSONObject.getInt("hcs");
                }
                if (jSONObject.has("hss")) {
                    this.aA = jSONObject.getInt("hss");
                }
                if (jSONObject.has("drs")) {
                    this.aB = jSONObject.getInt("drs");
                }
                if (jSONObject.has("rfdd")) {
                    this.aC = jSONObject.getInt("rfdd");
                }
                if (jSONObject.has("ncls")) {
                    this.aD = jSONObject.getInt("ncls");
                }
                if (jSONObject.has("nclw")) {
                    this.aE = jSONObject.getInt("nclw");
                }
                if (jSONObject.has("nvwst")) {
                    this.aF = jSONObject.getInt("nvwst");
                }
                if (jSONObject.has("ctz")) {
                    this.aG = (float) jSONObject.getDouble("ctz");
                }
                if (jSONObject.has("cdt")) {
                    this.aH = jSONObject.getInt("cdt");
                }
                if (jSONObject.has("ccfb")) {
                    this.aI = jSONObject.getInt("ccfb");
                }
                if (jSONObject.has("epoch_switch")) {
                    this.bN = jSONObject.optInt("epoch_switch", 0);
                }
                if (jSONObject.has("epoch_to")) {
                    this.bP = jSONObject.optDouble("epoch_to", -1.0d);
                }
                if (jSONObject.has("cl_list_switch")) {
                    this.bW = jSONObject.optInt("cl_list_switch", 0);
                }
                if (jSONObject.has("cell_number")) {
                    this.bX = jSONObject.optInt("cell_number", 10);
                }
                if (jSONObject.has("loc_str_length")) {
                    this.bY = jSONObject.optInt("loc_str_length", 4000);
                }
                if (jSONObject.has("hrck")) {
                    this.cg = jSONObject.getString("hrck");
                }
                if (jSONObject.has("hmsk")) {
                    this.ch = jSONObject.getString("hmsk");
                }
                if (jSONObject.has("rmsk")) {
                    this.ci = jSONObject.getString("rmsk");
                }
                if (jSONObject.has("hpstdk")) {
                    this.cj = jSONObject.getString("hpstdk");
                }
                if (jSONObject.has("doubt_loc_switch")) {
                    this.cq = jSONObject.optInt("doubt_loc_switch", 0);
                }
                if (jSONObject.has("doubt_loc_time")) {
                    this.cr = jSONObject.optInt("doubt_loc_time", 3600);
                }
                if (jSONObject.has("gps_pre_switch")) {
                    this.cl = jSONObject.optInt("gps_pre_switch", 1);
                }
                if (jSONObject.has("net_pre_switch")) {
                    this.cm = jSONObject.optInt("net_pre_switch", 1);
                }
                if (jSONObject.has("gps_pre_length")) {
                    this.f4053cn = jSONObject.optInt("gps_pre_length", 5);
                }
                if (jSONObject.has("net_pre_length")) {
                    this.co = jSONObject.optInt("net_pre_length", 5);
                }
            }
            try {
                if (jSONObject.has("iblqp")) {
                    String strOptString3 = jSONObject.optString("iblqp");
                    this.cs = strOptString3;
                    String[] strArrSplit11 = strOptString3.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit11.length >= 3) {
                        this.cw = Integer.parseInt(strArrSplit11[0]);
                        this.cx = Integer.parseInt(strArrSplit11[1]);
                        this.cy = Integer.parseInt(strArrSplit11[2]);
                    }
                }
            } catch (Exception unused11) {
            }
            if (jSONObject.has("miytp")) {
                this.ct = jSONObject.optInt("miytp") + 1;
            }
            if (jSONObject.has("itptn")) {
                this.cB = jSONObject.optInt("itptn ");
            }
            if (jSONObject.has("new_cl_scan_switch")) {
                this.cu = jSONObject.optInt("new_cl_scan_switch", 1);
            }
            if (jSONObject.has("new_cl_scan_time")) {
                this.cv = jSONObject.optInt("new_cl_scan_time", 100);
            }
            if (jSONObject.has("click_nlp_switch")) {
                this.cC = jSONObject.optInt("click_nlp_switch", 0);
            }
            if (jSONObject.has("irgs")) {
                this.cE = jSONObject.optDouble("irgs");
            }
            if (jSONObject.has("pdr_indoor_switch")) {
                this.cD = jSONObject.optInt("pdr_indoor_switch", 0);
            }
            if (jSONObject.has("ilprs")) {
                this.cF = jSONObject.optInt("ilprs");
            }
            if (jSONObject.has("cell_scan_time")) {
                this.cG = jSONObject.optLong("cell_scan_time", 30000L);
            }
            if (jSONObject.has("tunnel_mobile_switch")) {
                this.cH = jSONObject.optInt("tunnel_mobile_switch", 0);
            }
            if (jSONObject.has("new_loc_cache_switch")) {
                this.cI = jSONObject.optInt("new_loc_cache_switch", 1);
            }
            if (jSONObject.has("nc_same_rate")) {
                this.cJ = (float) jSONObject.optDouble("nc_same_rate", 0.8d);
            }
            if (jSONObject.has("cl_str_change_rate")) {
                this.cK = (float) jSONObject.optDouble("cl_str_change_rate", 0.2d);
            }
            if (jSONObject.has("wf_high_freq_vdr_loss")) {
                this.cL = jSONObject.optInt("wf_high_freq_vdr_loss", 0);
            }
            if (jSONObject.has("gnssods")) {
                this.cM = jSONObject.optInt("gnssods");
            }
            if (jSONObject.has("rtdrns")) {
                this.cN = jSONObject.optInt("rtdrns");
            }
            if (jSONObject.has("vcsrps")) {
                this.cO = jSONObject.optInt("vcsrps");
            }
            if (jSONObject.has("nlp_loc_coarse")) {
                this.cP = jSONObject.optInt("nlp_loc_coarse");
            }
            if (jSONObject.has("lspfnis")) {
                this.cZ = jSONObject.optInt("lspfnis", 1);
            }
            if (jSONObject.has("upload_ssid_switch")) {
                this.df = jSONObject.optInt("upload_ssid_switch", 1);
            }
            if (jSONObject.has("single_ssid_length_max")) {
                this.dg = jSONObject.optInt("single_ssid_length_max", 30);
            }
            if (jSONObject.has("max_request_ssid_number")) {
                this.dh = jSONObject.optInt("max_request_ssid_number", 64);
            }
            if (jSONObject.has("fix_telephony_crash")) {
                this.di = jSONObject.optInt("fix_telephony_crash", 1);
            }
            if (jSONObject.has("is_monitor_index")) {
                this.dj = jSONObject.optInt("is_monitor_index", 0);
            }
            if (jSONObject.has("monitor_frequency")) {
                this.dk = jSONObject.optInt("monitor_frequency", 60000);
            }
            if (jSONObject.has("iens")) {
                this.dl = jSONObject.optInt("iens");
            }
            if (jSONObject.has("kahts")) {
                this.dm = jSONObject.optInt("kahts");
            }
            if (jSONObject.has("nvlyps")) {
                this.dn = jSONObject.optInt("nvlyps");
            }
            if (jSONObject.has("nvlypsl")) {
                this.f144do = jSONObject.optInt("nvlypsl");
            }
            if (jSONObject.has("nvlypsp")) {
                String strOptString4 = jSONObject.optString("nvlypsp");
                if (strOptString4.contains(str5)) {
                    String[] strArrSplit12 = strOptString4.split(str5);
                    if (strArrSplit12.length >= 2) {
                        this.dp = Integer.parseInt(strArrSplit12[0]);
                        this.dq = Integer.parseInt(strArrSplit12[1]);
                    }
                }
            }
            if (jSONObject.has("nvlgfs")) {
                this.dr = jSONObject.optInt("nvlgfs");
            }
            if (jSONObject.has("sppfs")) {
                this.ds = jSONObject.optInt("sppfs");
            }
            if (jSONObject.has("ipsd")) {
                this.dt = jSONObject.optString("ipsd");
            }
            if (jSONObject.has("nipvgdt")) {
                this.du = jSONObject.optInt("nipvgdt");
            }
            if (jSONObject.has("nipvpyt")) {
                this.dv = jSONObject.optInt("nipvpyt");
            }
            if (jSONObject.has("nipvdcf")) {
                this.dw = jSONObject.optInt("nipvdcf");
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public void c() {
        if (this.dM == null) {
            this.dM = new Handler();
        }
        boolean z = true;
        boolean z2 = System.currentTimeMillis() - this.dL > 86400000;
        String strA = r.a().a("vdrconfig_gz", "");
        if (strA != null && !"".equals(strA)) {
            z = z2;
        }
        if (z) {
            this.dL = System.currentTimeMillis();
            r.a().b("vdrtt", this.dL);
            Handler handler = this.dM;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: com.baidu.location.b.c.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ExecutorService executorServiceC = w.a().c();
                        if (executorServiceC != null) {
                            c.this.a(executorServiceC, com.baidu.location.h.d.d);
                        } else {
                            c.this.e(com.baidu.location.h.d.d);
                        }
                    }
                }, PushUIConfig.dismissTime);
            }
        }
    }
}
