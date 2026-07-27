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
        To view partially-correct add '--show-bad-code' argument
    */
    private static org.json.JSONArray cw(android.util.JsonReader r8) {
        /*
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            r8.beginArray()     // Catch: java.lang.Exception -> L71
        L8:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L71
            if (r1 == 0) goto L6d
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L71
            r1.<init>()     // Catch: java.lang.Exception -> L71
            r0.put(r1)     // Catch: java.lang.Exception -> L71
            r8.beginObject()     // Catch: java.lang.Exception -> L71
        L19:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Exception -> L71
            if (r2 == 0) goto L69
            java.lang.String r2 = r8.nextName()     // Catch: java.lang.Exception -> L71
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> L71
            r4 = 3324(0xcfc, float:4.658E-42)
            java.lang.String r5 = "vid"
            java.lang.String r6 = "hd"
            r7 = 1
            if (r3 == r4) goto L3e
            r4 = 116753(0x1c811, float:1.63606E-40)
            if (r3 == r4) goto L36
            goto L46
        L36:
            boolean r2 = r2.equals(r5)     // Catch: java.lang.Exception -> L71
            if (r2 == 0) goto L46
            r2 = 0
            goto L47
        L3e:
            boolean r2 = r2.equals(r6)     // Catch: java.lang.Exception -> L71
            if (r2 == 0) goto L46
            r2 = 1
            goto L47
        L46:
            r2 = -1
        L47:
            if (r2 == 0) goto L5c
            if (r2 == r7) goto L4f
            r8.skipValue()     // Catch: java.lang.Exception -> L71
            goto L19
        L4f:
            int r2 = r8.nextInt()     // Catch: org.json.JSONException -> L57 java.lang.Exception -> L71
            r1.put(r6, r2)     // Catch: org.json.JSONException -> L57 java.lang.Exception -> L71
            goto L19
        L57:
            r2 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r2)     // Catch: java.lang.Exception -> L71
            goto L19
        L5c:
            java.lang.String r2 = r8.nextString()     // Catch: org.json.JSONException -> L64 java.lang.Exception -> L71
            r1.put(r5, r2)     // Catch: org.json.JSONException -> L64 java.lang.Exception -> L71
            goto L19
        L64:
            r2 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r2)     // Catch: java.lang.Exception -> L71
            goto L19
        L69:
            r8.endObject()     // Catch: java.lang.Exception -> L71
            goto L8
        L6d:
            r8.endArray()     // Catch: java.lang.Exception -> L71
            goto L75
        L71:
            r8 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r8)
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.r.v.cw(android.util.JsonReader):org.json.JSONArray");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<com.bytedance.adsdk.lottie.g.xt> r(android.util.JsonReader r5) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.r.v.r(android.util.JsonReader):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void xt(android.util.JsonReader r5, com.bytedance.adsdk.lottie.m.xt r6) {
        /*
            r5.beginObject()     // Catch: java.io.IOException -> L63
        L3:
            boolean r0 = r5.hasNext()     // Catch: java.io.IOException -> L63
            if (r0 == 0) goto L5f
            java.lang.String r0 = r5.nextName()     // Catch: java.io.IOException -> L63
            int r1 = r0.hashCode()     // Catch: java.io.IOException -> L63
            r2 = 3239(0xca7, float:4.539E-42)
            r3 = 2
            r4 = 1
            if (r1 == r2) goto L35
            r2 = 3276(0xccc, float:4.59E-42)
            if (r1 == r2) goto L2b
            r2 = 107027(0x1a213, float:1.49977E-40)
            if (r1 == r2) goto L21
            goto L3f
        L21:
            java.lang.String r1 = "lel"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L63
            if (r0 == 0) goto L3f
            r0 = 2
            goto L40
        L2b:
            java.lang.String r1 = "fr"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L63
            if (r0 == 0) goto L3f
            r0 = 0
            goto L40
        L35:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L63
            if (r0 == 0) goto L3f
            r0 = 1
            goto L40
        L3f:
            r0 = -1
        L40:
            if (r0 == 0) goto L58
            if (r0 == r4) goto L51
            if (r0 == r3) goto L4a
            r5.skipValue()     // Catch: java.io.IOException -> L63
            goto L3
        L4a:
            org.json.JSONArray r0 = cw(r5)     // Catch: java.io.IOException -> L63
            r6.ae = r0     // Catch: java.io.IOException -> L63
            goto L3
        L51:
            java.lang.String r0 = r5.nextString()     // Catch: java.io.IOException -> L63
            r6.m = r0     // Catch: java.io.IOException -> L63
            goto L3
        L58:
            int r0 = r5.nextInt()     // Catch: java.io.IOException -> L63
            r6.up = r0     // Catch: java.io.IOException -> L63
            goto L3
        L5f:
            r5.endObject()     // Catch: java.io.IOException -> L63
            return
        L63:
            r5 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.r.v.xt(android.util.JsonReader, com.bytedance.adsdk.lottie.m$xt):void");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private static void j(android.util.JsonReader r6, com.bytedance.adsdk.lottie.m.j r7) {
        /*
            r6.beginObject()     // Catch: java.lang.Exception -> L71
        L3:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Exception -> L71
            if (r0 == 0) goto L6d
            java.lang.String r0 = r6.nextName()     // Catch: java.lang.Exception -> L71
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L71
            r2 = 104(0x68, float:1.46E-43)
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == r2) goto L3a
            switch(r1) {
                case 119: goto L30;
                case 120: goto L26;
                case 121: goto L1c;
                default: goto L1b;
            }     // Catch: java.lang.Exception -> L71
        L1b:
            goto L44
        L1c:
            java.lang.String r1 = "y"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L71
            if (r0 == 0) goto L44
            r0 = 1
            goto L45
        L26:
            java.lang.String r1 = "x"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L71
            if (r0 == 0) goto L44
            r0 = 0
            goto L45
        L30:
            java.lang.String r1 = "w"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L71
            if (r0 == 0) goto L44
            r0 = 2
            goto L45
        L3a:
            java.lang.String r1 = "h"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L71
            if (r0 == 0) goto L44
            r0 = 3
            goto L45
        L44:
            r0 = -1
        L45:
            if (r0 == 0) goto L66
            if (r0 == r5) goto L5f
            if (r0 == r4) goto L58
            if (r0 == r3) goto L51
            r6.skipValue()     // Catch: java.lang.Exception -> L71
            goto L3
        L51:
            java.lang.String r0 = r6.nextString()     // Catch: java.lang.Exception -> L71
            r7.r = r0     // Catch: java.lang.Exception -> L71
            goto L3
        L58:
            java.lang.String r0 = r6.nextString()     // Catch: java.lang.Exception -> L71
            r7.cw = r0     // Catch: java.lang.Exception -> L71
            goto L3
        L5f:
            java.lang.String r0 = r6.nextString()     // Catch: java.lang.Exception -> L71
            r7.xt = r0     // Catch: java.lang.Exception -> L71
            goto L3
        L66:
            java.lang.String r0 = r6.nextString()     // Catch: java.lang.Exception -> L71
            r7.j = r0     // Catch: java.lang.Exception -> L71
            goto L3
        L6d:
            r6.endObject()     // Catch: java.lang.Exception -> L71
            return
        L71:
            r6 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.r.v.j(android.util.JsonReader, com.bytedance.adsdk.lottie.m$j):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void j(android.util.JsonReader r7, com.bytedance.adsdk.lottie.m.cw r8) {
        /*
            r7.beginObject()     // Catch: java.lang.Exception -> L95
        L3:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> L95
            if (r0 == 0) goto L91
            java.lang.String r0 = r7.nextName()     // Catch: java.lang.Exception -> L95
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L95
            r2 = 3239(0xca7, float:4.539E-42)
            r3 = -1
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == r2) goto L38
            r2 = 107027(0x1a213, float:1.49977E-40)
            if (r1 == r2) goto L2e
            r2 = 3237004(0x31648c, float:4.536009E-39)
            if (r1 == r2) goto L24
            goto L42
        L24:
            java.lang.String r1 = "inel"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L95
            if (r0 == 0) goto L42
            r0 = 0
            goto L43
        L2e:
            java.lang.String r1 = "lel"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L95
            if (r0 == 0) goto L42
            r0 = 2
            goto L43
        L38:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L95
            if (r0 == 0) goto L42
            r0 = 1
            goto L43
        L42:
            r0 = -1
        L43:
            if (r0 == 0) goto L5b
            if (r0 == r6) goto L54
            if (r0 == r4) goto L4d
            r7.skipValue()     // Catch: java.lang.Exception -> L95
            goto L3
        L4d:
            org.json.JSONArray r0 = cw(r7)     // Catch: java.lang.Exception -> L95
            r8.cw = r0     // Catch: java.lang.Exception -> L95
            goto L3
        L54:
            java.lang.String r0 = r7.nextString()     // Catch: java.lang.Exception -> L95
            r8.j = r0     // Catch: java.lang.Exception -> L95
            goto L3
        L5b:
            int[][] r0 = new int[r6][]     // Catch: java.lang.Exception -> L95
            int[] r1 = new int[r4]     // Catch: java.lang.Exception -> L95
            r1[r5] = r3     // Catch: java.lang.Exception -> L95
            r1[r6] = r3     // Catch: java.lang.Exception -> L95
            r0[r5] = r1     // Catch: java.lang.Exception -> L95
            r8.xt = r0     // Catch: java.lang.Exception -> L95
            r7.beginArray()     // Catch: java.lang.Exception -> L95
            boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> L95
            if (r0 == 0) goto L8c
            r7.beginArray()     // Catch: java.lang.Exception -> L95
            r0 = 0
        L74:
            if (r0 >= r4) goto L89
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L95
            if (r1 == 0) goto L86
            int[][] r1 = r8.xt     // Catch: java.lang.Exception -> L95
            r1 = r1[r5]     // Catch: java.lang.Exception -> L95
            int r2 = r7.nextInt()     // Catch: java.lang.Exception -> L95
            r1[r0] = r2     // Catch: java.lang.Exception -> L95
        L86:
            int r0 = r0 + 1
            goto L74
        L89:
            r7.endArray()     // Catch: java.lang.Exception -> L95
        L8c:
            r7.endArray()     // Catch: java.lang.Exception -> L95
            goto L3
        L91:
            r7.endObject()     // Catch: java.lang.Exception -> L95
            return
        L95:
            r7 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.r.v.j(android.util.JsonReader, com.bytedance.adsdk.lottie.m$cw):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void j(android.util.JsonReader r7, com.bytedance.adsdk.lottie.m.xt r8) {
        /*
            r7.beginObject()     // Catch: java.lang.Exception -> L92
        L3:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L8e
            java.lang.String r0 = r7.nextName()     // Catch: java.lang.Exception -> L92
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L92
            r2 = 3139(0xc43, float:4.399E-42)
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == r2) goto L53
            r2 = 3232(0xca0, float:4.529E-42)
            if (r1 == r2) goto L49
            r2 = 3571(0xdf3, float:5.004E-42)
            if (r1 == r2) goto L3f
            r2 = 3666(0xe52, float:5.137E-42)
            if (r1 == r2) goto L35
            r2 = 98713(0x18199, float:1.38326E-40)
            if (r1 == r2) goto L2b
            goto L5d
        L2b:
            java.lang.String r1 = "cpf"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L5d
            r0 = 4
            goto L5e
        L35:
            java.lang.String r1 = "se"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L5d
            r0 = 0
            goto L5e
        L3f:
            java.lang.String r1 = "pc"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L5d
            r0 = 3
            goto L5e
        L49:
            java.lang.String r1 = "ee"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L5d
            r0 = 2
            goto L5e
        L53:
            java.lang.String r1 = "be"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L5d
            r0 = 1
            goto L5e
        L5d:
            r0 = -1
        L5e:
            if (r0 == 0) goto L86
            if (r0 == r6) goto L7e
            if (r0 == r5) goto L77
            if (r0 == r4) goto L70
            if (r0 == r3) goto L6c
            r7.skipValue()     // Catch: java.lang.Exception -> L92
            goto L3
        L6c:
            xt(r7, r8)     // Catch: java.lang.Exception -> L92
            goto L3
        L70:
            int r0 = r7.nextInt()     // Catch: java.lang.Exception -> L92
            r8.r = r0     // Catch: java.lang.Exception -> L92
            goto L3
        L77:
            java.util.Map r0 = xt(r7)     // Catch: java.lang.Exception -> L92
            r8.cw = r0     // Catch: java.lang.Exception -> L92
            goto L3
        L7e:
            java.util.Map r0 = xt(r7)     // Catch: java.lang.Exception -> L92
            r8.xt = r0     // Catch: java.lang.Exception -> L92
            goto L3
        L86:
            int r0 = r7.nextInt()     // Catch: java.lang.Exception -> L92
            r8.j = r0     // Catch: java.lang.Exception -> L92
            goto L3
        L8e:
            r7.endObject()     // Catch: java.lang.Exception -> L92
            return
        L92:
            r7 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.r.v.j(android.util.JsonReader, com.bytedance.adsdk.lottie.m$xt):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void j(android.util.JsonReader r7, com.bytedance.adsdk.lottie.m.r r8) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.r.v.j(android.util.JsonReader, com.bytedance.adsdk.lottie.m$r):void");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private static void j(android.util.JsonReader r6, com.bytedance.adsdk.lottie.g.j r7) {
        /*
        L0:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L88
            java.lang.String r0 = r6.nextName()     // Catch: java.lang.Exception -> L89
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L89
            r2 = -2128704353(0xffffffff811e8c9f, float:-2.9120907E-38)
            r3 = 0
            r4 = 1
            r5 = -1
            if (r1 == r2) goto L25
            r2 = 3308(0xcec, float:4.635E-42)
            if (r1 == r2) goto L1b
            goto L2f
        L1b:
            java.lang.String r1 = "gs"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L2f
            r0 = 1
            goto L30
        L25:
            java.lang.String r1 = "is_secondary"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L2f
            r0 = 0
            goto L30
        L2f:
            r0 = -1
        L30:
            if (r0 == 0) goto L80
            if (r0 == r4) goto L38
            r6.skipValue()     // Catch: java.lang.Exception -> L89
            goto L0
        L38:
            android.util.JsonToken r0 = r6.peek()     // Catch: java.lang.Exception -> L89
            android.util.JsonToken r1 = android.util.JsonToken.NULL     // Catch: java.lang.Exception -> L89
            if (r0 != r1) goto L44
            r6.nextNull()     // Catch: java.lang.Exception -> L89
            goto L0
        L44:
            com.bytedance.adsdk.lottie.g$j$j r0 = new com.bytedance.adsdk.lottie.g$j$j     // Catch: java.lang.Exception -> L89
            r0.<init>()     // Catch: java.lang.Exception -> L89
            r7.j = r0     // Catch: java.lang.Exception -> L89
            r6.beginObject()     // Catch: java.lang.Exception -> L89
        L4e:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L7c
            java.lang.String r0 = r6.nextName()     // Catch: java.lang.Exception -> L89
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L89
            r2 = 114(0x72, float:1.6E-43)
            if (r1 == r2) goto L61
            goto L6b
        L61:
            java.lang.String r1 = "r"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L6b
            r0 = 0
            goto L6c
        L6b:
            r0 = -1
        L6c:
            if (r0 == 0) goto L72
            r6.skipValue()     // Catch: java.lang.Exception -> L89
            goto L4e
        L72:
            com.bytedance.adsdk.lottie.g$j$j r0 = r7.j     // Catch: java.lang.Exception -> L89
            double r1 = r6.nextDouble()     // Catch: java.lang.Exception -> L89
            float r1 = (float) r1     // Catch: java.lang.Exception -> L89
            r0.j = r1     // Catch: java.lang.Exception -> L89
            goto L4e
        L7c:
            r6.endObject()     // Catch: java.lang.Exception -> L89
            goto L0
        L80:
            boolean r0 = r6.nextBoolean()     // Catch: java.lang.Exception -> L89
            r7.xt = r0     // Catch: java.lang.Exception -> L89
            goto L0
        L88:
            return
        L89:
            r6 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.r.v.j(android.util.JsonReader, com.bytedance.adsdk.lottie.g$j):void");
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
