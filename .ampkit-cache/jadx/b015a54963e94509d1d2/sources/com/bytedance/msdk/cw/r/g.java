package com.bytedance.msdk.cw.r;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media2.session.SessionCommand;
import com.bytedance.msdk.cw.cw.j.j;
import com.bytedance.msdk.tl.p;
import com.bytedance.msdk.xt.cw;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class g extends xt {
    private j.InterfaceC0242j av;
    private boolean i;
    private com.bytedance.msdk.api.r.j.ae.r j;
    private com.bytedance.msdk.api.r.j.cw xt;

    public g(Context context) {
        super(context);
        this.i = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(com.bytedance.msdk.xt.cw cwVar) {
        com.bytedance.msdk.core.oq.xt xtVar;
        if (this.m.sm() || cwVar == null || cwVar.pz() == 7 || (cwVar instanceof com.bytedance.msdk.api.r.j.xt.xt) || (xtVar = this.ae) == null || xtVar.vl()) {
            return;
        }
        com.bytedance.msdk.core.up.xt.r.j().xt(this.tl.get(), this.up, this.m.up());
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void ae() {
        List<com.bytedance.msdk.xt.cw> listKt;
        List<com.bytedance.msdk.xt.cw> listJ;
        if (this.j == null || (listJ = j((listKt = this.cw.kt()), this.m.a())) == null || listJ.size() <= 0) {
            return;
        }
        if (com.bytedance.msdk.j.up.cw.xt()) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "返回给外部开发者的广告数量：sumList.size=" + listJ.size());
        }
        CopyOnWriteArrayList<com.bytedance.msdk.xt.cw> copyOnWriteArrayList = new CopyOnWriteArrayList<>(listKt);
        for (com.bytedance.msdk.xt.cw cwVar : listJ) {
            if (cwVar != null) {
                cwVar.up(true);
                if (cwVar.ll() && com.bytedance.msdk.core.up.j.j.j().r(this.up, cwVar.qa(), this.m.up())) {
                    com.bytedance.msdk.cw.tl.up.j(cwVar, this.up, cwVar.qa());
                    j(copyOnWriteArrayList, cwVar);
                }
                j(this.cw.ae(), cwVar);
                j(this.cw.tl(), cwVar);
                j(this.cw.g(), cwVar);
                j(this.cw.oq(), cwVar);
            }
        }
        com.bytedance.msdk.core.up.j.j jVarJ = com.bytedance.msdk.core.up.j.j.j();
        String str = this.up;
        com.bytedance.msdk.api.j.xt xtVar = this.m;
        jVarJ.j(copyOnWriteArrayList, str, xtVar, xtVar.up(), null);
        this.j.j(listJ);
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void xt(@NonNull com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.api.r.j.cw cwVar;
        com.bytedance.msdk.api.r.j.ae.r rVar = this.j;
        if (rVar != null) {
            rVar.j(jVar);
            if (this.qv != 0 || (cwVar = this.xt) == null) {
                return;
            }
            this.qv = 2;
            cwVar.j(jVar);
        }
    }

    public void j(com.bytedance.msdk.api.j.xt xtVar, @NonNull com.bytedance.msdk.api.r.j.ae.r rVar) {
        j(xtVar);
        this.j = rVar;
        g();
    }

    private void cw(List<com.bytedance.msdk.xt.cw> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList<com.bytedance.msdk.xt.cw> arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        list.clear();
        for (com.bytedance.msdk.xt.cw cwVar : arrayList) {
            if (cwVar != null && !cwVar.qb() && cwVar.wq(this.up)) {
                list.add(cwVar);
            }
        }
    }

    private boolean xt(String str, List<com.bytedance.msdk.xt.cw> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (com.bytedance.msdk.xt.cw cwVar : list) {
            if (cwVar != null && TextUtils.equals(str, cwVar.qa())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void j(@Nullable List<com.bytedance.msdk.xt.cw> list, @Nullable com.bytedance.msdk.api.j jVar) {
        super.j(list, jVar);
        if (!(this.j instanceof com.bytedance.msdk.api.r.j.ae.ae) || p.j(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.msdk.xt.cw cwVar : list) {
            cwVar.j(new cw.j() { // from class: com.bytedance.msdk.cw.r.g.1
                @Override // com.bytedance.msdk.xt.cw.j
                public void j() {
                    g.this.vl = true;
                }

                @Override // com.bytedance.msdk.xt.cw.j
                public void j(com.bytedance.msdk.xt.cw cwVar2) {
                    g.this.j(cwVar2, false);
                }
            });
            arrayList.add(cwVar);
        }
    }

    private void cw() {
        try {
            List<com.bytedance.msdk.core.oq.oq> listXt = xt();
            if (listXt == null || listXt.size() <= 0) {
                return;
            }
            for (com.bytedance.msdk.core.oq.oq oqVar : listXt) {
                if (oqVar != null) {
                    String strW = oqVar.w();
                    if (com.bytedance.msdk.core.up.j.j.j().r(this.up, strW, this.m.up())) {
                        if (oqVar.mi() == 100) {
                            j(strW, this.cw.ae());
                        } else if (oqVar.mi() == 0) {
                            j(strW, this.cw.tl());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void j(@Nullable String str) {
        com.bytedance.msdk.api.r.j.cw cwVar;
        if (this.qv != 0 || (cwVar = this.xt) == null) {
            return;
        }
        this.qv = 1;
        cwVar.j(str);
    }

    public void j(String str, com.bytedance.msdk.api.r.j.ae.r rVar) {
        if (this.qv != 1) {
            if (rVar != null) {
                rVar.j(new com.bytedance.msdk.api.j(SessionCommand.COMMAND_CODE_PLAYER_REPLACE_PLAYLIST_ITEM, com.bytedance.msdk.api.j.j(SessionCommand.COMMAND_CODE_PLAYER_REPLACE_PLAYLIST_ITEM)));
            }
        } else if (this.oq) {
            if (rVar != null) {
                rVar.j(new com.bytedance.msdk.api.j(40047, com.bytedance.msdk.api.j.j(40047)));
            }
        } else {
            this.oq = true;
            this.j = rVar;
            j.InterfaceC0242j interfaceC0242j = this.av;
            if (interfaceC0242j != null) {
                interfaceC0242j.j(str);
            }
        }
    }

    public void j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.api.r.j.cw cwVar) {
        j(xtVar);
        this.xt = cwVar;
        if (this.cw.vl() != null && this.cw.vl().vl()) {
            this.av = g();
        } else if (cwVar != null) {
            cwVar.j(new com.bytedance.msdk.api.j(SessionCommand.COMMAND_CODE_PLAYER_REMOVE_PLAYLIST_ITEM, com.bytedance.msdk.api.j.j(SessionCommand.COMMAND_CODE_PLAYER_REMOVE_PLAYLIST_ITEM)));
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt
    public void j() {
        this.j = null;
    }

    private List<com.bytedance.msdk.xt.cw> j(List<com.bytedance.msdk.xt.cw> list, int i) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        cw(list);
        cw();
        ArrayList arrayList = new ArrayList();
        Iterator<com.bytedance.msdk.xt.cw> it = list.iterator();
        while (it.hasNext() && arrayList.size() < i) {
            com.bytedance.msdk.xt.cw next = it.next();
            arrayList.add(next);
            if (com.bytedance.msdk.j.up.cw.xt()) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "");
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW) + "返回给开发者最终广告：slotId=" + next.qa() + ",slotType:" + next.xw() + ",cpm=" + next.t() + ",广告类型：" + com.bytedance.msdk.xt.j.j(next.pz()) + ",ImageMode=" + next.st() + ",showSort=" + next.d() + ",isExpressAd=" + next.aq());
            }
            next.j(new cw.j() { // from class: com.bytedance.msdk.cw.r.g.2
                @Override // com.bytedance.msdk.xt.cw.j
                public void j() {
                    g.this.vl = true;
                }

                @Override // com.bytedance.msdk.xt.cw.j
                public void j(com.bytedance.msdk.xt.cw cwVar) {
                    boolean z;
                    com.bytedance.msdk.core.up.xt.r rVarJ = com.bytedance.msdk.core.up.xt.r.j();
                    g gVar = g.this;
                    if (rVarJ.cw(gVar.up, gVar.m.up()) || g.this.i) {
                        z = false;
                    } else {
                        z = true;
                        g.this.i = true;
                    }
                    g.this.j(cwVar, z);
                    g.this.cw(cwVar);
                }
            });
            it.remove();
        }
        com.bytedance.msdk.cw.up.j jVarJ = com.bytedance.msdk.cw.up.j.j();
        com.bytedance.msdk.api.j.xt xtVar = this.m;
        jVarJ.j(xtVar, com.bytedance.msdk.cw.up.j.j(xtVar, arrayList, list));
        j(arrayList);
        return arrayList;
    }

    public void j(com.bytedance.msdk.xt.cw cwVar, boolean z) {
        if (cwVar != null && cwVar.ll() && com.bytedance.msdk.core.up.j.j.j().r(this.up, cwVar.qa(), this.m.up())) {
            com.bytedance.msdk.core.up.j.j.j().j(cwVar.qa(), this.m, this.cw.p(), z, this.cw.h(), this.cw.wq(), this.tl.get());
        }
    }

    private void j(CopyOnWriteArrayList<com.bytedance.msdk.xt.cw> copyOnWriteArrayList, com.bytedance.msdk.xt.cw cwVar) {
        for (com.bytedance.msdk.xt.cw cwVar2 : copyOnWriteArrayList) {
            if (cwVar2 == cwVar && cwVar2 != null) {
                copyOnWriteArrayList.remove(cwVar2);
            }
        }
    }

    private void j(String str, List<com.bytedance.msdk.xt.cw> list) {
        com.bytedance.msdk.xt.cw cwVar;
        if (xt(str, list) || com.bytedance.msdk.core.up.j.j.j().j(str, this.m, false) != 3) {
            return;
        }
        com.bytedance.msdk.core.up.j.j jVarJ = com.bytedance.msdk.core.up.j.j.j();
        com.bytedance.msdk.api.j.xt xtVar = this.m;
        List<com.bytedance.msdk.core.up.xt.ae> listJ = jVarJ.j(str, xtVar, xtVar.up());
        if (listJ == null || listJ.size() <= 0) {
            return;
        }
        for (com.bytedance.msdk.core.up.xt.ae aeVar : listJ) {
            if (aeVar != null && (cwVar = aeVar.j) != null && !cwVar.qb() && aeVar.j.wq(this.up)) {
                list.add(aeVar.j);
                xt(aeVar.j);
            }
        }
    }
}
