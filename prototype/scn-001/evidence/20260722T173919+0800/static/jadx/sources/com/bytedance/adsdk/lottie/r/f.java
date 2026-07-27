package com.bytedance.adsdk.lottie.r;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bytedance.adsdk.lottie.model.layer.tl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.ei;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.r.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[tl.xt.values().length];
            j = iArr;
            try {
                iArr[tl.xt.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[tl.xt.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static com.bytedance.adsdk.lottie.model.layer.tl j(com.bytedance.adsdk.lottie.m mVar) {
        Rect rectR = mVar.r();
        return new com.bytedance.adsdk.lottie.model.layer.tl(Collections.emptyList(), mVar, "__container", -1L, tl.j.PRE_COMP, -1L, null, Collections.emptyList(), new com.bytedance.adsdk.lottie.model.j.vl(), 0, 0, 0, 0.0f, 0.0f, rectR.width(), rectR.height(), null, null, Collections.emptyList(), tl.xt.NONE, null, false, null, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.bytedance.adsdk.lottie.model.layer.tl j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        ArrayList arrayList;
        tl.xt xtVar = tl.xt.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.beginObject();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        tl.xt xtVar2 = xtVar;
        tl.j jVar = null;
        String strNextString = null;
        com.bytedance.adsdk.lottie.model.j.vl vlVarJ = null;
        com.bytedance.adsdk.lottie.model.j.oq oqVarM = null;
        com.bytedance.adsdk.lottie.model.j.qv qvVarJ = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ = null;
        com.bytedance.adsdk.lottie.model.xt.j jVarJ = null;
        oq oqVarJ = null;
        long jNextInt = 0;
        long jNextInt2 = -1;
        float fNextDouble = 0.0f;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        float fNextDouble2 = 1.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        float fNextDouble5 = 0.0f;
        boolean zNextBoolean = false;
        float fAe = 0.0f;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -995424086:
                    if (strNextName.equals("parent")) {
                        b2 = 0;
                    }
                    break;
                case -903568142:
                    if (strNextName.equals("shapes")) {
                        b2 = 1;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        b2 = 2;
                    }
                    break;
                case 116:
                    if (strNextName.equals("t")) {
                        b2 = 3;
                    }
                    break;
                case 119:
                    if (strNextName.equals("w")) {
                        b2 = 4;
                    }
                    break;
                case 3177:
                    if (strNextName.equals("cl")) {
                        b2 = 5;
                    }
                    break;
                case 3233:
                    if (strNextName.equals("ef")) {
                        b2 = 6;
                    }
                    break;
                case 3324:
                    if (strNextName.equals(LiveConfigKey.HIGH)) {
                        b2 = 7;
                    }
                    break;
                case 3367:
                    if (strNextName.equals("ip")) {
                        b2 = 8;
                    }
                    break;
                case 3432:
                    if (strNextName.equals(MediationConstant.ADN_KS)) {
                        b2 = 9;
                    }
                    break;
                case 3519:
                    if (strNextName.equals("nm")) {
                        b2 = 10;
                    }
                    break;
                case 3553:
                    if (strNextName.equals("op")) {
                        b2 = 11;
                    }
                    break;
                case 3664:
                    if (strNextName.equals("sc")) {
                        b2 = 12;
                    }
                    break;
                case 3669:
                    if (strNextName.equals("sh")) {
                        b2 = ei.k;
                    }
                    break;
                case 3679:
                    if (strNextName.equals("sr")) {
                        b2 = ei.l;
                    }
                    break;
                case 3681:
                    if (strNextName.equals("st")) {
                        b2 = ei.m;
                    }
                    break;
                case 3684:
                    if (strNextName.equals("sw")) {
                        b2 = 16;
                    }
                    break;
                case 3705:
                    if (strNextName.equals("tm")) {
                        b2 = 17;
                    }
                    break;
                case 3712:
                    if (strNextName.equals("tt")) {
                        b2 = 18;
                    }
                    break;
                case 3717:
                    if (strNextName.equals(MapBundleKey.MapObjKey.OBJ_TYPE)) {
                        b2 = 19;
                    }
                    break;
                case 104415:
                    if (strNextName.equals("ind")) {
                        b2 = 20;
                    }
                    break;
                case 108390670:
                    if (strNextName.equals("refId")) {
                        b2 = 21;
                    }
                    break;
                case 1441620890:
                    if (strNextName.equals("masksProperties")) {
                        b2 = 22;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                    jNextInt2 = jsonReader.nextInt();
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.lottie.model.xt.cw cwVarJ = tl.j(jsonReader, mVar);
                        if (cwVarJ != null) {
                            arrayList3.add(cwVarJ);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case 2:
                    fNextDouble5 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.lottie.up.g.j()));
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals(bt.at)) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                qvVarJ = xt.j(jsonReader, mVar);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!strNextName2.equals("d")) {
                            jsonReader.skipValue();
                        } else {
                            oqVarM = r.m(jsonReader, mVar);
                        }
                    }
                    jsonReader.endObject();
                    break;
                case 4:
                    fNextDouble4 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.lottie.up.g.j()));
                    break;
                case 5:
                    strNextString3 = jsonReader.nextString();
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals("nm")) {
                                arrayList4.add(jsonReader.nextString());
                            } else if (!strNextName3.equals(MapBundleKey.MapObjKey.OBJ_TYPE)) {
                                jsonReader.skipValue();
                            } else {
                                int iNextInt3 = jsonReader.nextInt();
                                if (iNextInt3 == 29) {
                                    jVarJ = up.j(jsonReader, mVar);
                                } else if (iNextInt3 == 25) {
                                    oqVarJ = new qv().j(jsonReader, mVar);
                                }
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    mVar.j("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList4)));
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case 8:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 9:
                    vlVarJ = cw.j(jsonReader, mVar);
                    break;
                case 10:
                    strNextString2 = jsonReader.nextString();
                    break;
                case 11:
                    fAe = (float) jsonReader.nextDouble();
                    break;
                case 12:
                    color = Color.parseColor(jsonReader.nextString());
                    break;
                case 13:
                    iNextInt2 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.lottie.up.g.j());
                    break;
                case 14:
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    break;
                case 15:
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case 16:
                    iNextInt = (int) (jsonReader.nextInt() * com.bytedance.adsdk.lottie.up.g.j());
                    break;
                case 17:
                    xtVarJ = r.j(jsonReader, mVar, false);
                    break;
                case 18:
                    int iNextInt4 = jsonReader.nextInt();
                    if (iNextInt4 >= tl.xt.values().length) {
                        mVar.j("Unsupported matte type: ".concat(String.valueOf(iNextInt4)));
                    } else {
                        xtVar2 = tl.xt.values()[iNextInt4];
                        int i = AnonymousClass1.j[xtVar2.ordinal()];
                        if (i == 1) {
                            mVar.j("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            mVar.j("Unsupported matte type: Luma Inverted");
                        }
                        mVar.j(1);
                    }
                    break;
                case 19:
                    int iNextInt5 = jsonReader.nextInt();
                    jVar = tl.j.UNKNOWN;
                    if (iNextInt5 < jVar.ordinal()) {
                        jVar = tl.j.values()[iNextInt5];
                    }
                    break;
                case 20:
                    jNextInt = jsonReader.nextInt();
                    break;
                case 21:
                    strNextString = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList2.add(x.j(jsonReader, mVar));
                    }
                    mVar.j(arrayList2.size());
                    jsonReader.endArray();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList5 = new ArrayList();
        if (fNextDouble > 0.0f) {
            arrayList = arrayList2;
            arrayList5.add(new com.bytedance.adsdk.lottie.m.j(mVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble)));
        } else {
            arrayList = arrayList2;
        }
        if (fAe <= 0.0f) {
            fAe = mVar.ae();
        }
        arrayList5.add(new com.bytedance.adsdk.lottie.m.j(mVar, fValueOf2, fValueOf2, null, fNextDouble, Float.valueOf(fAe)));
        arrayList5.add(new com.bytedance.adsdk.lottie.m.j(mVar, fValueOf, fValueOf, null, fAe, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || "ai".equals(strNextString3)) {
            mVar.j("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.lottie.model.layer.tl(arrayList3, mVar, strNextString2, jNextInt, jVar, jNextInt2, strNextString, arrayList, vlVarJ, iNextInt, iNextInt2, color, fNextDouble2, fNextDouble3, fNextDouble4, fNextDouble5, oqVarM, qvVarJ, arrayList5, xtVar2, xtVarJ, zNextBoolean, jVarJ, oqVarJ);
    }
}
