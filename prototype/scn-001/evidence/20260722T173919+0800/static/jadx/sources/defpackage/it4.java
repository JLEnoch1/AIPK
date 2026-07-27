package defpackage;

import com.bouncycastle.math.a;
import com.qq.e.comm.managers.setting.GlobalSetting;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public interface it4 {
    public static final lb5 A;
    public static final lb5 B;
    public static final lb5 C;
    public static final lb5 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lb5 f22860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lb5 f22861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final lb5 f22862c;
    public static final lb5 d;
    public static final lb5 e;
    public static final lb5 f;
    public static final lb5 g;
    public static final lb5 h;
    public static final lb5 i;
    public static final lb5 j;
    public static final lb5 k;
    public static final lb5 l;
    public static final lb5 m;
    public static final lb5 n;
    public static final lb5 o;
    public static final lb5 p;
    public static final lb5 q;
    public static final lb5 r;
    public static final lb5 s;
    public static final lb5 t;
    public static final lb5 u;
    public static final lb5 v;
    public static final lb5 w;
    public static final lb5 x;
    public static final lb5 y;
    public static final lb5 z;

    static {
        lb5 lb5Var = new lb5("1.2.840.10045");
        lb5 lb5Var2 = new lb5(lb5Var, "1");
        f22860a = new lb5(lb5Var2, "1");
        lb5 lb5Var3 = new lb5(lb5Var2, "2");
        f22861b = lb5Var3;
        if (!lb5.p("3.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3.1", " not a valid OID branch"));
        }
        f22862c = new lb5(lb5Var3, "3.2");
        d = new lb5(lb5Var3, "3.3");
        lb5 lb5Var4 = new lb5(lb5Var, "4");
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        e = new lb5(new lb5(lb5Var, "2"), "1");
        f = new lb5(lb5Var4, "3");
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        if (!lb5.p("3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3", " not a valid OID branch"));
        }
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        lb5 lb5Var5 = new lb5(lb5Var, "3");
        lb5 lb5Var6 = new lb5(lb5Var5, "0");
        g = new lb5(lb5Var6, "1");
        h = new lb5(lb5Var6, "2");
        i = new lb5(lb5Var6, "3");
        j = new lb5(lb5Var6, "4");
        k = new lb5(lb5Var6, "5");
        l = new lb5(lb5Var6, GlobalSetting.NATIVE_UNIFIED_AD);
        m = new lb5(lb5Var6, GlobalSetting.UNIFIED_BANNER_AD);
        if (!lb5.p("8", 0)) {
            throw new IllegalArgumentException(a.a("string ", "8", " not a valid OID branch"));
        }
        if (!lb5.p("9", 0)) {
            throw new IllegalArgumentException(a.a("string ", "9", " not a valid OID branch"));
        }
        n = new lb5(lb5Var6, AgooConstants.ACK_REMOVE_PACKAGE);
        o = new lb5(lb5Var6, AgooConstants.ACK_BODY_NULL);
        p = new lb5(lb5Var6, AgooConstants.ACK_PACK_NULL);
        q = new lb5(lb5Var6, AgooConstants.ACK_FLAG_NULL);
        if (!lb5.p(AgooConstants.ACK_PACK_NOBIND, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_NOBIND, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_PACK_ERROR, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_ERROR, " not a valid OID branch"));
        }
        r = new lb5(lb5Var6, "16");
        s = new lb5(lb5Var6, "17");
        t = new lb5(lb5Var6, "18");
        u = new lb5(lb5Var6, "19");
        v = new lb5(lb5Var6, "20");
        lb5 lb5Var7 = new lb5(lb5Var5, "1");
        w = new lb5(lb5Var7, "1");
        x = new lb5(lb5Var7, "2");
        y = new lb5(lb5Var7, "3");
        z = new lb5(lb5Var7, "4");
        A = new lb5(lb5Var7, "5");
        B = new lb5(lb5Var7, GlobalSetting.NATIVE_UNIFIED_AD);
        C = new lb5(lb5Var7, GlobalSetting.UNIFIED_BANNER_AD);
        D = new lb5("1.2.840.10040.4.1");
        if (!lb5.r("1.2.840.10040.4.3")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.10040.4.3", " not an OID"));
        }
        if (!lb5.r("1.3.133.16.840.63.0")) {
            throw new IllegalArgumentException(a.a("string ", "1.3.133.16.840.63.0", " not an OID"));
        }
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        if (!lb5.p("3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3", " not a valid OID branch"));
        }
        if (!lb5.p("16", 0)) {
            throw new IllegalArgumentException(a.a("string ", "16", " not a valid OID branch"));
        }
        if (!lb5.r("1.2.840.10046")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.10046", " not an OID"));
        }
        if (!lb5.p("2.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2.1", " not a valid OID branch"));
        }
        if (!lb5.p("3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3", " not a valid OID branch"));
        }
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        if (!lb5.p("3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3", " not a valid OID branch"));
        }
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        if (!lb5.p("5", 0)) {
            throw new IllegalArgumentException(a.a("string ", "5", " not a valid OID branch"));
        }
        if (!lb5.p(GlobalSetting.NATIVE_UNIFIED_AD, 0)) {
            throw new IllegalArgumentException(a.a("string ", GlobalSetting.NATIVE_UNIFIED_AD, " not a valid OID branch"));
        }
        if (!lb5.p(GlobalSetting.UNIFIED_BANNER_AD, 0)) {
            throw new IllegalArgumentException(a.a("string ", GlobalSetting.UNIFIED_BANNER_AD, " not a valid OID branch"));
        }
        if (!lb5.p("8", 0)) {
            throw new IllegalArgumentException(a.a("string ", "8", " not a valid OID branch"));
        }
    }
}
