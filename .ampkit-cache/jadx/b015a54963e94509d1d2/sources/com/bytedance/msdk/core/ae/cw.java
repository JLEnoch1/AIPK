package com.bytedance.msdk.core.ae;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.msdk.core.j.j.up;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.m.xt.r;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.la;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import defpackage.o95;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static String cw = "KEY_LOAD_SEQ_TIME";
    private static Comparator<com.bytedance.msdk.xt.cw> j = null;
    private static String xt = "KEY_LOAD_SEQ";

    public static String cw() {
        return UUID.randomUUID().toString();
    }

    public static Comparator<com.bytedance.msdk.xt.cw> j() {
        Comparator<com.bytedance.msdk.xt.cw> comparator = j;
        return comparator != null ? comparator : xt();
    }

    public static int r() {
        long jXt = l.j((String) null, com.bytedance.msdk.core.xt.getContext()).xt(cw, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zJ = j(new Date(jXt), new Date(jCurrentTimeMillis));
        l.j((String) null, com.bytedance.msdk.core.xt.getContext()).j(cw, jCurrentTimeMillis);
        int iXt = (zJ ? l.j((String) null, com.bytedance.msdk.core.xt.getContext()).xt(xt, 0) : 0) + 1;
        l.j((String) null, com.bytedance.msdk.core.xt.getContext()).j(xt, iXt);
        return iXt;
    }

    public static Comparator<com.bytedance.msdk.xt.cw> xt() {
        Comparator<com.bytedance.msdk.xt.cw> comparator = new Comparator<com.bytedance.msdk.xt.cw>() { // from class: com.bytedance.msdk.core.ae.cw.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.xt.cw cwVar2) {
                if (cwVar.t() > cwVar2.t()) {
                    return -1;
                }
                if (cwVar.t() < cwVar2.t()) {
                    return 1;
                }
                return (cwVar.t() == cwVar2.t() && cwVar.pz() == 1) ? -1 : 0;
            }
        };
        j = comparator;
        return comparator;
    }

    public static boolean xt(String str) {
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String xt(oq oqVar) {
        String str;
        String str2 = "";
        if (oqVar == null) {
            return "";
        }
        String strAz = oqVar.az();
        strAz.hashCode();
        switch (strAz) {
            case "klevin":
                str = "com.bytedance.msdk.adapter.klevin.Klevin";
                break;
            case "pangle":
                str = "com.bytedance.msdk.adapter.pangle_csjm.Pangle";
                break;
            case "sigmob":
                str = "com.bytedance.msdk.adapter.sigmob.Sigmob";
                break;
            case "xiaomi":
                str = "com.bytedance.msdk.adapter.xiaomi.Xiaomi";
                break;
            case "ks":
                str = "com.bytedance.msdk.adapter.ks.Ks";
                break;
            case "gdt":
                str = "com.bytedance.msdk.adapter.gdt.Gdt";
                break;
            case "admob":
                str = "com.bytedance.msdk.adapter.admob.Admob";
                break;
            case "baidu":
                str = "com.bytedance.msdk.adapter.baidu.Baidu";
                break;
            case "unity":
                str = "com.bytedance.msdk.adapter.unity.Unity";
                break;
            case "mintegral":
                str = "com.bytedance.msdk.adapter.mintegral.Mintegral";
                break;
            default:
                str = "";
                break;
        }
        int iM = oqVar.m();
        switch (oqVar.jy()) {
            case 1:
                str2 = "BannerLoader";
                break;
            case 2:
                str2 = "InterstitialLoader";
                break;
            case 3:
                str2 = "SplashLoader";
                break;
            case 5:
                str2 = "NativeLoader";
                if (iM != 4) {
                    if (iM == 5) {
                        str2 = "DrawLoader";
                        break;
                    } else if (iM == 3) {
                    }
                }
                break;
            case 7:
                str2 = "RewardLoader";
                if (iM != 6 && iM == 7) {
                    str2 = "FullVideoLoader";
                }
                break;
            case 8:
                str2 = "FullVideoLoader";
                break;
            case 10:
                if (iM != 1) {
                    if (iM == 2) {
                        str2 = "FullVideoLoader";
                    }
                    break;
                }
                break;
        }
        return str + str2;
    }

    public static void j(List<com.bytedance.msdk.xt.cw> list, Comparator<com.bytedance.msdk.xt.cw> comparator) {
        if (comparator == null) {
            la.j(list);
        } else {
            la.j(list, comparator);
        }
    }

    public static String j(String str, String str2, String str3) {
        if (TextUtils.equals(MediationConstant.ADN_PANGLE, com.bytedance.msdk.xt.j.j(str2)) && com.bytedance.msdk.core.j.qv().uf()) {
            return "com.bytedance.msdk.adapter.panglecustom.".concat(String.valueOf(String.format(str, "PangleCustom", str3)));
        }
        return "com.bytedance.msdk.adapter." + com.bytedance.msdk.xt.j.j(str2) + "." + String.format(str, str2, str3);
    }

    private static boolean xt(String str, com.bytedance.msdk.xt.cw cwVar) {
        if (cwVar == null) {
            return false;
        }
        com.bytedance.msdk.core.oq.xt xtVarJ = com.bytedance.msdk.core.xt.xt().j(str, cwVar.om(), 101);
        return com.bytedance.msdk.core.xt.xt().xt(str, cwVar.om()) && xtVarJ != null && xtVarJ.gq() != null && xtVarJ.gq().size() > 0 && xtVarJ.ch() != null && xtVarJ.ch().size() > 0;
    }

    public static boolean j(oq oqVar) {
        if (oqVar != null && TextUtils.equals(oqVar.az(), MediationConstant.ADN_PANGLE)) {
            return true;
        }
        if (oqVar != null && up.j(oqVar.az())) {
            return true;
        }
        if (oqVar == null) {
            return false;
        }
        Function<SparseArray<Object>, Object> functionAe = com.bytedance.msdk.core.qv.j.j().ae();
        if (functionAe != null) {
            String strXt = xt(oqVar);
            String strXt2 = r.xt(oqVar.az());
            if (TextUtils.isEmpty(strXt)) {
                return false;
            }
            o95 o95VarA = o95.a();
            o95VarA.g(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, strXt);
            o95VarA.g(8560, strXt2);
            o95VarA.e(-99999987, 8229);
            o95VarA.f(-99999985, Boolean.class);
            return ((Boolean) functionAe.apply(o95VarA.k().sparseArray())).booleanValue();
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "load ad check class loader is null ");
        return false;
    }

    public static String j(String str) {
        return !TextUtils.isEmpty(str) ? str.substring(0, 1).toUpperCase().concat(str.substring(1).toLowerCase()) : str;
    }

    public static oq j(String str, String str2, int i, int i2) {
        oq oqVar = new oq();
        oqVar.cw(str2);
        oqVar.up(str);
        oqVar.oq(0);
        oqVar.m("0");
        oqVar.xt("1");
        oqVar.qv(i);
        oqVar.vl(i2);
        oqVar.g(3);
        oqVar.j("%1$s%2$sAdapter");
        return oqVar;
    }

    private static boolean j(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return ((calendar.get(1) == calendar2.get(1)) && calendar.get(2) == calendar2.get(2)) && calendar.get(5) == calendar2.get(5);
    }

    public static void j(com.bytedance.msdk.api.j jVar, oq oqVar) {
        if (!com.bytedance.msdk.core.xt.xt().nd() || jVar == null || oqVar == null) {
            return;
        }
        if (820001 == jVar.j) {
            com.bytedance.msdk.api.r.j(com.bytedance.msdk.core.xt.getContext(), String.format("error_adn:%1$s no ads，please check ad network", oqVar.i()));
        } else {
            com.bytedance.msdk.api.r.j(com.bytedance.msdk.core.xt.getContext(), String.format("test error_adn:%1$s  error_slot_id: %2$s  error_code:%3$d  error_message:%4$s", oqVar.i(), oqVar.w(), Integer.valueOf(jVar.cw), jVar.r));
        }
    }

    public static void j(String str, oq oqVar, com.bytedance.msdk.xt.cw cwVar) {
        if (com.bytedance.msdk.core.xt.xt().nd() && oqVar != null && xt(str, cwVar)) {
            com.bytedance.msdk.api.r.j(com.bytedance.msdk.core.xt.getContext(), String.format("fill_suceess ,test_adn:%1$s,slot_id : %2$s", oqVar.az(), Integer.valueOf(oqVar.mi())));
        }
    }

    public static void j(String str, com.bytedance.msdk.xt.cw cwVar) {
        if (com.bytedance.msdk.core.xt.xt().nd() && cwVar != null && xt(str, cwVar)) {
            com.bytedance.msdk.api.r.j(com.bytedance.msdk.core.xt.getContext(), String.format("test_suceess ,test_adn:%1$s,slot_id : %2$s", com.bytedance.msdk.xt.j.j(cwVar.pz()), cwVar.qa()));
        }
    }
}
