package com.bytedance.sdk.openadsdk.core.qv.r;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import anetwork.channel.util.RequestConstant;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.TTAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.qv.r.cw;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.icinfo.fastjson.asm.Opcodes;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.ss.android.socialbase.appdownloader.DownloadHandlerService;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.downloader.r.tj;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.framework.UMModuleRegister;
import defpackage.al5;
import defpackage.cl5;
import defpackage.dl5;
import defpackage.dz4;
import defpackage.eg5;
import defpackage.jz4;
import defpackage.ll5;
import defpackage.ly4;
import defpackage.ma5;
import defpackage.o95;
import defpackage.ph5;
import defpackage.qc5;
import defpackage.t65;
import defpackage.v75;
import defpackage.w95;
import defpackage.wi5;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class av extends com.bytedance.sdk.openadsdk.core.wq.r {
    private static volatile av j;
    private Function<SparseArray<Object>, Object> g;
    private final Context xt;
    private Map<Integer, jz4.a> cw = new ConcurrentHashMap();
    private Map<Integer, jz4> r = new ConcurrentHashMap();
    private Map<Integer, ma5.a> up = new ConcurrentHashMap();
    private Map<Integer, ma5> m = new ConcurrentHashMap();
    private Map<Integer, ll5.a> ae = new ConcurrentHashMap();
    private Map<Integer, ll5> tl = new ConcurrentHashMap();

    private av(Context context) {
        this.xt = context;
    }

    private ph5 ae(Object obj) {
        if (obj instanceof ph5) {
            return (ph5) obj;
        }
        return null;
    }

    private static boolean cw() {
        Field declaredField;
        try {
            try {
                declaredField = wi5.class.getDeclaredField("b");
                declaredField.setAccessible(true);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            Field declaredField2 = wi5.class.getDeclaredField(bt.at);
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(null);
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                return iIntValue > 107000925 || (iIntValue <= 4061200 && iIntValue > 3000000);
            }
        }
        return declaredField.get(null) instanceof Integer;
    }

    private v75 g(Object obj) {
        if (obj instanceof v75) {
            return (v75) obj;
        }
        return null;
    }

    private Activity getActivity(Object obj) {
        if (obj instanceof Activity) {
            return (Activity) obj;
        }
        return null;
    }

    private void ik(int i) {
        this.cw.remove(Integer.valueOf(i));
        this.r.remove(Integer.valueOf(i));
        this.up.remove(Integer.valueOf(i));
        this.m.remove(Integer.valueOf(i));
        this.ae.remove(Integer.valueOf(i));
        this.tl.remove(Integer.valueOf(i));
    }

    public static av j(Context context) {
        if (j == null) {
            synchronized (av.class) {
                if (j == null) {
                    j = new av(context);
                }
            }
        }
        return j;
    }

    private jz4.a ka(int i) {
        return this.cw.get(Integer.valueOf(i));
    }

    private int ll(int i) {
        return i + 1;
    }

    private com.bytedance.sdk.openadsdk.i.cw.j.j m(Object obj) {
        if (obj instanceof Function) {
            return new com.bytedance.sdk.openadsdk.i.cw.j.j(obj);
        }
        return null;
    }

    private int oy(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return 0;
        }
        return ma5VarWo.xt();
    }

    private ll5 qo(int i) {
        return this.tl.get(Integer.valueOf(i));
    }

    private al5 r(Object obj) {
        if (obj instanceof al5) {
            return (al5) obj;
        }
        return null;
    }

    private ly4 tl(Object obj) {
        if (obj instanceof ly4) {
            return (ly4) obj;
        }
        return null;
    }

    private jz4 u(int i) {
        return this.r.get(Integer.valueOf(i));
    }

    private w95 up(Object obj) {
        if (obj instanceof w95) {
            return (w95) obj;
        }
        return null;
    }

    private ma5 wo(int i) {
        return this.m.get(Integer.valueOf(i));
    }

    private Function<SparseArray<Object>, Object> xt() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            return function;
        }
        if (!com.bytedance.sdk.openadsdk.i.cw.r.xt(h.xt)) {
            return null;
        }
        this.g = com.bytedance.sdk.openadsdk.core.oq.i().m(3);
        HashMap map = new HashMap();
        map.put("n", com.bytedance.sdk.openadsdk.core.oq.i().gx());
        this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(159).j(Map.class).j(0, map).xt());
        return this.g;
    }

    public int a(int i) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return 0;
        }
        return ll5VarQo.qv();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        return i == -99999986 ? (T) j().sparseArray() : (T) call(i, pluginValueSet, cls);
    }

    public String aq(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.s();
    }

    public boolean av(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.b();
    }

    public boolean az(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.av();
    }

    public boolean b(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return false;
        }
        return jz4VarU.ws();
    }

    public List<String> c(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.xt();
    }

    public <T> T call(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i != 20) {
            return (T) j(cls, i, (pluginValueSet == null || pluginValueSet.objectValue(0, Map.class) == null) ? new HashMap<>() : (Map) pluginValueSet.objectValue(0, Map.class));
        }
        j((Bundle) pluginValueSet.objectValue(0, Bundle.class));
        return null;
    }

    public String ch(int i) {
        ll5 ll5VarQo = qo(i);
        return ll5VarQo == null ? "" : ll5VarQo.g();
    }

    public String e(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.az();
    }

    public String ed(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.j();
    }

    public String f(int i) {
        ll5 ll5VarQo = qo(i);
        return ll5VarQo == null ? "" : ll5VarQo.m();
    }

    public int ff(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return 0;
        }
        return jz4VarU.f();
    }

    public long gq(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return 0L;
        }
        return jz4VarU.r();
    }

    public String gx(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.cw();
    }

    public JSONObject h(int i) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return null;
        }
        return ll5VarQo.ws();
    }

    public boolean hh(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return true;
        }
        return jz4VarU.vl();
    }

    public boolean hl(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return false;
        }
        return jz4VarU.ws();
    }

    public String i(int i) {
        ll5 ll5VarQo = qo(i);
        return ll5VarQo == null ? "" : ll5VarQo.j();
    }

    public boolean im(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? cl5.f(com.ss.android.socialbase.downloader.jy.j.j(ya(i)), nd(i)) : jz4VarU.uf();
    }

    public boolean jy(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.ws();
    }

    public boolean k(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return false;
        }
        return jz4VarU.tj();
    }

    public String kc(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.ch();
    }

    public boolean ki(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return true;
        }
        return jz4VarU.nd();
    }

    public String kt(int i) {
        ll5 ll5VarQo = qo(i);
        return ll5VarQo == null ? "" : ll5VarQo.r();
    }

    public boolean l(int i) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return true;
        }
        return ll5VarQo.vl();
    }

    public JSONObject la(int i) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return null;
        }
        return ll5VarQo.az();
    }

    public qc5 ln(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.gq();
    }

    public String mi(int i) {
        ll5 ll5VarQo = qo(i);
        return ll5VarQo == null ? "" : ll5VarQo.cw();
    }

    public String n(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.tl();
    }

    public String nd(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.g();
    }

    public int nt(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return 1;
        }
        return jz4VarU.c();
    }

    public boolean ol(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return true;
        }
        return jz4VarU.qv();
    }

    public Object oq(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return null;
        }
        return ma5VarWo.qv();
    }

    public boolean p(int i) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return false;
        }
        return ll5VarQo.jy();
    }

    public List<String> pz(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.p();
    }

    public String q(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.av();
    }

    public JSONObject qa(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.h();
    }

    public void qb(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.i();
    }

    public boolean qv(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.vl();
    }

    public Map<String, String> rh(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.oq();
    }

    public String ri(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.gx();
    }

    public String rn(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.up();
    }

    public String rr(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.a();
    }

    public String ry(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.v();
    }

    public Object s(int i) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return null;
        }
        return ll5VarQo.oq();
    }

    public void sm(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.mi();
    }

    public dl5 st(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.l();
    }

    public boolean t(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return false;
        }
        return jz4VarU.rh();
    }

    public String tj(int i) {
        ll5 ll5VarQo = qo(i);
        return ll5VarQo == null ? "" : ll5VarQo.up();
    }

    public String uc(int i) {
        jz4 jz4VarU = u(i);
        return jz4VarU == null ? "" : jz4VarU.gx();
    }

    public long uf(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return 0L;
        }
        return jz4VarU.ae();
    }

    public boolean uq(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return true;
        }
        return jz4VarU.b();
    }

    public String v(int i) {
        ll5 ll5VarQo = qo(i);
        return ll5VarQo == null ? "" : ll5VarQo.m();
    }

    public boolean vl(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.jy();
    }

    public String w(int i) {
        ll5 ll5VarQo = qo(i);
        return ll5VarQo == null ? "" : ll5VarQo.xt();
    }

    public int wf(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return 0;
        }
        return jz4VarU.la();
    }

    public long wq(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return 0L;
        }
        return jz4VarU.m();
    }

    public boolean ws(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.az();
    }

    public String x(int i) {
        ll5 ll5VarQo = qo(i);
        return ll5VarQo == null ? "" : ll5VarQo.tl();
    }

    public boolean xp(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return false;
        }
        return jz4VarU.rn();
    }

    public void xq(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.kt();
    }

    public int y(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return 2;
        }
        return jz4VarU.ed();
    }

    public JSONObject ya(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.w();
    }

    public boolean z(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return false;
        }
        return jz4VarU.jy();
    }

    public boolean zz(int i) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return true;
        }
        return jz4VarU.x();
    }

    private void m(int i, int i2) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return;
        }
        ma5VarWo.j(i2);
    }

    private void r(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = (String) map.get("clickButtonTag");
        String str2 = (String) map.get("clickItemTag");
        String str3 = (String) map.get("clickStartLabel");
        String str4 = (String) map.get("clickContinueLabel");
        String str5 = (String) map.get("clickPauseLabel");
        String str6 = (String) map.get("storageDenyLabel");
        String str7 = (String) map.get("clickInstallLabel");
        boolean zBooleanValue = ((Boolean) map.get("isEnableClickEvent")).booleanValue();
        boolean zBooleanValue2 = ((Boolean) map.get("isEnableV3Event")).booleanValue();
        JSONObject jSONObject = (JSONObject) map.get("extraEventObject");
        ll5.a aVarC = new ll5.a().g(str).p(str2).m(str3).k(str4).o(str5).d(str6).a(str7).i(zBooleanValue).c(zBooleanValue2);
        this.ae.put(Integer.valueOf(i), aVarC);
        if (jSONObject != null) {
            aVarC.f(jSONObject);
        }
        this.tl.put(Integer.valueOf(i), aVarC.j());
    }

    private void up(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = (String) map.get("clickButtonTag");
        String str2 = (String) map.get("clickItemTag");
        String str3 = (String) map.get("clickLabel");
        int iIntValue = ((Integer) map.get("downloadScene")).intValue();
        String str4 = (String) map.get("refer");
        JSONObject jSONObject = (JSONObject) map.get("extraJson");
        JSONObject jSONObject2 = (JSONObject) map.get("paramsJson");
        String str5 = (String) map.get("clickStartLabel");
        String str6 = (String) map.get("clickContinueLabel");
        String str7 = (String) map.get("clickPauseLabel");
        String str8 = (String) map.get("storageDenyLabel");
        String str9 = (String) map.get("clickInstallLabel");
        boolean zBooleanValue = ((Boolean) map.get("isEnableClickEvent")).booleanValue();
        boolean zBooleanValue2 = ((Boolean) map.get("isEnableV3Event")).booleanValue();
        JSONObject jSONObject3 = (JSONObject) map.get("extraEventObject");
        ll5.a aVarQ = new ll5.a().g(str).p(str2).b(str3).m(str5).k(str6).o(str7).d(str8).a(str9).i(zBooleanValue).e(iIntValue).c(zBooleanValue2).l(str4).h(jSONObject).q(jSONObject2);
        this.ae.put(Integer.valueOf(i), aVarQ);
        if (jSONObject3 != null) {
            aVarQ.f(jSONObject3);
        }
        this.tl.put(Integer.valueOf(i), aVarQ.j());
    }

    public boolean ae(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.tl();
    }

    public jz4 av(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.D(str);
    }

    public jz4 az(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.j(str);
    }

    public JSONObject g(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return null;
        }
        return ma5VarWo.oq();
    }

    public jz4 i(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.d(str);
    }

    public jz4 jy(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.w(str);
    }

    public jz4 oq(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.z(str);
    }

    public jz4 qv(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.i(str);
    }

    public int tl(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return 0;
        }
        return ma5VarWo.g();
    }

    public jz4 vl(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.v(str);
    }

    public jz4 ws(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.C(str);
    }

    public void ae(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.y(str);
    }

    public jz4 g(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.c(str);
    }

    public int m(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return 1;
        }
        return ma5VarWo.m();
    }

    public void tl(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.B(str);
    }

    private void m(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        long jLongValue = ((Long) map.get("expectFileLength")).longValue();
        String str = (String) map.get(FileAttachment.KEY_MD5);
        long jLongValue2 = ((Long) map.get("extraValue")).longValue();
        boolean zBooleanValue = ((Boolean) map.get("isAd")).booleanValue();
        int iIntValue = ((Integer) map.get("modelType")).intValue();
        List<String> list = (List) map.get("clickTrackUrl");
        List<String> list2 = (List) map.get("backupUrls");
        String str2 = (String) map.get("notificationJumpUrl");
        String str3 = (String) map.get("mimeType");
        Map<String, String> map2 = (Map) map.get("headers");
        boolean zBooleanValue2 = ((Boolean) map.get("isShowToast")).booleanValue();
        boolean zBooleanValue3 = ((Boolean) map.get("needWifi")).booleanValue();
        String str4 = (String) map.get("fileName");
        int iIntValue2 = ((Integer) map.get("versionCode")).intValue();
        String str5 = (String) map.get("versionName");
        String str6 = (String) map.get("quickAppModelOpenUrl");
        qc5 qc5VarC = new qc5.a().b(str6).e((String) map.get("quickAppModelExtraData")).c();
        int iIntValue3 = ((Integer) map.get("executorGroup")).intValue();
        String str7 = (String) map.get("startToast");
        String str8 = (String) map.get("sdkMonitorScene");
        boolean zBooleanValue4 = ((Boolean) map.get("autoInstall")).booleanValue();
        boolean zBooleanValue5 = ((Boolean) map.get("distinctDir")).booleanValue();
        boolean zBooleanValue6 = ((Boolean) map.get("enablePause")).booleanValue();
        long jLongValue3 = ((Long) map.get("id")).longValue();
        String str9 = (String) map.get("appIcon");
        boolean zBooleanValue7 = ((Boolean) map.get("isShowNotification")).booleanValue();
        boolean zBooleanValue8 = ((Boolean) map.get("isAutoInstallWithoutNotification")).booleanValue();
        String str10 = (String) map.get("logExtra");
        JSONObject jSONObject = (JSONObject) map.get("extraJson");
        JSONObject jSONObject2 = (JSONObject) map.get("downloadSettings");
        String str11 = (String) map.get("filePath");
        String str12 = (String) map.get("downloadUrl");
        String str13 = (String) map.get("appName");
        String str14 = (String) map.get(Constants.KEY_PACKAGE_NAME);
        boolean zBooleanValue9 = ((Boolean) map.get("isNeedIndependentProcess")).booleanValue();
        String str15 = (String) map.get("openUrl");
        String str16 = (String) map.get("webTitle");
        String str17 = (String) map.get("webUrl");
        jz4.a aVarK = new jz4.a().j(jLongValue).l(str).d(jLongValue3).y(jLongValue2).r(zBooleanValue).i(iIntValue).J(str10).z(str9).K(list2).u(str2).m(list).B(str3).n(map2).M(zBooleanValue2).f(zBooleanValue7).A(zBooleanValue3).w(str4).H(iIntValue2).x(str5).o(qc5VarC).v(zBooleanValue8).c(iIntValue3).F(str7).t(str8).b(zBooleanValue4).C(zBooleanValue5).h(zBooleanValue6).p(jSONObject).k(new tj() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.av.2
            @Override // com.ss.android.socialbase.downloader.r.tj
            public Uri j(String str18, String str19) {
                return av.this.j(str18, str19);
            }
        });
        if (jSONObject2 != null) {
            aVarK.L(jSONObject2);
        }
        if (!TextUtils.isEmpty(str11)) {
            aVarK.g(str11);
        }
        if (!TextUtils.isEmpty(str12)) {
            aVarK.D(str12);
        }
        if (!TextUtils.isEmpty(str13)) {
            aVarK.a(str13);
        }
        if (!TextUtils.isEmpty(str14)) {
            aVarK.e(str14);
        }
        aVarK.E(zBooleanValue9);
        aVarK.q(j(jLongValue3, str15, str16, str17));
        this.cw.put(Integer.valueOf(i), aVarK);
        this.r.put(Integer.valueOf(i), aVarK.s());
    }

    public jz4 ae(int i, boolean z) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.x(z);
    }

    public jz4 g(int i, boolean z) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.t(z);
    }

    public <T> T j(Class<T> cls, int i, Map<String, Object> map) {
        Object obj = map.get("hashCode");
        int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        dz4 dz4VarU = u(iIntValue);
        switch (i) {
            case 3:
                az.j(((Integer) map.get("hid")).intValue());
                break;
            case 4:
                az.xt().j(dz4VarU == null ? (String) map.get("downloadUrl") : dz4VarU.j(), iIntValue);
                ik(iIntValue);
                break;
            case 5:
                if (dz4VarU == null) {
                    dz4VarU = cw(map.get("downloadModel"));
                }
                az.xt().h(this.xt, iIntValue, xt(map.get("downloadStatusChangeListener")), dz4VarU);
                break;
            case 6:
                break;
            case 7:
                az.cw();
                break;
            case 8:
                az.xt().n(dz4VarU == null ? (String) map.get("downloadUrl") : dz4VarU.j(), ((Boolean) map.get("force")).booleanValue());
                break;
            case 9:
                az.j(((Integer) map.get("hid")).intValue(), (cw.j) map.get("onEventLogHandler"));
                break;
            case 10:
                az.j((String) map.get("downloadPath"));
                break;
            case 12:
                Uri uri = (Uri) map.get("uri");
                if (dz4VarU == null) {
                    dz4VarU = cw(map.get("downloadModel"));
                }
                dz4 dz4Var = dz4VarU;
                al5 al5VarQo = qo(iIntValue);
                if (al5VarQo == null) {
                    al5VarQo = r(map.get("downloadEventConfig"));
                }
                al5 al5Var = al5VarQo;
                w95 w95VarWo = wo(iIntValue);
                if (w95VarWo == null) {
                    w95VarWo = up(map.get("downloadController"));
                }
                w95 w95Var = w95VarWo;
                v75 v75VarG = g(map.get("downloadButtonClickListener"));
                if (!j(v75VarG)) {
                }
                break;
            case 13:
                boolean zBooleanValue = ((Boolean) map.get("isDisableDialog")).booleanValue();
                String str = (String) map.get("userAgent");
                if (dz4VarU == null) {
                    dz4VarU = cw(map.get("downloadModel"));
                }
                dz4 dz4Var2 = dz4VarU;
                al5 al5VarQo2 = qo(iIntValue);
                if (al5VarQo2 == null) {
                    al5VarQo2 = r(map.get("downloadEventConfig"));
                }
                al5 al5Var2 = al5VarQo2;
                w95 w95VarWo2 = wo(iIntValue);
                if (w95VarWo2 == null) {
                    w95VarWo2 = up(map.get("downloadController"));
                }
                w95 w95Var2 = w95VarWo2;
                eg5 eg5VarXt = xt(map.get("downloadStatusChangeListener"));
                v75 v75VarG2 = g(map.get("downloadButtonClickListener"));
                if (j(v75VarG2)) {
                    az.xt().r().b(this.xt, str, zBooleanValue, dz4Var2, al5Var2, w95Var2, eg5VarXt, iIntValue, v75VarG2);
                } else {
                    az.xt().r().a(this.xt, str, zBooleanValue, dz4Var2, al5Var2, w95Var2, eg5VarXt, iIntValue);
                }
                break;
            case 14:
                break;
            case 16:
                String strJ = dz4VarU == null ? (String) map.get("downloadUrl") : dz4VarU.j();
                long jLongValue = dz4VarU == null ? ((Long) map.get("id")).longValue() : dz4VarU.r();
                int iIntValue2 = ((Integer) map.get("action_type_button")).intValue();
                al5 al5VarQo3 = qo(iIntValue);
                if (al5VarQo3 == null) {
                    al5VarQo3 = r(map.get("downloadEventConfig"));
                }
                al5 al5Var3 = al5VarQo3;
                ma5 ma5VarWo = wo(iIntValue);
                az.xt().k(strJ, jLongValue, iIntValue2, al5Var3, ma5VarWo == null ? up(map.get("downloadController")) : ma5VarWo);
                break;
            case 17:
                String strJ2 = dz4VarU == null ? (String) map.get("downloadUrl") : dz4VarU.j();
                long jLongValue2 = ((Long) map.get("id")).longValue();
                int iIntValue3 = ((Integer) map.get("action_type_button")).intValue();
                al5 al5VarQo4 = qo(iIntValue);
                if (al5VarQo4 == null) {
                    al5VarQo4 = r(map.get("downloadEventConfig"));
                }
                al5 al5Var4 = al5VarQo4;
                w95 w95VarWo3 = wo(iIntValue);
                if (w95VarWo3 == null) {
                    w95VarWo3 = up(map.get("downloadController"));
                }
                az.xt().l(strJ2, jLongValue2, iIntValue3, al5Var4, w95VarWo3, tl(map.get("itemClickListener")), g(map.get("downloadButtonClickListener")));
                break;
            case 18:
                T t = (T) Boolean.valueOf(az.xt().r().j(dz4VarU == null ? ((Long) map.get("id")).longValue() : dz4VarU.r(), iIntValue));
                ik(iIntValue);
                break;
            case 19:
                break;
            case 23:
                if (((Boolean) map.get("mateIsEmpty")).booleanValue()) {
                    jz4.a aVar = new jz4.a();
                    this.cw.put(Integer.valueOf(iIntValue), aVar);
                    this.r.put(Integer.valueOf(iIntValue), aVar.s());
                } else {
                    xt(iIntValue, map);
                }
                break;
            case 24:
                j(iIntValue, (String) map.get("appIcon"), (String) map.get("appName"), (String) map.get(Constants.KEY_PACKAGE_NAME));
                break;
            case 25:
                j(iIntValue, ((Integer) map.get("autoOpen")).intValue(), ((Integer) map.get("downloadMode")).intValue(), ((Boolean) map.get("isHaveDownloadSdkConfig")).booleanValue(), ((Boolean) map.get("isEnableAH")).booleanValue(), ((Boolean) map.get("isEnableAM")).booleanValue());
                break;
            case 26:
                m(iIntValue, ((Integer) map.get("downloadMode")).intValue());
                break;
            case 28:
                j(iIntValue, ((Boolean) map.get("isEnableOppoAutoDownload")).booleanValue(), ae(map.get("downloadMarketInterceptor")));
                break;
            case 29:
                r(iIntValue, map);
                break;
            case 30:
                xt(iIntValue, ((Integer) map.get("downloadScene")).intValue());
                break;
            case 31:
                up(iIntValue, ((Boolean) map.get("isShowToast")).booleanValue());
                break;
            case 32:
                cw(iIntValue, map);
                break;
            case 44:
                j(iIntValue, ((Integer) map.get("linkMode")).intValue());
                break;
            case 46:
                j(iIntValue, ((Boolean) map.get("enableShowComplianceDialog")).booleanValue());
                break;
            case 49:
                xt(iIntValue, ((Boolean) map.get("isAutoDownloadOnCardShow")).booleanValue());
                break;
            case 50:
                cw(iIntValue, ((Boolean) map.get("enableNewActivity")).booleanValue());
                break;
            case 53:
                j(iIntValue, map.get("extraObject"));
                break;
            case 54:
                j(iIntValue, (JSONObject) map.get("extraJson"));
                break;
            case 56:
                up(iIntValue, map);
                break;
            case 72:
                xt(iIntValue, map.get("extraEventObject"));
                break;
            case 73:
                j(iIntValue, (String) map.get("clickButtonTag"));
                break;
            case 74:
                xt(iIntValue, (JSONObject) map.get("eventConfigExtraJson"));
                break;
            case 75:
                cw(iIntValue, (JSONObject) map.get("paramsJson"));
                break;
            case 76:
                xt(iIntValue, (String) map.get("clickItemTag"));
                break;
            case 78:
                cw(iIntValue, (String) map.get("refer"));
                break;
            case 79:
                r(iIntValue, (String) map.get("quickAppEventTag"));
                break;
            case 80:
                m(iIntValue, map);
                break;
            case 98:
                qb(iIntValue);
                break;
            case 100:
                sm(iIntValue);
                break;
            case 101:
                xq(iIntValue);
                break;
            case 123:
                up(iIntValue, (String) map.get(FileAttachment.KEY_MD5));
                break;
            case 124:
                j(iIntValue, ((Long) map.get("expectFileLength")).longValue());
                break;
            case 125:
                r(iIntValue, ((Boolean) map.get("needWifi")).booleanValue());
                break;
            case 127:
                xt(iIntValue, ((Long) map.get("extraValue")).longValue());
                break;
            case 128:
                m(iIntValue, (String) map.get("appName"));
                break;
            case 129:
                r(iIntValue, (JSONObject) map.get("extraJson"));
                break;
            case 130:
                ae(iIntValue, (String) map.get("startToast"));
                break;
            case 131:
                tl(iIntValue, (String) map.get("sdkMonitorScene"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA /* 132 */:
                cw(iIntValue, ((Long) map.get("id")).longValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
                m(iIntValue, ((Boolean) map.get("isAd")).booleanValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
                cw(iIntValue, ((Integer) map.get("modelType")).intValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET /* 135 */:
                g(iIntValue, (String) map.get("logExtra"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                oq(iIntValue, (String) map.get(Constants.KEY_PACKAGE_NAME));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
                qv(iIntValue, (String) map.get("appIcon"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                j(iIntValue, (List<String>) map.get("clickTrackUrl"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID /* 140 */:
                vl(iIntValue, (String) map.get("downloadUrl"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID /* 141 */:
                xt(iIntValue, (List<String>) map.get("backupUrls"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO /* 142 */:
                jy(iIntValue, (String) map.get("notificationJumpUrl"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE /* 143 */:
                ws(iIntValue, (String) map.get("mimeType"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SPADE /* 144 */:
                j(iIntValue, (Map<String, String>) map.get("headers"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES /* 145 */:
                ae(iIntValue, ((Boolean) map.get("isShowNotification")).booleanValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK /* 146 */:
                az(iIntValue, (String) map.get("filePath"));
                break;
            case 147:
                av(iIntValue, (String) map.get("fileName"));
                break;
            case 148:
                tl(iIntValue, ((Boolean) map.get("isNeedIndependentProcess")).booleanValue());
                break;
            case Opcodes.FCMPL /* 149 */:
                r(iIntValue, ((Integer) map.get("versionCode")).intValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS /* 150 */:
                i(iIntValue, (String) map.get("versionName"));
                break;
            case 151:
                j(iIntValue, new qc5.a().b((String) map.get("quickAppModelOpenUrl")).e((String) map.get("quickAppModelExtraData")).c());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF /* 152 */:
                g(iIntValue, ((Boolean) map.get("isAutoInstallWithoutNotification")).booleanValue());
                break;
            case 153:
                up(iIntValue, ((Integer) map.get("funnelType")).intValue());
                break;
            case 154:
                j(iIntValue, ae(map.get("downloadMarketInterceptor")));
                break;
            case 157:
                Object obj2 = map.get("s");
                if (obj2 instanceof Service) {
                    com.ss.android.socialbase.downloader.downloader.cw.j((Context) obj2);
                }
                break;
            case 158:
                Object obj3 = map.get(bt.aA);
                map.get(bt.aD);
                if (obj3 instanceof Intent) {
                    Intent intent = (Intent) obj3;
                    if (TextUtils.equals(intent.getAction(), "com.csj.install")) {
                        j(intent);
                    } else {
                        intent.setComponent(new ComponentName(com.ss.android.socialbase.downloader.downloader.cw.nd(), (Class<?>) DownloadHandlerService.class));
                        com.ss.android.socialbase.downloader.downloader.cw.nd().startService(intent);
                    }
                }
                break;
            case 160:
                j(map);
                break;
            case 162:
                Object obj4 = map.get("listener");
                if (obj4 instanceof TTAdInteractionListener) {
                    az.j((TTAdInteractionListener) obj4);
                }
                break;
        }
        return null;
    }

    public jz4 tl(int i, boolean z) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.A(z);
    }

    private dz4 cw(Object obj) {
        if (obj instanceof dz4) {
            return (dz4) obj;
        }
        return null;
    }

    private void cw(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        int iIntValue = ((Integer) map.get("linkMode")).intValue();
        int iIntValue2 = ((Integer) map.get("downloadMode")).intValue();
        boolean zBooleanValue = ((Boolean) map.get("isEnableBackDialog")).booleanValue();
        boolean zBooleanValue2 = ((Boolean) map.get("isAddToDownloadManage")).booleanValue();
        map.get("extraOperation");
        boolean zBooleanValue3 = ((Boolean) map.get("shouldUseNewWebView")).booleanValue();
        int iIntValue3 = ((Integer) map.get("interceptFlag")).intValue();
        JSONObject jSONObject = (JSONObject) map.get("extraJson");
        Object obj = map.get("extraObject");
        boolean zBooleanValue4 = ((Boolean) map.get("enableShowComplianceDialog")).booleanValue();
        boolean zBooleanValue5 = ((Boolean) map.get("isAutoDownloadOnCardShow")).booleanValue();
        boolean zBooleanValue6 = ((Boolean) map.get("enableNewActivity")).booleanValue();
        boolean zBooleanValue7 = ((Boolean) map.get("isEnableAH")).booleanValue();
        boolean zBooleanValue8 = ((Boolean) map.get("isEnableAM")).booleanValue();
        ma5.a aVarK = new ma5.a().e(iIntValue).o(iIntValue2).h(zBooleanValue).p(zBooleanValue2).l(zBooleanValue3).b(iIntValue3).g(jSONObject).f(obj).n(zBooleanValue4).j(zBooleanValue5).a(zBooleanValue6).m(zBooleanValue7).d(zBooleanValue8).k(((Boolean) map.get("isEnableOppoAutoDownload")).booleanValue());
        this.up.put(Integer.valueOf(i), aVarK);
        this.m.put(Integer.valueOf(i), aVarK.i());
    }

    private eg5 xt(Object obj) {
        if (obj instanceof eg5) {
            return (eg5) obj;
        }
        return null;
    }

    private void xt(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        jz4.a aVarJ = j(((Long) map.get("id")).longValue(), (String) map.get("appIcon"), ((Boolean) map.get("isShowNotification")).booleanValue(), ((Boolean) map.get("isAutoInstallWithoutNotification")).booleanValue(), (String) map.get("logExtra"), (JSONObject) map.get("extraJson"), (JSONObject) map.get("downloadSettings"), (String) map.get("filePath"), (String) map.get("downloadUrl"), (String) map.get("appName"), (String) map.get(Constants.KEY_PACKAGE_NAME), ((Boolean) map.get("isNeedIndependentProcess")).booleanValue(), (String) map.get("openUrl"), (String) map.get("webTitle"), (String) map.get("webUrl"));
        this.cw.put(Integer.valueOf(i), aVarJ);
        this.r.put(Integer.valueOf(i), aVarJ.s());
    }

    public Object r(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return null;
        }
        return ma5VarWo.ae();
    }

    public void r(int i, String str) {
        qo(i);
    }

    public void r(int i, boolean z) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.r(z);
    }

    public void r(int i, JSONObject jSONObject) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.q(jSONObject);
    }

    public boolean xt(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.cw();
    }

    public jz4 r(int i, int i2) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.E(i2);
    }

    public void xt(int i, boolean z) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return;
        }
        ma5VarWo.a(z);
    }

    public boolean up(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.up();
    }

    public void xt(int i, Object obj) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return;
        }
        ll5VarQo.b(obj);
    }

    public void up(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.H(str);
    }

    public void xt(int i, JSONObject jSONObject) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return;
        }
        ll5VarQo.c(jSONObject);
    }

    public void up(int i, boolean z) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.I(z);
    }

    public void xt(int i, String str) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return;
        }
        ll5VarQo.a(str);
    }

    public jz4 up(int i, int i2) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.e(i2);
    }

    public void xt(int i, int i2) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return;
        }
        ll5VarQo.j(i2);
    }

    public boolean cw(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return false;
        }
        return ma5VarWo.r();
    }

    public void xt(int i, long j2) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.G(j2);
    }

    public void cw(int i, boolean z) {
        ma5 ma5VarWo = wo(i);
        if (this.m == null) {
            return;
        }
        ma5VarWo.xt(z);
    }

    public jz4 xt(int i, List<String> list) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.F(list);
    }

    public void cw(int i, JSONObject jSONObject) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return;
        }
        ll5VarQo.e(jSONObject);
    }

    public void cw(int i, String str) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return;
        }
        ll5VarQo.j(str);
    }

    public jz4 cw(int i, long j2) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.f(j2);
    }

    public jz4 cw(int i, int i2) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.l(i2);
    }

    public void m(int i, String str) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.h(str);
    }

    public jz4 m(int i, boolean z) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.g(z);
    }

    private void j(Intent intent) {
        intent.getAction();
        int intExtra = intent.getIntExtra("extra_click_download_ids", -1);
        intent.getIntExtra("extra_click_download_type", -1);
        intent.getStringExtra("extra_tag");
        String stringExtra = intent.getStringExtra("extra_value");
        String stringExtra2 = intent.getStringExtra("extra_log_extra");
        String stringExtra3 = intent.getStringExtra("extra_package_name");
        boolean zCw = uf.cw(this.xt, stringExtra3);
        NotificationManager notificationManager = (NotificationManager) this.xt.getSystemService(RemoteMessageConst.NOTIFICATION);
        com.bytedance.sdk.openadsdk.core.qv.up.j(RemoteMessageConst.NOTIFICATION, stringExtra, stringExtra2, zCw ? "open" : "install", stringExtra3, "click_other", (String) null, (String) null);
        if (zCw) {
            t65.f(stringExtra3);
            notificationManager.cancel(ll(intExtra));
        } else {
            a.F(this.xt, intExtra);
            notificationManager.cancel(ll(intExtra));
        }
    }

    private void j(int i, ph5 ph5Var) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return;
        }
        ma5VarWo.e(ph5Var);
    }

    private static boolean j(v75 v75Var) {
        if (v75Var == null) {
            return false;
        }
        if (TextUtils.equals("main", UMModuleRegister.INNER)) {
            return cw();
        }
        return true;
    }

    public void j(Bundle bundle) {
        az.j(this.xt);
        xt();
    }

    private jz4.a j(long j2, String str, boolean z, boolean z2, String str2, JSONObject jSONObject, JSONObject jSONObject2, String str3, String str4, String str5, String str6, boolean z3, String str7, String str8, String str9) {
        jz4.a aVarK = new jz4.a().I(j2).z(str).f(z).v(z2).J(str2).p(jSONObject).C(true).r(true).k(new tj() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.av.1
            @Override // com.ss.android.socialbase.downloader.r.tj
            public Uri j(String str10, String str11) {
                return av.this.j(str10, str11);
            }
        });
        if (jSONObject2 != null) {
            aVarK.L(jSONObject2);
        }
        if (!TextUtils.isEmpty(str3)) {
            aVarK.g(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            aVarK.D(str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            aVarK.a(str5);
        }
        if (!TextUtils.isEmpty(str6)) {
            aVarK.e(str6);
        }
        aVarK.E(z3);
        aVarK.q(j(j2, str7, str8, str9));
        return aVarK;
    }

    private void j(Map<String, Object> map) {
        Function<SparseArray<Object>, Object> functionXt = xt();
        if (functionXt == null) {
            com.bytedance.sdk.component.utils.vl.r("xgc_dl", RequestConstant.FALSE);
            return;
        }
        Map map2 = (Map) functionXt.apply(com.bytedance.sdk.openadsdk.i.r.j().j(161).j(Map.class).j(0, map).xt());
        if (map2 != null) {
            Notification notification = (Notification) map2.get(RemoteMessageConst.NOTIFICATION);
            NotificationManager notificationManager = (NotificationManager) v.getContext().getSystemService(RemoteMessageConst.NOTIFICATION);
            Object obj = map.get("install_download_id");
            notificationManager.notify(ll(obj != null ? ((Integer) obj).intValue() : 0), notification);
        }
    }

    protected Map<String, Object> j(Object obj) {
        HashMap map = new HashMap();
        map.put("params", obj);
        Function<SparseArray<Object>, Object> functionXt = xt();
        if (functionXt == null) {
            return null;
        }
        return (Map) functionXt.apply(com.bytedance.sdk.openadsdk.i.r.j().j(156).j(Map.class).j(0, map).xt());
    }

    protected Uri j(String str, String str2) {
        HashMap map = new HashMap();
        map.put("custom_authority", str);
        map.put("custom_file_path", str2);
        Function<SparseArray<Object>, Object> functionXt = xt();
        if (functionXt == null) {
            return null;
        }
        return (Uri) functionXt.apply(com.bytedance.sdk.openadsdk.i.r.j().j(155).j(Uri.class).j(0, map).xt());
    }

    private dl5 j(long j2, String str, String str2, String str3) {
        dl5 dl5Var = new dl5();
        dl5Var.c(j2);
        dl5Var.g(str);
        dl5Var.a(str2);
        dl5Var.d(str3);
        return dl5Var;
    }

    private void j(int i, String str, String str2, String str3) {
        jz4.a aVarKa = ka(i);
        if (aVarKa == null) {
            return;
        }
        this.r.put(Integer.valueOf(i), aVarKa.z(str).a(str2).e(str3).s());
    }

    private void j(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        ma5.a aVarP = new ma5.a().e(i2).o(i3).h(true).p(false);
        this.up.put(Integer.valueOf(i), aVarP);
        if (z) {
            aVarP.m(z2);
            aVarP.d(z3);
        }
        this.m.put(Integer.valueOf(i), aVarP.i());
    }

    public int j(int i) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return 0;
        }
        return ma5VarWo.j();
    }

    public void j(int i, int i2) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return;
        }
        ma5VarWo.xt(i2);
    }

    public void j(int i, boolean z) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return;
        }
        ma5VarWo.j(z);
    }

    public void j(int i, Object obj) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return;
        }
        ma5VarWo.c(obj);
    }

    public void j(int i, JSONObject jSONObject) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return;
        }
        ma5VarWo.d(jSONObject);
    }

    private void j(int i, boolean z, ph5 ph5Var) {
        ma5 ma5VarWo = wo(i);
        if (ma5VarWo == null) {
            return;
        }
        try {
            ma5VarWo.e(ph5Var);
            ma5VarWo.f(z);
        } catch (Throwable unused) {
        }
    }

    public void j(int i, String str) {
        ll5 ll5VarQo = qo(i);
        if (ll5VarQo == null) {
            return;
        }
        ll5VarQo.d(str);
    }

    public void j(int i, long j2) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return;
        }
        jz4VarU.p(j2);
    }

    public jz4 j(int i, List<String> list) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.m(list);
    }

    public jz4 j(int i, Map<String, String> map) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.n(map);
    }

    public jz4 j(int i, qc5 qc5Var) {
        jz4 jz4VarU = u(i);
        if (jz4VarU == null) {
            return null;
        }
        return jz4VarU.o(qc5Var);
    }

    public PluginValueSet j() {
        return o95.a().g(0, az.j).f(1, Boolean.valueOf(az.xt)).e(10000, 3).k();
    }
}
