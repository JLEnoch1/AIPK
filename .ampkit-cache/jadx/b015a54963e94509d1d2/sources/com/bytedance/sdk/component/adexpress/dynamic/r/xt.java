package com.bytedance.sdk.component.adexpress.dynamic.r;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.utils.vl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private double ae;
    private jy g;
    private int m;
    private String tl;
    private double up;
    public Map<String, cw> j = new HashMap();
    public Map<String, cw> xt = new HashMap();
    public Map<String, cw> cw = new HashMap();
    private double r = Math.random();

    static class cw {
        float j;
        float xt;

        public cw() {
        }

        public cw(float f, float f2) {
            this.j = f;
            this.xt = f2;
        }

        public String toString() {
            return "UnitSize{width=" + this.j + ", height=" + this.xt + '}';
        }
    }

    static class j implements Cloneable {
        float cw;
        float j;
        boolean xt;

        j() {
        }

        public Object clone() {
            try {
                return (j) super.clone();
            } catch (CloneNotSupportedException e) {
                vl.j(e);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.r.xt$xt, reason: collision with other inner class name */
    static class C0273xt {
        int cw;
        float j;
        double r;
        float up;
        int xt;

        C0273xt() {
        }

        static JSONObject j(C0273xt c0273xt) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fontSize", c0273xt.j);
                jSONObject.put("letterSpacing", c0273xt.xt);
                jSONObject.put("lineHeight", c0273xt.r);
                jSONObject.put("maxWidth", c0273xt.up);
                jSONObject.put("fontWeight", c0273xt.cw);
            } catch (JSONException e) {
                vl.j(e);
            }
            return jSONObject;
        }
    }

    public xt(double d, int i, double d2, String str, jy jyVar) {
        this.up = d;
        this.m = i;
        this.ae = d2;
        this.tl = str;
        this.g = jyVar;
    }

    private cw m(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar, float f, float f2) {
        com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp = tlVar.oq().up();
        float fW = mVarUp.w();
        int iQ = mVarUp.q();
        double dE = mVarUp.e();
        int iYa = mVarUp.ya();
        boolean zRh = mVarUp.rh();
        boolean zSm = mVarUp.sm();
        int iOl = mVarUp.ol();
        C0273xt c0273xt = new C0273xt();
        c0273xt.j = fW;
        c0273xt.xt = iQ;
        c0273xt.cw = iYa;
        c0273xt.r = dE;
        c0273xt.up = f;
        return j(tlVar.oq().xt(), c0273xt, zRh, zSm, iOl, tlVar);
    }

    private cw up(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar, float f, float f2) {
        String str = tlVar.cw() + HXBridgeUtil.UNDERLINE_STR + f + HXBridgeUtil.UNDERLINE_STR + f2;
        if (this.cw.containsKey(str)) {
            return this.cw.get(str);
        }
        cw cwVarM = m(tlVar, f, f2);
        this.cw.put(str, cwVarM);
        return cwVarM;
    }

    public cw cw(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar, float f, float f2) {
        if (tlVar == null) {
            return null;
        }
        cw cwVarJ = j(tlVar);
        if (cwVarJ != null && (cwVarJ.j != 0.0f || cwVarJ.xt != 0.0f)) {
            return cwVarJ;
        }
        cw cwVarR = r(tlVar, f, f2);
        j(tlVar, cwVarR);
        return cwVarR;
    }

    public cw j(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar, float f, float f2) {
        float f3;
        if (TextUtils.isEmpty(tlVar.oq().xt()) && tlVar.oq().up().aq() == null) {
            return new cw(0.0f, 0.0f);
        }
        if (TextUtils.equals(tlVar.oq().getType(), "creative-playable-bait")) {
            return new cw(0.0f, 0.0f);
        }
        float fTl = tlVar.tl();
        float fG = tlVar.g();
        com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp = tlVar.oq().up();
        String strL = mVarUp.l();
        String strA = mVarUp.a();
        float fJy = tlVar.jy();
        float fWs = tlVar.ws();
        float fAz = tlVar.az();
        float fAv = tlVar.av();
        if (TextUtils.equals(strL, "fixed")) {
            f = Math.min(fTl, f);
            if (TextUtils.equals(strA, "auto")) {
                f3 = xt(tlVar, f - fAz, f2 - fAv).xt;
                fG = f3 + fAv;
            }
        } else if (TextUtils.equals(strL, "auto")) {
            cw cwVarXt = xt(tlVar, f - fAz, f2 - fAv);
            f = cwVarXt.j + fAz;
            if (TextUtils.equals(strA, "auto")) {
                f3 = cwVarXt.xt;
                fG = f3 + fAv;
            }
        } else if (!TextUtils.equals(strL, "flex")) {
            f = fTl;
        } else if (TextUtils.equals(strA, "auto")) {
            f3 = xt(tlVar, f - fAz, f2 - fAv).xt;
            fG = f3 + fAv;
        }
        if (TextUtils.equals(strA, "scale")) {
            float fRound = Math.round((f - fJy) / fG) + fWs;
            if (fRound > f2) {
                f = Math.round((f2 - fWs) * fG) + fJy;
            } else {
                f2 = fRound;
            }
        } else if (TextUtils.equals(strA, "fixed")) {
            f2 = Math.min(fG + fWs, f2);
        } else if (!TextUtils.equals(strA, "flex")) {
            f2 = fG;
        }
        cw cwVar = new cw();
        cwVar.j = f;
        cwVar.xt = f2;
        return cwVar;
    }

    public cw r(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar, float f, float f2) {
        float fMin;
        cw cwVar = new cw();
        float f3 = 0.0f;
        if (f2 <= 0.0f || f <= 0.0f) {
            cwVar.j = 0.0f;
            cwVar.xt = 0.0f;
            return cwVar;
        }
        if (tlVar.w()) {
            return j(tlVar, f, f2);
        }
        float fTl = tlVar.tl();
        float fG = tlVar.g();
        float fAz = tlVar.az();
        float fAv = tlVar.av();
        com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp = tlVar.oq().up();
        String strL = mVarUp.l();
        String strA = mVarUp.a();
        float fMin2 = ((TextUtils.equals(strL, "flex") || TextUtils.equals(strL, "auto")) ? f : Math.min(fTl, f)) - fAz;
        if (TextUtils.equals(strA, "scale")) {
            fMin = Math.round(fMin2 / fG) + fAv;
            if (fMin > f2) {
                fMin2 = Math.round((f2 - fAv) * fG);
            }
        } else {
            fMin = (TextUtils.equals(strA, "auto") || TextUtils.equals(strA, "flex")) ? f2 : Math.min(fG, f2);
        }
        float f4 = fMin - fAv;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> listI = tlVar.i();
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> it = listI.iterator();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        while (it.hasNext()) {
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> it2 = it;
            List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> next = it.next();
            cw cwVar2 = cwVar;
            cw cwVarXt = xt(next, fMin2, f4);
            if (xt(next)) {
                f3 += 1.0f;
            } else {
                fMax = Math.max(fMax, cwVarXt.j);
            }
            float f5 = f3;
            fMax2 = tlVar.oq().getType().equals("carousel") ? Math.max(tlVar.g(), cwVarXt.xt) : fMax2 + cwVarXt.xt;
            cwVar = cwVar2;
            it = it2;
            f3 = f5;
        }
        cw cwVar3 = cwVar;
        if (TextUtils.equals(strL, "auto")) {
            if (f3 == listI.size()) {
                fMin2 = f;
            } else {
                for (List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list : listI) {
                    cw(list);
                    xt(list, fMax, f4);
                }
                fMin2 = fMax;
            }
        }
        if (TextUtils.equals(strA, "auto")) {
            if (fMax2 <= f2) {
                f4 = fMax2;
            } else {
                j(listI, fMin2, f4);
            }
        } else if ((TextUtils.equals(strA, "fixed") || TextUtils.equals(strA, "flex")) && f4 < fMax2) {
            j(listI, fMin2, f4);
        }
        cwVar3.j = Math.min(fMin2 + fAz, f);
        cwVar3.xt = Math.min(f4 + fAv, f2);
        return cwVar3;
    }

    public cw xt(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar, float f, float f2) {
        cw cwVar = new cw();
        if (tlVar.oq().up() == null) {
            return cwVar;
        }
        cw cwVarUp = up(tlVar, f, f2);
        float f3 = cwVarUp.j;
        float f4 = cwVarUp.xt;
        cwVar.j = Math.min(f3, f);
        cwVar.xt = Math.min(f4, f2);
        return cwVar;
    }

    private cw cw(List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list, float f, float f2) {
        float fMax;
        r(list);
        cw cwVar = new cw();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp = tlVar.oq().up();
            if (mVarUp.xq() == 1 || mVarUp.xq() == 2) {
                arrayList.add(tlVar);
            }
            if (mVarUp.xq() != 1 && mVarUp.xq() != 2) {
                arrayList2.add(tlVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            cw((com.bytedance.sdk.component.adexpress.dynamic.cw.tl) it.next(), f, f2);
        }
        if (arrayList2.size() <= 0) {
            return cwVar;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(cw(it2.next(), f, f2).j));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar2 = arrayList2.get(i);
            String strL = tlVar2.oq().up().l();
            float fTl = tlVar2.tl();
            boolean zEquals = TextUtils.equals(strL, "flex");
            if (TextUtils.equals(strL, "auto")) {
                List<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> listI = tlVar2.i();
                if (listI == null || listI.size() <= 0) {
                    zEquals = false;
                } else {
                    Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> it3 = listI.iterator();
                    while (it3.hasNext()) {
                        if (xt(it3.next())) {
                            zEquals = true;
                            break;
                        }
                    }
                    zEquals = false;
                }
            }
            j jVar = new j();
            if (!zEquals) {
                fTl = ((Float) arrayList3.get(i)).floatValue();
            }
            jVar.j = fTl;
            jVar.xt = !zEquals;
            if (zEquals) {
                fMax = ((Float) arrayList3.get(i)).floatValue();
            }
            jVar.cw = fMax;
            arrayList4.add(jVar);
            i++;
        }
        j(arrayList4, f, arrayList2);
        List<j> listJ = oq.j(f, arrayList4);
        float f3 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f3 += listJ.get(i2).j;
            if (((Float) arrayList3.get(i2)).floatValue() != listJ.get(i2).j) {
                r(arrayList2.get(i2));
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it4 = arrayList2.iterator();
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            i3++;
            if (!xt(it4.next())) {
                z = false;
                break;
            }
            if (i3 == arrayList2.size()) {
                z = true;
            }
        }
        fMax = z ? f2 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar3 = arrayList2.get(i4);
            cw cwVarCw = cw(tlVar3, listJ.get(i4).j, f2);
            if (!xt(tlVar3)) {
                fMax = Math.max(fMax, cwVarCw.xt);
            }
            arrayList5.add(cwVarCw);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((cw) it5.next()).xt));
        }
        if (!z) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar4 = arrayList2.get(i5);
                if (xt(tlVar4) && ((Float) arrayList6.get(i5)).floatValue() != fMax) {
                    r(tlVar4);
                    cw(tlVar4, listJ.get(i5).j, fMax);
                }
            }
        }
        cwVar.j = f3;
        cwVar.xt = fMax;
        return cwVar;
    }

    private boolean xt(List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list) {
        boolean z;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> listI;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (TextUtils.equals(it.next().oq().up().l(), "flex")) {
                z = true;
                break;
            }
        }
        if (z) {
            return true;
        }
        while (true) {
            boolean z2 = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar : list) {
                if (TextUtils.equals(tlVar.oq().up().l(), "auto") && (listI = tlVar.i()) != null) {
                    int i = 0;
                    for (List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list2 : listI) {
                        i++;
                        if (!xt(list2)) {
                            break;
                        }
                        if (i == list2.size()) {
                            z2 = true;
                        }
                    }
                }
            }
            return z2;
        }
    }

    private String up(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        return tlVar.cw();
    }

    private cw xt(List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list, float f, float f2) {
        cw cwVarJ = j(list);
        if (cwVarJ != null && (cwVarJ.j != 0.0f || cwVarJ.xt != 0.0f)) {
            return cwVarJ;
        }
        cw cwVarCw = cw(list, f, f2);
        j(list, cwVarCw);
        return cwVarCw;
    }

    private boolean xt(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        if (tlVar == null) {
            return false;
        }
        if (TextUtils.equals(tlVar.oq().up().a(), "flex")) {
            return true;
        }
        return cw(tlVar);
    }

    private cw j(String str, C0273xt c0273xt, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        return qv.j(str, tlVar.oq().getType(), C0273xt.j(c0273xt).toString(), z, z2, i, tlVar, this.up, this.m, this.ae, this.tl, this.g);
    }

    private void j(List<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (j(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list2 : list) {
            j jVar = new j();
            boolean zJ = j(list2, !z);
            jVar.j = zJ ? 1.0f : xt(list2, f, f2).xt;
            jVar.xt = !zJ;
            arrayList.add(jVar);
        }
        List<j> listJ = oq.j(f2, arrayList);
        for (int i = 0; i < list.size(); i++) {
            if (((j) arrayList.get(i)).j != listJ.get(i).j) {
                List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list3 = list.get(i);
                cw(list3);
                xt(list3, f, listJ.get(i).j);
            }
        }
    }

    private void r(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        this.j.remove(up(tlVar));
        List<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> listI = tlVar.i();
        if (listI == null || listI.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> it = listI.iterator();
        while (it.hasNext()) {
            cw(it.next());
        }
    }

    private String r(List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String strCw = list.get(i).cw();
            if (i < list.size() - 1) {
                sb.append(strCw);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            } else {
                sb.append(strCw);
            }
        }
        return sb.toString();
    }

    private boolean j(List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list, boolean z) {
        boolean z2;
        for (com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp = tlVar.oq().up();
            String strA = mVarUp.a();
            if (TextUtils.equals(strA, "flex") || (z && ((TextUtils.equals(mVarUp.l(), "flex") && TextUtils.equals(mVarUp.a(), "scale") && com.bytedance.sdk.component.adexpress.dynamic.cw.up.j.get(tlVar.oq().getType()).intValue() == 7) || TextUtils.equals(strA, "flex")))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        if (z2) {
            return true;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it = list.iterator();
        while (it.hasNext()) {
            if (cw(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean cw(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> listI;
        if (!tlVar.w() && TextUtils.equals(tlVar.oq().up().a(), "auto") && (listI = tlVar.i()) != null && listI.size() > 0) {
            if (listI.size() == 1) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it = listI.get(0).iterator();
                while (it.hasNext()) {
                    if (!xt(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> it2 = listI.iterator();
            while (it2.hasNext()) {
                if (j(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void j(List<j> list, float f, List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list2) {
        float f2 = 0.0f;
        for (j jVar : list) {
            if (jVar.xt) {
                f2 += jVar.j;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).xt && list2.get(i2).f()) {
                    i++;
                }
            }
            if (i > 0) {
                float fCeil = (float) (Math.ceil(((f2 - f) / i) * 1000.0f) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    j jVar2 = list.get(i3);
                    if (jVar2.xt && list2.get(i3).f()) {
                        jVar2.j -= fCeil;
                    }
                }
            }
        }
    }

    private void cw(List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.xt.remove(r(list));
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it = list.iterator();
        while (it.hasNext()) {
            r(it.next());
        }
    }

    public void j() {
        this.cw.clear();
        this.j.clear();
        this.xt.clear();
    }

    public cw j(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        return this.j.get(up(tlVar));
    }

    public cw j(List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list) {
        return this.xt.get(r(list));
    }

    private void j(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar, cw cwVar) {
        this.j.put(up(tlVar), cwVar);
    }

    private void j(List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list, cw cwVar) {
        this.xt.put(r(list), cwVar);
    }
}
