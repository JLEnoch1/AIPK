package com.bouncycastle.util;

import anetwork.channel.util.RequestConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class Properties {
    private static final ThreadLocal threadProperties = new ThreadLocal();

    private Properties() {
    }

    public static BigInteger asBigInteger(String str) {
        String strFetchProperty = fetchProperty(str);
        if (strFetchProperty != null) {
            return new BigInteger(strFetchProperty);
        }
        return null;
    }

    public static Set asKeySet(String str) {
        HashSet hashSet = new HashSet();
        String strFetchProperty = fetchProperty(str);
        if (strFetchProperty != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(strFetchProperty, Constants.ACCEPT_TIME_SEPARATOR_SP);
            while (stringTokenizer.hasMoreElements()) {
                hashSet.add(Strings.toLowerCase(stringTokenizer.nextToken()).trim());
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static String fetchProperty(final String str) {
        return (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: com.bouncycastle.util.Properties.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                Map map = (Map) Properties.threadProperties.get();
                return map != null ? map.get(str) : System.getProperty(str);
            }
        });
    }

    public static boolean isOverrideSet(String str) {
        try {
            String strFetchProperty = fetchProperty(str);
            if (strFetchProperty != null) {
                return RequestConstant.TRUE.equals(Strings.toLowerCase(strFetchProperty));
            }
        } catch (AccessControlException unused) {
        }
        return false;
    }

    public static boolean removeThreadOverride(String str) {
        boolean zIsOverrideSet = isOverrideSet(str);
        ThreadLocal threadLocal = threadProperties;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            return false;
        }
        map.remove(str);
        threadLocal.set(map);
        return zIsOverrideSet;
    }

    public static boolean setThreadOverride(String str, boolean z) {
        boolean zIsOverrideSet = isOverrideSet(str);
        ThreadLocal threadLocal = threadProperties;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
        }
        map.put(str, z ? RequestConstant.TRUE : RequestConstant.FALSE);
        threadLocal.set(map);
        return zIsOverrideSet;
    }
}
