package com.bytedance.msdk.xt;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.gromore.R;
import com.bytedance.msdk.api.r.j.ae.g;
import com.bytedance.msdk.api.r.j.ae.oq;
import com.bytedance.msdk.api.r.j.ae.tl;
import com.bytedance.msdk.j.xt.m;
import com.bytedance.msdk.tl.tj;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.wq.r;
import com.bytedance.sdk.openadsdk.i.cw.xt.ae;
import com.bytedance.sdk.openadsdk.i.cw.xt.up;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cw extends r implements Comparable<cw> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8082a;
    protected m ae;
    private int av;
    private int az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f8084c;
    private int ch;
    protected com.bytedance.msdk.api.r.j.xt cw;
    private String d;
    private String e;
    private Map<String, Object> ed;
    private double f;
    private com.bytedance.sdk.openadsdk.kt.j.xt.j.j fx;
    private String g;
    private String gq;
    private double gx;
    private String h;
    private int hl;
    private String i;
    private String ik;
    private int im;
    protected com.bytedance.msdk.api.r.j.ae.xt j;
    private int jy;
    private String ka;
    private int ki;
    private boolean l;
    private long la;
    private long ll;
    private boolean ln;
    protected com.bytedance.msdk.api.r.j.cw.j m;
    private double mi;
    private int n;
    private int nt;
    private String oq;
    private String oy;
    private String p;
    private String px;
    private int pz;
    private String q;
    private int qa;
    private String qb;
    private volatile boolean qo;
    private String qv;
    protected com.bytedance.msdk.api.r.j.r r;
    private String ri;
    private String rn;
    private boolean s;
    private boolean sm;
    private int st;
    private String tj;
    protected m tl;
    private boolean u;
    private String uc;
    private Map<String, String> uf;
    protected g up;
    private String uq;
    private int v;
    private String vl;
    private String w;
    private String wf;
    private j wi;
    private volatile boolean wo;
    private String wq;
    private int ws;
    private String xp;
    private int xq;
    protected tl xt;
    private String xw;
    private int y;
    private String ya;
    private String yl;
    private String z;
    private List<String> kt = new ArrayList();
    private int x = -1;
    private int nd = 1;
    private int rh = 1;
    private int ol = 1;
    private int hh = 1;
    private volatile boolean k = false;
    private volatile boolean ff = false;
    private volatile boolean ry = false;
    private volatile boolean zz = false;
    private final Map<String, Object> kc = new tj();
    private boolean aq = false;
    private boolean rr = false;
    private String t = "1";
    private Map<String, Object> qe = new HashMap();
    private Map<String, Object> tk = new ConcurrentHashMap();

    public interface j {
        void j();

        void j(cw cwVar);
    }

    public boolean a() {
        return this.rr;
    }

    public String ae() {
        return null;
    }

    public void ae(String str) {
        this.z = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        return null;
    }

    public boolean aq() {
        return this.s;
    }

    public void av() {
    }

    public void av(String str) {
        this.ik = str;
    }

    public void az(String str) {
        this.t = str;
    }

    public final Map<String, Object> b() {
        return this.qe;
    }

    public up by() {
        return null;
    }

    public String c() {
        return this.ya;
    }

    public int ch() {
        return this.pz;
    }

    public void cw() {
    }

    public void cw(int i) {
        this.st = i;
    }

    public int d() {
        return this.im;
    }

    public boolean dj() {
        return (this instanceof com.bytedance.msdk.api.r.j.xt.xt) || (this instanceof com.bytedance.msdk.cw.j.j.cw);
    }

    public String e() {
        return this.yl;
    }

    public String ed() {
        return this.qb;
    }

    public int el() {
        return this.az;
    }

    public int et() {
        return this.ws;
    }

    public boolean f() {
        return this.ln;
    }

    public String ff() {
        return this.ik;
    }

    public boolean fp() {
        return this.u;
    }

    public int fs() {
        return 0;
    }

    public String fx() {
        return this.qv;
    }

    public View g() {
        return null;
    }

    public void g(int i) {
        this.nd = i;
    }

    public boolean gq() {
        if (this.ry) {
            return true;
        }
        this.ry = true;
        return false;
    }

    public int gr() {
        return this.jy;
    }

    public String gx() {
        return this.e;
    }

    public boolean h() {
        if (this.k) {
            return true;
        }
        this.k = true;
        return false;
    }

    public String hh() {
        return this.xw;
    }

    public String hl() {
        return this.px;
    }

    public int hu() {
        return this.av;
    }

    public double hw() {
        return 0.0d;
    }

    public void i() {
    }

    public void i(String str) {
        this.ka = str;
    }

    public long ig() {
        return 0L;
    }

    public double ik() {
        return this.f8084c;
    }

    public long im() {
        return this.la;
    }

    public ae j(Activity activity) {
        return null;
    }

    public void j() {
    }

    public void j(Activity activity, Object obj, String str) {
    }

    public void j(Dialog dialog, Integer[] numArr) {
    }

    public void j(Bitmap bitmap, int i) {
    }

    public void j(ViewGroup viewGroup) {
    }

    public void j(ViewGroup viewGroup, Activity activity) {
    }

    public void j(com.bytedance.sdk.openadsdk.f.j.xt.j.j jVar) {
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
    }

    public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.cw cwVar) {
    }

    public void j(Object obj) {
    }

    public void j(String str) {
        this.xp = str;
    }

    public void j(Map<String, Object> map) {
    }

    public Bitmap ja() {
        return null;
    }

    public String jl() {
        return this.tj;
    }

    public void jy(String str) {
        this.yl = str;
    }

    public String k() {
        return this.t;
    }

    public double ka() {
        return this.gx;
    }

    public String kc() {
        return this.uq;
    }

    public Map<String, Object> ki() {
        return this.ed;
    }

    public com.bytedance.sdk.openadsdk.i.cw.xt.r kk() {
        return null;
    }

    public void kt(String str) {
        this.ri = str;
    }

    public boolean kt() {
        return false;
    }

    public boolean l() {
        return this.aq;
    }

    public boolean la() {
        if (this.ff) {
            return true;
        }
        this.ff = true;
        return false;
    }

    public boolean ll() {
        int i = this.nt;
        return i == 0 || i == 100;
    }

    public String ln() {
        return this.p;
    }

    public boolean lx() {
        return false;
    }

    public void m(String str) {
        this.q = str;
    }

    public void mi(String str) {
        this.uc = str;
    }

    public String n() {
        return this.q;
    }

    public String na() {
        return this.vl;
    }

    public boolean nd() {
        return false;
    }

    public String nt() {
        return this.rn;
    }

    public int nu() {
        return this.n;
    }

    public String o() {
        return null;
    }

    public int ol() {
        return this.hl;
    }

    public int om() {
        return this.ch;
    }

    public View oq() {
        return null;
    }

    public void oq(int i) {
        this.rh = i;
    }

    public void oq(boolean z) {
    }

    public String ov() {
        return this.i;
    }

    public boolean oy() {
        return this.nt == 1;
    }

    public Map<String, Object> p() {
        return this.kc;
    }

    public boolean px() {
        return this.nt == 100;
    }

    public int pz() {
        return this.ki;
    }

    public String q() {
        return this.oy;
    }

    public String qa() {
        return this.ri;
    }

    public boolean qb() {
        return this.wo;
    }

    public boolean qe() {
        return this.nt == 0;
    }

    public String qg() {
        return this.oq;
    }

    public boolean qo() {
        return this.nt == 2;
    }

    public void qv() {
    }

    public void qv(String str) {
        this.d = str;
    }

    public int r() {
        return -1;
    }

    public void r(int i) {
        this.xq = i;
    }

    public int rh() {
        return this.f8083b;
    }

    public Map<String, String> ri() {
        return this.uf;
    }

    public boolean rn() {
        if (this.zz) {
            return true;
        }
        this.zz = true;
        return false;
    }

    public int rr() {
        return this.x;
    }

    public double rs() {
        return this.mi;
    }

    public String ry() {
        return this.ka;
    }

    public int s() {
        return this.st;
    }

    public void sf() {
    }

    public final long sm() {
        return this.ll;
    }

    public int st() {
        return this.v;
    }

    public double t() {
        try {
        } catch (NumberFormatException e) {
            vl.j(e);
        }
        if (qo()) {
            if (ik() < 0.0d) {
                return 0.0d;
            }
            return ik();
        }
        if (oy() || yl()) {
            return this.f * Double.valueOf(this.t).doubleValue();
        }
        return this.f;
    }

    public String tj() {
        return this.xp;
    }

    public List<String> tk() {
        return this.kt;
    }

    public com.bytedance.msdk.api.r.j.ae.up tl() {
        return null;
    }

    public void tl(int i) {
        this.hh = i;
    }

    public String u() {
        return qo() ? ik() < 0.0d ? "-1" : String.valueOf(ik()) : String.valueOf(t());
    }

    public String uc() {
        return this.wq;
    }

    public void uf(String str) {
    }

    public boolean uf() {
        return this.sm;
    }

    public void up(String str) {
        this.e = str;
    }

    public abstract boolean up();

    public double uq() {
        if (!qo()) {
            return this.f;
        }
        if (ik() < 0.0d) {
            return 0.0d;
        }
        return ik();
    }

    public String v() {
        return this.wf;
    }

    public void v(int i) {
    }

    public void vl(String str) {
        this.px = str;
    }

    public void w(String str) {
        this.uq = str;
    }

    public boolean wf() {
        if (!TextUtils.isEmpty(this.p) || !TextUtils.isEmpty(this.h) || this.la > 0 || !TextUtils.isEmpty(this.gq)) {
            return true;
        }
        Map<String, String> map = this.uf;
        return ((map == null || map.size() <= 0) && TextUtils.isEmpty(this.rn) && TextUtils.isEmpty(this.wq) && TextUtils.isEmpty(this.px)) ? false : true;
    }

    public int wi() {
        return this.y;
    }

    public String wo() {
        return qo() ? ka() < 0.0d ? "-1" : String.valueOf(ka()) : String.valueOf(t());
    }

    public int wq() {
        return this.xq;
    }

    public void ws(String str) {
        this.oy = str;
    }

    public int x() {
        return this.qa;
    }

    public String xp() {
        return this.h;
    }

    public Map<String, Object> xq() {
        return this.tk;
    }

    public ae xt(Dialog dialog, Integer[] numArr) {
        return null;
    }

    public void xt() {
    }

    public void xt(Activity activity) {
    }

    public void xt(String str) {
        this.wf = str;
    }

    public void xt(Map<String, Object> map) {
    }

    public int xw() {
        return this.nt;
    }

    public String y() {
        return this.gq;
    }

    public boolean ya() {
        return this.qo;
    }

    public long yb() {
        return 0L;
    }

    public boolean yl() {
        return this.nt == 3;
    }

    public m ym() {
        return this.ae;
    }

    public j yu() {
        return this.wi;
    }

    public String z() {
        return this.d;
    }

    public com.bytedance.sdk.openadsdk.i.cw.xt.vl zk() {
        return null;
    }

    public String zs() {
        return this.g;
    }

    public String zz() {
        return TextUtils.isEmpty(this.ik) ? this.ka : this.ik;
    }

    public void a(String str) {
        this.qv = str;
    }

    public void ae(int i) {
        this.ol = i;
    }

    public void av(int i) {
        this.im = i;
    }

    public void az(int i) {
        this.nt = i;
    }

    public void ch(String str) {
        this.rn = str;
    }

    public void cw(boolean z) {
        this.aq = z;
    }

    public void f(String str) {
        this.p = str;
    }

    public int g(String str) {
        return TextUtils.equals(str, this.z) ? this.hh : this.rh;
    }

    public void i(int i) {
        this.y = i;
    }

    public void j(boolean z) {
        this.ln = z;
    }

    public void jy(int i) {
        this.ki = i;
    }

    public void kt(int i) {
        this.n = i;
    }

    public void l(String str) {
        this.vl = str;
    }

    public void m(int i) {
        this.hl = i;
    }

    public void mi(int i) {
        this.ws = i;
    }

    public void oq(String str) {
        this.xw = str;
    }

    public void p(String str) {
        this.i = str;
    }

    public void qv(int i) {
        this.v = i;
    }

    public void r(boolean z) {
        this.sm = z;
    }

    public void s(String str) {
        this.wq = str;
    }

    public void tj(String str) {
        this.f8082a = str;
    }

    public int tl(String str) {
        return TextUtils.equals(str, this.z) ? this.ol : this.nd;
    }

    public void up(int i) {
        this.f8083b = i;
    }

    public void v(String str) {
        this.h = str;
    }

    public void vl(int i) {
        this.x = i;
    }

    public void w(int i) {
        this.jy = i;
    }

    public final boolean wq(String str) {
        Integer numM = m();
        return numM.intValue() == 1 ? !com.bytedance.msdk.core.up.j.j.j().j(str, this) : numM.intValue() == 2;
    }

    public void ws(int i) {
        this.ch = i;
    }

    public void x(String str) {
        this.gq = str;
    }

    public void xt(int i) {
        this.pz = i;
    }

    public void ae(boolean z) {
        this.s = z;
    }

    public com.bytedance.msdk.api.r.j.cw.j az() {
        return this.m;
    }

    public void cw(Map<String, Object> map) {
        if (map != null) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "setMediaExtraInfo ".concat(String.valueOf(map)));
            this.kc.putAll(map);
        }
    }

    public void f(int i) {
        this.av = i;
    }

    public void gq(String str) {
        this.oq = str;
    }

    public void h(String str) {
        this.w = str;
    }

    public void j(int i) {
        this.qa = i;
    }

    public tl jy() {
        return this.xt;
    }

    public void la(String str) {
        this.g = str;
    }

    public void m(boolean z) {
        this.qo = z;
    }

    public com.bytedance.sdk.openadsdk.kt.j.xt.j.j mi() {
        return this.fx;
    }

    public void r(String str) {
        this.ya = str;
    }

    public void rn(String str) {
        this.tj = str;
    }

    public void tj(int i) {
        this.az = i;
    }

    public void up(boolean z) {
        this.wo = z;
    }

    public com.bytedance.msdk.api.r.j.ae.xt vl() {
        return this.j;
    }

    public void w() {
        this.j = null;
        this.xt = null;
        this.cw = null;
    }

    public com.bytedance.msdk.api.r.j.xt ws() {
        return this.cw;
    }

    public void xt(boolean z) {
        this.rr = z;
    }

    public void j(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.qe.put(str, obj);
    }

    public Integer m() {
        return 1;
    }

    public void r(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.qe.putAll(map);
    }

    public void up(Map<String, String> map) {
        this.uf = map;
    }

    public void xt(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.tk.put(str, obj);
    }

    public void cw(String str) {
        this.qb = str;
    }

    public void g(boolean z) {
        this.u = z;
    }

    public void tl(boolean z) {
        this.l = z;
    }

    public void cw(double d) {
        this.gx = d;
    }

    public final void j(long j2) {
        if (this.ll == 0) {
            this.ll = j2;
        }
    }

    public void r(double d) {
        this.mi = d;
    }

    public void xt(long j2) {
        this.la = j2;
    }

    public void xt(double d) {
        this.f8084c = d;
    }

    public void j(double d) {
        this.f = d;
    }

    public void xt(View view) {
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                if (parent == null || !(parent instanceof ViewGroup)) {
                    return;
                }
                ((ViewGroup) parent).removeView(view);
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    public void j(List<String> list) {
        if (list != null) {
            this.kt.addAll(list);
        }
    }

    private void j(ViewGroup viewGroup, oq oqVar) {
        xt(viewGroup);
        View viewFindViewById = viewGroup.findViewById(R.id.tt_mediation_mtg_ad_choice);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (oqVar != null) {
            j(viewGroup.findViewById(oqVar.vl));
        }
    }

    private void xt(@NonNull ViewGroup viewGroup) {
        try {
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            int i = 0;
            if (pz() != 3 && (viewGroup.getChildAt(0) instanceof ViewGroup)) {
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
                if (MediationConstant.TT_GDT_NATIVE_ROOT_VIEW_TAG.equals(viewGroup2.getTag(R.id.tt_mediation_gdt_developer_view_root_tag_key))) {
                    viewGroup.removeView(viewGroup2);
                    int i2 = 0;
                    while (i2 < viewGroup2.getChildCount()) {
                        View childAt = viewGroup2.getChildAt(i2);
                        if (childAt != null) {
                            Object tag = childAt.getTag(R.id.tt_mediation_gdt_developer_view_tag_key);
                            if ((tag instanceof String) && tag.equals(MediationConstant.TT_GDT_NATIVE_VIEW_TAG)) {
                                viewGroup2.removeView(childAt);
                                viewGroup.addView(childAt, childAt.getLayoutParams());
                            }
                        }
                        i2++;
                    }
                }
            }
            if (pz() == 2 || !(viewGroup.getChildAt(0) instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup3 = (ViewGroup) viewGroup.getChildAt(0);
            if (MediationConstant.TT_ADMOB_NATIVE_VIEW_ROOT_TAG.equals(viewGroup3.getTag(R.id.tt_mediation_admob_developer_view_root_tag_key))) {
                viewGroup.removeView(viewGroup3);
                while (i < viewGroup3.getChildCount()) {
                    View childAt2 = viewGroup3.getChildAt(i);
                    if (childAt2 != null) {
                        Object tag2 = childAt2.getTag(R.id.tt_mediation_admob_developer_view_tag_key);
                        if ((tag2 instanceof String) && tag2.equals(MediationConstant.TT_ADMOB_NATIVE_VIEW_TAG)) {
                            viewGroup3.removeView(childAt2);
                            viewGroup.addView(childAt2, childAt2.getLayoutParams());
                        }
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public void j(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
        j(viewGroup, (oq) null);
    }

    public void j(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, oq oqVar, List<View> list4) {
        if (list3 != null) {
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            list2.addAll(list3);
        }
        j(viewGroup, oqVar);
    }

    public void j(View view) {
        if (view != null) {
            view.setVisibility(0);
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).removeAllViews();
            } else if (view instanceof ImageView) {
                ((ImageView) view).setImageDrawable(null);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(cw cwVar) {
        if (cwVar == null || this.y > cwVar.wi()) {
            return 1;
        }
        if (this.y < cwVar.wi()) {
            return -1;
        }
        if (this.im > cwVar.d()) {
            return 1;
        }
        return this.im < cwVar.d() ? -1 : 0;
    }

    public void j(g gVar) {
        this.up = gVar;
    }

    public void j(com.bytedance.msdk.api.r.j.r rVar) {
        this.r = rVar;
    }

    public void j(com.bytedance.msdk.api.r.j.ae.xt xtVar) {
        this.j = xtVar;
    }

    public void j(tl tlVar) {
        this.xt = tlVar;
    }

    public void j(final com.bytedance.msdk.api.r.j.xt xtVar) {
        if (xtVar != null) {
            this.cw = new com.bytedance.msdk.api.r.j.xt() { // from class: com.bytedance.msdk.xt.cw.1
                @Override // com.bytedance.msdk.api.r.j.xt
                public void j() {
                    com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.xt.cw.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            xtVar.j();
                        }
                    });
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void xt() {
                    com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.xt.cw.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            xtVar.xt();
                        }
                    });
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void j(final long j2, final long j3, final int i, final int i2, @Nullable final String str, @Nullable final String str2) {
                    com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.xt.cw.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            xtVar.j(j2, j3, i, i2, str, str2);
                        }
                    });
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void xt(final long j2, final long j3, @Nullable final String str, @Nullable final String str2) {
                    com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.xt.cw.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            xtVar.xt(j2, j3, str, str2);
                        }
                    });
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void j(final long j2, final long j3, @Nullable final String str, @Nullable final String str2) {
                    com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.xt.cw.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            xtVar.j(j2, j3, str, str2);
                        }
                    });
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void j(final long j2, @Nullable final String str, @Nullable final String str2) {
                    com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.xt.cw.1.6
                        @Override // java.lang.Runnable
                        public void run() {
                            xtVar.j(j2, str, str2);
                        }
                    });
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void j(@Nullable final String str, @Nullable final String str2) {
                    com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.xt.cw.1.7
                        @Override // java.lang.Runnable
                        public void run() {
                            xtVar.j(str, str2);
                        }
                    });
                }
            };
        }
    }

    public void j(com.bytedance.msdk.api.r.j.cw.j jVar) {
        this.m = jVar;
    }

    public void j(m mVar) {
        this.ae = mVar;
    }

    public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        this.fx = jVar;
    }

    public void j(j jVar) {
        this.wi = jVar;
    }

    public void xt(m mVar) {
        this.tl = mVar;
    }
}
