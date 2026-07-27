package com.netease.nimlib.mixpush.c;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Integer, Boolean> f15432a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Integer, Boolean> f15433b = new HashMap();

    public static boolean a(Context context, int i) {
        try {
            Boolean bool = Boolean.TRUE;
            Map<Integer, Boolean> map = f15432a;
            if (bool.equals(map.get(Integer.valueOf(i)))) {
                return bool.equals(f15433b.get(Integer.valueOf(i)));
            }
            a aVarA = f.a(i);
            boolean z = aVarA != null && aVarA.isLocalSupport(context);
            f15433b.put(Integer.valueOf(i), Boolean.valueOf(z));
            map.put(Integer.valueOf(i), bool);
            return z;
        } catch (Throwable th) {
            com.netease.nimlib.log.b.l("MixPushSuggest suggestPush error, puthType=" + i + ",exception = " + th);
            return false;
        }
    }

    @NonNull
    public static Set<Integer> a(Context context) {
        HashSet hashSet = new HashSet();
        if (a(context, 5)) {
            hashSet.add(5);
        }
        if (a(context, 6)) {
            hashSet.add(6);
        }
        if (a(context, 7)) {
            hashSet.add(7);
        }
        if (a(context, 8)) {
            hashSet.add(8);
        }
        if (a(context, 9)) {
            hashSet.add(9);
        }
        if (a(context, 10)) {
            hashSet.add(10);
        }
        if (a(context, 11)) {
            hashSet.add(11);
        }
        com.netease.nimlib.log.b.l("MixPushSuggest filterSuggestPush = " + hashSet);
        return hashSet;
    }
}
