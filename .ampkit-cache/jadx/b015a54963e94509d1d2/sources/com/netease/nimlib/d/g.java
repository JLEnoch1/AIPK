package com.netease.nimlib.d;

import android.text.TextUtils;
import com.netease.nimlib.sdk.NimHandshakeType;
import com.netease.nimlib.sdk.ServerAddresses;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final List<String> f15036a = new ArrayList(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final List<String> f15037b = new ArrayList(0);

    public static String a() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().lbs;
        return TextUtils.isEmpty(str) ? f.f15035a.c() : str;
    }

    public static List<String> b() {
        List<String> list = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().lbsBackup;
        return com.netease.nimlib.o.f.c((Collection) list) ? f.f15035a.d() : list;
    }

    public static String c() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().probeIpv4Url;
        return TextUtils.isEmpty(str) ? f.f15035a.e() : str;
    }

    public static String d() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().probeIpv6Url;
        return TextUtils.isEmpty(str) ? f.f15035a.f() : str;
    }

    public static String e() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().defaultLink;
        return TextUtils.isEmpty(str) ? f.f15035a.a() : str;
    }

    public static List<String> f() {
        List<String> list = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().defaultLinkBackup;
        return com.netease.nimlib.o.f.c((Collection) list) ? f.f15035a.b() : list;
    }

    public static String g() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().linkIpv6;
        return TextUtils.isEmpty(str) ? f.f15035a.a() : str;
    }

    public static String h() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().nosUploadLbs;
        return TextUtils.isEmpty(str) ? "https://wannos.127.net/lbs" : str;
    }

    public static String i() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().nosUploadDefaultLink;
        return TextUtils.isEmpty(str) ? "https://nosup-hz1.127.net" : str;
    }

    public static String j() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().nosUpload;
        return TextUtils.isEmpty(str) ? "nosup-hz1.127.net" : str;
    }

    public static String k() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().nosDownloadUrlFormat;
        return TextUtils.isEmpty(str) ? "{bucket}-nosdn.netease.im/{object}" : str;
    }

    public static String l() {
        String str = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().nosDownload;
        return TextUtils.isEmpty(str) ? "nos.netease.com" : str;
    }

    public static String m() {
        if (com.netease.nimlib.c.i() == null || TextUtils.isEmpty(com.netease.nimlib.c.i().nosAccess)) {
            return null;
        }
        return com.netease.nimlib.c.i().nosAccess;
    }

    public static NimHandshakeType n() {
        NimHandshakeType nimHandshakeType;
        NimHandshakeType nimHandshakeType2 = NimHandshakeType.V1;
        ServerAddresses serverAddressesI = com.netease.nimlib.c.i();
        return (serverAddressesI == null || (nimHandshakeType = serverAddressesI.handshakeType) == null) ? nimHandshakeType2 : nimHandshakeType;
    }
}
