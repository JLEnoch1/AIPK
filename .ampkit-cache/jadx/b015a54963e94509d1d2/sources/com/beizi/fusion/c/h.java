package com.beizi.fusion.c;

import android.content.Context;
import android.view.ViewGroup;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import com.beizi.fusion.tool.ao;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class h extends d {
    private int r;
    private boolean s;
    private boolean t;

    public h(Context context, String str, com.beizi.fusion.a aVar, long j, int i) {
        super(context, str, aVar, j);
        this.r = i;
    }

    public int A() {
        String strI;
        com.beizi.fusion.work.a aVar = this.i;
        if (aVar == null || (strI = aVar.i()) == null) {
            return -1;
        }
        try {
            return Integer.parseInt(strI);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public void B() {
        j();
    }

    public void C() {
        k();
    }

    @Override // com.beizi.fusion.c.d
    public com.beizi.fusion.work.a a(AdSpacesBean.ForwardBean forwardBean, String str, AdSpacesBean.BuyerBean buyerBean, List<AdSpacesBean.RenderViewBean> list, com.beizi.fusion.work.a aVar) {
        return (ao.b().equalsIgnoreCase(str) || "BEIZI".equalsIgnoreCase(str)) ? new com.beizi.fusion.work.c.b(this.f7209b, this.f, forwardBean.getSleepTime(), buyerBean, forwardBean, this, this.r, this.s, this.t) : aVar;
    }

    public void b(boolean z) {
        this.s = z;
    }

    @Override // com.beizi.fusion.c.d
    protected void c() {
        AppEventId.getInstance(d.f7208a).setAppNativeRequest(this.m);
        EventBean eventBean = this.f7210c;
        if (eventBean != null) {
            eventBean.setAdType("5");
        }
    }

    public void y() {
        a((ViewGroup) null);
    }

    public boolean z() {
        return this.l;
    }

    public void c(boolean z) {
        this.t = z;
    }
}
