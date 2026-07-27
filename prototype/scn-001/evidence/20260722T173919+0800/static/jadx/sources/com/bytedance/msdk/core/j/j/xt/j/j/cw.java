package com.bytedance.msdk.core.j.j.xt.j.j;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.gromore.R;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.j.up.m;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends com.bytedance.msdk.xt.cw {
    private Function<SparseArray<Object>, Object> g;
    private oq oq;
    private com.bytedance.msdk.core.j.j.xt.j qv;
    private com.bytedance.msdk.api.j.xt vl;

    public cw(com.bytedance.msdk.core.j.j.xt.j jVar, Function<SparseArray<Object>, Object> function) {
        this.g = function;
        this.qv = jVar;
        this.oq = jVar.xt;
        this.vl = jVar.j;
        lg();
        f(lc());
        v(xc());
        xt(pm());
        kt((int) pm());
        x(ay());
        ch(hk());
        s(kj());
        vl(id());
        la(vr());
        gq(lo());
        p(fz());
        a(xj());
        l(ve());
        w(fk());
        w(ot());
        j(so());
        r(ej());
        rn(vr());
        tl(to());
        oq oqVar = this.oq;
        if (oqVar != null) {
            if (oqVar.la()) {
                j(ag());
            } else if (this.oq.rn()) {
                ws(mp());
            }
        }
        if (vu() == 2) {
            qv(5);
        } else if (vu() == 1 || vu() == 4 || vu() != 3) {
            qv(3);
        } else {
            qv(4);
        }
        if (to()) {
            vl(4);
        } else {
            vl(3);
        }
        ae(false);
    }

    private double ag() {
        if (this.g == null) {
            return 0.0d;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? qf() : vm();
    }

    private String ay() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40041);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private void cb() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40060);
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ch(int i) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40013);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50007, Integer.valueOf(i));
            this.g.apply(sparseArray);
        }
    }

    private double ej() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40051);
            sparseArray.put(-99999985, Integer.class);
            Object objApply = this.g.apply(sparseArray);
            if (objApply instanceof Integer) {
                return ((Double) objApply).doubleValue();
            }
        }
        return 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fj() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40062);
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
    }

    private int fk() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40048);
            sparseArray.put(-99999985, Integer.class);
            Object objApply = this.g.apply(sparseArray);
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        }
        return 0;
    }

    private String fz() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40045);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private Integer gs() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.9
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return cw.this.lv();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            if (num != null) {
                return num;
            }
            return 4;
        } catch (Exception e) {
            vl.j(e);
            return 4;
        }
    }

    private String hk() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40042);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private String id() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40044);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private int m107if() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return Integer.valueOf(cw.this.os());
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            if (num != null) {
                return num.intValue();
            }
            return 1;
        } catch (Exception e) {
            vl.j(e);
            return 1;
        }
    }

    private FrameLayout.LayoutParams ij() {
        com.bytedance.msdk.api.j.xt xtVar = this.vl;
        if (xtVar == null || xtVar.c() == null) {
            return null;
        }
        Object obj = this.vl.c().get(MediationConstant.KEY_GDT_NATIVE_LOGO_PARAMS);
        if (obj instanceof FrameLayout.LayoutParams) {
            return (FrameLayout.LayoutParams) obj;
        }
        return null;
    }

    private String kj() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40043);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private String lc() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40038);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private void lg() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40009);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50009, this);
            this.g.apply(sparseArray);
        }
    }

    private String lo() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40033);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer lv() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, Integer.valueOf(SessionCommand.COMMAND_CODE_SESSION_SET_RATING));
            sparseArray.put(-99999985, Boolean.class);
            if (((Boolean) this.g.apply(sparseArray)).booleanValue()) {
                return 2;
            }
        }
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String mm() {
        Object obj;
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40015);
        sparseArray.put(-99999985, Map.class);
        Object objApply = this.g.apply(sparseArray);
        return (!(objApply instanceof Map) || (obj = ((Map) objApply).get("request_id")) == null) ? "" : obj.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String mp() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? sh() : mz();
    }

    private String mz() {
        try {
            String str = (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.7
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return cw.this.mp();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            return str != null ? str : "";
        } catch (Exception e) {
            vl.j(e);
            return "";
        }
    }

    private com.bytedance.msdk.api.r.j.j.j nv() {
        return (com.bytedance.msdk.api.r.j.j.j) this.ae;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int os() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40053);
            sparseArray.put(-99999985, Integer.class);
            Object objApply = this.g.apply(sparseArray);
            int iIntValue = objApply instanceof Integer ? ((Integer) objApply).intValue() : -1;
            if (iIntValue == 0) {
                return 0;
            }
            if (iIntValue == 1) {
                return 6;
            }
            if (iIntValue == 2) {
                return 8;
            }
            if (iIntValue == 4) {
                return 2;
            }
            if (iIntValue == 8) {
                return 5;
            }
            if (iIntValue == 16) {
                return 4;
            }
            if (iIntValue == 32) {
                return 3;
            }
            if (iIntValue == 64) {
                return 7;
            }
        }
        return 1;
    }

    private int ot() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40049);
            sparseArray.put(-99999985, Integer.class);
            Object objApply = this.g.apply(sparseArray);
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        }
        return 0;
    }

    private long pm() {
        if (this.g == null) {
            return 0L;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40040);
        sparseArray.put(-99999985, Long.class);
        return ((Long) this.g.apply(sparseArray)).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int qf() {
        if (this.g == null) {
            return 0;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, Integer.valueOf(SessionCommand.COMMAND_CODE_SESSION_SKIP_BACKWARD));
        sparseArray.put(-99999985, Integer.class);
        int iIntValue = ((Integer) this.g.apply(sparseArray)).intValue();
        if (iIntValue == -1) {
            return 0;
        }
        return iIntValue;
    }

    private String sh() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40004);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private List<String> so() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40050);
            sparseArray.put(-99999985, List.class);
            Object objApply = this.g.apply(sparseArray);
            if (objApply instanceof List) {
                return (List) objApply;
            }
        }
        return null;
    }

    private boolean to() {
        if (this.g == null) {
            return false;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40052);
        sparseArray.put(-99999985, Boolean.class);
        return ((Boolean) this.g.apply(sparseArray)).booleanValue();
    }

    private String ua() {
        try {
            return (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.13
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return cw.this.mm();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, Integer.valueOf(SessionCommand.COMMAND_CODE_SESSION_SET_MEDIA_URI));
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uo() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40064);
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
    }

    private String ve() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40047);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private int vm() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.6
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return Integer.valueOf(cw.this.qf());
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }

    private String vr() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40032);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private int vu() {
        if (this.g == null) {
            return 0;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40021);
        sparseArray.put(-99999985, Integer.class);
        return ((Integer) this.g.apply(sparseArray)).intValue();
    }

    private void x(int i) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40007);
            sparseArray.put(-99999985, Boolean.class);
            sparseArray.put(50007, Integer.valueOf(i));
            this.g.apply(sparseArray);
        }
    }

    private String xc() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40039);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private String xj() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40046);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zi() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40061);
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zw() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40063);
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
    }

    @Override // com.bytedance.msdk.xt.cw, com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 60004) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.j.j) {
                nv().j((View) null);
            }
        } else if (i == 60009 && (this.ae instanceof com.bytedance.msdk.api.r.j.j.j)) {
            nv().xt(null);
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void av() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar == null || !jVar.cw()) {
            fj();
        } else {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.3
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.fj();
                }
            });
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void i() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar == null || !jVar.cw()) {
            zi();
        } else {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.2
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.zi();
                }
            });
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean lx() {
        return true;
    }

    @Override // com.bytedance.msdk.xt.cw
    public String o() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? mm() : ua();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void w() {
        super.w();
        m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.10
            @Override // java.lang.Runnable
            public void run() {
                cw.this.uh();
            }
        });
    }

    private boolean cw(View view) {
        if (this.g == null) {
            return false;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40055);
        sparseArray.put(-99999985, Boolean.class);
        sparseArray.put(50013, view);
        return ((Boolean) this.g.apply(sparseArray)).booleanValue();
    }

    private void xt(List<View> list) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40059);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50021, list);
            this.g.apply(sparseArray);
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public Integer m() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? lv() : gs();
    }

    @Override // com.bytedance.msdk.xt.cw
    public int r() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? os() : m107if();
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean up() {
        if (this.g == null) {
            return false;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40012);
        sparseArray.put(-99999985, Boolean.class);
        return ((Boolean) this.g.apply(sparseArray)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Map<String, Object> map) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40014);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50010, map);
            this.g.apply(sparseArray);
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(@NonNull final Activity activity, @NonNull final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, final com.bytedance.msdk.api.r.j.ae.oq oqVar, List<View> list4) {
        super.j(activity, viewGroup, list, list2, list3, oqVar, list4);
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.8
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.j(activity, viewGroup, (List<View>) list, (List<View>) list2, (List<View>) list3, oqVar);
                }
            });
        } else {
            j(activity, viewGroup, list, list2, list3, oqVar);
        }
    }

    private ViewGroup xt(Context context) {
        if (this.g == null || context == null) {
            return null;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40055);
        sparseArray.put(-99999985, ViewGroup.class);
        sparseArray.put(10000, context);
        return (ViewGroup) this.g.apply(sparseArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Context context, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.msdk.api.r.j.ae.oq oqVar) {
        ViewGroup viewGroupXt;
        FrameLayout frameLayoutJ;
        Object tag;
        if (list3 != null) {
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            list2.addAll(list3);
        }
        List<View> list4 = list2;
        oq oqVar2 = this.oq;
        if (oqVar2 != null && oqVar2.h()) {
            x(qf());
        }
        if (context == null) {
            context = viewGroup.getContext();
        }
        int i = 0;
        if (viewGroup.getChildCount() != 0 && cw(viewGroup.getChildAt(0))) {
            viewGroupXt = (ViewGroup) viewGroup.getChildAt(0);
            while (i < viewGroupXt.getChildCount()) {
                View childAt = viewGroupXt.getChildAt(i);
                if (childAt == null || ((tag = childAt.getTag(R.id.tt_mediation_gdt_developer_view_tag_key)) != null && (tag instanceof String) && ((String) tag).equals(MediationConstant.TT_GDT_NATIVE_VIEW_TAG))) {
                    i++;
                } else {
                    viewGroupXt.removeView(childAt);
                }
            }
        } else {
            viewGroupXt = xt(context);
            if (viewGroupXt != null) {
                viewGroupXt.setTag(R.id.tt_mediation_gdt_developer_view_root_tag_key, MediationConstant.TT_GDT_NATIVE_ROOT_VIEW_TAG);
                while (viewGroup.getChildCount() > 0) {
                    View childAt2 = viewGroup.getChildAt(0);
                    childAt2.setTag(R.id.tt_mediation_gdt_developer_view_tag_key, MediationConstant.TT_GDT_NATIVE_VIEW_TAG);
                    viewGroup.removeViewInLayout(childAt2);
                    viewGroupXt.addView(childAt2, childAt2.getLayoutParams());
                }
                viewGroup.removeAllViews();
                viewGroup.addView(viewGroupXt, -1, -1);
            }
        }
        ViewGroup viewGroup2 = viewGroupXt;
        FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(oqVar.ae);
        j(context, viewGroup2, ij(), list, list4);
        if (frameLayout != null && st() == 5 && (frameLayoutJ = j(context)) != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(frameLayoutJ, -1, -1);
            j(frameLayoutJ);
        }
        if (!TextUtils.isEmpty(fz())) {
            View viewFindViewById = viewGroup.findViewById(oqVar.r);
            ArrayList arrayList = new ArrayList();
            arrayList.add(viewFindViewById);
            xt(arrayList);
        }
        cb();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void xt(Map<String, Object> map) {
        oq oqVar = this.oq;
        if (oqVar != null && oqVar.la()) {
            final int iT = (int) t();
            com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
            if (jVar != null && jVar.cw()) {
                m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.11
                    @Override // java.lang.Runnable
                    public void run() {
                        cw.this.ch(iT);
                    }
                });
            } else {
                ch(iT);
            }
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void xt() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.5
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.uo();
                }
            });
        } else {
            uo();
        }
    }

    private void j(FrameLayout frameLayout) {
        Object obj;
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40058);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50013, frameLayout);
            com.bytedance.msdk.api.j.xt xtVar = this.vl;
            if (xtVar != null && xtVar.c() != null && (obj = this.vl.c().get(MediationConstant.KEY_GDT_VIDEO_OPTION)) != null) {
                sparseArray.put(50020, obj);
            }
            this.g.apply(sparseArray);
        }
    }

    private FrameLayout j(Context context) {
        if (this.g == null || context == null) {
            return null;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40057);
        sparseArray.put(-99999985, FrameLayout.class);
        sparseArray.put(10000, context);
        return (FrameLayout) this.g.apply(sparseArray);
    }

    private void j(Context context, ViewGroup viewGroup, FrameLayout.LayoutParams layoutParams, List<View> list, List<View> list2) {
        if (this.g == null || context == null) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40056);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(10000, context);
        sparseArray.put(50013, viewGroup);
        sparseArray.put(50017, layoutParams);
        sparseArray.put(50018, list);
        sparseArray.put(50019, list2);
        this.g.apply(sparseArray);
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(final Map<String, Object> map) {
        oq oqVar = this.oq;
        if (oqVar == null || !oqVar.la() || map == null) {
            return;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.12
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.m((Map<String, Object>) map);
                }
            });
        } else {
            m(map);
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.cw.4
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.zw();
                }
            });
        } else {
            zw();
        }
    }
}
