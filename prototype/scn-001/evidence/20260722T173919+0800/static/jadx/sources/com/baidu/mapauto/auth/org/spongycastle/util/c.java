package com.baidu.mapauto.auth.org.spongycastle.util;

import anetwork.channel.util.RequestConstant;
import java.security.AccessControlException;
import java.security.AccessController;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f5306a = new ThreadLocal();

    public static boolean a() {
        try {
            String str = (String) AccessController.doPrivileged(new b());
            if (str == null) {
                return false;
            }
            int i = d.f5307a;
            char[] charArray = str.toCharArray();
            boolean z = false;
            for (int i2 = 0; i2 != charArray.length; i2++) {
                char c2 = charArray[i2];
                if ('A' <= c2 && 'Z' >= c2) {
                    charArray[i2] = (char) ((c2 - 'A') + 97);
                    z = true;
                }
            }
            if (z) {
                str = new String(charArray);
            }
            return RequestConstant.TRUE.equals(str);
        } catch (AccessControlException unused) {
            return false;
        }
    }
}
