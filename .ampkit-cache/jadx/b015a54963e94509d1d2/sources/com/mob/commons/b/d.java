package com.mob.commons.b;

import android.content.Context;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.ab;
import com.mob.commons.s;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f13334a = s.a("005HdldffiYd3fi");

    public static synchronized HashMap<String, Object> a(Context context) {
        HashMap<String, Object> map = new HashMap<>();
        HashMap<String, Object> mapA = a();
        boolean z = mapA != null && mapA.size() > 0;
        if (z) {
            HashMap map2 = new HashMap();
            if (mapA.containsKey(s.a("004$dgdcdidc"))) {
                mapA.put(s.a("005d*dgdcdidc"), mapA.remove(s.a("004Gdgdcdidc")));
            }
            map2.putAll(mapA);
            map.put(s.a("009AefdidcfiedKdchf"), map2);
        }
        String strAh = com.mob.tools.b.c.a(context).d().ah();
        if (!z && TextUtils.isEmpty(strAh)) {
            return null;
        }
        map.put(s.a("004Jdk6d@didc"), strAh);
        a(strAh);
        return map;
    }

    public static String b(Context context) {
        return e.b(context);
    }

    private static HashMap<String, Object> a() {
        HashMap<String, Object> map;
        File file = new File(MobSDK.getContext().getFilesDir().getAbsolutePath() + s.a("005lUhcdkff)l"), f13334a);
        if (file.exists()) {
            map = (HashMap) ResHelper.readObjectFromFile(file.getAbsolutePath());
            ab.a().b("all_ds", map);
            file.delete();
        } else {
            map = null;
        }
        return (map == null || map.isEmpty()) ? (HashMap) ab.a().c("all_ds", null) : map;
    }

    private static void a(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put(s.a("004MdkJd*didc"), str);
        }
        ab.a().b("all_ds", map);
    }
}
