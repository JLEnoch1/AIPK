package com.netease.nimlib.d;

import android.text.TextUtils;
import com.netease.nimlib.push.packet.asymmetric.AsymmetricType;
import com.netease.nimlib.push.packet.symmetry.SymmetryType;
import com.netease.nimlib.sdk.ServerAddresses;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    enum a {
        REL("link.netease.im:8080", g.f15036a, "https://lbs.netease.im/lbs/conf.jsp", g.f15037b, "https://check-ipv4.netease.im/", "https://check-ipv6.netease.im/");


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f15033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<String> f15034c;
        private final String d;
        private final List<String> e;
        private final String f;
        private final String g;

        a(String str, List list, String str2, List list2, String str3, String str4) {
            this.f15033b = str;
            this.f15034c = list;
            this.d = str2;
            this.e = list2;
            this.f = str3;
            this.g = str4;
        }

        public String a() {
            return this.f15033b;
        }

        public List<String> b() {
            return this.f15034c;
        }

        public String c() {
            return this.d;
        }

        public List<String> d() {
            return this.e;
        }

        public String e() {
            return this.f;
        }

        public String f() {
            return this.g;
        }
    }

    public static boolean a() {
        return b() && com.netease.nimlib.c.i().test;
    }

    public static boolean b() {
        return com.netease.nimlib.c.i() != null;
    }

    public static boolean c() {
        ServerAddresses serverAddressesI = com.netease.nimlib.c.i();
        return (serverAddressesI == null || TextUtils.isEmpty(serverAddressesI.negoKeyEncaKeyParta) || TextUtils.isEmpty(serverAddressesI.negoKeyEncaKeyPartb)) ? false : true;
    }

    public static boolean d() {
        ServerAddresses serverAddressesI = com.netease.nimlib.c.i();
        return (serverAddressesI == null || TextUtils.isEmpty(serverAddressesI.module)) ? false : true;
    }

    public static AsymmetricType e() {
        AsymmetricType asymmetricType;
        ServerAddresses serverAddressesI = com.netease.nimlib.c.i();
        return (serverAddressesI == null || (asymmetricType = serverAddressesI.negoKeyNeca) == null) ? AsymmetricType.RSA : asymmetricType;
    }

    public static SymmetryType f() {
        SymmetryType symmetryType;
        ServerAddresses serverAddressesI = com.netease.nimlib.c.i();
        return (serverAddressesI == null || (symmetryType = serverAddressesI.commEnca) == null) ? SymmetryType.RC4 : symmetryType;
    }
}
