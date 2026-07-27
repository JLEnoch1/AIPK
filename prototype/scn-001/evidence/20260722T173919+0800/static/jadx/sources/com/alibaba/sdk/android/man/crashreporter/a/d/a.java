package com.alibaba.sdk.android.man.crashreporter.a.d;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Map;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(Map<String, String> map, Context context) {
        if (context != null) {
            try {
                if (!map.containsKey("pt")) {
                    String strA = a(context, "package_type");
                    if (!TextUtils.isEmpty(strA)) {
                        map.put("pt", strA);
                    }
                }
                if (!map.containsKey(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                    String strA2 = a(context, "project_id");
                    if (!TextUtils.isEmpty(strA2)) {
                        map.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, strA2);
                    }
                }
                if (!map.containsKey(MapBundleKey.MapObjKey.OBJ_BID)) {
                    String strA3 = a(context, "build_id");
                    if (!TextUtils.isEmpty(strA3)) {
                        map.put(MapBundleKey.MapObjKey.OBJ_BID, strA3);
                    }
                }
                if (map.containsKey("bv")) {
                    return;
                }
                String strA4 = a(context, "base_version");
                if (TextUtils.isEmpty(strA4)) {
                    return;
                }
                map.put("bv", strA4);
            } catch (Exception e) {
                com.alibaba.sdk.android.man.crashreporter.b.a.d("get MetaData err", e);
            }
        }
    }

    public static byte[] b(Map map) {
        try {
            if (map == null) {
                com.alibaba.sdk.android.man.crashreporter.b.a.e("serializeMetaData err,map is null!");
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(map);
            objectOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("serializeMetaData err!", e);
            return null;
        }
    }

    public static String d(Context context) {
        if (context == null) {
            return null;
        }
        String strA = a(context, "base_version");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return strA;
    }

    public static String a(Context context, String str) {
        int identifier;
        if (context == null) {
            return null;
        }
        try {
            identifier = context.getResources().getIdentifier(str, ResIdentify.RES_TYPE_STRING, context.getPackageName());
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("getString Id error", e);
            identifier = 0;
        }
        if (identifier != 0) {
            return context.getString(identifier);
        }
        return null;
    }
}
