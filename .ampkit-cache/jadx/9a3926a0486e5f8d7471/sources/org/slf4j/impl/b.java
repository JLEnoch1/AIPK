package org.slf4j.impl;

import io.jsonwebtoken.JwtParser;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
class b implements k5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f12716a = new ConcurrentHashMap();

    b() {
    }

    private static String b(String str) {
        int length = str.length();
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            int i6 = iLastIndexOf + 1;
            if (length - i6 <= 23) {
                return str.substring(i6);
            }
        }
        return '*' + str.substring((length - 23) + 1);
    }

    static String c(String str) {
        if (str == null) {
            return "null";
        }
        int length = str.length();
        if (length <= 23) {
            return str;
        }
        StringBuilder sb = new StringBuilder(26);
        int i6 = 0;
        int length2 = 0;
        do {
            int iIndexOf = str.indexOf(46, i6);
            if (iIndexOf == -1) {
                int i7 = length - i6;
                if (length2 == 0 || length2 + i7 > 23) {
                    return b(str);
                }
                sb.append((CharSequence) str, i6, length);
                return sb.toString();
            }
            sb.append(str.charAt(i6));
            if (iIndexOf - i6 > 1) {
                sb.append('*');
            }
            sb.append(JwtParser.SEPARATOR_CHAR);
            i6 = iIndexOf + 1;
            length2 = sb.length();
        } while (length2 <= 23);
        return b(str);
    }

    @Override // k5.a
    public k5.b a(String str) {
        String strC = c(str);
        k5.b bVar = (k5.b) this.f12716a.get(strC);
        if (bVar != null) {
            return bVar;
        }
        a aVar = new a(strC);
        k5.b bVar2 = (k5.b) this.f12716a.putIfAbsent(strC, aVar);
        return bVar2 == null ? aVar : bVar2;
    }
}
