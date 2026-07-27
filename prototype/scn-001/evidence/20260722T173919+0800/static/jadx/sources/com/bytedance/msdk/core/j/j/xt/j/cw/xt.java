package com.bytedance.msdk.core.j.j.xt.j.cw;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.gromore.R;
import com.bytedance.msdk.api.r.j.ae.tl;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.j.up.m;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.i.r;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends com.bytedance.msdk.xt.cw {
    private Function<SparseArray<Object>, Object> g;
    private Context jy;
    private oq oq;
    private com.bytedance.msdk.core.j.j.xt.j qv;
    private com.bytedance.msdk.api.j.xt vl;

    public xt(Context context, com.bytedance.msdk.core.j.j.xt.j jVar, Function<SparseArray<Object>, Object> function) {
        this.jy = context;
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
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40041).j(String.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    private void cb() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            function.apply(r.j().j(40060).j(Void.class).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ch(int i) {
        if (this.g != null) {
            this.g.apply(r.j().j(40013).j(Void.class).j(50007, Integer.valueOf(i)).xt());
        }
    }

    private double ej() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            Object objApply = function.apply(r.j().j(40051).j(Integer.class).xt());
            if (objApply instanceof Integer) {
                return ((Double) objApply).doubleValue();
            }
        }
        return 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fj() {
        if (this.g != null) {
            this.g.apply(r.j().j(40062).j(Void.class).xt());
        }
    }

    private int fk() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            Object objApply = function.apply(r.j().j(40048).j(Integer.class).xt());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        }
        return 0;
    }

    private String fz() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40045).j(String.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    private Integer gs() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.11
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return xt.this.lv();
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
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40042).j(String.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    private String id() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40044).j(String.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private int m106if() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return Integer.valueOf(xt.this.os());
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
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40043).j(String.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    private String lc() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40038).j(Long.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    private void lg() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            function.apply(r.j().j(40009).j(50009, this).j(Integer.class).xt());
        }
    }

    private String lo() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40033).j(String.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer lv() {
        if (this.g != null) {
            Object objApply = this.g.apply(r.j().j(SessionCommand.COMMAND_CODE_SESSION_SET_RATING).j(Boolean.class).xt());
            if ((objApply instanceof Boolean) && ((Boolean) objApply).booleanValue()) {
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
        Object objApply = this.g.apply(r.j().j(40015).j(Map.class).xt());
        return (!(objApply instanceof Map) || (obj = ((Map) objApply).get("request_id")) == null) ? "" : obj.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String mp() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? sh() : mz();
    }

    private String mz() {
        try {
            String str = (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.8
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return xt.this.mp();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            return str != null ? str : "";
        } catch (Exception e) {
            vl.j(e);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int os() {
        if (this.g != null) {
            Object objApply = this.g.apply(r.j().j(40053).j(Void.class).xt());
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
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            Object objApply = function.apply(r.j().j(40049).j(Integer.class).xt());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        }
        return 0;
    }

    private long pm() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            Object objApply = function.apply(r.j().j(40040).j(Long.class).xt());
            if (objApply instanceof Long) {
                return ((Long) objApply).longValue();
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int qf() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return 0;
        }
        Object objApply = function.apply(r.j().j(SessionCommand.COMMAND_CODE_SESSION_SKIP_BACKWARD).j(Integer.class).xt());
        if (objApply instanceof Integer) {
            Integer num = (Integer) objApply;
            if (num.intValue() != -1) {
                return num.intValue();
            }
        }
        return 0;
    }

    private String sh() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40004).j(String.class).xt());
        if (objApply instanceof String) {
            return objApply.toString();
        }
        return null;
    }

    private List<String> so() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            Object objApply = function.apply(r.j().j(40050).j(List.class).xt());
            if (objApply instanceof List) {
                return (List) objApply;
            }
        }
        return null;
    }

    private boolean to() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            Object objApply = function.apply(r.j().j(40052).j(Boolean.class).xt());
            if ((objApply instanceof Boolean) && ((Boolean) objApply).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private String ua() {
        try {
            return (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.2
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return xt.this.mm();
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
            this.g.apply(r.j().j(SessionCommand.COMMAND_CODE_SESSION_SET_MEDIA_URI).j(Void.class).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uo() {
        if (this.g != null) {
            this.g.apply(r.j().j(40064).j(Void.class).xt());
        }
    }

    private String ve() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40047).j(String.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    private int vm() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.7
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return Integer.valueOf(xt.this.qf());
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
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40032).j(String.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    private int vu() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            Object objApply = function.apply(r.j().j(40021).j(Integer.class).xt());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        }
        return 0;
    }

    private void x(int i) {
        if (this.g != null) {
            this.g.apply(r.j().j(40007).j(50007, Integer.valueOf(i)).j(Void.class).xt());
        }
    }

    private String xc() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40039).j(Long.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    private String xj() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40046).j(String.class).xt());
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zi() {
        if (this.g != null) {
            this.g.apply(r.j().j(40061).j(Void.class).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zw() {
        if (this.g != null) {
            this.g.apply(r.j().j(40063).j(Void.class).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw, com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 60018) {
            tl tlVar = this.xt;
            if (tlVar != null) {
                tlVar.xt();
            }
        } else if (i == 60019) {
            tl tlVar2 = this.xt;
            if (tlVar2 != null) {
                tlVar2.cw();
            }
        } else if (i == 60020) {
            tl tlVar3 = this.xt;
            if (tlVar3 != null) {
                tlVar3.r();
            }
        } else if (i == 60005) {
            tl tlVar4 = this.xt;
            if (tlVar4 != null) {
                tlVar4.up();
            }
        } else if (i == 60010) {
            com.bytedance.msdk.core.j.j.xt.j.m.xt xtVar = new com.bytedance.msdk.core.j.j.xt.j.m.xt((Function) pluginValueSet.objectValue(SessionCommand.COMMAND_CODE_LIBRARY_GET_SEARCH_RESULT, Function.class));
            tl tlVar5 = this.xt;
            if (tlVar5 != null) {
                tlVar5.j(new com.bytedance.msdk.api.j(xtVar.j(), xtVar.xt()));
            }
        } else if (i == 60004) {
            if (rh() == 5) {
                com.bytedance.msdk.api.r.j.cw.j jVar = this.m;
                if (jVar != null) {
                    jVar.j(null);
                }
            } else {
                com.bytedance.msdk.api.r.j.ae.xt xtVar2 = this.j;
                if (xtVar2 != null) {
                    xtVar2.j(null);
                }
            }
        } else if (i == 60009) {
            if (rh() == 5) {
                com.bytedance.msdk.api.r.j.cw.j jVar2 = this.m;
                if (jVar2 != null) {
                    jVar2.j();
                }
            } else {
                com.bytedance.msdk.api.r.j.ae.xt xtVar3 = this.j;
                if (xtVar3 != null) {
                    xtVar3.j();
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void av() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar == null || !jVar.cw()) {
            fj();
        } else {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.4
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.fj();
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
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.3
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.zi();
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
        m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.12
            @Override // java.lang.Runnable
            public void run() {
                xt.this.uh();
            }
        });
    }

    private void cw(List<View> list) {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            function.apply(r.j().j(40059).j(50021, list).j(Void.class).xt());
        }
    }

    private void xt(List<View> list) {
        if (TextUtils.isEmpty(fz())) {
            return;
        }
        cw(list);
    }

    @Override // com.bytedance.msdk.xt.cw
    public Integer m() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? lv() : gs();
    }

    @Override // com.bytedance.msdk.xt.cw
    public View oq() {
        if (!(com.bytedance.msdk.j.up.j.j(this.jy) instanceof Context)) {
            return null;
        }
        final FrameLayout frameLayoutJ = j(this.jy);
        if (frameLayoutJ != null) {
            frameLayoutJ.removeAllViews();
            frameLayoutJ.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            if (frameLayoutJ.getViewTreeObserver() != null) {
                frameLayoutJ.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.10
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        if (frameLayoutJ.getVisibility() == 0) {
                            xt.this.j(frameLayoutJ);
                            if (frameLayoutJ.getViewTreeObserver() != null) {
                                frameLayoutJ.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            }
                        }
                    }
                });
            }
        }
        return frameLayoutJ;
    }

    @Override // com.bytedance.msdk.xt.cw
    public int r() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? os() : m106if();
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean up() {
        if (this.g != null) {
            Object objApply = this.g.apply(r.j().j(40012).j(Boolean.class).xt());
            if ((objApply instanceof Boolean) && ((Boolean) objApply).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private ViewGroup xt(Context context) {
        if (this.g != null && context != null) {
            Object objApply = this.g.apply(r.j().j(40055).j(10000, context).j(ViewGroup.class).xt());
            if (objApply instanceof ViewGroup) {
                return (ViewGroup) objApply;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Map<String, Object> map) {
        if (this.g != null) {
            this.g.apply(r.j().j(40014).j(Void.class).j(50010, map).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(@NonNull final Activity activity, @NonNull final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, final com.bytedance.msdk.api.r.j.ae.oq oqVar, List<View> list4) {
        super.j(activity, viewGroup, list, list2, list3, oqVar, list4);
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.9
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.j(activity, viewGroup, (List<View>) list, (List<View>) list2, (List<View>) list3, oqVar);
                }
            });
        } else {
            j(activity, viewGroup, list, list2, list3, oqVar);
        }
    }

    private boolean cw(View view) {
        if (this.g != null) {
            Object objApply = this.g.apply(r.j().j(40054).j(50013, view).j(Boolean.class).xt());
            if ((objApply instanceof Boolean) && ((Boolean) objApply).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Context context, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.msdk.api.r.j.ae.oq oqVar) {
        ViewGroup viewGroupXt;
        Object tag;
        if (list3 != null) {
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            list2.addAll(list3);
        }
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
        j(context, viewGroupXt, ij(), list, list2);
        if (oqVar != null) {
            j(context, viewGroup, oqVar);
        } else {
            xt(list2);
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
                m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.13
                    @Override // java.lang.Runnable
                    public void run() {
                        xt.this.ch(iT);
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
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.6
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.uo();
                }
            });
        } else {
            uo();
        }
    }

    private void j(Context context, ViewGroup viewGroup, com.bytedance.msdk.api.r.j.ae.oq oqVar) {
        FrameLayout frameLayoutJ;
        if (viewGroup == null || oqVar == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(oqVar.ae);
        if (frameLayout != null && st() == 5 && (frameLayoutJ = j(context)) != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(frameLayoutJ, -1, -1);
            j(frameLayoutJ);
        }
        if (TextUtils.isEmpty(fz())) {
            return;
        }
        View viewFindViewById = viewGroup.findViewById(oqVar.r);
        ArrayList arrayList = new ArrayList();
        arrayList.add(viewFindViewById);
        cw(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(FrameLayout frameLayout) {
        Object obj;
        if (this.g != null) {
            r rVarJ = r.j().j(40058).j(50013, frameLayout).j(Void.class);
            com.bytedance.msdk.api.j.xt xtVar = this.vl;
            if (xtVar != null && xtVar.c() != null && (obj = this.vl.c().get(MediationConstant.KEY_GDT_VIDEO_OPTION)) != null) {
                rVarJ.j(50020, obj);
            }
            this.g.apply(rVarJ.xt());
        }
    }

    private FrameLayout j(Context context) {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null && context != null) {
            Object objApply = function.apply(r.j().j(40057).j(10000, context).j(FrameLayout.class).xt());
            if (objApply instanceof FrameLayout) {
                return (FrameLayout) objApply;
            }
        }
        return null;
    }

    private void j(Context context, ViewGroup viewGroup, FrameLayout.LayoutParams layoutParams, List<View> list, List<View> list2) {
        if (this.g == null || context == null) {
            return;
        }
        r.j().j(40056).j(Void.class).j(10000, context).j(50013, viewGroup).j(50017, layoutParams).j(50018, list).j(50019, list2);
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(final Map<String, Object> map) {
        oq oqVar = this.oq;
        if (oqVar == null || !oqVar.la() || map == null) {
            return;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.14
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.m((Map<String, Object>) map);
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
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.cw.xt.5
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.zw();
                }
            });
        } else {
            zw();
        }
    }
}
