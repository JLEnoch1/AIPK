package com.google.android.datatransport.cct;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import defpackage.ho0;
import defpackage.qo0;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements ho0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f9190c;
    static final String d;
    private static final String e;
    private static final Set<qo0> f;
    public static final a g;
    public static final a h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f9191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f9192b;

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f9190c = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        d = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        e = strA3;
        f = Collections.unmodifiableSet(new HashSet(Arrays.asList(qo0.b("proto"), qo0.b(BodyData.TYPE_JSON))));
        g = new a(strA, null);
        h = new a(strA2, strA3);
    }

    public a(@NonNull String str, @Nullable String str2) {
        this.f9191a = str;
        this.f9192b = str2;
    }

    @NonNull
    public static a c(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // defpackage.ho0
    public Set<qo0> a() {
        return f;
    }

    @Nullable
    public byte[] b() {
        String str = this.f9192b;
        if (str == null && this.f9191a == null) {
            return null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = "1$";
        objArr[1] = this.f9191a;
        objArr[2] = "\\";
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        return String.format("%s%s%s%s", objArr).getBytes(Charset.forName("UTF-8"));
    }

    @Nullable
    public String d() {
        return this.f9192b;
    }

    @NonNull
    public String e() {
        return this.f9191a;
    }

    @Override // defpackage.sh0
    @Nullable
    public byte[] getExtras() {
        return b();
    }

    @Override // defpackage.sh0
    @NonNull
    public String getName() {
        return "cct";
    }
}
