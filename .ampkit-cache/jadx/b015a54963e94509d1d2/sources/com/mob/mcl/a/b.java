package com.mob.mcl.a;

import android.os.Bundle;
import android.text.TextUtils;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.network.StringPart;
import com.mob.tools.utils.HashonHelper;
import java.io.Serializable;
import java.util.HashMap;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13553c;
    public String d;
    public int e;
    public int f;
    public int g;

    public static HashMap<String, String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return HashonHelper.fromJson(str);
    }

    public static b a(Bundle bundle) {
        b bVar = new b();
        if (bundle != null) {
            bVar.f13551a = bundle.getString("type");
            bVar.f13552b = bundle.getString("url");
            bVar.f13553c = bundle.getString("headers");
            bVar.e = bundle.getInt("chunkLength");
            bVar.d = bundle.getString(AgooConstants.MESSAGE_BODY);
            bVar.f = bundle.getInt("readTimout");
            bVar.g = bundle.getInt("connectionTimeout");
        }
        return bVar;
    }

    public static Bundle a(String str, String str2, HashMap<String, String> map, StringPart stringPart, int i, NetworkHelper.NetworkTimeOut networkTimeOut) {
        Bundle bundle = new Bundle();
        bundle.putString("type", str);
        bundle.putString("url", str2);
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        new HashonHelper();
        bundle.putString("headers", HashonHelper.fromHashMap(map2));
        bundle.putInt("chunkLength", i);
        if (stringPart != null) {
            bundle.putString(AgooConstants.MESSAGE_BODY, stringPart.toString());
        }
        bundle.putInt("readTimout", networkTimeOut.readTimout);
        bundle.putInt("connectionTimeout", networkTimeOut.connectionTimeout);
        return bundle;
    }
}
