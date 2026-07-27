package com.bytedance.adsdk.lottie.r;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.m;
import com.bytedance.adsdk.lottie.model.layer.tl;
import com.litepal_n.parser.LitePalParser;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.ei;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class v {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static JSONArray cw(JsonReader jsonReader) {
        byte b2;
        JSONArray jSONArray = new JSONArray();
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONArray.put(jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != 3324) {
                        b2 = (iHashCode == 116753 && strNextName.equals("vid")) ? (byte) 0 : (byte) -1;
                    } else if (strNextName.equals(LiveConfigKey.HIGH)) {
                        b2 = 1;
                    }
                    if (b2 == 0) {
                        try {
                            jSONObject.put("vid", jsonReader.nextString());
                        } catch (JSONException e) {
                            com.bytedance.sdk.component.utils.vl.j(e);
                        }
                    } else if (b2 != 1) {
                        jsonReader.skipValue();
                    } else {
                        try {
                            jSONObject.put(LiveConfigKey.HIGH, jsonReader.nextInt());
                        } catch (JSONException e2) {
                            com.bytedance.sdk.component.utils.vl.j(e2);
                        }
                    }
                }
                jsonReader.endObject();
            }
            jsonReader.endArray();
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.vl.j(e3);
        }
        return jSONArray;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.bytedance.adsdk.lottie.m j(JsonReader jsonReader) throws IOException {
        float f;
        float fJ = com.bytedance.adsdk.lottie.up.g.j();
        LongSparseArray<com.bytedance.adsdk.lottie.model.layer.tl> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray<com.bytedance.adsdk.lottie.model.r> sparseArray = new SparseArray<>();
        m.r rVar = new m.r();
        m.xt xtVar = new m.xt();
        m.cw cwVar = new m.cw();
        m.j jVar = new m.j();
        com.bytedance.adsdk.lottie.m mVar = new com.bytedance.adsdk.lottie.m();
        jsonReader.beginObject();
        String strNextString = null;
        int iNextInt = 0;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        int iNextInt2 = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1408207997:
                    f = fJ;
                    if (strNextName.equals("assets")) {
                        b2 = 0;
                    }
                    break;
                case -1109732030:
                    f = fJ;
                    if (strNextName.equals("layers")) {
                        b2 = 1;
                    }
                    break;
                case -865448777:
                    f = fJ;
                    if (strNextName.equals("globalEvent")) {
                        b2 = 2;
                    }
                    break;
                case 104:
                    f = fJ;
                    if (strNextName.equals("h")) {
                        b2 = 3;
                    }
                    break;
                case 118:
                    f = fJ;
                    if (strNextName.equals("v")) {
                        b2 = 4;
                    }
                    break;
                case 119:
                    f = fJ;
                    if (strNextName.equals("w")) {
                        b2 = 5;
                    }
                    break;
                case 3208:
                    f = fJ;
                    if (strNextName.equals("dl")) {
                        b2 = 6;
                    }
                    break;
                case 3276:
                    f = fJ;
                    if (strNextName.equals("fr")) {
                        b2 = 7;
                    }
                    break;
                case 3292:
                    f = fJ;
                    if (strNextName.equals("gc")) {
                        b2 = 8;
                    }
                    break;
                case 3367:
                    f = fJ;
                    if (strNextName.equals("ip")) {
                        b2 = 9;
                    }
                    break;
                case 3553:
                    f = fJ;
                    if (strNextName.equals("op")) {
                        b2 = 10;
                    }
                    break;
                case 3002509:
                    f = fJ;
                    if (strNextName.equals("area")) {
                        b2 = 11;
                    }
                    break;
                case 94623709:
                    f = fJ;
                    if (strNextName.equals("chars")) {
                        b2 = 12;
                    }
                    break;
                case 97615364:
                    f = fJ;
                    if (strNextName.equals("fonts")) {
                        b2 = ei.k;
                    }
                    break;
                case 110364485:
                    f = fJ;
                    if (strNextName.equals("timer")) {
                        b2 = ei.l;
                    }
                    break;
                case 839250809:
                    f = fJ;
                    if (strNextName.equals("markers")) {
                        b2 = ei.m;
                    }
                    break;
                default:
                    f = fJ;
                    break;
            }
            switch (b2) {
                case 0:
                    j(jsonReader, mVar, map, map2);
                    break;
                case 1:
                    j(jsonReader, mVar, arrayList, longSparseArray);
                    break;
                case 2:
                    j(jsonReader, cwVar);
                    break;
                case 3:
                    iNextInt2 = jsonReader.nextInt();
                    break;
                case 4:
                    String[] strArrSplit = jsonReader.nextString().split("\\.");
                    if (!com.bytedance.adsdk.lottie.up.g.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        mVar.j("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 5:
                    iNextInt = jsonReader.nextInt();
                    break;
                case 6:
                    strNextString = jsonReader.nextString();
                    break;
                case 7:
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case 8:
                    j(jsonReader, xtVar);
                    break;
                case 9:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 10:
                    fNextDouble2 = ((float) jsonReader.nextDouble()) - 0.01f;
                    break;
                case 11:
                    j(jsonReader, jVar);
                    break;
                case 12:
                    j(jsonReader, mVar, sparseArray);
                    break;
                case 13:
                    j(jsonReader, map3);
                    break;
                case 14:
                    j(jsonReader, rVar);
                    break;
                case 15:
                    j(jsonReader, arrayList2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            fJ = f;
        }
        float f2 = fJ;
        jsonReader.endObject();
        mVar.j(new Rect(0, 0, (int) (iNextInt * f2), (int) (iNextInt2 * f2)), fNextDouble, fNextDouble2, fNextDouble3, arrayList, longSparseArray, map, map2, sparseArray, map3, arrayList2, rVar, strNextString, xtVar, cwVar, jVar);
        return mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<g.xt> r(JsonReader jsonReader) {
        byte b2;
        try {
            ArrayList arrayList = new ArrayList();
            while (jsonReader.hasNext()) {
                g.xt xtVar = new g.xt();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != 99) {
                        if (iHashCode != 102) {
                            if (iHashCode != 108) {
                                if (iHashCode != 115) {
                                    if (iHashCode != 3153) {
                                        if (iHashCode != 3449) {
                                            if (iHashCode != 96670) {
                                                if (iHashCode != 101199) {
                                                    b2 = (iHashCode == 3029637 && strNextName.equals("bold")) ? (byte) 5 : (byte) -1;
                                                } else if (strNextName.equals("fcl")) {
                                                    b2 = 4;
                                                }
                                            } else if (strNextName.equals("ali")) {
                                                b2 = 8;
                                            }
                                        } else if (strNextName.equals("le")) {
                                            b2 = 1;
                                        }
                                    } else if (strNextName.equals("bs")) {
                                        b2 = 7;
                                    }
                                } else if (strNextName.equals("s")) {
                                    b2 = 2;
                                }
                            } else if (strNextName.equals("l")) {
                                b2 = 0;
                            }
                        } else if (strNextName.equals("f")) {
                            b2 = 6;
                        }
                    } else if (strNextName.equals(bt.aD)) {
                        b2 = 3;
                    }
                    switch (b2) {
                        case 0:
                            xtVar.j = jsonReader.nextInt();
                            break;
                        case 1:
                            xtVar.xt = jsonReader.nextInt();
                            break;
                        case 2:
                            xtVar.m = jsonReader.nextInt();
                            break;
                        case 3:
                            xtVar.r = jsonReader.nextString();
                            break;
                        case 4:
                            xtVar.cw = jsonReader.nextString();
                            break;
                        case 5:
                            xtVar.ae = jsonReader.nextInt();
                            break;
                        case 6:
                            xtVar.up = jsonReader.nextString();
                            break;
                        case 7:
                            xtVar.tl = jsonReader.nextInt();
                            break;
                        case 8:
                            xtVar.g = jsonReader.nextString();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                arrayList.add(xtVar);
            }
            return arrayList;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void xt(JsonReader jsonReader, m.xt xtVar) {
        byte b2;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode != 3276) {
                        b2 = (iHashCode == 107027 && strNextName.equals("lel")) ? (byte) 2 : (byte) -1;
                    } else if (strNextName.equals("fr")) {
                        b2 = 0;
                    }
                } else if (strNextName.equals("el")) {
                    b2 = 1;
                }
                if (b2 == 0) {
                    xtVar.up = jsonReader.nextInt();
                } else if (b2 == 1) {
                    xtVar.m = jsonReader.nextString();
                } else if (b2 != 2) {
                    jsonReader.skipValue();
                } else {
                    xtVar.ae = cw(jsonReader);
                }
            }
            jsonReader.endObject();
        } catch (IOException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    private static Map<String, Object> xt(JsonReader jsonReader) throws IOException {
        HashMap map = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("lel")) {
                map.put("lel", cw(jsonReader));
            } else if (!strNextName.equals("lottie_back")) {
                jsonReader.skipValue();
            } else {
                JSONObject jSONObject = new JSONObject();
                map.put("lottie_back", jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.hashCode();
                    if (!strNextName2.equals(LiveConfigKey.HIGH)) {
                        jsonReader.skipValue();
                    } else {
                        try {
                            jSONObject.putOpt(LiveConfigKey.HIGH, Integer.valueOf(jsonReader.nextInt()));
                            jSONObject.putOpt("vid", "lottie_back");
                        } catch (JSONException e) {
                            com.bytedance.sdk.component.utils.vl.j(e);
                        }
                    }
                }
                jsonReader.endObject();
            }
        }
        jsonReader.endObject();
        Object objRemove = map.remove("lottie_back");
        if (objRemove instanceof JSONObject) {
            Object obj = map.get("lel");
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(objRemove);
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(objRemove);
                map.put("lel", jSONArray);
            }
        }
        return map;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void j(JsonReader jsonReader, m.j jVar) {
        byte b2;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 104) {
                    switch (iHashCode) {
                        case 119:
                            b2 = !strNextName.equals("w") ? (byte) -1 : (byte) 2;
                            break;
                        case 120:
                            if (strNextName.equals("x")) {
                                b2 = 0;
                                break;
                            }
                            break;
                        case 121:
                            if (strNextName.equals("y")) {
                                b2 = 1;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                } else if (strNextName.equals("h")) {
                    b2 = 3;
                }
                if (b2 == 0) {
                    jVar.j = jsonReader.nextString();
                } else if (b2 == 1) {
                    jVar.xt = jsonReader.nextString();
                } else if (b2 == 2) {
                    jVar.cw = jsonReader.nextString();
                } else if (b2 != 3) {
                    jsonReader.skipValue();
                } else {
                    jVar.r = jsonReader.nextString();
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void j(JsonReader jsonReader, m.cw cwVar) {
        byte b2;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode != 107027) {
                        b2 = (iHashCode == 3237004 && strNextName.equals("inel")) ? (byte) 0 : (byte) -1;
                    } else if (strNextName.equals("lel")) {
                        b2 = 2;
                    }
                } else if (strNextName.equals("el")) {
                    b2 = 1;
                }
                if (b2 == 0) {
                    cwVar.xt = new int[][]{new int[]{-1, -1}};
                    jsonReader.beginArray();
                    if (jsonReader.hasNext()) {
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                cwVar.xt[0][i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                    }
                    jsonReader.endArray();
                } else if (b2 == 1) {
                    cwVar.j = jsonReader.nextString();
                } else if (b2 != 2) {
                    jsonReader.skipValue();
                } else {
                    cwVar.cw = cw(jsonReader);
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void j(JsonReader jsonReader, m.xt xtVar) {
        byte b2;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3139) {
                    if (iHashCode != 3232) {
                        if (iHashCode != 3571) {
                            if (iHashCode != 3666) {
                                b2 = (iHashCode == 98713 && strNextName.equals("cpf")) ? (byte) 4 : (byte) -1;
                            } else if (strNextName.equals("se")) {
                                b2 = 0;
                            }
                        } else if (strNextName.equals("pc")) {
                            b2 = 3;
                        }
                    } else if (strNextName.equals("ee")) {
                        b2 = 2;
                    }
                } else if (strNextName.equals("be")) {
                    b2 = 1;
                }
                if (b2 == 0) {
                    xtVar.j = jsonReader.nextInt();
                } else if (b2 == 1) {
                    xtVar.xt = xt(jsonReader);
                } else if (b2 == 2) {
                    xtVar.cw = xt(jsonReader);
                } else if (b2 == 3) {
                    xtVar.r = jsonReader.nextInt();
                } else if (b2 != 4) {
                    jsonReader.skipValue();
                } else {
                    xt(jsonReader, xtVar);
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void j(JsonReader jsonReader, m.r rVar) {
        byte b2;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3123) {
                    if (iHashCode != 3239) {
                        if (iHashCode != 3355) {
                            if (iHashCode != 3418) {
                                if (iHashCode != 3704) {
                                    if (iHashCode != 107027) {
                                        b2 = (iHashCode == 3237004 && strNextName.equals("inel")) ? (byte) 4 : (byte) -1;
                                    } else if (strNextName.equals("lel")) {
                                        b2 = 6;
                                    }
                                } else if (strNextName.equals("tl")) {
                                    b2 = 2;
                                }
                            } else if (strNextName.equals("ke")) {
                                b2 = 0;
                            }
                        } else if (strNextName.equals("id")) {
                            b2 = 1;
                        }
                    } else if (strNextName.equals("el")) {
                        b2 = 5;
                    }
                } else if (strNextName.equals("at")) {
                    b2 = 3;
                }
                switch (b2) {
                    case 0:
                        rVar.j = jsonReader.nextInt();
                        break;
                    case 1:
                        rVar.xt = jsonReader.nextString();
                        break;
                    case 2:
                        rVar.cw = jsonReader.nextString();
                        break;
                    case 3:
                        rVar.r = jsonReader.nextString();
                        break;
                    case 4:
                        rVar.up = new int[]{-1, -1};
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                rVar.up[i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                        break;
                    case 5:
                        rVar.m = jsonReader.nextString();
                        break;
                    case 6:
                        rVar.ae = cw(jsonReader);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    private static void j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar, List<com.bytedance.adsdk.lottie.model.layer.tl> list, LongSparseArray<com.bytedance.adsdk.lottie.model.layer.tl> longSparseArray) throws IOException {
        jsonReader.beginArray();
        int i = 0;
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.lottie.model.layer.tl tlVarJ = f.j(jsonReader, mVar);
            if (tlVarJ.qv() == tl.j.IMAGE) {
                i++;
            }
            list.add(tlVarJ);
            longSparseArray.put(tlVarJ.up(), tlVarJ);
            if (i > 4) {
                com.bytedance.adsdk.lottie.up.up.xt("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static void j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar, Map<String, List<com.bytedance.adsdk.lottie.model.layer.tl>> map, Map<String, com.bytedance.adsdk.lottie.g> map2) throws IOException {
        int i;
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            String strNextString4 = null;
            List<g.xt> listR = null;
            String strNextString5 = null;
            int[][] iArr = null;
            JSONArray jSONArrayCw = null;
            String strNextString6 = null;
            String strNextString7 = null;
            g.j jVar = null;
            int iNextInt = 0;
            int iNextInt2 = 0;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                byte b2 = -1;
                switch (strNextName.hashCode()) {
                    case -1109732030:
                        if (strNextName.equals("layers")) {
                            b2 = 0;
                        }
                        break;
                    case -847116302:
                        if (strNextName.equals("ugen_v")) {
                            b2 = 1;
                        }
                        break;
                    case 104:
                        if (strNextName.equals("h")) {
                            b2 = 2;
                        }
                        break;
                    case 112:
                        if (strNextName.equals("p")) {
                            b2 = 3;
                        }
                        break;
                    case 117:
                        if (strNextName.equals(bt.aF)) {
                            b2 = 4;
                        }
                        break;
                    case 119:
                        if (strNextName.equals("w")) {
                            b2 = 5;
                        }
                        break;
                    case 3239:
                        if (strNextName.equals("el")) {
                            b2 = 6;
                        }
                        break;
                    case 3355:
                        if (strNextName.equals("id")) {
                            b2 = 7;
                        }
                        break;
                    case 3633:
                        if (strNextName.equals("rc")) {
                            b2 = 8;
                        }
                        break;
                    case 3695:
                        if (strNextName.equals("tc")) {
                            b2 = 9;
                        }
                        break;
                    case 107027:
                        if (strNextName.equals("lel")) {
                            b2 = 10;
                        }
                        break;
                    case 107902:
                        if (strNextName.equals(FileAttachment.KEY_MD5)) {
                            b2 = 11;
                        }
                        break;
                    case 112793:
                        if (strNextName.equals("rel")) {
                            b2 = 12;
                        }
                        break;
                    case 3237004:
                        if (strNextName.equals("inel")) {
                            b2 = ei.k;
                        }
                        break;
                }
                switch (b2) {
                    case 0:
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            com.bytedance.adsdk.lottie.model.layer.tl tlVarJ = f.j(jsonReader, mVar);
                            longSparseArray.put(tlVarJ.up(), tlVarJ);
                            arrayList.add(tlVarJ);
                            iNextInt = iNextInt;
                        }
                        i = iNextInt;
                        jsonReader.endArray();
                        iNextInt = i;
                        break;
                    case 1:
                        strNextString7 = jsonReader.nextString();
                        break;
                    case 2:
                        iNextInt2 = jsonReader.nextInt();
                        break;
                    case 3:
                        strNextString2 = jsonReader.nextString();
                        break;
                    case 4:
                        strNextString3 = jsonReader.nextString();
                        break;
                    case 5:
                        iNextInt = jsonReader.nextInt();
                        break;
                    case 6:
                        strNextString5 = jsonReader.nextString();
                        break;
                    case 7:
                        strNextString = jsonReader.nextString();
                        break;
                    case 8:
                        if (jsonReader.peek() == JsonToken.NULL) {
                            jsonReader.nextNull();
                            i = iNextInt;
                            iNextInt = i;
                        } else {
                            g.j jVar2 = new g.j();
                            jsonReader.beginObject();
                            j(jsonReader, jVar2);
                            jsonReader.endObject();
                            jVar = jVar2;
                        }
                        break;
                    case 9:
                        jsonReader.beginArray();
                        listR = r(jsonReader);
                        jsonReader.endArray();
                        break;
                    case 10:
                        jSONArrayCw = cw(jsonReader);
                        break;
                    case 11:
                        strNextString6 = jsonReader.nextString();
                        break;
                    case 12:
                        strNextString4 = jsonReader.nextString();
                        break;
                    case 13:
                        iArr = new int[][]{new int[]{-1, -1}};
                        jsonReader.beginArray();
                        if (jsonReader.hasNext()) {
                            jsonReader.beginArray();
                            for (int i2 = 0; i2 < 2; i2++) {
                                if (jsonReader.hasNext()) {
                                    iArr[0][i2] = jsonReader.nextInt();
                                }
                            }
                            jsonReader.endArray();
                        }
                        jsonReader.endArray();
                        break;
                    default:
                        jsonReader.skipValue();
                        i = iNextInt;
                        iNextInt = i;
                        break;
                }
            }
            int i3 = iNextInt;
            jsonReader.endObject();
            if (strNextString2 != null) {
                com.bytedance.adsdk.lottie.g gVar = new com.bytedance.adsdk.lottie.g(i3, iNextInt2, strNextString, strNextString2, strNextString3, strNextString4, listR, strNextString5, iArr, jSONArrayCw, strNextString6, strNextString7, jVar);
                map2.put(gVar.qv(), gVar);
            } else {
                map.put(strNextString, arrayList);
            }
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void j(JsonReader jsonReader, g.j jVar) {
        byte b2;
        while (jsonReader.hasNext()) {
            try {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != -2128704353) {
                    b2 = (iHashCode == 3308 && strNextName.equals("gs")) ? (byte) 1 : (byte) -1;
                } else if (strNextName.equals("is_secondary")) {
                    b2 = 0;
                }
                if (b2 == 0) {
                    jVar.xt = jsonReader.nextBoolean();
                } else if (b2 != 1) {
                    jsonReader.skipValue();
                } else if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    jVar.j = new g.j.C0192j();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        if (((strNextName2.hashCode() == 114 && strNextName2.equals("r")) ? (byte) 0 : (byte) -1) != 0) {
                            jsonReader.skipValue();
                        } else {
                            jVar.j.j = (float) jsonReader.nextDouble();
                        }
                    }
                    jsonReader.endObject();
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
                return;
            }
        }
    }

    private static void j(JsonReader jsonReader, Map<String, com.bytedance.adsdk.lottie.model.cw> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals(LitePalParser.NODE_LIST)) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.lottie.model.cw cwVarJ = ws.j(jsonReader);
                    map.put(cwVarJ.xt(), cwVarJ);
                }
                jsonReader.endArray();
            }
        }
        jsonReader.endObject();
    }

    private static void j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar, SparseArray<com.bytedance.adsdk.lottie.model.r> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.lottie.model.r rVarJ = jy.j(jsonReader, mVar);
            sparseArray.put(rVarJ.hashCode(), rVarJ);
        }
        jsonReader.endArray();
    }

    private static void j(JsonReader jsonReader, List<com.bytedance.adsdk.lottie.model.m> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            float fNextDouble = 0.0f;
            String strNextString = null;
            float fNextDouble2 = 0.0f;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "cm":
                        strNextString = jsonReader.nextString();
                        break;
                    case "dr":
                        fNextDouble2 = (float) jsonReader.nextDouble();
                        break;
                    case "tm":
                        fNextDouble = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new com.bytedance.adsdk.lottie.model.m(strNextString, fNextDouble, fNextDouble2));
        }
        jsonReader.endArray();
    }
}
