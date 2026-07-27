package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.analytics.pro.ei;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ae j(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.cw.ae aeVar, com.bytedance.sdk.component.adexpress.dynamic.cw.oq oqVar, com.bytedance.sdk.component.adexpress.xt.jy jyVar) {
        if (context == null || dynamicBaseWidget == null || aeVar == null) {
            return null;
        }
        String strNd = aeVar.nd();
        String strA = jyVar.a();
        strNd.hashCode();
        byte b2 = -1;
        switch (strNd.hashCode()) {
            case 48:
                if (strNd.equals("0")) {
                    b2 = 0;
                }
                break;
            case 49:
                if (strNd.equals("1")) {
                    b2 = 1;
                }
                break;
            case 50:
                if (strNd.equals("2")) {
                    b2 = 2;
                }
                break;
            case 53:
                if (strNd.equals("5")) {
                    b2 = 3;
                }
                break;
            case 54:
                if (strNd.equals(GlobalSetting.NATIVE_UNIFIED_AD)) {
                    b2 = 4;
                }
                break;
            case 55:
                if (strNd.equals(GlobalSetting.UNIFIED_BANNER_AD)) {
                    b2 = 5;
                }
                break;
            case 56:
                if (strNd.equals("8")) {
                    b2 = 6;
                }
                break;
            case 57:
                if (strNd.equals("9")) {
                    b2 = 7;
                }
                break;
            case 1567:
                if (strNd.equals(AgooConstants.ACK_REMOVE_PACKAGE)) {
                    b2 = 8;
                }
                break;
            case 1568:
                if (strNd.equals(AgooConstants.ACK_BODY_NULL)) {
                    b2 = 9;
                }
                break;
            case 1569:
                if (strNd.equals(AgooConstants.ACK_PACK_NULL)) {
                    b2 = 10;
                }
                break;
            case 1570:
                if (strNd.equals(AgooConstants.ACK_FLAG_NULL)) {
                    b2 = 11;
                }
                break;
            case 1571:
                if (strNd.equals(AgooConstants.ACK_PACK_NOBIND)) {
                    b2 = 12;
                }
                break;
            case 1573:
                if (strNd.equals("16")) {
                    b2 = ei.k;
                }
                break;
            case 1574:
                if (strNd.equals("17")) {
                    b2 = ei.l;
                }
                break;
            case 1575:
                if (strNd.equals("18")) {
                    b2 = ei.m;
                }
                break;
            case 1598:
                if (strNd.equals("20")) {
                    b2 = 16;
                }
                break;
            case 1600:
                if (strNd.equals(AgooConstants.REPORT_ENCRYPT_FAIL)) {
                    b2 = 17;
                }
                break;
            case 1601:
                if (strNd.equals(AgooConstants.REPORT_DUPLICATE_FAIL)) {
                    b2 = 18;
                }
                break;
            case 1602:
                if (strNd.equals(AgooConstants.REPORT_NOT_ENCRYPT)) {
                    b2 = 19;
                }
                break;
            case 1603:
                if (strNd.equals("25")) {
                    b2 = 20;
                }
                break;
            case 1607:
                if (strNd.equals("29")) {
                    b2 = 21;
                }
                break;
        }
        switch (b2) {
            case 0:
                return new up(context, dynamicBaseWidget, aeVar);
            case 1:
                return new cw(context, dynamicBaseWidget, aeVar);
            case 2:
                return new xt(context, dynamicBaseWidget, aeVar);
            case 3:
                return aeVar.ol() == 1 ? new i(context, dynamicBaseWidget, aeVar, aeVar.ff()) : new av(context, dynamicBaseWidget, aeVar);
            case 4:
            case 9:
                return new jy(context, dynamicBaseWidget, aeVar);
            case 5:
            case 12:
                return new qv(context, dynamicBaseWidget, aeVar);
            case 6:
                return new vl(context, dynamicBaseWidget, aeVar);
            case 7:
            case 13:
                return new ws(context, dynamicBaseWidget, aeVar, strNd, oqVar, jyVar.g(), jyVar.p());
            case 8:
                return new r(context, dynamicBaseWidget, aeVar);
            case 10:
                return new av(context, dynamicBaseWidget, aeVar);
            case 11:
                return new i(context, dynamicBaseWidget, aeVar);
            case 14:
            case 15:
                return new mi(context, dynamicBaseWidget, aeVar, strNd, oqVar, jyVar.g(), jyVar.p());
            case 16:
                if (com.bytedance.sdk.component.adexpress.r.j()) {
                    return new oq(context, dynamicBaseWidget, aeVar, strA + "static/lotties/glass-swipe/glass-swipe.json", "20");
                }
                return new oq(context, dynamicBaseWidget, aeVar, TextUtils.isEmpty(strA) ? null : strA + "brush_mask.json", "20");
            case 17:
                if (!com.bytedance.sdk.component.adexpress.r.j()) {
                    return new w(context, dynamicBaseWidget, aeVar);
                }
                return new oq(context, dynamicBaseWidget, aeVar, strA + "static/lotties/202327swiper-up-star/index.json", AgooConstants.REPORT_ENCRYPT_FAIL);
            case 18:
                if (!com.bytedance.sdk.component.adexpress.r.j()) {
                    return null;
                }
                return new oq(context, dynamicBaseWidget, aeVar, strA + "static/lotties/202327swiper-up-star/click.json", AgooConstants.REPORT_DUPLICATE_FAIL);
            case 19:
                if (com.bytedance.sdk.component.adexpress.r.j()) {
                    return new j(context, dynamicBaseWidget, aeVar);
                }
                return new oq(context, dynamicBaseWidget, aeVar, TextUtils.isEmpty(strA) ? null : strA + "swiper_up_star.json", AgooConstants.REPORT_NOT_ENCRYPT);
            case 20:
                if (!com.bytedance.sdk.component.adexpress.r.j()) {
                    return null;
                }
                return new oq(context, dynamicBaseWidget, aeVar, strA + "static/lotties/gesture-slide.json", "25");
            case 21:
                return new m(context, dynamicBaseWidget, aeVar, oqVar, jyVar.g(), jyVar.p());
            default:
                return null;
        }
    }
}
