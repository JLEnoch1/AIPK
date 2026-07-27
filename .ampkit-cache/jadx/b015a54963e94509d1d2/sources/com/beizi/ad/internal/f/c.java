package com.beizi.ad.internal.f;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import com.beizi.ad.AdActivity;
import com.beizi.ad.internal.activity.BeiZiDownloadDialogActivity;
import com.beizi.ad.internal.h;
import com.beizi.ad.internal.h.e;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.h.q;
import com.beizi.ad.internal.h.x;
import com.beizi.ad.internal.i;
import com.beizi.ad.internal.j;
import com.beizi.ad.internal.k;
import com.beizi.ad.lance.ApkBean;
import com.beizi.ad.lance.a.l;
import com.beizi.ad.lance.a.m;
import com.beizi.ad.lance.a.r;
import com.beizi.ad.model.c;
import com.beizi.ad.model.f;
import com.beizi.ad.model.g;
import com.taobao.accs.common.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public class c {
    private boolean A;
    private c.e B;
    private c.i C;
    private String D;
    private String E;
    private String F;
    private f.EnumC0151f G;
    private int H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private c.b.C0148c O;
    private c.b.C0147b P;
    private int Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private String V;
    private String W;
    private String X;
    private String Y;
    private String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f6534a;
    private String aA;
    private String aB;
    private String aC;
    private String aD;
    private String aE;
    private c.k aF;
    private String aG;
    private String aH;
    private String aI;
    private com.beizi.ad.internal.e.a aJ;
    private boolean aK;
    private String aa;
    private String ab;
    private String ac;
    private c.b.a ad;
    private boolean ae;
    private boolean af;
    private int ag;
    private int ah;
    private c.b ai;
    private List<c.j> aj;
    private String ak;
    private String al;
    private List<Pair<j, String>> am;
    private String an;
    private String ao;
    private String ap;
    private String aq;
    private LinkedList<String> ar;
    private LinkedList<com.beizi.ad.internal.d.a> as;
    private HashMap<String, Object> at;
    private boolean au;
    private boolean av;
    private String aw;
    private String ax;
    private String ay;
    private int az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6536c;
    private String d;
    private String e;
    private f.a f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private int s;
    private int t;
    private boolean u;
    private int v;
    private a w;
    private a x;
    private boolean y;
    private String z;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static int f6541a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static int f6542b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f6543c;
        int d = 0;

        public int b() {
            return this.d;
        }

        public String a() {
            return this.f6543c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str) {
            this.f6543c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i) {
            this.d = i;
        }
    }

    public c(e eVar, k kVar) {
        this.g = 0;
        this.h = 1;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = false;
        this.n = true;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.v = 0;
        this.w = new a();
        this.x = new a();
        this.y = true;
        this.A = false;
        this.B = new c.e();
        this.H = 0;
        this.ag = -1;
        this.am = new LinkedList();
        this.ar = new LinkedList<>();
        this.as = new LinkedList<>();
        this.at = new HashMap<>();
        this.au = false;
        this.av = false;
        this.aK = true;
        this.f6534a = kVar;
        c(eVar.e());
        try {
            a(c.l.a(eVar.d().toByteArray()));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void ai() {
        if (this.ar.isEmpty()) {
            return;
        }
        final h hVarA = h.a();
        hVarA.c().post(new Runnable() { // from class: com.beizi.ad.internal.f.c.1
            @Override // java.lang.Runnable
            public void run() {
                int i;
                Iterator it = c.this.ar.iterator();
                while (it.hasNext()) {
                    try {
                        InputStream inputStreamOpenStream = new URL(hVarA.b().a((String) it.next())).openStream();
                        byte[] bArr = new byte[1024];
                        while (i > 0) {
                            int i2 = inputStreamOpenStream.read(bArr);
                            i = i2 != -1 ? i - i2 : 1024000;
                        }
                    } catch (IOException unused) {
                    }
                }
            }
        });
    }

    private boolean aj() {
        if (TextUtils.isEmpty(this.R) || TextUtils.isEmpty(this.W) || TextUtils.isEmpty(this.V) || TextUtils.isEmpty(this.Z) || TextUtils.isEmpty(this.ab)) {
            return false;
        }
        if (TextUtils.isEmpty(this.Y) && TextUtils.isEmpty(this.X)) {
            return false;
        }
        int i = this.Q;
        return i == 2 || i == 5;
    }

    private boolean ak() {
        int i = this.Q;
        return i == 2 ? !TextUtils.isEmpty(this.U) && this.U.startsWith("http") : i == 5 && !TextUtils.isEmpty(this.U) && this.U.contains("market://");
    }

    private boolean d(c.l lVar) {
        if (lVar.a() > 0) {
            for (c.m mVar : lVar.c()) {
                this.n = mVar.m();
                if (mVar.s() > 0) {
                    for (c.d dVar : mVar.r()) {
                        if (dVar.h() <= 0 || dVar.g().get(0) == null) {
                            if (dVar.d() > 0) {
                                for (c.a aVar : dVar.f()) {
                                    if (this.n) {
                                        for (int i = 0; i < aVar.d(); i++) {
                                            if (!o.a(aVar.c().get(i).a())) {
                                                this.ar.add(aVar.c().get(i).b());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (this.ar.isEmpty()) {
            return false;
        }
        this.au = true;
        return true;
    }

    private boolean e(c.l lVar) {
        if (lVar.a() > 0) {
            c.m mVar = lVar.c().get(0);
            this.d = mVar.a();
            this.e = mVar.b();
            this.f = mVar.c();
            this.g = mVar.d();
            this.h = mVar.e() == f.h.PORTRAIT ? 1 : 2;
            this.l = Integer.parseInt(mVar.f());
            this.k = Integer.parseInt(mVar.g());
            List<c.d> listR = mVar.r();
            if (listR != null && listR.size() > 0) {
                this.z = listR.get(0).i();
                this.D = listR.get(0).k();
                this.al = listR.get(0).b();
                this.H = listR.get(0).l();
                this.aG = listR.get(0).n();
                this.aH = listR.get(0).o();
                this.aI = listR.get(0).p();
            }
            this.C = mVar.t();
            this.m = mVar.o();
            this.n = mVar.m();
            this.o = mVar.q();
            this.p = mVar.n();
            this.q = mVar.i();
            this.r = mVar.k();
            this.s = mVar.l();
            this.t = mVar.j();
            this.u = mVar.p();
            if (this.m && this.l == 0 && this.k == 0) {
                this.l = 720;
                this.k = 1280;
            }
            if (mVar.s() > 0) {
                for (c.d dVar : mVar.r()) {
                    if (dVar.h() <= 0 || dVar.g().get(0) == null) {
                        this.ak = dVar.a();
                        if (dVar.d() >= 0) {
                            for (c.a aVar : dVar.f()) {
                                if (this.n) {
                                    for (int i = 0; i < aVar.d(); i++) {
                                        if (!o.a(aVar.c().get(i).a())) {
                                            this.ar.add(aVar.c().get(i).b());
                                        }
                                    }
                                }
                                if (aVar.a() == f.EnumC0151f.RENDER_JSON && aVar.d() > 0) {
                                    try {
                                        c.C0149c c0149cE = dVar.e();
                                        if (c0149cE != null) {
                                            if (c0149cE.a() != null) {
                                                this.w.a(c0149cE.a());
                                                this.w.a(a.f6541a);
                                            } else {
                                                this.w.a(c0149cE.b());
                                                this.w.a(a.f6542b);
                                            }
                                            if (c0149cE.c() != null) {
                                                this.x.a(c0149cE.c());
                                                this.x.a(a.f6541a);
                                            } else {
                                                this.x.a(c0149cE.d());
                                                this.x.a(a.f6542b);
                                            }
                                        }
                                        com.beizi.ad.internal.e.a aVarA = com.beizi.ad.internal.e.a.a(new JSONObject(aVar.b()));
                                        this.aJ = aVarA;
                                        aVarA.b(A());
                                        this.aJ.a(z());
                                        this.F = this.aJ.b();
                                        if (dVar.c() != null) {
                                            a(dVar.c());
                                            c.b bVarC = dVar.c();
                                            this.ao = bVarC.a();
                                            this.ap = bVarC.b();
                                            this.aq = bVarC.h();
                                            this.aJ.b(!o.a(this.ao) ? this.ao : this.aq);
                                            this.aJ.c(this.ap);
                                            this.aJ.a(dVar.c());
                                            c.j jVarI = bVarC.i();
                                            if (jVarI != null && !TextUtils.isEmpty(jVarI.a())) {
                                                this.aJ.d(jVarI.a());
                                            }
                                            if (jVarI != null && !TextUtils.isEmpty(jVarI.b())) {
                                                this.aJ.e(jVarI.b());
                                            }
                                            List<c.j> listL = bVarC.l();
                                            if (listL != null && listL.size() > 0) {
                                                for (int i2 = 0; i2 < listL.size(); i2++) {
                                                    String strB = listL.get(i2).b();
                                                    if (!TextUtils.isEmpty(strB)) {
                                                        this.aJ.e(strB);
                                                    }
                                                    String strA = listL.get(i2).a();
                                                    if (!TextUtils.isEmpty(strA)) {
                                                        this.aJ.d(strA);
                                                    }
                                                }
                                            }
                                        }
                                        c.e eVarJ = dVar.j();
                                        if (eVarJ != null) {
                                            this.B.a(eVarJ.a());
                                            this.B.a(eVarJ.b());
                                            this.B.b(eVarJ.c());
                                        }
                                    } catch (JSONException unused) {
                                    }
                                    if (this.aJ != null) {
                                        this.au = true;
                                        return true;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        if (this.am.isEmpty()) {
            return false;
        }
        this.au = true;
        return true;
    }

    private boolean f(c.l lVar) {
        if (lVar.a() > 0) {
            c.m mVar = lVar.c().get(0);
            List<c.d> listR = mVar.r();
            if (listR != null && listR.size() > 0) {
                c.d dVar = listR.get(0);
                if (dVar.c() != null) {
                    c.b bVarC = dVar.c();
                    a(bVarC);
                    this.ao = bVarC.a();
                    this.aq = bVarC.h();
                    c.j jVarI = bVarC.i();
                    if (jVarI != null && !TextUtils.isEmpty(jVarI.a())) {
                        this.f6535b = jVarI.a();
                    }
                    if (jVarI != null && !TextUtils.isEmpty(jVarI.b())) {
                        this.f6536c = jVarI.b();
                    }
                    if (jVarI != null && !TextUtils.isEmpty(jVarI.c())) {
                        this.an = jVarI.c();
                    }
                }
            }
            this.d = mVar.a();
            this.e = mVar.b();
            this.f = mVar.c();
            this.g = mVar.d();
            this.h = mVar.e() == f.h.PORTRAIT ? 1 : 2;
            this.k = Integer.parseInt(mVar.f());
            this.l = Integer.parseInt(mVar.g());
            List<c.d> listR2 = mVar.r();
            if (listR2 != null && listR2.size() > 0) {
                this.z = listR2.get(0).i();
                this.D = listR2.get(0).k();
                this.al = listR2.get(0).b();
                this.H = listR2.get(0).l();
                this.aG = listR2.get(0).n();
                this.aH = listR2.get(0).o();
                this.aI = listR2.get(0).p();
            }
            this.C = mVar.t();
            this.i = 0;
            this.j = 0;
            if (mVar.h() != null && x() == f.a.ADP_TABLE) {
                c.h hVarH = mVar.h();
                this.i = Integer.parseInt(hVarH.a());
                this.j = Integer.parseInt(hVarH.b());
            }
            if (mVar.s() > 0) {
                for (c.d dVar2 : mVar.r()) {
                    if (dVar2.h() > 0 && dVar2.g().get(0) != null) {
                        c.g gVar = dVar2.g().get(0);
                        this.as.add(new com.beizi.ad.internal.d.a(gVar.a(), gVar.c(), this.l, this.k, gVar.b(), ""));
                    }
                }
            }
        }
        if (this.as.isEmpty()) {
            return false;
        }
        this.au = true;
        return true;
    }

    private boolean g(c.l lVar) {
        if (lVar.a() > 0) {
            c.m mVar = lVar.c().get(0);
            this.d = mVar.a();
            this.e = mVar.b();
            this.f = mVar.c();
            this.g = mVar.d();
            this.h = mVar.e() == f.h.PORTRAIT ? 1 : 2;
            this.l = Integer.parseInt(mVar.f());
            this.k = Integer.parseInt(mVar.g());
            if (mVar.h() != null && (x() == f.a.ADP_TABLE || x() == f.a.ADP_CUSTOMER)) {
                c.h hVarH = mVar.h();
                this.i = Integer.parseInt(hVarH.a());
                this.j = Integer.parseInt(hVarH.b());
            } else if (!o.a(mVar.b()) && x() == f.a.ADP_IVIDEO) {
                a("REWARD_ITEM", mVar.b());
            }
            this.m = mVar.o();
            this.n = mVar.m();
            this.o = mVar.q();
            this.p = mVar.n();
            this.q = mVar.i();
            this.r = mVar.k();
            this.s = mVar.l();
            this.t = mVar.j();
            this.u = mVar.p();
            List<c.d> listR = mVar.r();
            if (listR != null && listR.size() > 0) {
                this.z = listR.get(0).i();
                this.D = listR.get(0).k();
                this.al = listR.get(0).b();
                this.H = listR.get(0).l();
                this.aG = listR.get(0).n();
                this.aH = listR.get(0).o();
                this.aI = listR.get(0).p();
            }
            this.C = mVar.t();
            if (this.m && this.l == 0 && this.k == 0) {
                this.l = 720;
                this.k = 1280;
            }
            if (mVar.s() > 0) {
                int i = 0;
                for (c.d dVar : mVar.r()) {
                    if (i == 0) {
                        this.al = dVar.b();
                        m.a("BeiZisAd", "mAdid = " + this.al);
                    }
                    if (dVar.h() <= 0 || dVar.g().get(0) == null) {
                        this.ak = dVar.a();
                        c.C0149c c0149cE = dVar.e();
                        if (c0149cE != null) {
                            if (c0149cE.a() != null) {
                                this.w.a(c0149cE.a());
                                this.w.a(a.f6541a);
                            } else {
                                this.w.a(c0149cE.b());
                                this.w.a(a.f6542b);
                            }
                            if (c0149cE.c() != null) {
                                this.x.a(c0149cE.c());
                                this.x.a(a.f6541a);
                            } else {
                                this.x.a(c0149cE.d());
                                this.x.a(a.f6542b);
                            }
                        }
                        if (dVar.d() > 0) {
                            for (c.a aVar : dVar.f()) {
                                if (this.n) {
                                    for (int i2 = 0; i2 < aVar.d(); i2++) {
                                        if (!o.a(aVar.c().get(i2).a())) {
                                            this.ar.add(aVar.c().get(i2).b());
                                        }
                                    }
                                }
                                a(aVar.b());
                                this.G = aVar.a();
                                if (aVar.d() > 0) {
                                    this.F = aVar.c().get(0).b();
                                }
                            }
                        }
                        if (dVar.c() != null) {
                            c.b bVarC = dVar.c();
                            a(bVarC);
                            this.ao = bVarC.a();
                            this.aq = bVarC.h();
                            if (this.f6534a == k.REWARDEDVIDEO) {
                                this.ap = bVarC.b();
                            } else {
                                this.ap = Uri.decode(bVarC.b());
                            }
                            c.j jVarI = bVarC.i();
                            if (jVarI != null && !TextUtils.isEmpty(jVarI.a())) {
                                this.f6535b = jVarI.a();
                            }
                            if (jVarI != null && !TextUtils.isEmpty(jVarI.b())) {
                                this.f6536c = jVarI.b();
                            }
                            if (jVarI != null && !TextUtils.isEmpty(jVarI.c())) {
                                this.an = jVarI.c();
                            }
                        }
                        c.e eVarJ = dVar.j();
                        if (eVarJ != null) {
                            this.B.a(eVarJ.a());
                            this.B.a(eVarJ.b());
                            this.B.b(eVarJ.c());
                        }
                    }
                    i++;
                    if (!TextUtils.isEmpty(this.F)) {
                        break;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(this.F)) {
            return false;
        }
        this.au = true;
        return true;
    }

    public a A() {
        return this.x;
    }

    public String B() {
        return this.R;
    }

    public String C() {
        return this.V;
    }

    public String D() {
        return this.W;
    }

    public String E() {
        return this.X;
    }

    public String F() {
        return this.Y;
    }

    public String G() {
        return this.Z;
    }

    public String H() {
        return this.ab;
    }

    public int I() {
        return this.Q;
    }

    public String J() {
        return this.aw;
    }

    public String K() {
        return this.ax;
    }

    public String L() {
        return this.aA;
    }

    public String M() {
        return this.ay;
    }

    public boolean N() {
        return !TextUtils.isEmpty(this.ay);
    }

    public String O() {
        return this.aC;
    }

    public boolean P() {
        return TextUtils.isEmpty(this.ap) && aj() && ak();
    }

    public Map Q() {
        if (this.B == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("forceUnreal", Boolean.valueOf(this.B.a()));
        if (this.B.b() > 0.0d) {
            map.put("maxAcc", Double.valueOf(this.B.b()));
        }
        if (this.B.c() > 0.0d) {
            map.put("angle", Double.valueOf(this.B.c()));
        }
        return map;
    }

    public String R() {
        try {
            JSONObject jSONObject = new JSONObject();
            c.i iVar = this.C;
            if (iVar != null) {
                jSONObject.put("raiseSortPrice", iVar.a());
                jSONObject.put("effectRate", this.C.b());
                jSONObject.put("auctionType", this.C.c());
                jSONObject.put("isLastLook", this.C.d());
                jSONObject.put("winPriceMin", this.C.e());
                jSONObject.put("winPriceMax", this.C.f());
                jSONObject.put("customData", this.C.g());
            } else {
                jSONObject.put("raiseSortPrice", -1);
                jSONObject.put("effectRate", -1);
                jSONObject.put("auctionType", -1);
                jSONObject.put("isLastLook", -1);
                jSONObject.put("winPriceMin", "");
                jSONObject.put("winPriceMax", "");
                jSONObject.put("customData", "");
            }
            try {
                if (!TextUtils.isEmpty(this.D)) {
                    jSONObject.put("secondPrice", Integer.parseInt(this.D));
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return com.beizi.ad.lance.a.a.a(l.a(), com.beizi.ad.internal.h.c.a(jSONObject.toString()));
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public String S() {
        return this.F;
    }

    public f.EnumC0151f T() {
        return this.G;
    }

    public String U() {
        return this.aD;
    }

    public int V() {
        return this.H;
    }

    public String W() {
        return this.aE;
    }

    public String X() {
        return this.aB;
    }

    public int Y() {
        return this.az;
    }

    public c.k Z() {
        return this.aF;
    }

    public void a(boolean z) {
    }

    public String aa() {
        return this.aG;
    }

    public String ab() {
        return this.ap;
    }

    public String ac() {
        return this.ao;
    }

    public String ad() {
        return this.U;
    }

    public String ae() {
        c.b bVar = this.ai;
        if (bVar == null) {
            return null;
        }
        return bVar.u();
    }

    public String af() {
        c.b bVar = this.ai;
        if (bVar == null) {
            return null;
        }
        return bVar.v();
    }

    public String ag() {
        return this.aH;
    }

    public String ah() {
        return this.aI;
    }

    public void b(Map map) {
    }

    public boolean h() {
        return this.au;
    }

    boolean i() {
        return this.av;
    }

    public HashMap<String, Object> j() {
        return this.at;
    }

    public boolean k() {
        return this.m;
    }

    public boolean l() {
        return this.o;
    }

    public boolean m() {
        return this.p;
    }

    public boolean n() {
        return this.q;
    }

    public boolean o() {
        return this.r;
    }

    public boolean p() {
        return this.u;
    }

    public String q() {
        return this.ak;
    }

    public int r() {
        return this.s;
    }

    public int s() {
        return this.t;
    }

    public int t() {
        return this.j;
    }

    public int u() {
        return this.i;
    }

    public int v() {
        return this.h;
    }

    public int w() {
        return this.g;
    }

    public f.a x() {
        return this.f;
    }

    public void y() {
        List<c.j> listL;
        c.b bVar = this.ai;
        if (bVar == null || (listL = bVar.l()) == null) {
            return;
        }
        for (int i = 0; i < listL.size(); i++) {
            q.c(listL.get(i));
        }
    }

    public a z() {
        return this.w;
    }

    private void c(Map<String, List<String>> map) {
        if (map != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        TextUtils.isEmpty(it.next());
                    }
                }
            }
        }
    }

    private boolean h(c.l lVar) {
        if (lVar.a() > 0) {
            c.m mVar = lVar.c().get(0);
            this.d = mVar.a();
            this.e = mVar.b();
            this.f = mVar.c();
            this.g = mVar.d();
            this.h = mVar.e() == f.h.PORTRAIT ? 1 : 2;
            this.l = Integer.parseInt(mVar.f());
            this.k = Integer.parseInt(mVar.g());
            if (mVar.h() != null && (x() == f.a.ADP_TABLE || x() == f.a.ADP_CUSTOMER)) {
                c.h hVarH = mVar.h();
                this.i = Integer.parseInt(hVarH.a());
                this.j = Integer.parseInt(hVarH.b());
            } else if (!o.a(mVar.b()) && x() == f.a.ADP_IVIDEO) {
                a("REWARD_ITEM", mVar.b());
            }
            this.m = mVar.o();
            this.n = mVar.m();
            this.o = mVar.q();
            this.p = mVar.n();
            this.q = mVar.i();
            this.r = mVar.k();
            this.s = mVar.l();
            this.t = mVar.j();
            this.u = mVar.p();
            List<c.d> listR = mVar.r();
            if (listR != null && listR.size() > 0) {
                this.z = listR.get(0).i();
                this.D = listR.get(0).k();
                this.al = listR.get(0).b();
                this.H = listR.get(0).l();
                this.aG = listR.get(0).n();
                this.aH = listR.get(0).o();
                this.aI = listR.get(0).p();
            }
            this.C = mVar.t();
            if (this.m && this.l == 0 && this.k == 0) {
                this.l = 720;
                this.k = 1280;
            }
            if (mVar.s() > 0) {
                int i = 0;
                for (c.d dVar : mVar.r()) {
                    if (i == 0) {
                        this.al = dVar.b();
                        m.a("BeiZisAd", "mAdid = " + this.al);
                    }
                    if (dVar.h() <= 0 || dVar.g().get(0) == null) {
                        this.ak = dVar.a();
                        c.C0149c c0149cE = dVar.e();
                        if (c0149cE != null) {
                            if (c0149cE.a() != null) {
                                this.w.a(c0149cE.a());
                                this.w.a(a.f6541a);
                            } else {
                                this.w.a(c0149cE.b());
                                this.w.a(a.f6542b);
                            }
                            if (c0149cE.c() != null) {
                                this.x.a(c0149cE.c());
                                this.x.a(a.f6541a);
                            } else {
                                this.x.a(c0149cE.d());
                                this.x.a(a.f6542b);
                            }
                        }
                        if (dVar.d() > 0) {
                            for (c.a aVar : dVar.f()) {
                                if (this.n) {
                                    for (int i2 = 0; i2 < aVar.d(); i2++) {
                                        if (!o.a(aVar.c().get(i2).a())) {
                                            this.ar.add(aVar.c().get(i2).b());
                                        }
                                    }
                                }
                                b(aVar.b());
                            }
                        }
                        if (dVar.c() != null) {
                            c.b bVarC = dVar.c();
                            a(bVarC);
                            this.ao = bVarC.a();
                            this.aq = bVarC.h();
                            if (this.f6534a == k.REWARDEDVIDEO) {
                                this.ap = bVarC.b();
                            } else {
                                this.ap = Uri.decode(bVarC.b());
                            }
                            c.j jVarI = bVarC.i();
                            if (jVarI != null && !TextUtils.isEmpty(jVarI.a())) {
                                this.f6535b = jVarI.a();
                            }
                            if (jVarI != null && !TextUtils.isEmpty(jVarI.b())) {
                                this.f6536c = jVarI.b();
                            }
                            if (jVarI != null && !TextUtils.isEmpty(jVarI.c())) {
                                this.an = jVarI.c();
                            }
                        }
                        c.e eVarJ = dVar.j();
                        if (eVarJ != null) {
                            this.B.a(eVarJ.a());
                            this.B.a(eVarJ.b());
                            this.B.b(eVarJ.c());
                        }
                        this.aF = dVar.m();
                    }
                    i++;
                    if (!this.am.isEmpty()) {
                        break;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(this.ay)) {
            return false;
        }
        this.au = true;
        return true;
    }

    public void b(boolean z) {
        this.A = z;
    }

    private void a(c.b bVar) {
        this.ai = bVar;
        this.aj = bVar.l();
        this.O = bVar.k();
        this.P = bVar.j();
        this.Q = bVar.c();
        this.R = bVar.d();
        this.S = bVar.e();
        this.T = bVar.f();
        this.U = bVar.g();
        if (TextUtils.isEmpty(this.S)) {
            this.S = "lance";
        }
        if (TextUtils.isEmpty(this.R)) {
            this.R = "BeiZi";
        }
        if (TextUtils.isEmpty(this.T)) {
            this.T = "Ad Download";
        }
        this.V = bVar.m();
        this.W = bVar.n();
        this.X = bVar.o();
        this.Y = bVar.p();
        this.Z = bVar.q();
        this.aa = bVar.r();
        this.ab = bVar.s();
        c.b.a aVarT = bVar.t();
        this.ad = aVarT;
        if (aVarT != null) {
            if (aVarT.a() == 1) {
                this.ae = true;
            }
            if (this.ad.b() == 1) {
                this.af = true;
            }
            this.ah = this.ad.c();
        }
    }

    private boolean b(c.l lVar) {
        return lVar.b() == 0;
    }

    public List<Pair<j, String>> b() {
        return this.am;
    }

    private void b(final Context context) {
        if (context == null) {
            return;
        }
        h.a().a(new com.beizi.ad.internal.b() { // from class: com.beizi.ad.internal.f.c.2
            @Override // com.beizi.ad.internal.b
            public void a() {
                try {
                    if (c.this.P != null) {
                        com.beizi.ad.internal.h.l.a(c.this.P.f());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.beizi.ad.internal.b
            public void b() {
                try {
                    m.a("BeiZisAd", "onFailReport");
                    if (c.this.aK) {
                        if (c.this.P != null) {
                            com.beizi.ad.internal.h.l.a(c.this.P.j());
                        }
                        c.this.c(context);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        Uri uri = Uri.parse(this.ap);
        if (uri.getScheme() != null && uri.getScheme().equals("bzopen") && !TextUtils.isEmpty(uri.getHost()) && uri.getPathSegments().size() > 0) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.MAIN");
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.LAUNCHER");
            String queryParameter = uri.getQueryParameter(Constants.KEY_FLAGS);
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    if (!queryParameter.startsWith("0x") && !queryParameter.startsWith("0X")) {
                        intent.setFlags(Integer.parseInt(queryParameter));
                    } else {
                        intent.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            intent.setComponent(new ComponentName(uri.getHost(), uri.getPathSegments().get(0)));
            String queryParameter2 = uri.getQueryParameter("rect");
            if (!TextUtils.isEmpty(queryParameter2)) {
                try {
                    String[] strArrSplit = queryParameter2.split(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
                    if (strArrSplit.length == 4) {
                        Rect rect = new Rect();
                        rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                        intent.setSourceBounds(rect);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            context.startActivity(intent);
            return;
        }
        if (this.ap.startsWith("hwpps://landingpage")) {
            Intent intent2 = new Intent();
            intent2.setData(uri);
            intent2.addFlags(268435456);
            context.startActivity(intent2);
            return;
        }
        if (this.ap.startsWith("intent")) {
            Intent uri2 = null;
            try {
                uri2 = Intent.parseUri(this.ap, 1);
                uri2.addFlags(268435456);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            context.startActivity(uri2);
            return;
        }
        Intent intent3 = new Intent("android.intent.action.VIEW", uri);
        intent3.addFlags(805339136);
        context.startActivity(intent3);
    }

    private boolean c(c.l lVar) {
        if (lVar.a() > 0) {
            c.m mVar = lVar.c().get(0);
            this.d = mVar.a();
            this.e = mVar.b();
            this.f = mVar.c();
            this.g = mVar.d();
            this.h = mVar.e() == f.h.PORTRAIT ? 1 : 2;
            this.l = Integer.parseInt(mVar.f());
            this.k = Integer.parseInt(mVar.g());
            if (mVar.h() != null && (x() == f.a.ADP_TABLE || x() == f.a.ADP_CUSTOMER)) {
                c.h hVarH = mVar.h();
                this.i = Integer.parseInt(hVarH.a());
                this.j = Integer.parseInt(hVarH.b());
            } else if (!o.a(mVar.b()) && x() == f.a.ADP_IVIDEO) {
                a("REWARD_ITEM", mVar.b());
            }
            this.m = mVar.o();
            this.n = mVar.m();
            this.o = mVar.q();
            this.p = mVar.n();
            this.q = mVar.i();
            this.r = mVar.k();
            this.s = mVar.l();
            this.t = mVar.j();
            this.u = mVar.p();
            List<c.d> listR = mVar.r();
            if (listR != null && listR.size() > 0) {
                this.z = listR.get(0).i();
                this.D = listR.get(0).k();
                this.al = listR.get(0).b();
                this.H = listR.get(0).l();
                this.aG = listR.get(0).n();
                this.aH = listR.get(0).o();
                this.aI = listR.get(0).p();
            }
            this.C = mVar.t();
            if (this.m && this.l == 0 && this.k == 0) {
                this.l = 720;
                this.k = 1280;
            }
            if (mVar.s() > 0) {
                int i = 0;
                for (c.d dVar : mVar.r()) {
                    if (i == 0) {
                        this.al = dVar.b();
                        m.a("BeiZisAd", "mAdid = " + this.al);
                    }
                    if (dVar.h() <= 0 || dVar.g().get(0) == null) {
                        this.ak = dVar.a();
                        c.C0149c c0149cE = dVar.e();
                        if (c0149cE != null) {
                            if (c0149cE.a() != null) {
                                this.w.a(c0149cE.a());
                                this.w.a(a.f6541a);
                            } else {
                                this.w.a(c0149cE.b());
                                this.w.a(a.f6542b);
                            }
                            if (c0149cE.c() != null) {
                                this.x.a(c0149cE.c());
                                this.x.a(a.f6541a);
                            } else {
                                this.x.a(c0149cE.d());
                                this.x.a(a.f6542b);
                            }
                        }
                        if (dVar.d() > 0) {
                            for (c.a aVar : dVar.f()) {
                                if (this.n) {
                                    for (int i2 = 0; i2 < aVar.d(); i2++) {
                                        if (!o.a(aVar.c().get(i2).a())) {
                                            this.ar.add(aVar.c().get(i2).b());
                                        }
                                    }
                                }
                                a(aVar.b());
                                b(aVar);
                                if ((aVar.a() == f.EnumC0151f.RENDER_VIDEO || aVar.a() == f.EnumC0151f.RENDER_VAST_VIDEO) && aVar.d() > 0) {
                                    this.am.add(Pair.create(j.VIDEO, aVar.c().get(0).b()));
                                } else {
                                    String strA = a(aVar);
                                    this.am.add(Pair.create(j.HTML, strA));
                                    if (strA.contains("mraid.js")) {
                                        a("MRAID", Boolean.TRUE);
                                    }
                                }
                            }
                        }
                        if (dVar.c() != null) {
                            c.b bVarC = dVar.c();
                            a(bVarC);
                            this.ao = bVarC.a();
                            this.aq = bVarC.h();
                            if (this.f6534a == k.REWARDEDVIDEO) {
                                this.ap = bVarC.b();
                            } else {
                                this.ap = Uri.decode(bVarC.b());
                            }
                            c.j jVarI = bVarC.i();
                            if (jVarI != null && !TextUtils.isEmpty(jVarI.a())) {
                                this.f6535b = jVarI.a();
                            }
                            if (jVarI != null && !TextUtils.isEmpty(jVarI.b())) {
                                this.f6536c = jVarI.b();
                            }
                            if (jVarI != null && !TextUtils.isEmpty(jVarI.c())) {
                                this.an = jVarI.c();
                            }
                        }
                        c.e eVarJ = dVar.j();
                        if (eVarJ != null) {
                            this.B.a(eVarJ.a());
                            this.B.a(eVarJ.b());
                            this.B.b(eVarJ.c());
                        }
                    }
                    i++;
                    if (!this.am.isEmpty()) {
                        break;
                    }
                }
            }
        }
        if (this.am.isEmpty()) {
            return false;
        }
        this.au = true;
        return true;
    }

    public int d() {
        return this.l;
    }

    private boolean d(Context context) {
        c.b bVar = this.ai;
        if (bVar == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (bVar.y() == 0) {
            return false;
        }
        String strU = this.ai.u();
        String strV = this.ai.v();
        String strW = this.ai.w();
        if (!TextUtils.isEmpty(strU) && !TextUtils.isEmpty(strV)) {
            return r.a(context, strU, strV, strW);
        }
        String strX = this.ai.x();
        if (!TextUtils.isEmpty(strX)) {
            return r.a(context, strX);
        }
        return false;
    }

    public void d(View view, String str) {
        c.b bVar;
        List<c.j> listL;
        String strH;
        if (this.L || (bVar = this.ai) == null || (listL = bVar.l()) == null) {
            return;
        }
        this.L = true;
        for (int i = 0; i < listL.size(); i++) {
            c.j jVar = listL.get(i);
            if (jVar != null && !TextUtils.isEmpty(jVar.h()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strH = jVar.h().replace("__REQUESTUUID__", str);
                } else {
                    strH = jVar.h();
                }
                if (this.I) {
                    strH = strH.replace(g.f7077b, "1");
                }
                new i(o.a(0, view, strH)).executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
            }
        }
    }

    private void a(c.l lVar) {
        if (b(lVar)) {
            k kVar = this.f6534a;
            if (kVar == k.PREFETCH) {
                if (d(lVar)) {
                    return;
                }
            } else if (kVar == k.NEW_SPLASH) {
                if (g(lVar)) {
                    return;
                }
            } else if (kVar == k.REWARDEDVIDEO) {
                if (h(lVar)) {
                    return;
                }
            } else if (kVar != k.NATIVE) {
                if (c(lVar)) {
                    return;
                }
            } else if (e(lVar)) {
                return;
            }
            f(lVar);
        }
    }

    public c(String str, Map<String, List<String>> map, k kVar) {
        this.g = 0;
        this.h = 1;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = false;
        this.n = true;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.v = 0;
        this.w = new a();
        this.x = new a();
        this.y = true;
        this.A = false;
        this.B = new c.e();
        this.H = 0;
        this.ag = -1;
        this.am = new LinkedList();
        this.ar = new LinkedList<>();
        this.as = new LinkedList<>();
        this.at = new HashMap<>();
        this.au = false;
        this.av = false;
        this.aK = true;
        if (str == null) {
            return;
        }
        this.f6534a = kVar;
        this.aE = str;
        try {
            a(c.l.c(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
        ai();
    }

    public void d(boolean z) {
        try {
            this.aK = z;
            com.beizi.ad.internal.e.a aVar = this.aJ;
            if (aVar != null) {
                aVar.d(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String a(c.a aVar) {
        if (aVar.a() != f.EnumC0151f.RENDER_H5 && aVar.a() != f.EnumC0151f.RENDER_PIC) {
            return "";
        }
        if (aVar.a() == f.EnumC0151f.RENDER_PIC && aVar.d() > 0) {
            return "<!DOCTYPE html>\n<html lang=\"en\" style=\"width: 100%; height: 100%;\">\n<head>\n    <meta charset=\"UTF-8\">\n    <meta name=\"viewport\" id=\"viewport\" content=\"width=device-width, height=device-height, initial-scale=1\">\n    <title>Document</title>\n</head>\n<body style=\"width: 100%; height: 100%; padding: 0; margin: 0;\">\n<img style=\"width: 100%; height: 100%\" src=\"__IMAGE_SRC_PATH__\" alt=\"\"/>\n</body>\n</html><!DOCTYPE html>".replace("__IMAGE_SRC_PATH__", aVar.c().get(0).b());
        }
        Matcher matcher = Pattern.compile("\\{(\\d+)\\.value\\}").matcher(aVar.b());
        HashMap map = new HashMap();
        for (int i = 0; i < aVar.d(); i++) {
            map.put(Integer.valueOf(i), aVar.c().get(i).b());
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            Integer numValueOf = Integer.valueOf(Integer.parseInt(matcher.group(1)));
            if (map.get(numValueOf) != null) {
                matcher.appendReplacement(stringBuffer, (String) map.get(numValueOf));
            } else {
                matcher.appendReplacement(stringBuffer, "");
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private void b(c.a aVar) {
        List<c.f> listC;
        c.f fVar;
        if (aVar == null) {
            return;
        }
        try {
            if (aVar.a() != f.EnumC0151f.RENDER_PIC || (listC = aVar.c()) == null || listC.size() == 0 || (fVar = listC.get(0)) == null) {
                return;
            }
            this.aD = fVar.b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String f() {
        return this.al;
    }

    public void f(View view, String str) {
        c.b bVar;
        List<c.j> listL;
        String strF;
        if (this.N || (bVar = this.ai) == null || (listL = bVar.l()) == null) {
            return;
        }
        this.N = true;
        for (int i = 0; i < listL.size(); i++) {
            c.j jVar = listL.get(i);
            if (jVar != null && !TextUtils.isEmpty(jVar.f()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strF = jVar.f().replace("__REQUESTUUID__", str);
                } else {
                    strF = jVar.f();
                }
                if (this.I) {
                    strF = strF.replace(g.f7077b, "1");
                }
                new i(o.a(0, view, strF)).executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
            }
        }
    }

    private void b(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("{")) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("title")) {
                    this.aw = com.beizi.ad.internal.h.k.c(jSONObject, "title");
                }
                if (jSONObject.has(IBaseDBOperator.ORDER_BY_DESC)) {
                    this.ax = com.beizi.ad.internal.h.k.c(jSONObject, IBaseDBOperator.ORDER_BY_DESC);
                }
                if (jSONObject.has("appIcon")) {
                    this.aC = com.beizi.ad.internal.h.k.c(jSONObject, "appIcon");
                }
                if (jSONObject.has("lauchImageUrl")) {
                    this.aB = com.beizi.ad.internal.h.k.c(jSONObject, "lauchImageUrl");
                }
                if (jSONObject.has("videoUrl")) {
                    this.ay = com.beizi.ad.internal.h.k.c(jSONObject, "videoUrl");
                }
                if (jSONObject.has("videoTime")) {
                    this.az = com.beizi.ad.internal.h.k.d(jSONObject, "videoTime");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public com.beizi.ad.i a() {
        return this.aJ;
    }

    public void a(String str, Object obj) {
        this.at.put(str, obj);
    }

    public void a(int i) {
        this.h = i;
    }

    public void a(View view, String str) {
        List<c.j> listL;
        String strA;
        int i = this.v;
        if (i <= 0) {
            this.v = i + 1;
            if (!o.a(this.f6535b)) {
                if (!TextUtils.isEmpty(this.E)) {
                    this.f6535b = this.f6536c.replace(g.f7076a, this.E);
                }
                if (this.I) {
                    this.f6535b = this.f6536c.replace(g.f7077b, "1");
                }
                this.f6535b = q.a(this.f6535b, "", "", "", "", "", "", "");
                new i(this.f6535b).execute(new Void[0]);
                this.f6535b = "";
            }
            c.b bVar = this.ai;
            if (bVar == null || (listL = bVar.l()) == null) {
                return;
            }
            for (int i2 = 0; i2 < listL.size(); i2++) {
                c.j jVar = listL.get(i2);
                if (jVar != null && !TextUtils.isEmpty(jVar.a()) && view != null) {
                    if (!TextUtils.isEmpty(str)) {
                        strA = jVar.a().replace("__REQUESTUUID__", str);
                    } else {
                        strA = jVar.a();
                    }
                    if (!TextUtils.isEmpty(this.E)) {
                        strA = strA.replace(g.f7076a, this.E);
                    }
                    if (this.I) {
                        strA = strA.replace(g.f7077b, "1");
                    }
                    new i(o.a(0, view, strA)).executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
                }
            }
        }
    }

    public void b(View view, String str) {
        c.b bVar;
        List<c.j> listL;
        String strD;
        if (this.J || (bVar = this.ai) == null || (listL = bVar.l()) == null) {
            return;
        }
        this.J = true;
        for (int i = 0; i < listL.size(); i++) {
            c.j jVar = listL.get(i);
            if (jVar != null && !TextUtils.isEmpty(jVar.d()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strD = jVar.d().replace("__REQUESTUUID__", str);
                } else {
                    strD = jVar.d();
                }
                if (this.I) {
                    strD = strD.replace(g.f7077b, "1");
                }
                new i(o.a(0, view, strD)).executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
            }
        }
    }

    public c(boolean z) {
        this.g = 0;
        this.h = 1;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = false;
        this.n = true;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.v = 0;
        this.w = new a();
        this.x = new a();
        this.y = true;
        this.A = false;
        this.B = new c.e();
        this.H = 0;
        this.ag = -1;
        this.am = new LinkedList();
        this.ar = new LinkedList<>();
        this.as = new LinkedList<>();
        this.at = new HashMap<>();
        this.au = false;
        this.aK = true;
        this.av = z;
    }

    public void a(View view, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        View rootView;
        String strA;
        m.a("BeiZisAd", "handleClick========" + z);
        Context context = null;
        if (!z) {
            if (!o.a(this.f6536c)) {
                String strA2 = q.a(this.f6536c, str, str2, str3, str4, str5, str6, "");
                this.f6536c = strA2;
                if (this.I) {
                    this.f6536c = strA2.replace(g.f7077b, "1");
                }
                new i(this.f6536c).execute(new Void[0]);
                this.f6536c = "";
            }
            if (this.ai != null && this.aj != null) {
                for (int i = 0; i < this.aj.size(); i++) {
                    c.j jVar = this.aj.get(i);
                    if (jVar != null && !TextUtils.isEmpty(jVar.b())) {
                        if (!TextUtils.isEmpty(str7)) {
                            strA = q.a(jVar.b(), str, str2, str3, str4, str5, str6, "").replace("__REQUESTUUID__", str7);
                        } else {
                            strA = q.a(jVar.b(), str, str2, str3, str4, str5, str6, "");
                        }
                        if (this.I) {
                            strA = strA.replace(g.f7077b, "1");
                        }
                        new i(o.a(view, strA)).executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
                    }
                }
                this.aj = null;
            }
        }
        m.a("BeiZisAd", "mDeepLinkUrl:" + this.ap + ",appDownloadURL = " + this.U + ",mLandingPageUrl = " + this.ao);
        if (view != null) {
            try {
                context = view.getContext();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (!(context instanceof Activity) && view != null && view.getRootView() != null && (rootView = view.getRootView()) != null) {
            context = rootView.getContext();
        }
        if (context == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.ap)) {
            try {
                if (!com.beizi.ad.lance.a.k.a(context, this.ap) && !com.beizi.ad.lance.a.h.a(context, this.S) && !this.ap.startsWith("hwpps://landingpage") && !this.ap.startsWith("intent") && !this.ap.startsWith("hap://")) {
                    c.b.C0147b c0147b = this.P;
                    if (c0147b != null) {
                        com.beizi.ad.internal.h.l.a(c0147b.i());
                    }
                    a(context);
                    return;
                }
                c.b.C0147b c0147b2 = this.P;
                if (c0147b2 != null) {
                    com.beizi.ad.internal.h.l.a(c0147b2.h());
                }
                b(context);
                c.b.C0147b c0147b3 = this.P;
                if (c0147b3 != null) {
                    com.beizi.ad.internal.h.l.a(c0147b3.e());
                    return;
                }
                return;
            } catch (Exception unused) {
                c.b.C0147b c0147b4 = this.P;
                if (c0147b4 != null) {
                    com.beizi.ad.internal.h.l.a(c0147b4.g());
                }
                a(context);
                return;
            }
        }
        a(context);
    }

    public LinkedList<com.beizi.ad.internal.d.a> g() {
        return this.as;
    }

    public String e() {
        return this.z;
    }

    public void e(View view, String str) {
        c.b bVar;
        List<c.j> listL;
        String strI;
        if (this.M || (bVar = this.ai) == null || (listL = bVar.l()) == null) {
            return;
        }
        this.M = true;
        for (int i = 0; i < listL.size(); i++) {
            c.j jVar = listL.get(i);
            if (jVar != null && !TextUtils.isEmpty(jVar.i()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strI = jVar.i().replace("__REQUESTUUID__", str);
                } else {
                    strI = jVar.i();
                }
                if (this.I) {
                    strI = strI.replace(g.f7077b, "1");
                }
                new i(o.a(0, view, strI)).executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
            }
        }
    }

    public int c() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Context context) {
        if (context == null || d(context) || TextUtils.isEmpty(this.ao) || !this.ao.startsWith("http")) {
            return;
        }
        try {
            if (this.y) {
                Class clsA = AdActivity.a();
                try {
                    WebView webView = new WebView(new MutableContextWrapper(context));
                    x.a(webView);
                    webView.loadUrl(this.ao, com.beizi.ad.lance.a.j.a());
                    com.beizi.ad.internal.activity.a.f6404a.add(webView);
                    Intent intent = new Intent(h.a().e(), (Class<?>) clsA);
                    intent.setFlags(268435456);
                    intent.putExtra("ACTIVITY_TYPE", "DOWNLOADBROWSER");
                    intent.putExtra("ACTIVITY_CAN_JUMP", this.ae);
                    intent.putExtra("ACTIVITY_CAN_DOWNLOAD", aj());
                    if (!TextUtils.isEmpty(this.ap)) {
                        intent.putExtra("deeplinkUrl", this.ap);
                        intent.putExtra("webDeepLink", this.ah);
                    }
                    context.startActivity(intent);
                    return;
                } catch (ActivityNotFoundException unused) {
                    com.beizi.ad.internal.activity.a.f6404a.remove();
                    return;
                }
            }
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(Uri.decode(this.ao)));
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        } catch (Exception unused2) {
        }
    }

    public void c(boolean z) {
        this.I = z;
    }

    public void c(View view, String str) {
        c.b bVar;
        List<c.j> listL;
        String strG;
        if (this.K || (bVar = this.ai) == null || (listL = bVar.l()) == null) {
            return;
        }
        this.K = true;
        for (int i = 0; i < listL.size(); i++) {
            c.j jVar = listL.get(i);
            if (jVar != null && !TextUtils.isEmpty(jVar.g()) && view != null) {
                if (!TextUtils.isEmpty(str)) {
                    strG = jVar.g().replace("__REQUESTUUID__", str);
                } else {
                    strG = jVar.g();
                }
                if (this.I) {
                    strG = strG.replace(g.f7077b, "1");
                }
                new i(o.a(0, view, strG)).executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
            }
        }
    }

    private void a(Context context) {
        try {
            if (aj() && ak()) {
                int i = this.Q;
                if (i == 2) {
                    if (com.beizi.ad.lance.a.h.a(context, this.S)) {
                        com.beizi.ad.lance.a.h.b(context, this.S);
                        c.b.C0147b c0147b = this.P;
                        if (c0147b != null) {
                            com.beizi.ad.internal.h.l.a(c0147b.a());
                            return;
                        }
                        return;
                    }
                    a(context, 1);
                    return;
                }
                if (i == 5) {
                    if (com.beizi.ad.lance.a.k.a(context, this.U)) {
                        if (!this.af && this.ag != 0) {
                            a(context, 2);
                            return;
                        }
                        a(this.U, context);
                        c.b.C0147b c0147b2 = this.P;
                        if (c0147b2 != null) {
                            com.beizi.ad.internal.h.l.a(c0147b2.a());
                            return;
                        }
                        return;
                    }
                    c(context);
                    return;
                }
                return;
            }
            c(context);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(Context context, int i) {
        try {
            File fileA = com.beizi.ad.lance.a.h.a(context);
            String absolutePath = fileA != null ? fileA.getAbsolutePath() : "";
            ApkBean apkBean = new ApkBean(this.U, this.S + ".apk", this.S, absolutePath, this.R, this.T, context.getPackageName() + ".fileprovider", this.P, this.V, this.W, this.X, this.Y, this.Z, this.aa, this.ab);
            apkBean.setFileMD5(this.ac);
            Bundle bundle = new Bundle();
            bundle.putSerializable("apkBean", apkBean);
            bundle.putInt("type", i);
            bundle.putBoolean("isCanJump", this.ae);
            bundle.putBoolean("isDownload", aj());
            if (i == 2) {
                c.b.C0147b c0147b = this.P;
                if (c0147b != null) {
                    bundle.putStringArrayList("openList", (ArrayList) c0147b.a());
                }
                bundle.putString("landingPageUrl", this.ao);
            }
            if (!TextUtils.isEmpty(this.ap)) {
                bundle.putString("deeplinkUrl", this.ap);
                bundle.putInt("webDeepLink", this.ah);
            }
            Intent intent = new Intent(context, (Class<?>) BeiZiDownloadDialogActivity.class);
            intent.putExtra("data", bundle);
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(String str, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
        }
    }

    public void a(View view, com.beizi.ad.model.d dVar, String str, String str2, boolean z, String str3, int i) {
        String strA;
        m.a("BeiZisAd", "handleClick========" + z);
        this.ag = i;
        Context context = null;
        if (!z) {
            if (!o.a(this.f6536c)) {
                this.f6536c = q.a(this.f6536c, dVar, str, str2, "", i);
                new i(this.f6536c).execute(new Void[0]);
                this.f6536c = "";
            }
            if (this.ai != null && this.aj != null) {
                for (int i2 = 0; i2 < this.aj.size(); i2++) {
                    c.j jVar = this.aj.get(i2);
                    if (jVar != null && !TextUtils.isEmpty(jVar.b())) {
                        if (!TextUtils.isEmpty(str3)) {
                            strA = q.a(jVar.b(), dVar, str, str2, "", i).replace("__REQUESTUUID__", str3);
                        } else {
                            strA = q.a(jVar.b(), dVar, str, str2, "", i);
                        }
                        if (this.I) {
                            strA = strA.replace(g.f7077b, "1");
                        }
                        new i(o.a(view, strA)).executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
                    }
                }
                this.aj = null;
            }
        }
        m.a("BeiZisAd", "mDeepLinkUrl:" + this.ap + ",appDownloadURL = " + this.U + ",mLandingPageUrl = " + this.ao);
        if (view != null) {
            try {
                context = view.getContext();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        m.a("BeiZisAd", "context:" + context + "; flag =" + (context instanceof Activity));
        if (!(context instanceof Activity) && view != null && view.getRootView() != null) {
            View rootView = view.getRootView();
            if (rootView != null) {
                context = rootView.getContext();
            }
            m.a("BeiZisAd", " rootView context:" + context + "; flag =" + (context instanceof Activity));
        }
        if (context == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.ap)) {
            try {
                if (!com.beizi.ad.lance.a.k.a(context, this.ap) && !com.beizi.ad.lance.a.h.a(context, this.S) && !this.ap.startsWith("hwpps://landingpage") && !this.ap.startsWith("intent") && !this.ap.startsWith("hap://")) {
                    c.b.C0147b c0147b = this.P;
                    if (c0147b != null) {
                        com.beizi.ad.internal.h.l.a(c0147b.i());
                    }
                    a(context);
                    return;
                }
                c.b.C0147b c0147b2 = this.P;
                if (c0147b2 != null) {
                    com.beizi.ad.internal.h.l.a(c0147b2.h());
                }
                b(context);
                c.b.C0147b c0147b3 = this.P;
                if (c0147b3 != null) {
                    com.beizi.ad.internal.h.l.a(c0147b3.e());
                    return;
                }
                return;
            } catch (Exception unused) {
                c.b.C0147b c0147b4 = this.P;
                if (c0147b4 != null) {
                    com.beizi.ad.internal.h.l.a(c0147b4.g());
                }
                a(context);
                return;
            }
        }
        a(context);
    }

    public void a(View view, int i) {
        List<c.j> listL;
        c.b bVar = this.ai;
        if (bVar == null || (listL = bVar.l()) == null) {
            return;
        }
        for (int i2 = 0; i2 < listL.size(); i2++) {
            q.a(listL.get(i2));
        }
    }

    public void a(View view) {
        List<c.j> listL;
        c.b bVar = this.ai;
        if (bVar == null || (listL = bVar.l()) == null) {
            return;
        }
        for (int i = 0; i < listL.size(); i++) {
            q.b(listL.get(i));
        }
    }

    private void a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("{")) {
                JSONObject jSONObject = new JSONObject(str);
                this.aw = com.beizi.ad.internal.h.k.c(jSONObject, "Headline");
                this.ax = com.beizi.ad.internal.h.k.c(jSONObject, "Body");
                this.aC = com.beizi.ad.internal.h.k.c(jSONObject, "AppIcon");
                JSONArray jSONArrayA = com.beizi.ad.internal.h.k.a(jSONObject, "Images");
                JSONArray jSONArrayA2 = com.beizi.ad.internal.h.k.a(jSONObject, "Videos");
                if (jSONArrayA != null && jSONArrayA.length() > 0) {
                    this.aA = (String) jSONArrayA.get(0);
                }
                if (jSONArrayA2 != null && jSONArrayA2.length() > 0) {
                    this.ay = (String) jSONArrayA2.get(0);
                }
                if (jSONObject.has("apkFileMD5")) {
                    this.ac = com.beizi.ad.internal.h.k.c(jSONObject, "apkFileMD5");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void a(Map map) {
        Object obj;
        if (map == null) {
            return;
        }
        try {
            if (map.containsKey("auctionExt") && (obj = map.get("auctionExt")) != null) {
                if (obj instanceof String) {
                    this.E = (String) obj;
                }
                if (TextUtils.isEmpty(this.E)) {
                    return;
                }
                this.E = com.beizi.ad.lance.a.a.a(l.a(), this.E);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
