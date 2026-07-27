package com.efs.sdk.memleaksdk.monitor.internal;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.vivo.push.PushClientConstants;
import defpackage.fq3;
import defpackage.lr4;
import defpackage.pn1;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes3.dex */
public final class bi implements Serializable {
    public static final a h = new a(0);
    private static final long serialVersionUID = -3616216391305196341L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<String> f8615c;
    final b d;
    public String e;
    public final Integer f;
    public final Integer g;
    private final c i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }

        final String a(long j) {
            if (j < 1000) {
                return j + " B";
            }
            double d = j;
            double d2 = 1000;
            int iLog = (int) (Math.log(d) / Math.log(d2));
            char cCharAt = "kMGTPE".charAt(iLog - 1);
            fq3 fq3Var = fq3.f20885a;
            String str = String.format("%.1f %sB", Arrays.copyOf(new Object[]{Double.valueOf(d / Math.pow(d2, iLog)), Character.valueOf(cCharAt)}, 2));
            pn1.e(str, "java.lang.String.format(format, *args)");
            return str;
        }
    }

    public enum b {
        NOT_LEAKING,
        LEAKING,
        UNKNOWN
    }

    public enum c {
        CLASS,
        ARRAY,
        INSTANCE
    }

    public bi(long j, c cVar, String str, Set<String> set, b bVar, String str2, Integer num, Integer num2) {
        pn1.f(cVar, "type");
        pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
        pn1.f(set, "labels");
        pn1.f(bVar, "leakingStatus");
        pn1.f(str2, "leakingStatusReason");
        this.f8613a = j;
        this.i = cVar;
        this.f8614b = str;
        this.f8615c = set;
        this.d = bVar;
        this.e = str2;
        this.f = num;
        this.g = num2;
    }

    public final void a(String str) {
        pn1.f(str, "<set-?>");
        this.e = str;
    }

    public final String b() {
        String strName = this.i.name();
        Locale locale = Locale.US;
        pn1.e(locale, "Locale.US");
        if (strName == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strName.toLowerCase(locale);
        pn1.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bi)) {
            return false;
        }
        bi biVar = (bi) obj;
        return this.f8613a == biVar.f8613a && pn1.a(this.i, biVar.i) && pn1.a(this.f8614b, biVar.f8614b) && pn1.a(this.f8615c, biVar.f8615c) && pn1.a(this.d, biVar.d) && pn1.a(this.e, biVar.e) && pn1.a(this.f, biVar.f) && pn1.a(this.g, biVar.g);
    }

    public int hashCode() {
        int iA = lr4.a(this.f8613a) * 31;
        c cVar = this.i;
        int iHashCode = (iA + (cVar != null ? cVar.hashCode() : 0)) * 31;
        String str = this.f8614b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Set<String> set = this.f8615c;
        int iHashCode3 = (iHashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        b bVar = this.d;
        int iHashCode4 = (iHashCode3 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.g;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return a(this, "", "\u200b  ", true, null, 8);
    }

    public final String a() {
        return ct.a(this.f8614b, '.');
    }

    public static /* synthetic */ String a(bi biVar, String str, String str2, boolean z, String str3, int i) {
        if ((i & 8) != 0) {
            str3 = biVar.b();
        }
        return biVar.a(str, str2, z, str3);
    }

    public final String a(String str, String str2, boolean z, String str3) {
        String str4;
        pn1.f(str, "firstLinePrefix");
        pn1.f(str2, "additionalLinesPrefix");
        pn1.f(str3, "typeName");
        int i = bj.f8622a[this.d.ordinal()];
        if (i == 1) {
            str4 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        } else if (i == 2) {
            str4 = "NO (" + this.e + ')';
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str4 = "YES (" + this.e + ')';
        }
        String str5 = "" + str + this.f8614b + ' ' + str3;
        if (z) {
            str5 = str5 + '\n' + str2 + "Leaking: " + str4;
        }
        if (this.f != null) {
            str5 = str5 + '\n' + str2 + "Retaining " + h.a(r6.intValue()) + " in " + this.g + " objects";
        }
        Iterator<String> it = this.f8615c.iterator();
        while (it.hasNext()) {
            str5 = str5 + '\n' + str2 + it.next();
        }
        return str5;
    }
}
