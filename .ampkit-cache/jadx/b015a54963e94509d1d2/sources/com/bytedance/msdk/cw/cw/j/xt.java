package com.bytedance.msdk.cw.cw.j;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media2.session.SessionCommand;
import com.bytedance.msdk.core.r.r;
import com.bytedance.msdk.cw.cw.j.j;
import com.bytedance.msdk.tl.kt;
import com.bytedance.msdk.tl.la;
import com.bytedance.msdk.tl.p;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements j, com.bytedance.msdk.cw.xt.xt.j {
    private String ae;
    private List<Integer> g;
    Map<Integer, List<com.bytedance.msdk.core.oq.oq>> j;
    private com.bytedance.msdk.core.oq.xt m;
    private Handler oq;
    private com.bytedance.msdk.cw.ae.xt.j qv;
    protected long r;
    private com.bytedance.msdk.api.j.xt tl;
    private com.bytedance.msdk.cw.m.j.xt up;
    protected com.bytedance.msdk.cw.m.j.j xt;
    protected final List<com.bytedance.msdk.core.oq.oq> cw = new CopyOnWriteArrayList();
    private boolean vl = false;

    public xt() {
        Looper looperXt = com.bytedance.msdk.j.up.m.xt();
        if (looperXt != null) {
            this.oq = new Handler(looperXt) { // from class: com.bytedance.msdk.cw.cw.j.xt.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    xt.this.j(message);
                }
            };
        } else {
            com.bytedance.msdk.j.up.m.j();
            this.oq = new Handler(com.bytedance.msdk.j.up.m.xt()) { // from class: com.bytedance.msdk.cw.cw.j.xt.2
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    xt.this.j(message);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(int i) {
        if (i < 0) {
            return;
        }
        if (!com.bytedance.msdk.cw.tl.m.j(i, this.g)) {
            r(i);
            return;
        }
        int iHl = this.m.hl();
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "the " + i + " level is first level normal ad and ParallelNum:" + iHl);
        for (int i2 = 0; i2 < iHl; i2++) {
            r(i + i2);
        }
    }

    private void r(int i) {
        if (this.up.j() || up()) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "已经触发过成功、失败回调...");
            return;
        }
        if (this.up.m()) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "已经触发过destroy操作...");
            return;
        }
        if (xt()) {
            return;
        }
        if (i >= this.g.size()) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "第 " + i + " 层没有广告可以请求...");
            return;
        }
        int iIntValue = this.g.get(i).intValue();
        if (this.xt.cw(iIntValue)) {
            cw(i + 1);
            return;
        }
        if (com.bytedance.msdk.cw.tl.m.xt(iIntValue) && this.xt.xt() == -1) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "开启serverBidding exchange 请求....");
            j(this.j.get(Integer.valueOf(iIntValue)));
            j(i);
            return;
        }
        this.xt.xt(iIntValue);
        j(iIntValue, i);
        if (com.bytedance.msdk.cw.tl.m.cw(iIntValue) || com.bytedance.msdk.cw.tl.m.xt(iIntValue)) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "第 " + i + "层 ClientBidding,ServerBidding 广告，levelSort：" + iIntValue + "，同时请求下一层广告...");
            cw(i + 1);
        }
    }

    public boolean up() {
        if (this.up.xt()) {
            return (this.vl && com.bytedance.msdk.tl.xt.j.j(this.m)) ? false : true;
        }
        return false;
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void xt(j.InterfaceC0242j interfaceC0242j) {
        ((com.bytedance.msdk.core.r.m) com.bytedance.msdk.core.r.up.j()).j(this.up.uf(), this.r, this.tl, this.m, new r.j() { // from class: com.bytedance.msdk.cw.cw.j.xt.3
            @Override // com.bytedance.msdk.core.r.r.j
            public void j(com.bytedance.msdk.core.r.xt xtVar) {
                Map<Integer, List<com.bytedance.msdk.core.oq.oq>> map = xt.this.j;
                List<com.bytedance.msdk.core.oq.oq> list = map != null ? map.get(0) : null;
                xt xtVar2 = xt.this;
                xtVar2.j(xtVar2.tl, list, xtVar);
            }
        });
    }

    public boolean xt() {
        return xt(null, 3);
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void j(j.InterfaceC0242j interfaceC0242j) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = interfaceC0242j.j();
        this.up = xtVarJ;
        xtVarJ.j(this.oq);
        this.xt = this.up.jy();
        this.m = this.up.vl();
        com.bytedance.msdk.api.j.xt xtVarMi = this.up.mi();
        this.tl = xtVarMi;
        this.ae = xtVarMi.v();
        this.j = this.m.ch();
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        arrayList.addAll(this.j.keySet());
        com.bytedance.msdk.core.ae.xt.j(this.g);
        this.xt.j(this.g);
        this.xt.ae(this.m.f());
        List<com.bytedance.msdk.core.oq.oq> listJ = com.bytedance.msdk.cw.tl.m.j(this.m.ol());
        List<com.bytedance.msdk.core.oq.oq> listXt = com.bytedance.msdk.cw.tl.m.xt(this.m.ol());
        this.xt.tl(listJ == null ? 0 : listJ.size());
        this.xt.g(listXt == null ? 0 : listXt.size());
        Handler handler = this.oq;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(6, this.m.c());
        }
        if (!this.up.f()) {
            com.bytedance.msdk.up.m.j(this.tl, this.m.hh(), !this.up.v(), this.up.wq().j, 0, (Map<String, Object>) null);
        }
        if (this.m.vl()) {
            interfaceC0242j.j(interfaceC0242j.j());
        } else {
            if (com.bytedance.msdk.j.up.cw.xt()) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "开始加载广告 num:" + this.m.f());
            }
            cw(0);
        }
        com.bytedance.msdk.core.ws.xt.j(com.bytedance.msdk.core.xt.xt()).xt(1);
    }

    public boolean xt(com.bytedance.msdk.core.oq.oq oqVar, int i) {
        if (this.up.j() || up()) {
            return true;
        }
        if (this.xt.up()) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "触发总超时或全部代码位响应结束.....totalTimeout：" + this.xt.up() + "  allWtfFinish:" + this.xt.tl());
            if (p.j(this.up.ae()) && p.j(this.up.tl()) && p.j(this.up.oq())) {
                if (com.bytedance.msdk.tl.xt.j.xt(this.m)) {
                    com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "总加载时间超时.......isCallback:true");
                    if (com.bytedance.msdk.tl.xt.j.j(this.up, this.g, this.j)) {
                        cw();
                        return true;
                    }
                }
                this.vl = true;
                j(new com.bytedance.msdk.api.j(10003, com.bytedance.msdk.api.j.j(10003)));
            } else {
                cw();
            }
            return true;
        }
        if (this.xt.tl()) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "全部广告完成响应...");
            if (p.j(this.up.ae()) && p.j(this.up.tl()) && p.j(this.up.oq())) {
                j(new com.bytedance.msdk.api.j(20005, com.bytedance.msdk.api.j.j(20005)));
            } else {
                cw();
            }
            return true;
        }
        if (this.up.ws()) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "p层广告已经满足返回条件...");
            cw();
            return true;
        }
        if (!(this.m.p() && this.xt.cw()) && this.m.p()) {
            return false;
        }
        if (oqVar == null) {
            if (this.up.az() && this.up.i()) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "p层&普通层广告 已经满足返回条件 V1 .........");
                cw();
                return true;
            }
            if (!this.up.av() || !this.xt.g() || !this.xt.oq() || !this.up.w()) {
                return false;
            }
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "p层&普通&Bidding层广告 已经满足返回条件 V2 .........");
            cw();
            return true;
        }
        if (this.up.az() && this.up.i()) {
            for (com.bytedance.msdk.xt.cw cwVar : this.up.tl()) {
                com.bytedance.msdk.cw.ae.j.j jVarJ = com.bytedance.msdk.cw.ae.j.r.j(this.m);
                com.bytedance.msdk.cw.m.j.xt xtVar = this.up;
                Map<Integer, List<com.bytedance.msdk.core.oq.oq>> map = this.j;
                if (jVarJ.j(xtVar, cwVar, map == null ? null : map.get(Integer.valueOf(com.bytedance.msdk.cw.tl.m.j(this.m, cwVar))))) {
                    com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "p层&普通层广告 已经满足返回条件 V3 .........");
                    cw();
                    return true;
                }
            }
            return false;
        }
        if (!this.up.av() || !this.xt.g() || !this.xt.oq() || !this.up.w()) {
            return false;
        }
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "p层&普通&Bidding层广告 已经满足返回条件 V4 .........");
        cw();
        return true;
    }

    private void cw(com.bytedance.msdk.core.oq.oq oqVar, int i) {
        int i2;
        if (oqVar == null || this.oq == null) {
            return;
        }
        if (oqVar.gq()) {
            i2 = 1;
        } else if (oqVar.la() || oqVar.rn()) {
            i2 = 2;
        } else {
            i2 = oqVar.h() ? 3 : 4;
        }
        if (oqVar.uf()) {
            this.oq.removeMessages(i2, kt.j(i));
        } else {
            this.oq.removeMessages(i2);
        }
    }

    void cw() {
        this.vl = false;
        this.up.r();
    }

    private void cw(List<com.bytedance.msdk.xt.cw> list) {
        if (list == null) {
            return;
        }
        for (com.bytedance.msdk.xt.cw cwVar : list) {
            if (cwVar != null) {
                com.bytedance.msdk.core.up.xt.r.j().j(this.ae, new com.bytedance.msdk.core.up.xt.ae(cwVar, this.up.l(), this.tl));
            }
        }
    }

    void r() {
        this.up.up();
    }

    private void j(int i, int i2) {
        long jEd;
        Handler handler;
        Map<Integer, List<com.bytedance.msdk.core.oq.oq>> map = this.j;
        if (map == null) {
            return;
        }
        final List<com.bytedance.msdk.core.oq.oq> list = map.get(Integer.valueOf(i));
        StringBuilder sb = new StringBuilder();
        sb.append(com.bytedance.msdk.j.up.up.j(this.m));
        sb.append("loadLevelWaterFall start...执行当前加载层级 ：");
        sb.append(i2);
        sb.append(" levelSort:");
        sb.append(i);
        sb.append("  waterFallConfig.size:");
        sb.append(list == null ? 0 : list.size());
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, sb.toString());
        if (p.j(list)) {
            return;
        }
        this.xt.j(i, list.size());
        if (com.bytedance.msdk.cw.tl.m.cw(i)) {
            jEd = this.m.kt();
        } else {
            jEd = this.m.ed();
        }
        Message messageObtain = Message.obtain();
        if (com.bytedance.msdk.cw.tl.m.j(i)) {
            messageObtain.what = 1;
        } else if (com.bytedance.msdk.cw.tl.m.cw(i)) {
            messageObtain.what = 2;
        } else if (com.bytedance.msdk.cw.tl.m.xt(i)) {
            messageObtain.what = 3;
        } else {
            messageObtain.what = 4;
            messageObtain.obj = kt.j(i);
        }
        messageObtain.arg1 = i;
        Handler handler2 = this.oq;
        if (handler2 != null) {
            handler2.sendMessageDelayed(messageObtain, jEd);
        }
        long jUf = this.m.uf();
        if (jUf != 0 && (handler = this.oq) != null) {
            handler.removeMessages(5);
            this.oq.sendEmptyMessageDelayed(5, jUf);
        }
        for (final int i3 = 0; i3 < list.size(); i3++) {
            try {
                com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.cw.cw.j.xt.4
                    @Override // java.lang.Runnable
                    public void run() {
                        xt.this.j((com.bytedance.msdk.core.oq.oq) list.get(i3), list.size());
                    }
                });
                if (this.up.v()) {
                    this.up.a();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
        }
    }

    protected int xt(int i) {
        int iIndexOf;
        List<Integer> list = this.g;
        if (list == null || (iIndexOf = list.indexOf(Integer.valueOf(i))) == -1) {
            return -1;
        }
        return iIndexOf + 1;
    }

    private void xt(List<com.bytedance.msdk.xt.cw> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        String strQa = list.get(0).qa();
        if (list.get(0).ll() && com.bytedance.msdk.core.up.j.j.j().up(this.ae, strQa, this.tl.up()) == 1) {
            ArrayList arrayList = new ArrayList();
            for (com.bytedance.msdk.xt.cw cwVar : list) {
                if (cwVar != null) {
                    arrayList.add(new com.bytedance.msdk.core.up.xt.ae(cwVar, 0L, this.tl));
                }
            }
            if (arrayList.size() > 0) {
                com.bytedance.msdk.xt.cw cwVar2 = ((com.bytedance.msdk.core.up.xt.ae) arrayList.get(0)).j;
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==-- 广告复用:广告缓存成功 -------" + cwVar2.ff() + ", adType: " + com.bytedance.msdk.xt.j.j(cwVar2.om(), cwVar2.rh()) + ", adnSlotId: " + cwVar2.qa() + ", ad个数: " + arrayList.size());
                com.bytedance.msdk.core.up.j.j.j().j(strQa, (List<com.bytedance.msdk.core.up.xt.ae>) arrayList, false);
            }
        }
    }

    protected void j(com.bytedance.msdk.core.oq.oq oqVar, int i) {
        if (oqVar != null && this.tl != null) {
            j(oqVar.w(), oqVar.az(), oqVar.av(), com.bytedance.msdk.xt.j.j(this.tl.f(), oqVar.m()), 0, "广告请求中");
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "开始 某一层级的waterFallConfig请求 WaterFallConfig:" + oqVar.toString());
        com.bytedance.msdk.cw.m.xt.xt xtVarJ = com.bytedance.msdk.cw.m.xt.xt.j(oqVar, this);
        xtVarJ.cw(1);
        xtVarJ.xt(1);
        xtVarJ.j(i);
        xtVarJ.j(!this.up.v());
        xtVarJ.j(SystemClock.elapsedRealtime());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bytedance.msdk.cw.cw.xt.xt());
        arrayList.add(new com.bytedance.msdk.cw.cw.xt.r());
        arrayList.add(new com.bytedance.msdk.cw.cw.xt.m());
        arrayList.add(new com.bytedance.msdk.cw.cw.xt.cw());
        new com.bytedance.msdk.cw.cw.xt.up(arrayList).j(this.up, xtVarJ);
    }

    protected void j(final List<com.bytedance.msdk.core.oq.oq> list) {
        final Context context = this.up.getContext();
        if (context != null) {
            com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.cw.cw.j.xt.5
                @Override // java.lang.Runnable
                public void run() {
                    xt xtVar = xt.this;
                    xtVar.j(context, xtVar.tl, list, !xt.this.up.v());
                }
            });
        }
    }

    public void j(final int i) {
        com.bytedance.msdk.cw.ae.xt.j jVarJ = com.bytedance.msdk.cw.ae.xt.up.j(this.m);
        this.qv = jVarJ;
        Handler handler = this.oq;
        com.bytedance.msdk.core.oq.xt xtVar = this.m;
        jVarJ.j(handler, xtVar, new com.bytedance.msdk.cw.ae.xt.xt(xtVar, new Runnable() { // from class: com.bytedance.msdk.cw.cw.j.xt.6
            @Override // java.lang.Runnable
            public void run() {
                xt.this.cw(i + 1);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Message message) {
        int i = message.arg1;
        switch (message.what) {
            case 1:
            case 4:
                StringBuilder sb = new StringBuilder();
                sb.append(com.bytedance.msdk.j.up.up.j(this.m));
                sb.append(message.what == 1 ? "P层" : "普通层");
                sb.append("广告触发层超时.........levelSort:");
                sb.append(i);
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, sb.toString());
                this.xt.r(i);
                if (!xt()) {
                    cw(xt(i));
                }
                break;
            case 2:
            case 3:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(com.bytedance.msdk.j.up.up.j(this.m));
                sb2.append(message.what == 2 ? "ClientBidding层" : "ServerBidding层层");
                sb2.append("广告触发层超时.........levelSort:");
                sb2.append(i);
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, sb2.toString());
                this.xt.r(i);
                xt();
                break;
            case 5:
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "触发最小层超时.........levelSort:" + i);
                xt();
                break;
            case 6:
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "触发总超时.........");
                this.xt.r();
                this.up.wq().m = true;
                xt();
                break;
        }
    }

    @Override // com.bytedance.msdk.cw.xt.xt.j
    public void j(List<com.bytedance.msdk.xt.cw> list, com.bytedance.msdk.core.oq.oq oqVar) {
        if (p.j(list) || oqVar == null) {
            return;
        }
        j(list, this.m);
        j(oqVar.w(), oqVar.az(), oqVar.av(), com.bytedance.msdk.xt.j.j(oqVar.jy(), oqVar.m()), 0, "广告加载成功");
        com.bytedance.msdk.core.ae.cw.j(this.ae, oqVar, !p.xt(list) ? list.get(0) : null);
        xt(list);
        int iJ = com.bytedance.msdk.cw.tl.m.j(this.m, oqVar);
        if (oqVar.uf() && com.bytedance.msdk.cw.ae.j.j(this.xt, this.cw, oqVar.w())) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "返回的普通广告被server Bidding过滤了......slotId:" + oqVar.w());
            this.up.g().addAll(list);
            return;
        }
        com.bytedance.msdk.cw.tl.j.j(this.up, list, false);
        this.xt.j(iJ, oqVar.w());
        if (this.up.v()) {
            cw(list);
        }
        if (this.xt.up()) {
            j((List<com.bytedance.msdk.xt.cw>) null, new com.bytedance.msdk.api.j(SessionCommand.COMMAND_CODE_PLAYER_GET_PLAYLIST_METADATA, "load ad timeout !!!"));
        } else {
            j(list, (com.bytedance.msdk.api.j) null);
        }
        this.up.j(list);
        if (xt(oqVar, 1) || this.xt.m(iJ) != 0 || oqVar.wq()) {
            return;
        }
        int iXt = xt(iJ);
        cw(oqVar, iJ);
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "onAdLoaded levelSort: " + iJ + " 广告全部响应结束&不满足返回条件，直接请求下一层广告 nextIdx：" + iXt);
        cw(iXt);
    }

    @Override // com.bytedance.msdk.cw.xt.xt.j
    public void j(com.bytedance.msdk.api.j jVar, com.bytedance.msdk.core.oq.oq oqVar) {
        if (oqVar == null) {
            return;
        }
        j((List<com.bytedance.msdk.xt.cw>) null, jVar);
        if (jVar != null) {
            j(oqVar.w(), oqVar.i(), oqVar.av(), com.bytedance.msdk.xt.j.j(oqVar.jy(), oqVar.m()), jVar.cw, jVar.r);
        }
        com.bytedance.msdk.core.ae.cw.j(jVar, oqVar);
        if (oqVar.uf() && com.bytedance.msdk.cw.ae.j.j(this.xt, this.cw, oqVar.w())) {
            return;
        }
        int iJ = com.bytedance.msdk.cw.tl.m.j(this.m, oqVar);
        this.xt.j(iJ, oqVar.w());
        if (xt(oqVar, 2) || this.xt.up(iJ) || this.xt.m(iJ) != 0 || oqVar.wq()) {
            return;
        }
        int iXt = xt(iJ);
        cw(oqVar, iJ);
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "onAdFailed levelSort " + iJ + " 广告全部响应结束&不满足返回条件，直接请求下一层广告 nextIdx：" + iXt);
        cw(iXt);
    }

    @Override // com.bytedance.msdk.cw.xt.xt.j
    public void j() {
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "onAdVideoCache.....");
        r();
    }

    void j(com.bytedance.msdk.api.j jVar) {
        this.up.j(jVar);
    }

    void j(List<com.bytedance.msdk.xt.cw> list, com.bytedance.msdk.api.j jVar) {
        this.up.j(list, jVar);
    }

    protected void j(Context context, final com.bytedance.msdk.api.j.xt xtVar, final List<com.bytedance.msdk.core.oq.oq> list, boolean z) {
        com.bytedance.msdk.core.r.r rVarJ = com.bytedance.msdk.core.r.up.j();
        if (rVarJ != null) {
            this.xt.j(0);
            this.up.wq().r = true;
            com.bytedance.msdk.core.r.cw cwVar = new com.bytedance.msdk.core.r.cw();
            cwVar.j = xtVar;
            cwVar.xt = list;
            cwVar.r = this.m;
            cwVar.m = z;
            cwVar.up = xtVar != null ? xtVar.cw() : 1;
            rVarJ.j(this.up.tj(), context, cwVar, new r.j() { // from class: com.bytedance.msdk.cw.cw.j.xt.7
                @Override // com.bytedance.msdk.core.r.r.j
                public void j(com.bytedance.msdk.core.r.xt xtVar2) {
                    xt.this.j(xtVar, list, xtVar2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.msdk.api.j.xt xtVar, List<com.bytedance.msdk.core.oq.oq> list, com.bytedance.msdk.core.r.xt xtVar2) {
        com.bytedance.msdk.cw.ae.xt.j jVar;
        if (this.up != null && xtVar2 != null && !TextUtils.isEmpty(xtVar2.r)) {
            this.up.wq().j = xtVar2.r;
        }
        com.bytedance.msdk.core.oq.xt xtVar3 = this.m;
        if (xtVar3 != null && xtVar2 != null) {
            xtVar3.up().put("price_source", Integer.valueOf(xtVar2.jy));
        }
        if (xtVar2 != null) {
            com.bytedance.msdk.up.m.j(xtVar, xtVar2, this.xt.up() ? 1 : 0);
        }
        if (xtVar2 != null && !p.j(xtVar2.xt)) {
            this.xt.j(1);
            if (this.up.j() || this.up.xt()) {
                return;
            }
            this.cw.clear();
            this.cw.addAll(xtVar2.xt);
            Handler handler = this.oq;
            if (handler != null) {
                handler.removeMessages(1);
                this.oq.removeMessages(4);
                this.oq.removeMessages(5);
            }
            la.j(xtVar2.xt);
            this.j = com.bytedance.msdk.cw.tl.m.j(xtVar2.xt, this.m.qv());
            ArrayList arrayList = new ArrayList();
            this.g = arrayList;
            arrayList.addAll(this.j.keySet());
            com.bytedance.msdk.core.ae.xt.j(this.g);
            this.xt.j(this.g);
            this.xt.j(xtVar2.xt, com.bytedance.msdk.cw.tl.m.j(this.m.ol()), com.bytedance.msdk.cw.tl.m.cw(this.m.ol()));
            com.bytedance.msdk.cw.ae.j.j(this.m, this.up, xtVar2.xt);
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "serverBidding响应回来..........开始从头开始请求waterFallConfig  代码位总数量：" + xtVar2.xt.size());
            cw(0);
            xt();
        } else {
            this.xt.j(2);
            if (this.up.j() || this.up.xt()) {
                return;
            }
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "serverBidding响应失败了.......... ");
            this.xt.xt(0);
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    com.bytedance.msdk.core.oq.oq oqVar = list.get(i);
                    this.xt.j(com.bytedance.msdk.cw.tl.m.j(this.m, oqVar), oqVar.w());
                }
            }
            if (!xt() && (jVar = this.qv) != null) {
                jVar.j();
            }
        }
        if (this.m != null && xtVar2 != null) {
            com.bytedance.msdk.core.g.xt.r().j(xtVar2.vl, xtVar2.ws, this.m.rn(), this.m.la());
        }
        if (xtVar2 == null || !xtVar2.cw) {
            return;
        }
        com.bytedance.msdk.core.ws.xt.j(com.bytedance.msdk.core.xt.xt()).j().xt(1);
    }

    protected void j(List<com.bytedance.msdk.xt.cw> list, com.bytedance.msdk.core.oq.xt xtVar) {
        com.bytedance.msdk.core.g.r.j(list, xtVar);
        com.bytedance.msdk.core.xt.j.j(list, xtVar);
    }

    protected void j(String str, String str2, String str3, String str4, int i, String str5) {
        com.bytedance.msdk.api.xt xtVar = this.up.x().get(str);
        if (xtVar == null) {
            xtVar = new com.bytedance.msdk.api.xt();
        }
        xtVar.xt(str).cw(str2).r(str3).j(i).up(str5).j(str4);
        this.up.x().put(str, xtVar);
    }
}
