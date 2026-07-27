package com.xiaomi.push;

import android.util.Pair;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class eq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Vector<Pair<String, Long>> f19446a = new Vector<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ConcurrentHashMap<String, Long> f475a = new ConcurrentHashMap<>();

    public static String a() {
        StringBuilder sb = new StringBuilder();
        synchronized (f19446a) {
            for (int i = 0; i < f19446a.size(); i++) {
                Pair<String, Long> pairElementAt = f19446a.elementAt(i);
                sb.append((String) pairElementAt.first);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(pairElementAt.second);
                if (i < f19446a.size() - 1) {
                    sb.append(";");
                }
            }
            f19446a.clear();
        }
        return sb.toString();
    }
}
