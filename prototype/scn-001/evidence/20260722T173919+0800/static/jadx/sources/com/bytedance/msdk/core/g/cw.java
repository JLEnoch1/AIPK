package com.bytedance.msdk.core.g;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    protected static List<oq> j(com.bytedance.msdk.core.oq.xt xtVar, String str) {
        return j(xtVar, str, 0.0d, 0.0d);
    }

    private static void xt(double d, double d2, double d3, com.bytedance.msdk.core.oq.xt xtVar, List<oq> list) {
        if (d2 < d3 || d2 <= 0.0d || d < xtVar.x()) {
            return;
        }
        if (d > xtVar.v() && d3 <= 0.0d) {
            list.addAll(xtVar.ol());
            return;
        }
        double dDoubleValue = BigDecimal.valueOf(d * d2).setScale(2, RoundingMode.HALF_UP).doubleValue();
        double dDoubleValue2 = BigDecimal.valueOf(d * d3).setScale(2, RoundingMode.HALF_UP).doubleValue();
        List<oq> listOl = xtVar.ol();
        double dV = -1.0d;
        double dV2 = -1.0d;
        for (int i = 0; i < listOl.size(); i++) {
            oq oqVar = listOl.get(i);
            if (oqVar.mi() == 0) {
                double dDoubleValue3 = BigDecimal.valueOf(oqVar.v()).setScale(2, RoundingMode.HALF_UP).doubleValue();
                if (dDoubleValue3 <= dDoubleValue && dDoubleValue3 >= dDoubleValue2) {
                    if (dV == -1.0d || dV < oqVar.v()) {
                        dV = oqVar.v();
                    }
                    if (dV2 == -1.0d || dV2 > oqVar.v()) {
                        dV2 = oqVar.v();
                    }
                    list.add(oqVar);
                }
            } else {
                list.add(oqVar);
            }
        }
        xtVar.up().put("max_ecpm", Double.valueOf(dV));
        xtVar.up().put("min_ecpm", Double.valueOf(dV2));
        xtVar.up().put("upper_cpm_x", Double.valueOf(dDoubleValue));
    }

    public static List<oq> j(com.bytedance.msdk.core.oq.xt xtVar, String str, double d, double d2) {
        int i;
        double dJ;
        if (xtVar == null || TextUtils.isEmpty(str)) {
            return null;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        com.bytedance.msdk.core.oq.r rVarUp = com.bytedance.msdk.core.xt.xt().up(str);
        if (rVarUp != null) {
            double dJ2 = rVarUp.j();
            double dXt = rVarUp.xt();
            int iCw = rVarUp.cw();
            if (xtVar.m() == 3 || xtVar.m() == 4) {
                i = 1;
                double[] dArrJ = xt.r().j(xtVar.m(), d, d2, xtVar.la(), str);
                double d3 = dArrJ[0];
                xtVar.up().put("price_from", Integer.valueOf((int) dArrJ[1]));
                dJ = d3;
            } else {
                dJ = xtVar.m() == 2 ? xt.r().j(3, str, iCw) : 0.0d;
                i = 1;
            }
            if (!rVarUp.up() && dJ > 0.0d) {
                if (rVarUp.getType() == i) {
                    xt(dJ, dJ2, dXt, xtVar, copyOnWriteArrayList);
                } else if (rVarUp.getType() == 2) {
                    j(dJ, dJ2, dXt, xtVar, copyOnWriteArrayList);
                }
                List<com.bytedance.msdk.core.oq.cw> listM = com.bytedance.msdk.core.xt.xt().m(String.valueOf(xtVar.wq()));
                if (listM != null) {
                    Iterator<com.bytedance.msdk.core.oq.cw> it = listM.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        com.bytedance.msdk.core.oq.cw next = it.next();
                        if (dJ > next.m() && dJ <= next.up()) {
                            xtVar.up().put("user_label_value", next);
                            break;
                        }
                    }
                }
            }
            xtVar.up().put("rule_id", rVarUp.r());
            xtVar.up().put(MediationConstant.KEY_ECPM, Double.valueOf(dJ));
            xtVar.up().put("rule_in_use", Integer.valueOf(copyOnWriteArrayList.size() == 0 ? 0 : 1));
            xtVar.up().put("group_type", Integer.valueOf(xtVar.m()));
        }
        if (com.bytedance.msdk.j.up.cw.xt()) {
            if (copyOnWriteArrayList.size() != 0) {
                for (int i2 = 0; i2 < copyOnWriteArrayList.size(); i2++) {
                    com.bytedance.msdk.j.up.cw.j("DynamicRuleCalculate", "rit：" + ((oq) copyOnWriteArrayList.get(i2)).w() + ",level：" + ((oq) copyOnWriteArrayList.get(i2)).x());
                }
            } else {
                com.bytedance.msdk.j.up.cw.j("DynamicRuleCalculate", "走原waterfall，inUse ： 不生效");
            }
        }
        return copyOnWriteArrayList.size() != 0 ? copyOnWriteArrayList : xtVar.ol();
    }

    private static void j(double d, double d2, double d3, com.bytedance.msdk.core.oq.xt xtVar, List<oq> list) {
        if (xtVar == null || d2 == 0.0d || d < xtVar.x()) {
            return;
        }
        if (d > xtVar.v() && d3 <= 0.0d) {
            list.addAll(xtVar.ol());
        } else {
            j(xtVar, d, d2, d3, list);
        }
    }

    public static void j(com.bytedance.msdk.core.oq.xt xtVar, double d, double d2, double d3, List<oq> list) {
        Map<Integer, List<oq>> mapRh = xtVar.rh();
        if (mapRh != null) {
            ArrayList arrayList = new ArrayList(mapRh.keySet());
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((Integer) arrayList.get(i2)).intValue() > 0) {
                    arrayList2.add(arrayList.get(i2));
                } else {
                    List<oq> list2 = mapRh.get(arrayList.get(i2));
                    if (list2 != null) {
                        list.addAll(list2);
                    }
                }
            }
            com.bytedance.msdk.core.ae.xt.j(arrayList2);
            int size = arrayList2.size();
            if (size <= 0) {
                return;
            }
            int iMax = -1;
            int iMin = size;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                double d4 = i3;
                List<oq> list3 = mapRh.get(arrayList2.get(i3));
                if (list3 != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= list3.size()) {
                            break;
                        }
                        oq oqVar = list3.get(i4);
                        if (oqVar != null && oqVar.mi() == 0) {
                            double dDoubleValue = BigDecimal.valueOf(oqVar.v()).setScale(2, RoundingMode.HALF_UP).doubleValue();
                            if (d == dDoubleValue) {
                                if (iMax < 0) {
                                    iMax = Math.max((int) (d4 - d2), 0);
                                }
                                if (iMin == size || d == dDoubleValue) {
                                    if (d3 > 0.0d) {
                                        iMin = Math.min((int) (d4 + d3), size - 1);
                                    }
                                }
                            } else if (d > dDoubleValue) {
                                if (iMax < 0) {
                                    iMax = Math.max((int) Math.ceil(((d4 + (d4 - 1.0d)) / 2.0d) - d2), 0);
                                }
                                if (iMin == size) {
                                    if (d3 > 0.0d) {
                                        iMin = Math.min((int) Math.floor(((d4 + (d4 - 1.0d)) / 2.0d) + d3), size - 1);
                                    }
                                }
                            }
                        }
                        i4++;
                    }
                    iMin = size - 1;
                }
            }
            if (iMax < 0) {
                iMax = 0;
            }
            if (iMin >= size) {
                iMin = size - 1;
            }
            int i5 = iMax;
            double d5 = -1.0d;
            double dV = -1.0d;
            double dV2 = -1.0d;
            while (i5 <= iMin) {
                List<oq> list4 = mapRh.get(arrayList2.get(i5));
                if (list4 != null && list4.size() != 0) {
                    while (i < list4.size()) {
                        oq oqVar2 = list4.get(i);
                        if (oqVar2 != null) {
                            if (dV < oqVar2.v() || dV == -1.0d) {
                                dV = oqVar2.v();
                            }
                            if (dV2 > oqVar2.v() || dV2 == -1.0d) {
                                dV2 = oqVar2.v();
                            }
                            list.add(oqVar2);
                            if (i5 == iMax) {
                                d5 = dV;
                            }
                        }
                        i++;
                    }
                }
                i5++;
                i = 0;
            }
            xtVar.up().put("upper_cpm_x", Double.valueOf(d5));
            xtVar.up().put("max_ecpm", Double.valueOf(dV));
            xtVar.up().put("min_ecpm", Double.valueOf(dV2));
        }
    }
}
