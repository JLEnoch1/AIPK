package com.mob.commons.a;

import android.os.Build;
import com.mob.MobSDK;
import com.mob.commons.C0759r;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class b extends c {
    public b() {
        super(C0759r.b("0022eeeh"), 0L, C0759r.b("005=eeehdi2ci"), 86400L, c.a(C0759r.b("0022eeeh"), (Long) 0L));
    }

    private void m() {
        DH.RequestBuilder mnbclfo = DH.requester(MobSDK.getContext()).getCarrier().getCarrierName().getMnbclfo();
        final int i = Build.VERSION.SDK_INT;
        mnbclfo.getACIfo().request(new DH.DHResponder() { // from class: com.mob.commons.a.b.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                int i2;
                HashMap<String, Object> map;
                HashMap map2;
                int iIntValue;
                int i3;
                long j;
                int i4;
                int iIntValue2;
                int iIntValue3;
                int iIntValue4;
                int iIntValue5;
                int i5;
                try {
                    i2 = Integer.parseInt(dHResponse.getCarrier());
                } catch (Throwable unused) {
                    i2 = -1;
                }
                if (i < 17 || dHResponse.getACIfo() == null || dHResponse.getACIfo().isEmpty()) {
                    map = null;
                    map2 = dHResponse.getCLoc() != null ? (HashMap) dHResponse.getCLoc() : null;
                } else {
                    ArrayList<HashMap<String, Object>> aCIfo = dHResponse.getACIfo();
                    map = new HashMap<>();
                    map.put("bsd", aCIfo);
                    HashMap<String, Object> map3 = aCIfo.get(0);
                    map2 = new HashMap();
                    if (((Integer) map3.get(C0759r.b("004hBdb;ie"))).intValue() == 2) {
                        map2.put(C0759r.b("0167dccbce]cYdcReff+edcj7bchAchcj'd"), 1);
                        map2.put(C0759r.b("003%eechcb"), map3.get(C0759r.b("004beff")));
                        map2.put(C0759r.b("003 ehchcb"), map3.get(C0759r.b("003 ehchcb")));
                        map2.put(C0759r.b("003dTchcb"), map3.get(C0759r.b("003dTchcb")));
                        map2.put(C0759r.b("003fch"), map3.get(C0759r.b("003fch")));
                        map2.put(C0759r.b("003f2cjBd"), map3.get(C0759r.b("003f2cjBd")));
                    } else {
                        map2.put(C0759r.b("016NdccbceFc5dc0eff0edcjFbch<chcjUd"), -1);
                        map2.put(C0759r.b("003i[ehHb"), map3.get(C0759r.b("003i[ehHb")));
                        map2.put(C0759r.b("003fcb"), map3.get(C0759r.b("003fcb")));
                        map2.put(C0759r.b("004beff"), map3.get(C0759r.b("004beff")));
                    }
                }
                if (map2 != null) {
                    if (((Integer) ResHelper.forceCast(map2.get(C0759r.b("016%dccbceYc.dcOeff[edcj=bchQchcj<d")), -1)).intValue() == 1) {
                        int iIntValue6 = ((Integer) ResHelper.forceCast(map2.get(C0759r.b("003fch")), -1)).intValue();
                        j = -1;
                        iIntValue4 = ((Integer) ResHelper.forceCast(map2.get(C0759r.b("003fNcj.d")), -1)).intValue();
                        iIntValue5 = ((Integer) ResHelper.forceCast(map2.get(C0759r.b("003*eechcb")), -1)).intValue();
                        iIntValue2 = ((Integer) ResHelper.forceCast(map2.get(C0759r.b("003.ehchcb")), -1)).intValue();
                        iIntValue3 = ((Integer) ResHelper.forceCast(map2.get(C0759r.b("003dBchcb")), -1)).intValue();
                        i3 = -1;
                        i4 = iIntValue6;
                        iIntValue = -1;
                    } else {
                        iIntValue = ((Integer) ResHelper.forceCast(map2.get(C0759r.b("003iJeh@b")), -1)).intValue();
                        int iIntValue7 = ((Integer) ResHelper.forceCast(map2.get(C0759r.b("003fcb")), -1)).intValue();
                        long jLongValue = ((Long) ResHelper.forceCast(map2.get(C0759r.b("004beff")), -1L)).longValue();
                        i3 = iIntValue7;
                        j = jLongValue;
                        i4 = -1;
                        iIntValue2 = -1;
                        iIntValue3 = -1;
                        iIntValue4 = -1;
                        iIntValue5 = -1;
                    }
                    if (i2 != -1 && i3 != -1 && j != -1) {
                        if (map == null) {
                            map = new HashMap<>();
                        }
                        map.put(C0759r.b("003fcb"), Integer.valueOf(i3));
                        map.put(C0759r.b("004beff"), Long.valueOf(j));
                        if (iIntValue != -1) {
                            map.put(C0759r.b("003i9eh.b"), Integer.valueOf(iIntValue));
                        }
                    }
                    if (i2 != -1 && (i5 = iIntValue5) != -1 && iIntValue2 != -1 && iIntValue3 != -1) {
                        if (map == null) {
                            map = new HashMap<>();
                        }
                        map.put(C0759r.b("003%eechcb"), Integer.valueOf(i5));
                        map.put(C0759r.b("003%ehchcb"), Integer.valueOf(iIntValue2));
                        map.put(C0759r.b("003d5chcb"), Integer.valueOf(iIntValue3));
                        if (i4 != -1) {
                            map.put(C0759r.b("003fch"), Integer.valueOf(i4));
                        }
                        if (iIntValue4 != -1) {
                            map.put(C0759r.b("003fNcjOd"), Integer.valueOf(iIntValue4));
                        }
                    }
                    if (map != null) {
                        map.put(C0759r.b("007bc:cicich2e<ci"), Integer.valueOf(i2));
                        map.put(C0759r.b("0092ehchcecj]idcLcePe"), dHResponse.getCarrierName());
                        ArrayList<HashMap<String, Object>> mnbclfo2 = dHResponse.getMnbclfo();
                        if (mnbclfo2 != null && mnbclfo2.size() > 0) {
                            map.put(C0759r.b("006decPcieedb"), mnbclfo2);
                        }
                        b.this.a("BSIOMT", map, true);
                    }
                }
            }
        });
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        m();
    }
}
