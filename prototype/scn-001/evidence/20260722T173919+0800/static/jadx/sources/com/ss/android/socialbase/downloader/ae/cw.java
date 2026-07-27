package com.ss.android.socialbase.downloader.ae;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.ss.android.socialbase.downloader.xt.g;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bx;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cw implements Parcelable {
    public static final Parcelable.Creator<cw> CREATOR = new Parcelable.Creator<cw>() { // from class: com.ss.android.socialbase.downloader.ae.cw.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public cw createFromParcel(Parcel parcel) {
            return new cw(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public cw[] newArray(int i) {
            return new cw[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17848a;
    private boolean ae;
    private boolean aq;
    private boolean av;
    private boolean az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17850c;
    private String ch;
    private String cw;
    private String d;
    private boolean e;
    private boolean ed;
    private ConcurrentHashMap<String, Object> et;
    private boolean f;
    private AtomicLong ff;
    private JSONObject fx;
    private List<up> g;
    private int gq;
    private String gr;
    private boolean gx;
    private boolean h;
    private String hh;
    private boolean hl;
    private int i;
    private int ik;
    private int im;
    private int j;
    private int jy;
    private int k;
    private String ka;
    private boolean kc;
    private com.ss.android.socialbase.downloader.xt.xt ki;
    private boolean kt;
    private String l;
    private String la;
    private int ll;
    private long ln;
    private String m;
    private List<String> mi;
    private boolean n;
    private JSONObject na;
    private String nd;
    private boolean nt;
    private boolean nu;
    private boolean ol;
    private SoftReference<PackageInfo> om;
    private int oq;
    private int ov;
    private long oy;
    private boolean p;
    private boolean px;
    private boolean pz;
    private boolean q;
    private boolean qa;
    private boolean qb;
    private boolean qe;
    private Boolean qg;
    private boolean qo;
    private String[] qv;
    private String r;
    private String rh;
    private List<String> ri;
    private g rn;
    private long rr;
    private long ry;
    private AtomicLong s;
    private int sm;
    private long st;
    private com.ss.android.socialbase.downloader.xt.ae t;
    private String tj;

    @Deprecated
    private int tk;
    private String tl;
    private AtomicLong u;
    private boolean uc;
    private com.ss.android.socialbase.downloader.xt.j uf;
    private String up;
    private String uq;
    private String v;
    private int[] vl;
    private int w;
    private long wf;
    private com.ss.android.socialbase.downloader.up.j wi;
    private volatile boolean wo;
    private boolean wq;
    private int ws;
    private String x;
    private StringBuffer xp;
    private int xq;
    private String xt;
    private boolean xw;
    private boolean y;
    private String ya;
    private boolean yl;
    private int[] z;
    private long zs;
    private AtomicInteger zz;

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17851a;
        private String ae;
        private int av;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f17852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17853c;
        private String cw;
        private boolean e;
        private boolean ed;
        private boolean f;
        private int g;
        private boolean gq;
        private String gx;
        private boolean h;
        private int[] hl;
        private int i;
        private String j;
        private int jy;
        private String l;
        private String la;
        private boolean m;
        private boolean mi;
        private long n;
        private boolean nd;
        private JSONObject ol;
        private String[] oq;
        private long p;
        private boolean q;
        private long qb;
        private int[] qv;
        private String r;
        private boolean rh;
        private boolean rn;
        private boolean s;
        private String sm;
        private String tj;
        private List<up> tl;
        private boolean uf;
        private String up;
        private boolean v;
        private int vl;
        private List<String> w;
        private boolean ws;
        private boolean x;
        private String xt;
        private boolean ya;
        private String z;
        private boolean az = true;
        private boolean kt = true;
        private boolean ch = true;
        private com.ss.android.socialbase.downloader.xt.ae wq = com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_NONE;
        private boolean hh = true;

        public j() {
        }

        public j ae(String str) {
            this.tj = str;
            return this;
        }

        public j av(boolean z) {
            this.kt = z;
            return this;
        }

        public j az(boolean z) {
            this.ya = z;
            return this;
        }

        public j cw(String str) {
            this.cw = str;
            return this;
        }

        public j g(String str) {
            this.l = str;
            return this;
        }

        public j j(String str) {
            this.j = str;
            return this;
        }

        public j jy(boolean z) {
            this.f17853c = z;
            return this;
        }

        public j m(String str) {
            this.ae = str;
            return this;
        }

        public j oq(String str) {
            this.la = str;
            return this;
        }

        public j qv(boolean z) {
            this.rn = z;
            return this;
        }

        public j r(String str) {
            this.sm = str;
            return this;
        }

        public j tl(boolean z) {
            this.s = z;
            return this;
        }

        public j up(String str) {
            this.r = str;
            return this;
        }

        public j vl(boolean z) {
            this.uf = z;
            return this;
        }

        public j ws(boolean z) {
            this.hh = z;
            return this;
        }

        public j xt(String str) {
            this.xt = str;
            return this;
        }

        public j ae(boolean z) {
            this.ch = z;
            return this;
        }

        public j cw(int i) {
            this.av = i;
            return this;
        }

        public j g(boolean z) {
            this.h = z;
            return this;
        }

        public j j(boolean z) {
            this.m = z;
            return this;
        }

        public j m(boolean z) {
            this.x = z;
            return this;
        }

        public j oq(boolean z) {
            this.gq = z;
            return this;
        }

        public j qv(String str) {
            this.z = str;
            return this;
        }

        public j r(int i) {
            this.i = i;
            return this;
        }

        public j tl(String str) {
            this.f17851a = str;
            return this;
        }

        public j up(boolean z) {
            this.v = z;
            return this;
        }

        public j vl(String str) {
            this.gx = str;
            return this;
        }

        public j xt(int i) {
            this.jy = i;
            return this;
        }

        public j cw(boolean z) {
            this.f = z;
            return this;
        }

        public j j(List<up> list) {
            this.tl = list;
            return this;
        }

        public j r(boolean z) {
            this.mi = z;
            return this;
        }

        public j up(int i) {
            this.f17852b = i;
            return this;
        }

        public j xt(boolean z) {
            this.ws = z;
            return this;
        }

        public j j(int i) {
            this.vl = i;
            return this;
        }

        public j xt(List<String> list) {
            this.w = list;
            return this;
        }

        public j j(long j) {
            this.p = j;
            return this;
        }

        public j xt(long j) {
            this.n = j;
            return this;
        }

        public j(String str) {
            this.cw = str;
        }

        public j j(com.ss.android.socialbase.downloader.xt.ae aeVar) {
            this.wq = aeVar;
            return this;
        }

        public j j(JSONObject jSONObject) {
            this.ol = jSONObject;
            return this;
        }

        public j j(int[] iArr) {
            this.hl = iArr;
            return this;
        }

        public cw j() {
            return new cw(this);
        }
    }

    private void az(String str) {
        if (TextUtils.isEmpty(str) || i() == -3) {
            return;
        }
        this.d = str;
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String strOptString = jSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        arrayList.add(strOptString);
                    }
                }
                this.mi = arrayList;
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private String fj() {
        String string;
        String str = this.gr;
        if (str != null) {
            return str;
        }
        uo();
        synchronized (this.na) {
            string = this.na.toString();
            this.gr = string;
        }
        return string;
    }

    private void lw() {
        if (this.et == null) {
            synchronized (this) {
                if (this.et == null) {
                    this.et = new ConcurrentHashMap<>();
                }
            }
        }
    }

    private void mi(int i) {
        g gVar = g.DELAY_RETRY_WAITING;
        if (i == gVar.ordinal()) {
            this.rn = gVar;
            return;
        }
        g gVar2 = g.DELAY_RETRY_DOWNLOADING;
        if (i == gVar2.ordinal()) {
            this.rn = gVar2;
            return;
        }
        g gVar3 = g.DELAY_RETRY_DOWNLOADED;
        if (i == gVar3.ordinal()) {
            this.rn = gVar3;
        } else {
            this.rn = g.DELAY_RETRY_NONE;
        }
    }

    private void mm() {
        uo();
        this.ol = this.na.optBoolean("need_sdk_monitor", false);
        this.hh = this.na.optString("monitor_scene", "");
        JSONArray jSONArrayOptJSONArray = this.na.optJSONArray("extra_monitor_status");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        this.z = new int[jSONArrayOptJSONArray.length()];
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            this.z[i] = jSONArrayOptJSONArray.optInt(i);
        }
    }

    private void nv() {
        if (this.fx == null) {
            Context contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd();
            if (contextNd != null) {
                String string = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(contextNd, "sp_download_info", 0).getString(Long.toString(ae()), "");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        this.fx = new JSONObject(string);
                    } catch (JSONException e) {
                        vl.j(e);
                    }
                }
            }
            if (this.fx == null) {
                this.fx = new JSONObject();
            }
        }
    }

    private void ua() {
        j("need_sdk_monitor", Boolean.valueOf(this.ol));
        j("monitor_scene", this.hh);
        try {
            JSONArray jSONArray = new JSONArray();
            int[] iArr = this.z;
            if (iArr != null && iArr.length > 0) {
                int i = 0;
                while (true) {
                    int[] iArr2 = this.z;
                    if (i >= iArr2.length) {
                        break;
                    }
                    jSONArray.put(iArr2[i]);
                    i++;
                }
            }
            j("extra_monitor_status", jSONArray);
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    private void uo() {
        if (this.na == null) {
            synchronized (this) {
                if (this.na == null) {
                    try {
                        if (TextUtils.isEmpty(this.gr)) {
                            this.na = new JSONObject();
                        } else {
                            this.na = new JSONObject(this.gr);
                            this.gr = null;
                        }
                    } catch (Throwable unused) {
                        this.na = new JSONObject();
                    }
                }
            }
        }
    }

    private void w(int i) {
        com.ss.android.socialbase.downloader.xt.ae aeVar = com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_HEAD;
        if (i == aeVar.ordinal()) {
            this.t = aeVar;
            return;
        }
        com.ss.android.socialbase.downloader.xt.ae aeVar2 = com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_TAIL;
        if (i == aeVar2.ordinal()) {
            this.t = aeVar2;
        } else {
            this.t = com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_NONE;
        }
    }

    private String zi() {
        List<String> list;
        if (this.d == null && (list = this.mi) != null && !list.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray();
                for (String str : this.mi) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray.put(str);
                    }
                }
                this.d = jSONArray.toString();
            } catch (Exception e) {
                vl.j(e);
            }
        }
        if (this.d == null) {
            this.d = "";
        }
        return this.d;
    }

    private int zw() {
        nv();
        try {
            return this.fx.optInt("pause_reserve_on_wifi", 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public int a() {
        uo();
        return this.na.optInt("ttmd5_check_status", -1);
    }

    public int ae() {
        if (this.j == 0) {
            this.j = com.ss.android.socialbase.downloader.downloader.cw.j(this);
        }
        return this.j;
    }

    public boolean ag() {
        uo();
        return this.na.optBoolean("is_save_path_redirected", false);
    }

    public boolean aq() {
        return this.ol;
    }

    public boolean av() {
        return this.h;
    }

    public void ay() {
        Context contextNd;
        if (this.fx == null || (contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.api.plugin.xt.xt(contextNd, "sp_download_info", 0).edit().putString(Integer.toString(ae()), this.fx.toString()).apply();
    }

    public int b() {
        uo();
        return this.na.optInt("retry_schedule_count", 0);
    }

    public int by() {
        int i = this.w;
        if (i < 1000) {
            return 1000;
        }
        return i;
    }

    public int c() {
        return this.jy;
    }

    public int cb() {
        return this.ov;
    }

    public long ch() {
        uo();
        return this.na.optLong("dbjson_key_first_speed_time");
    }

    public String cw() {
        return this.uq;
    }

    public boolean d() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean dj() {
        return !x() || com.ss.android.socialbase.downloader.az.m.xt(com.ss.android.socialbase.downloader.downloader.cw.nd());
    }

    public boolean e() {
        return this.nu;
    }

    public int ed() {
        return this.oq;
    }

    public boolean ej() {
        return !TextUtils.isEmpty(this.r) && this.r.startsWith("https") && this.f && !this.qa;
    }

    public boolean el() {
        return i() != -3 && this.uf == com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_WAITING;
    }

    public String et() {
        return this.nd;
    }

    public boolean f() {
        return this.uc;
    }

    public long ff() {
        nv();
        try {
            return this.fx.optLong("cache-control/expired_time", -1L);
        } catch (Exception unused) {
            return -1L;
        }
    }

    public boolean fk() {
        if (yu()) {
            return false;
        }
        File file = new File(vl(), jy());
        boolean zExists = file.exists();
        boolean zIsDirectory = file.isDirectory();
        if (zExists && !zIsDirectory) {
            long length = file.length();
            long jUq = uq();
            if (com.ss.android.socialbase.downloader.jy.j.cw().j("fix_file_data_valid")) {
                if (jUq > 0) {
                    long j2 = this.ry;
                    if (j2 > 0 && this.k > 0 && length >= jUq && length <= j2) {
                        return true;
                    }
                }
                com.ss.android.socialbase.downloader.m.j.r("DownloadInfo", "isFileDataValid: cur = " + jUq + ",totalBytes =" + this.ry + ",fileLength=" + length);
                return false;
            }
            if (length > 0 && jUq > 0) {
                long j3 = this.ry;
                if (j3 > 0 && this.k > 0 && length >= jUq && length <= j3 && jUq < j3) {
                    return true;
                }
            }
            com.ss.android.socialbase.downloader.m.j.r("DownloadInfo", "isFileDataValid: cur = " + jUq + ",totalBytes =" + this.ry + ",fileLength=" + length);
        }
        return false;
    }

    public boolean fp() {
        return this.kc;
    }

    public int fs() {
        return this.i;
    }

    public int fx() {
        return this.gq;
    }

    public boolean fz() {
        return (!this.kc || TextUtils.isEmpty(vl()) || TextUtils.isEmpty(jy()) || new File(vl(), jy()).exists()) ? false : true;
    }

    public String g() {
        return TextUtils.isEmpty(this.cw) ? this.xt : this.cw;
    }

    public String gq() {
        return this.x;
    }

    public void gr() {
        this.qo = true;
    }

    public double gs() {
        double dUq = uq() / 1048576.0d;
        double dLx = lx() / 1000.0d;
        if (dUq <= 0.0d || dLx <= 0.0d) {
            return -1.0d;
        }
        return dUq / dLx;
    }

    public int gx() {
        return this.ws;
    }

    public String h() {
        return this.tl;
    }

    public boolean hh() {
        return this.pz;
    }

    public com.ss.android.socialbase.downloader.up.j hk() {
        return this.wi;
    }

    public String hl() {
        uo();
        return this.na.optString("download_setting");
    }

    public long hu() {
        return this.rr;
    }

    public boolean hw() {
        return com.ss.android.socialbase.downloader.xt.m.j(i());
    }

    public int i() {
        AtomicInteger atomicInteger = this.zz;
        if (atomicInteger == null) {
            return 0;
        }
        int i = atomicInteger.get();
        if (i == -5) {
            return -2;
        }
        return i;
    }

    public boolean id() {
        return i() == 0;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public boolean m131if() {
        return com.ss.android.socialbase.downloader.az.m.cw(this);
    }

    public boolean ig() {
        com.ss.android.socialbase.downloader.xt.j jVar;
        int i = i();
        return i == 7 || this.rn == g.DELAY_RETRY_WAITING || i == 8 || (jVar = this.uf) == com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_WAITING || jVar == com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_RESTART || this.ki == com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_RESTART;
    }

    public PackageInfo ij() {
        SoftReference<PackageInfo> softReference = this.om;
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    public com.ss.android.socialbase.downloader.xt.xt ik() {
        return this.ki;
    }

    public boolean im() {
        return this.f17849b;
    }

    public void j(boolean z) {
        this.qe = z;
    }

    public List<String> ja() {
        return this.mi;
    }

    public com.ss.android.socialbase.downloader.xt.j jl() {
        return this.uf;
    }

    public String jy() {
        return com.ss.android.socialbase.downloader.az.m.cw(this.xt);
    }

    public void k() {
        nv();
        try {
            this.fx.put("pause_reserve_on_wifi", 1);
            ay();
        } catch (Exception unused) {
        }
    }

    public long ka() {
        return this.ry;
    }

    public boolean kc() {
        uo();
        return this.na.optInt("rw_concurrent", 0) == 1;
    }

    public boolean ki() {
        if (com.ss.android.socialbase.downloader.jy.j.cw().j("force_close_download_cache_check", 0) != 1) {
            return this.hl;
        }
        com.ss.android.socialbase.downloader.m.j.cw("isExpiredRedownload force to false, reason(global setting) id=" + ae() + " name=" + tl());
        return false;
    }

    public int kj() {
        return this.k;
    }

    public boolean kk() {
        if (this.nu) {
            return qb() && com.ss.android.socialbase.downloader.az.m.xt(com.ss.android.socialbase.downloader.downloader.cw.nd());
        }
        return true;
    }

    public boolean kt() {
        return this.qa;
    }

    public long l() {
        uo();
        if (this.s == null) {
            this.s = new AtomicLong(this.na.optLong("dbjson_key_all_connect_time"));
        }
        return this.s.get();
    }

    public String la() {
        return this.v;
    }

    public int lc() {
        nv();
        return this.fx.optInt("unins_resume_count", 0);
    }

    public long lg() {
        uo();
        return this.na.optLong("dbjson_last_start_download_time", 0L);
    }

    public int ll() {
        return this.ik;
    }

    public boolean ln() {
        return this.wq;
    }

    public int lo() {
        return com.ss.android.socialbase.downloader.az.m.j(qv(), tl(), this.ch);
    }

    public long lv() {
        return this.zs;
    }

    public long lx() {
        return TimeUnit.NANOSECONDS.toMillis(this.st);
    }

    public int m() {
        return this.im;
    }

    public int mp() {
        uo();
        return this.na.optInt("executor_group", 2);
    }

    public boolean mz() {
        return this.yl;
    }

    public int n() {
        int i = this.jy;
        List<String> list = this.mi;
        return (list == null || list.isEmpty()) ? i : i + (this.ws * this.mi.size());
    }

    public boolean na() {
        return this.qo;
    }

    public int nd() {
        int i = this.gq;
        if (!this.pz) {
            return i;
        }
        int i2 = i + this.jy;
        int i3 = this.sm;
        return i3 > 0 ? i2 + (i3 * this.ws) : i2;
    }

    public boolean nt() {
        return this.f17850c;
    }

    public String nu() {
        return this.rh;
    }

    public boolean o() {
        return wi() && i() != -3 && this.rn == g.DELAY_RETRY_WAITING;
    }

    public String ol() {
        List<String> list;
        int i;
        List<String> list2;
        String str = this.r;
        if (i() == 8 && (list2 = this.ri) != null && !list2.isEmpty() && !this.pz) {
            return this.ri.get(0);
        }
        if (!this.pz || (list = this.mi) == null || list.size() <= 0 || (i = this.sm) < 0 || i >= this.mi.size()) {
            return (!TextUtils.isEmpty(this.r) && this.r.startsWith("https") && this.f && this.qa) ? this.r.replaceFirst("https", "http") : str;
        }
        String str2 = this.mi.get(this.sm);
        return !TextUtils.isEmpty(str2) ? str2 : str;
    }

    public void om() {
        this.rh = UUID.randomUUID().toString();
    }

    public String oq() {
        return this.r;
    }

    public boolean os() {
        if (this.pz) {
            this.sm++;
        }
        List<String> list = this.mi;
        if (list != null && list.size() != 0 && this.sm >= 0) {
            while (this.sm < this.mi.size()) {
                if (!TextUtils.isEmpty(this.mi.get(this.sm))) {
                    this.pz = true;
                    return true;
                }
                this.sm++;
            }
        }
        return false;
    }

    public void ot() {
        j(0L, true);
        this.ry = 0L;
        this.k = 1;
        this.rr = 0L;
        this.ln = 0L;
        this.st = 0L;
        this.gq = 0;
        this.kc = true;
        this.aq = true;
        this.pz = false;
        this.qa = false;
        this.la = null;
        this.wi = null;
        this.et = null;
        this.om = null;
    }

    public int ov() {
        return this.ll;
    }

    public boolean oy() {
        boolean z = this.y;
        if (!z && this.kt) {
            return true;
        }
        if (z) {
            return this.nt || this.uc;
        }
        return false;
    }

    public long p() {
        uo();
        return this.na.optLong("dbjson_key_download_prepare_time");
    }

    public int pm() {
        nv();
        return this.fx.optInt("failed_resume_count", 0);
    }

    public boolean px() {
        uo();
        return this.na.optInt("auto_install", 1) == 1;
    }

    public void pz() {
        if (this.wf == 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.wf;
        if (this.rr < 0) {
            this.rr = 0L;
        }
        if (jUptimeMillis > 0) {
            this.rr = jUptimeMillis;
        }
    }

    public int q() {
        uo();
        return this.na.optInt("link_mode");
    }

    public void qa() {
        if (this.ln == 0) {
            this.ln = System.nanoTime();
        }
    }

    public boolean qb() {
        return (zw() & 2) > 0;
    }

    public boolean qe() {
        if (this.qg == null) {
            if (TextUtils.isEmpty(this.tl)) {
                this.qg = Boolean.FALSE;
            } else {
                try {
                    this.qg = Boolean.valueOf(new JSONObject(this.tl).optBoolean("auto_install_without_notification", false));
                } catch (JSONException unused) {
                    this.qg = Boolean.FALSE;
                }
            }
        }
        return this.qg.booleanValue();
    }

    public int qf() {
        uo();
        return this.na.optInt("dbjson_key_preconnect_level", 0);
    }

    public boolean qg() {
        return this.xw;
    }

    public int qo() {
        return this.xq;
    }

    public String qv() {
        return this.up;
    }

    public String r() {
        StringBuffer stringBuffer = this.xp;
        return (stringBuffer == null || stringBuffer.length() == 0) ? "" : this.xp.toString();
    }

    public List<String> rh() {
        return this.ri;
    }

    public boolean ri() {
        return this.az;
    }

    public String rn() {
        return this.ch;
    }

    public String rr() {
        return this.hh;
    }

    public g rs() {
        return this.rn;
    }

    public String ry() {
        nv();
        try {
            return this.fx.optString("cache-control", null);
        } catch (Exception unused) {
            return null;
        }
    }

    public String s() {
        uo();
        return this.na.optString("task_key");
    }

    public boolean sf() {
        return this.av;
    }

    public long sh() {
        return this.oy;
    }

    public boolean sm() {
        return v() == -2 || v() == -5;
    }

    public void so() {
        j(0L, true);
        this.ry = 0L;
        this.k = 1;
        this.rr = 0L;
        this.ln = 0L;
        this.st = 0L;
    }

    public int[] st() {
        return this.z;
    }

    public boolean t() {
        return this.e;
    }

    public boolean tj() {
        return this.y;
    }

    public String tk() {
        return this.l;
    }

    public String tl() {
        return this.xt;
    }

    public boolean to() {
        int i;
        List<String> list = this.mi;
        if (list == null || list.size() <= 0) {
            return false;
        }
        return !this.pz || ((i = this.sm) >= 0 && i < this.mi.size() - 1);
    }

    public String toString() {
        return "DownloadInfo{id=" + this.j + ", name='" + this.xt + "', title='" + this.cw + "', url='" + this.r + "', savePath='" + this.up + "'}";
    }

    public String u() {
        return this.la;
    }

    public boolean uc() {
        return this.qe;
    }

    public List<up> uf() {
        return this.g;
    }

    public int uh() {
        nv();
        return this.fx.optInt("paused_resume_count", 0);
    }

    public ContentValues up() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(bx.d, Integer.valueOf(this.j));
        contentValues.put("url", this.r);
        contentValues.put("savePath", this.up);
        contentValues.put("tempPath", this.m);
        contentValues.put("name", this.xt);
        contentValues.put("chunkCount", Integer.valueOf(this.k));
        contentValues.put("status", Integer.valueOf(i()));
        contentValues.put("curBytes", Long.valueOf(uq()));
        contentValues.put("totalBytes", Long.valueOf(this.ry));
        contentValues.put("eTag", this.la);
        contentValues.put("onlyWifi", Integer.valueOf(this.ae ? 1 : 0));
        contentValues.put("force", Integer.valueOf(this.az ? 1 : 0));
        contentValues.put("retryCount", Integer.valueOf(this.jy));
        contentValues.put("extra", this.tl);
        contentValues.put("mimeType", this.tj);
        contentValues.put("title", this.cw);
        contentValues.put("notificationEnable", Integer.valueOf(this.kt ? 1 : 0));
        contentValues.put("notificationVisibility", Integer.valueOf(this.xq));
        contentValues.put("isFirstDownload", Integer.valueOf(this.kc ? 1 : 0));
        contentValues.put("isFirstSuccess", Integer.valueOf(this.aq ? 1 : 0));
        contentValues.put("needHttpsToHttpRetry", Integer.valueOf(this.f ? 1 : 0));
        contentValues.put("downloadTime", Long.valueOf(this.rr));
        contentValues.put(Constants.KEY_PACKAGE_NAME, this.v);
        contentValues.put(FileAttachment.KEY_MD5, this.ch);
        contentValues.put("retryDelay", Integer.valueOf(this.f17848a ? 1 : 0));
        contentValues.put("curRetryTime", Integer.valueOf(this.gq));
        contentValues.put("retryDelayStatus", Integer.valueOf(this.rn.ordinal()));
        contentValues.put("defaultHttpServiceBackUp", Integer.valueOf(this.p ? 1 : 0));
        contentValues.put("chunkRunnableReuse", Integer.valueOf(this.h ? 1 : 0));
        contentValues.put("retryDelayTimeArray", this.l);
        contentValues.put("chunkDowngradeRetry", Integer.valueOf(this.px ? 1 : 0));
        contentValues.put("backUpUrlsStr", zi());
        contentValues.put("backUpUrlRetryCount", Integer.valueOf(this.ws));
        contentValues.put("realDownloadTime", Long.valueOf(this.st));
        contentValues.put("retryScheduleMinutes", Integer.valueOf(this.tk));
        contentValues.put("independentProcess", Integer.valueOf(this.gx ? 1 : 0));
        contentValues.put("auxiliaryJsonobjectString", fj());
        contentValues.put("iconUrl", this.nd);
        contentValues.put(Constants.KEY_APP_VERSION_CODE, Integer.valueOf(this.ll));
        contentValues.put("taskId", this.rh);
        return contentValues;
    }

    public long uq() {
        AtomicLong atomicLong = this.ff;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public int v() {
        AtomicInteger atomicInteger = this.zz;
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        return 0;
    }

    public boolean ve() {
        com.ss.android.socialbase.downloader.downloader.vl vlVarX;
        if (this.k > 1 && (vlVarX = com.ss.android.socialbase.downloader.downloader.cw.x()) != null) {
            List<xt> listCw = vlVarX.cw(ae());
            if (listCw == null || listCw.size() != this.k) {
                return false;
            }
            long jAz = 0;
            for (xt xtVar : listCw) {
                if (xtVar != null) {
                    jAz += xtVar.az();
                }
            }
            if (jAz != uq()) {
                up(jAz);
            }
        }
        return true;
    }

    public String vl() {
        return com.ss.android.socialbase.downloader.az.m.xt(this.up, this.m);
    }

    public ConcurrentHashMap<String, Object> vm() {
        lw();
        return this.et;
    }

    public boolean vr() {
        int i = i();
        return i == 4 || i == 3 || i == -1 || i == 5 || i == 8 || ((i == 1 || i == 2) && uq() > 0);
    }

    public long vu() {
        nv();
        return this.fx.optLong("last_unins_resume_time", 0L);
    }

    public void wf() {
        this.ln = 0L;
    }

    public boolean wi() {
        return false;
    }

    public String wo() {
        return this.ya;
    }

    public long wq() {
        uo();
        return this.na.optLong("dbjson_key_expect_file_length");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.j);
        parcel.writeString(this.xt);
        parcel.writeString(this.cw);
        parcel.writeString(this.r);
        parcel.writeString(this.up);
        parcel.writeString(this.m);
        parcel.writeByte(this.ae ? (byte) 1 : (byte) 0);
        parcel.writeString(this.tl);
        parcel.writeTypedList(this.g);
        parcel.writeInt(this.oq);
        parcel.writeStringArray(this.qv);
        parcel.writeIntArray(this.vl);
        parcel.writeInt(this.jy);
        parcel.writeInt(this.ws);
        parcel.writeByte(this.az ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.av ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.i);
        parcel.writeInt(this.w);
        parcel.writeStringList(this.mi);
        parcel.writeByte(this.kt ? (byte) 1 : (byte) 0);
        parcel.writeString(this.tj);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeString(this.v);
        parcel.writeString(this.ch);
        parcel.writeByte(this.f17848a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeString(this.l);
        parcel.writeString(this.la);
        parcel.writeInt(this.gq);
        parcel.writeInt(this.rn.ordinal());
        parcel.writeByte(this.wq ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.qb ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ya);
        parcel.writeInt(this.sm);
        parcel.writeInt(this.xq);
        parcel.writeInt(this.k);
        parcel.writeLong(uq());
        parcel.writeLong(this.ry);
        parcel.writeInt(v());
        parcel.writeLong(this.rr);
        parcel.writeLong(this.st);
        parcel.writeByte(this.pz ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.qa ? (byte) 1 : (byte) 0);
        StringBuffer stringBuffer = this.xp;
        parcel.writeString(stringBuffer != null ? stringBuffer.toString() : "");
        parcel.writeByte(this.y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.nt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.uc ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.ri);
        parcel.writeByte(this.gx ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.t.ordinal());
        parcel.writeByte(this.ed ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.ik);
        parcel.writeString(this.ka);
        parcel.writeByte(this.wo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.qo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.qe ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.px ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.xw ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.wi, i);
        parcel.writeInt(this.tk);
        parcel.writeString(fj());
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeString(this.nd);
        parcel.writeInt(this.ll);
        parcel.writeString(this.rh);
        parcel.writeByte(this.hl ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17849b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
    }

    public String ws() {
        return com.ss.android.socialbase.downloader.az.m.j(this.up, this.xt);
    }

    public boolean x() {
        return this.ae;
    }

    public long xc() {
        nv();
        return this.fx.optLong("last_failed_resume_time", 0L);
    }

    public boolean xj() {
        if (fk()) {
            return ve();
        }
        return false;
    }

    public boolean xp() {
        return this.gx;
    }

    public void xq() {
        nv();
        try {
            this.fx.put("pause_reserve_on_wifi", 3);
            ay();
        } catch (Exception unused) {
        }
    }

    public void xt() {
        this.u.set(SystemClock.uptimeMillis());
    }

    public String xw() {
        return this.tj;
    }

    public boolean y() {
        return this.ed;
    }

    public boolean ya() {
        return (zw() & 1) > 0;
    }

    public void yb() {
        com.ss.android.socialbase.downloader.xt.j jVar;
        int i = i();
        if (i == 7 || this.rn == g.DELAY_RETRY_WAITING) {
            j(g.DELAY_RETRY_DOWNLOADING);
        }
        if (i == 8 || (jVar = this.uf) == com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_WAITING || jVar == com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_RESTART) {
            j(com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_DOWNLOADING);
        }
        if (this.ki == com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_RESTART) {
            j(com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_DOWNLOADING);
        }
    }

    public boolean yl() {
        return this.kt;
    }

    public boolean ym() {
        return this.aq;
    }

    public boolean yu() {
        return TextUtils.isEmpty(this.r) || TextUtils.isEmpty(this.xt) || TextUtils.isEmpty(this.up);
    }

    public void z() {
        this.wf = SystemClock.uptimeMillis();
        j("dbjson_last_start_download_time", Long.valueOf(System.currentTimeMillis()));
    }

    public boolean zk() {
        return com.ss.android.socialbase.downloader.az.m.xt(this.ry);
    }

    public boolean zs() {
        return this.px;
    }

    public String zz() {
        nv();
        try {
            return this.fx.optString("last-modified", null);
        } catch (Exception unused) {
            return null;
        }
    }

    public cw() {
        this.p = true;
        this.rn = g.DELAY_RETRY_NONE;
        this.wq = false;
        this.uf = com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_NONE;
        this.n = true;
        this.ol = true;
        this.hl = false;
        this.f17849b = false;
        this.e = false;
        this.k = 1;
        this.kc = true;
        this.aq = true;
        this.ki = com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_NONE;
        this.t = com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_NONE;
        this.u = new AtomicLong(0L);
        this.qg = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    private void av(boolean z) {
        List<String> list = this.ri;
        if (list == null || list.size() <= z) {
            return;
        }
        List<String> list2 = this.mi;
        if (list2 == null) {
            this.mi = new ArrayList();
        } else {
            list2.clear();
        }
        this.pz = false;
        this.sm = 0;
        for (?? r3 = z; r3 < this.ri.size(); r3++) {
            this.mi.add(this.ri.get(r3));
        }
    }

    public void cw(boolean z) {
        this.uc = z;
    }

    public void j(Parcel parcel) {
        this.j = parcel.readInt();
        this.xt = parcel.readString();
        this.cw = parcel.readString();
        this.r = parcel.readString();
        this.up = parcel.readString();
        this.m = parcel.readString();
        this.ae = parcel.readByte() != 0;
        this.tl = parcel.readString();
        this.g = parcel.createTypedArrayList(up.CREATOR);
        this.oq = parcel.readInt();
        this.qv = parcel.createStringArray();
        this.vl = parcel.createIntArray();
        this.jy = parcel.readInt();
        this.ws = parcel.readInt();
        this.az = parcel.readByte() != 0;
        this.av = parcel.readByte() != 0;
        this.i = parcel.readInt();
        this.w = parcel.readInt();
        this.mi = parcel.createStringArrayList();
        this.kt = parcel.readByte() != 0;
        this.tj = parcel.readString();
        this.f = parcel.readByte() != 0;
        this.v = parcel.readString();
        this.ch = parcel.readString();
        this.f17848a = parcel.readByte() != 0;
        this.p = parcel.readByte() != 0;
        this.h = parcel.readByte() != 0;
        this.l = parcel.readString();
        this.la = parcel.readString();
        this.gq = parcel.readInt();
        mi(parcel.readInt());
        this.wq = parcel.readByte() != 0;
        this.qb = parcel.readByte() != 0;
        this.ya = parcel.readString();
        this.sm = parcel.readInt();
        this.xq = parcel.readInt();
        this.k = parcel.readInt();
        up(parcel.readLong());
        this.ry = parcel.readLong();
        r(parcel.readInt());
        this.rr = parcel.readLong();
        this.st = parcel.readLong();
        this.pz = parcel.readByte() != 0;
        this.qa = parcel.readByte() != 0;
        try {
            StringBuffer stringBuffer = this.xp;
            if (stringBuffer == null) {
                this.xp = new StringBuffer(parcel.readString());
            } else {
                stringBuffer.delete(0, stringBuffer.length()).append(parcel.readString());
            }
        } catch (Exception e) {
            vl.j(e);
        }
        this.y = parcel.readByte() != 0;
        this.nt = parcel.readByte() != 0;
        this.uc = parcel.readByte() != 0;
        this.ri = parcel.createStringArrayList();
        this.gx = parcel.readByte() != 0;
        w(parcel.readInt());
        this.ed = parcel.readByte() != 0;
        this.ik = parcel.readInt();
        this.ka = parcel.readString();
        this.wo = parcel.readByte() != 0;
        this.qo = parcel.readByte() != 0;
        this.qe = parcel.readByte() != 0;
        this.px = parcel.readByte() != 0;
        this.xw = parcel.readByte() != 0;
        this.wi = (com.ss.android.socialbase.downloader.up.j) parcel.readParcelable(com.ss.android.socialbase.downloader.up.j.class.getClassLoader());
        this.tk = parcel.readInt();
        this.gr = parcel.readString();
        this.n = parcel.readByte() != 0;
        this.nd = parcel.readString();
        this.ll = parcel.readInt();
        this.rh = parcel.readString();
        this.hl = parcel.readByte() != 0;
        this.f17849b = parcel.readByte() != 0;
        this.e = parcel.readByte() != 0;
        mm();
    }

    public void jy(boolean z) {
        this.qa = z;
    }

    public void m(boolean z) {
        j("rw_concurrent", Integer.valueOf(z ? 1 : 0));
    }

    public void oq(boolean z) {
        this.aq = z;
    }

    public void qv(boolean z) {
        this.n = z;
    }

    public void tl(boolean z) {
        this.e = z;
    }

    public void vl(boolean z) {
        this.qb = z;
    }

    public void ws(boolean z) {
        this.xw = z;
    }

    public void xt(boolean z) {
        this.y = z;
    }

    public void cw(long j2) {
        if (j2 > 0) {
            j("dbjson_key_download_prepare_time", Long.valueOf(p() + j2));
        }
    }

    public void i(int i) {
        nv();
        try {
            this.fx.put("paused_resume_count", i);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public int jy(String str) {
        nv();
        return this.fx.optInt(str, 0);
    }

    public void m(long j2) {
        this.ff.addAndGet(j2);
    }

    public void oq(String str) {
        this.tj = str;
    }

    public void qv(String str) {
        this.ch = str;
    }

    public void r(boolean z) {
        this.ae = z;
    }

    public void tl(String str) {
        this.ya = str;
    }

    public void vl(String str) {
        j(0L, true);
        ae(0L);
        up(str);
        up(1);
        this.rr = 0L;
        this.ln = 0L;
        this.st = 0L;
    }

    public void ws(int i) {
        j("anti_hijack_error_code", Integer.valueOf(i));
    }

    public void xt(long j2) {
        if (j2 > 0) {
            l();
            j("dbjson_key_all_connect_time", Long.valueOf(this.s.addAndGet(j2)));
        }
    }

    public void ae(boolean z) {
        long jNanoTime = System.nanoTime();
        long j2 = this.ln;
        if (j2 <= 0) {
            if (z) {
                this.ln = jNanoTime;
                return;
            }
            return;
        }
        long j3 = jNanoTime - j2;
        if (z) {
            this.ln = jNanoTime;
        } else {
            this.ln = 0L;
        }
        if (j3 > 0) {
            this.st += j3;
        }
    }

    public void g(boolean z) {
        this.kc = z;
    }

    public void m(String str) {
        this.xt = str;
    }

    public void oq(int i) {
        this.j = i;
    }

    public void qv(int i) {
        nv();
        try {
            this.fx.put("failed_resume_count", i);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void r(long j2) {
        nv();
        try {
            this.fx.put("cache-control/expired_time", j2);
            ay();
        } catch (Exception unused) {
        }
    }

    public void tl(int i) {
        this.ll = i;
    }

    public String ws(String str) {
        uo();
        return this.na.optString(str);
    }

    public void cw(int i) {
        j("link_mode", Integer.valueOf(i));
    }

    public void g(String str) {
        this.ka = str;
    }

    public int jy(int i) {
        uo();
        return this.na.optInt("anti_hijack_error_code", i);
    }

    public void m(int i) {
        this.xq = i;
    }

    public void oq(long j2) {
        nv();
        try {
            this.fx.put("last_unins_resume_time", j2);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public long tl(long j2) {
        int i = this.i;
        if (i <= 0) {
            i = 100;
        }
        long j3 = j2 / ((long) (i + 1));
        if (j3 <= 0) {
            return 1048576L;
        }
        return j3;
    }

    public void xt(String str) {
        this.x = str;
    }

    public void cw(String str) {
        nv();
        try {
            this.fx.put("cache-control", str);
            ay();
        } catch (Exception unused) {
        }
    }

    public void g(int i) {
        int i2 = (this.pz ? this.ws : this.jy) - i;
        this.gq = i2;
        if (i2 < 0) {
            this.gq = 0;
        }
    }

    public com.ss.android.socialbase.downloader.xt.ae w() {
        return this.t;
    }

    public void xt(int i) {
        j("retry_schedule_count", Integer.valueOf(i));
    }

    public void qv(long j2) {
        this.oy = j2;
    }

    public void r(String str) {
        nv();
        try {
            this.fx.put("last-modified", str);
            ay();
        } catch (Exception unused) {
        }
    }

    public boolean xt(cw cwVar) {
        String str;
        String str2;
        return (cwVar == null || (str = this.r) == null || !str.equals(cwVar.oq()) || (str2 = this.up) == null || !str2.equals(cwVar.qv())) ? false : true;
    }

    public int mi() {
        return this.sm;
    }

    public void g(long j2) {
        nv();
        try {
            this.fx.put("last_failed_resume_time", j2);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void ae(long j2) {
        this.ry = j2;
    }

    public void av(int i) {
        this.ov = i;
    }

    public void r(int i) {
        AtomicInteger atomicInteger = this.zz;
        if (atomicInteger != null) {
            atomicInteger.set(i);
        } else {
            this.zz = new AtomicInteger(i);
        }
    }

    public void vl(int i) {
        nv();
        try {
            this.fx.put("unins_resume_count", i);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void ae(String str) {
        this.v = str;
    }

    public void ae(int i) {
        this.ik = i;
    }

    public boolean az() {
        return this.p;
    }

    public void az(boolean z) {
        j("is_save_path_redirected", Boolean.valueOf(z));
    }

    public void az(int i) {
        uo();
        j("dbjson_key_preconnect_level", Integer.valueOf(i));
    }

    private cw(j jVar) {
        this.p = true;
        this.rn = g.DELAY_RETRY_NONE;
        this.wq = false;
        this.uf = com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_NONE;
        this.n = true;
        this.ol = true;
        this.hl = false;
        this.f17849b = false;
        this.e = false;
        this.k = 1;
        this.kc = true;
        this.aq = true;
        this.ki = com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_NONE;
        this.t = com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_NONE;
        this.u = new AtomicLong(0L);
        this.qg = null;
        if (jVar == null) {
            return;
        }
        this.xt = jVar.j;
        this.cw = jVar.xt;
        this.r = jVar.cw;
        String strUp = jVar.r;
        if (TextUtils.isEmpty(strUp)) {
            try {
                strUp = com.ss.android.socialbase.downloader.az.m.up();
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        this.up = strUp;
        String str = jVar.up;
        this.m = str;
        if (TextUtils.isEmpty(str) && !com.ss.android.socialbase.downloader.az.m.tl(strUp)) {
            this.m = com.ss.android.socialbase.downloader.az.m.m();
        }
        j("task_key", (Object) jVar.sm);
        if (jVar.ya) {
            if (com.ss.android.socialbase.downloader.downloader.cw.x().xt(ae()) == null) {
                this.up = com.ss.android.socialbase.downloader.az.m.up(this.up, this.r);
                this.m = com.ss.android.socialbase.downloader.az.m.up(this.m, this.r);
            }
        } else {
            com.ss.android.socialbase.downloader.m.j.up("DownloadInfo", "The distinct directory option is not set, which may cause 1005 problems and file downloads being covered");
        }
        this.zz = new AtomicInteger(0);
        this.ff = new AtomicLong(0L);
        this.tl = jVar.ae;
        this.ae = jVar.m;
        this.g = jVar.tl;
        this.oq = jVar.g;
        this.jy = jVar.vl;
        this.ws = jVar.jy;
        this.az = jVar.ws;
        this.qv = jVar.oq;
        this.vl = jVar.qv;
        this.av = jVar.az;
        this.i = jVar.av;
        this.w = jVar.i;
        this.mi = jVar.w;
        this.kt = jVar.mi;
        this.tj = jVar.tj;
        this.f = jVar.f;
        this.f17848a = jVar.h;
        this.l = jVar.la;
        this.y = jVar.v;
        this.nt = jVar.x;
        this.p = jVar.ch;
        this.h = jVar.s;
        this.v = jVar.f17851a;
        this.ch = jVar.l;
        this.wq = jVar.gq;
        this.gx = jVar.rn;
        this.t = jVar.wq;
        this.ed = jVar.uf;
        this.f17850c = jVar.ed;
        this.qe = jVar.rh;
        this.px = jVar.f17853c;
        this.nd = jVar.gx;
        this.oy = jVar.n;
        this.yl = jVar.nd;
        JSONObject jSONObject = jVar.ol;
        if (jSONObject != null) {
            j("download_setting", (Object) jSONObject.toString());
        }
        j("dbjson_key_expect_file_length", Long.valueOf(jVar.p));
        j("executor_group", Integer.valueOf(jVar.f17852b));
        j("auto_install", Integer.valueOf(jVar.kt ? 1 : 0));
        this.ol = jVar.hh;
        this.hh = jVar.z;
        this.z = jVar.hl;
        this.hl = jVar.e;
        this.f17849b = jVar.q;
        this.zs = jVar.qb;
        this.q = jVar.ya;
        if (this.hl && this.jy <= 0) {
            this.jy = 1;
        }
        ua();
    }

    public void up(boolean z) {
        this.nu = z;
    }

    public void up(long j2) {
        AtomicLong atomicLong = this.ff;
        if (atomicLong != null) {
            atomicLong.set(j2);
        } else {
            this.ff = new AtomicLong(j2);
        }
    }

    public void up(String str) {
        this.la = str;
    }

    public void up(int i) {
        this.k = i;
    }

    public boolean j() {
        long j2 = this.u.get();
        return j2 == 0 || SystemClock.uptimeMillis() - j2 > 20;
    }

    public void j(String str) {
        this.uq = str;
    }

    public void j(SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        this.im = 0;
        sQLiteStatement.clearBindings();
        int i = this.im + 1;
        this.im = i;
        sQLiteStatement.bindLong(i, this.j);
        int i2 = this.im + 1;
        this.im = i2;
        String str = this.r;
        if (str == null) {
            str = "";
        }
        sQLiteStatement.bindString(i2, str);
        int i3 = this.im + 1;
        this.im = i3;
        String str2 = this.up;
        if (str2 == null) {
            str2 = "";
        }
        sQLiteStatement.bindString(i3, str2);
        int i4 = this.im + 1;
        this.im = i4;
        String str3 = this.m;
        if (str3 == null) {
            str3 = "";
        }
        sQLiteStatement.bindString(i4, str3);
        int i5 = this.im + 1;
        this.im = i5;
        String str4 = this.xt;
        if (str4 == null) {
            str4 = "";
        }
        sQLiteStatement.bindString(i5, str4);
        int i6 = this.im + 1;
        this.im = i6;
        sQLiteStatement.bindLong(i6, this.k);
        int i7 = this.im + 1;
        this.im = i7;
        sQLiteStatement.bindLong(i7, i());
        int i8 = this.im + 1;
        this.im = i8;
        sQLiteStatement.bindLong(i8, uq());
        int i9 = this.im + 1;
        this.im = i9;
        sQLiteStatement.bindLong(i9, this.ry);
        int i10 = this.im + 1;
        this.im = i10;
        String str5 = this.la;
        if (str5 == null) {
            str5 = "";
        }
        sQLiteStatement.bindString(i10, str5);
        int i11 = this.im + 1;
        this.im = i11;
        sQLiteStatement.bindLong(i11, this.ae ? 1L : 0L);
        int i12 = this.im + 1;
        this.im = i12;
        sQLiteStatement.bindLong(i12, this.az ? 1L : 0L);
        int i13 = this.im + 1;
        this.im = i13;
        sQLiteStatement.bindLong(i13, this.jy);
        int i14 = this.im + 1;
        this.im = i14;
        String str6 = this.tl;
        if (str6 == null) {
            str6 = "";
        }
        sQLiteStatement.bindString(i14, str6);
        int i15 = this.im + 1;
        this.im = i15;
        String str7 = this.tj;
        if (str7 == null) {
            str7 = "";
        }
        sQLiteStatement.bindString(i15, str7);
        int i16 = this.im + 1;
        this.im = i16;
        String str8 = this.cw;
        if (str8 == null) {
            str8 = "";
        }
        sQLiteStatement.bindString(i16, str8);
        int i17 = this.im + 1;
        this.im = i17;
        sQLiteStatement.bindLong(i17, this.kt ? 1L : 0L);
        int i18 = this.im + 1;
        this.im = i18;
        sQLiteStatement.bindLong(i18, this.xq);
        int i19 = this.im + 1;
        this.im = i19;
        sQLiteStatement.bindLong(i19, this.kc ? 1L : 0L);
        int i20 = this.im + 1;
        this.im = i20;
        sQLiteStatement.bindLong(i20, this.aq ? 1L : 0L);
        int i21 = this.im + 1;
        this.im = i21;
        sQLiteStatement.bindLong(i21, this.f ? 1L : 0L);
        int i22 = this.im + 1;
        this.im = i22;
        sQLiteStatement.bindLong(i22, this.rr);
        int i23 = this.im + 1;
        this.im = i23;
        String str9 = this.v;
        if (str9 == null) {
            str9 = "";
        }
        sQLiteStatement.bindString(i23, str9);
        int i24 = this.im + 1;
        this.im = i24;
        String str10 = this.ch;
        if (str10 == null) {
            str10 = "";
        }
        sQLiteStatement.bindString(i24, str10);
        int i25 = this.im + 1;
        this.im = i25;
        sQLiteStatement.bindLong(i25, this.f17848a ? 1L : 0L);
        int i26 = this.im + 1;
        this.im = i26;
        sQLiteStatement.bindLong(i26, this.gq);
        int i27 = this.im + 1;
        this.im = i27;
        sQLiteStatement.bindLong(i27, this.rn.ordinal());
        int i28 = this.im + 1;
        this.im = i28;
        sQLiteStatement.bindLong(i28, this.p ? 1L : 0L);
        int i29 = this.im + 1;
        this.im = i29;
        sQLiteStatement.bindLong(i29, this.h ? 1L : 0L);
        int i30 = this.im + 1;
        this.im = i30;
        String str11 = this.l;
        if (str11 == null) {
            str11 = "";
        }
        sQLiteStatement.bindString(i30, str11);
        int i31 = this.im + 1;
        this.im = i31;
        sQLiteStatement.bindLong(i31, this.px ? 1L : 0L);
        int i32 = this.im + 1;
        this.im = i32;
        sQLiteStatement.bindString(i32, zi());
        int i33 = this.im + 1;
        this.im = i33;
        sQLiteStatement.bindLong(i33, this.ws);
        int i34 = this.im + 1;
        this.im = i34;
        sQLiteStatement.bindLong(i34, this.st);
        int i35 = this.im + 1;
        this.im = i35;
        sQLiteStatement.bindLong(i35, this.tk);
        int i36 = this.im + 1;
        this.im = i36;
        sQLiteStatement.bindLong(i36, this.gx ? 1L : 0L);
        int i37 = this.im + 1;
        this.im = i37;
        sQLiteStatement.bindString(i37, fj());
        int i38 = this.im + 1;
        this.im = i38;
        String str12 = this.nd;
        if (str12 == null) {
            str12 = "";
        }
        sQLiteStatement.bindString(i38, str12);
        int i39 = this.im + 1;
        this.im = i39;
        sQLiteStatement.bindLong(i39, this.ll);
        int i40 = this.im + 1;
        this.im = i40;
        String str13 = this.rh;
        sQLiteStatement.bindString(i40, str13 != null ? str13 : "");
    }

    protected cw(Parcel parcel) {
        this.p = true;
        this.rn = g.DELAY_RETRY_NONE;
        this.wq = false;
        this.uf = com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_NONE;
        this.n = true;
        this.ol = true;
        this.hl = false;
        this.f17849b = false;
        this.e = false;
        this.k = 1;
        this.kc = true;
        this.aq = true;
        this.ki = com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_NONE;
        this.t = com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_NONE;
        this.u = new AtomicLong(0L);
        this.qg = null;
        j(parcel);
    }

    public void j(long j2) {
        j("dbjson_key_first_speed_time", Long.valueOf(j2));
    }

    public void j(int i) {
        j("ttmd5_check_status", Integer.valueOf(i));
    }

    public cw(Cursor cursor) {
        boolean z = true;
        this.p = true;
        g gVar = g.DELAY_RETRY_NONE;
        this.rn = gVar;
        this.wq = false;
        this.uf = com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_NONE;
        this.n = true;
        this.ol = true;
        this.hl = false;
        this.f17849b = false;
        this.e = false;
        this.k = 1;
        this.kc = true;
        this.aq = true;
        this.ki = com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_NONE;
        this.t = com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_NONE;
        this.u = new AtomicLong(0L);
        this.qg = null;
        if (cursor == null) {
            return;
        }
        try {
            int columnIndex = cursor.getColumnIndex(bx.d);
            if (columnIndex != -1) {
                this.j = cursor.getInt(columnIndex);
            }
            int columnIndex2 = cursor.getColumnIndex("name");
            if (columnIndex2 != -1) {
                this.xt = cursor.getString(columnIndex2);
            }
            int columnIndex3 = cursor.getColumnIndex("title");
            if (columnIndex3 != -1) {
                this.cw = cursor.getString(columnIndex3);
            }
            int columnIndex4 = cursor.getColumnIndex("url");
            if (columnIndex4 != -1) {
                this.r = cursor.getString(columnIndex4);
            }
            int columnIndex5 = cursor.getColumnIndex("savePath");
            if (columnIndex5 != -1) {
                this.up = cursor.getString(columnIndex5);
            }
            int columnIndex6 = cursor.getColumnIndex("tempPath");
            if (columnIndex6 != -1) {
                this.m = cursor.getString(columnIndex6);
            }
            int columnIndex7 = cursor.getColumnIndex("chunkCount");
            if (columnIndex7 != -1) {
                this.k = cursor.getInt(columnIndex7);
            }
            int columnIndex8 = cursor.getColumnIndex("status");
            if (columnIndex8 != -1) {
                this.zz = new AtomicInteger(cursor.getInt(columnIndex8));
            } else {
                this.zz = new AtomicInteger(0);
            }
            int columnIndex9 = cursor.getColumnIndex("curBytes");
            if (columnIndex9 != -1) {
                this.ff = new AtomicLong(cursor.getLong(columnIndex9));
            } else {
                this.ff = new AtomicLong(0L);
            }
            int columnIndex10 = cursor.getColumnIndex("totalBytes");
            if (columnIndex10 != -1) {
                this.ry = cursor.getLong(columnIndex10);
            }
            int columnIndex11 = cursor.getColumnIndex("eTag");
            if (columnIndex11 != -1) {
                this.la = cursor.getString(columnIndex11);
            }
            int columnIndex12 = cursor.getColumnIndex("onlyWifi");
            if (columnIndex12 != -1) {
                this.ae = cursor.getInt(columnIndex12) != 0;
            }
            int columnIndex13 = cursor.getColumnIndex("force");
            if (columnIndex13 != -1) {
                this.az = cursor.getInt(columnIndex13) != 0;
            }
            int columnIndex14 = cursor.getColumnIndex("retryCount");
            if (columnIndex14 != -1) {
                this.jy = cursor.getInt(columnIndex14);
            }
            int columnIndex15 = cursor.getColumnIndex("extra");
            if (columnIndex15 != -1) {
                this.tl = cursor.getString(columnIndex15);
            }
            int columnIndex16 = cursor.getColumnIndex("mimeType");
            if (columnIndex16 != -1) {
                this.tj = cursor.getString(columnIndex16);
            }
            int columnIndex17 = cursor.getColumnIndex("notificationEnable");
            if (columnIndex17 != -1) {
                this.kt = cursor.getInt(columnIndex17) != 0;
            }
            int columnIndex18 = cursor.getColumnIndex("notificationVisibility");
            if (columnIndex18 != -1) {
                this.xq = cursor.getInt(columnIndex18);
            }
            int columnIndex19 = cursor.getColumnIndex("isFirstDownload");
            if (columnIndex19 != -1) {
                this.kc = cursor.getInt(columnIndex19) == 1;
            }
            int columnIndex20 = cursor.getColumnIndex("isFirstSuccess");
            if (columnIndex20 != -1) {
                this.aq = cursor.getInt(columnIndex20) == 1;
            }
            int columnIndex21 = cursor.getColumnIndex("needHttpsToHttpRetry");
            if (columnIndex21 != -1) {
                this.f = cursor.getInt(columnIndex21) == 1;
            }
            int columnIndex22 = cursor.getColumnIndex("downloadTime");
            if (columnIndex22 != -1) {
                this.rr = cursor.getLong(columnIndex22);
            }
            int columnIndex23 = cursor.getColumnIndex(Constants.KEY_PACKAGE_NAME);
            if (columnIndex23 != -1) {
                this.v = cursor.getString(columnIndex23);
            }
            int columnIndex24 = cursor.getColumnIndex(FileAttachment.KEY_MD5);
            if (columnIndex24 != -1) {
                this.ch = cursor.getString(columnIndex24);
            }
            int columnIndex25 = cursor.getColumnIndex("retryDelay");
            if (columnIndex25 != -1) {
                this.f17848a = cursor.getInt(columnIndex25) == 1;
            }
            int columnIndex26 = cursor.getColumnIndex("curRetryTime");
            if (columnIndex26 != -1) {
                this.gq = cursor.getInt(columnIndex26);
            }
            int columnIndex27 = cursor.getColumnIndex("retryDelayStatus");
            if (columnIndex27 != -1) {
                int i = cursor.getInt(columnIndex27);
                g gVar2 = g.DELAY_RETRY_WAITING;
                if (i == gVar2.ordinal()) {
                    this.rn = gVar2;
                } else {
                    g gVar3 = g.DELAY_RETRY_DOWNLOADING;
                    if (i == gVar3.ordinal()) {
                        this.rn = gVar3;
                    } else {
                        g gVar4 = g.DELAY_RETRY_DOWNLOADED;
                        if (i == gVar4.ordinal()) {
                            this.rn = gVar4;
                        } else {
                            this.rn = gVar;
                        }
                    }
                }
            }
            int columnIndex28 = cursor.getColumnIndex("defaultHttpServiceBackUp");
            if (columnIndex28 != -1) {
                this.p = cursor.getInt(columnIndex28) == 1;
            }
            int columnIndex29 = cursor.getColumnIndex("chunkRunnableReuse");
            if (columnIndex29 != -1) {
                this.h = cursor.getInt(columnIndex29) == 1;
            }
            int columnIndex30 = cursor.getColumnIndex("retryDelayTimeArray");
            if (columnIndex30 != -1) {
                this.l = cursor.getString(columnIndex30);
            }
            int columnIndex31 = cursor.getColumnIndex("chunkDowngradeRetry");
            if (columnIndex31 != -1) {
                this.px = cursor.getInt(columnIndex31) == 1;
            }
            int columnIndex32 = cursor.getColumnIndex("backUpUrlsStr");
            if (columnIndex32 != -1) {
                az(cursor.getString(columnIndex32));
            }
            int columnIndex33 = cursor.getColumnIndex("backUpUrlRetryCount");
            if (columnIndex33 != -1) {
                this.ws = cursor.getInt(columnIndex33);
            }
            int columnIndex34 = cursor.getColumnIndex("realDownloadTime");
            if (columnIndex34 != -1) {
                this.st = cursor.getLong(columnIndex34);
            }
            int columnIndex35 = cursor.getColumnIndex("retryScheduleMinutes");
            if (columnIndex35 != -1) {
                this.tk = cursor.getInt(columnIndex35);
            }
            int columnIndex36 = cursor.getColumnIndex("independentProcess");
            if (columnIndex36 != -1) {
                if (cursor.getInt(columnIndex36) != 1) {
                    z = false;
                }
                this.gx = z;
            }
            int columnIndex37 = cursor.getColumnIndex("auxiliaryJsonobjectString");
            if (columnIndex37 != -1) {
                this.gr = cursor.getString(columnIndex37);
            }
            int columnIndex38 = cursor.getColumnIndex("iconUrl");
            if (columnIndex38 != -1) {
                this.nd = cursor.getString(columnIndex38);
            }
            int columnIndex39 = cursor.getColumnIndex(Constants.KEY_APP_VERSION_CODE);
            if (columnIndex39 != -1) {
                this.ll = cursor.getInt(columnIndex39);
            }
            int columnIndex40 = cursor.getColumnIndex("taskId");
            if (columnIndex40 != -1) {
                this.rh = cursor.getString(columnIndex40);
            }
            mm();
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void j(List<String> list, boolean z) {
        this.ri = list;
        av(z);
    }

    public void j(String str, Object obj) {
        uo();
        synchronized (this.na) {
            try {
                this.na.put(str, obj);
            } catch (Exception unused) {
            }
            this.gr = null;
        }
    }

    public void j(long j2, boolean z) {
        if (z) {
            up(j2);
        } else if (j2 > uq()) {
            up(j2);
        }
    }

    public void j(com.ss.android.socialbase.downloader.xt.xt xtVar) {
        this.ki = xtVar;
    }

    public void j(g gVar) {
        this.rn = gVar;
    }

    public void j(com.ss.android.socialbase.downloader.xt.j jVar) {
        this.uf = jVar;
    }

    public void j(cw cwVar, boolean z) {
        if (cwVar == null) {
            return;
        }
        up(cwVar.kj());
        ae(cwVar.ka());
        j(cwVar.uq(), true);
        this.st = cwVar.st;
        if (!cwVar.ig() && !ig()) {
            this.gq = 0;
            this.qo = false;
            this.pz = false;
            this.sm = 0;
            this.qa = false;
        } else {
            this.gq = cwVar.fx();
        }
        up(cwVar.u());
        if (z) {
            r(cwVar.i());
        }
        this.kc = cwVar.fp();
        this.aq = cwVar.ym();
        this.rn = cwVar.rs();
        j(cwVar.na);
    }

    public void j(cw cwVar) {
        if (cwVar == null) {
            return;
        }
        this.rh = cwVar.nu();
    }

    private void j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        uo();
        synchronized (this.na) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (!this.na.has(next) && objOpt != null) {
                        this.na.put(next, objOpt);
                    }
                }
            } catch (Exception unused) {
            }
            this.gr = null;
        }
        mm();
    }

    public void j(com.ss.android.socialbase.downloader.up.j jVar) {
        this.wi = jVar;
    }

    public void j(String str, String str2) {
        nv();
        try {
            this.fx.put(str, str2);
            ay();
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void j(PackageInfo packageInfo) {
        this.om = new SoftReference<>(packageInfo);
    }
}
