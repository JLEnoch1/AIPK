package defpackage;

import com.bouncycastle.math.a;
import com.qq.e.comm.managers.setting.GlobalSetting;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes6.dex */
public interface jq4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lb5 f23147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lb5 f23148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final lb5 f23149c;
    public static final lb5 d;
    public static final lb5 e;
    public static final lb5 f;
    public static final lb5 g;
    public static final lb5 h;
    public static final lb5 i;

    static {
        lb5 lb5Var = new lb5("1.2.840.113549.1.1");
        f23147a = new lb5(lb5Var, "1");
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
        f23148b = new lb5(lb5Var, "8");
        if (!lb5.p("9", 0)) {
            throw new IllegalArgumentException(a.a("string ", "9", " not a valid OID branch"));
        }
        f23149c = new lb5(lb5Var, AgooConstants.ACK_REMOVE_PACKAGE);
        if (!lb5.p(AgooConstants.ACK_BODY_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_BODY_NULL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_PACK_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_NULL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_FLAG_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_FLAG_NULL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_PACK_NOBIND, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_NOBIND, " not a valid OID branch"));
        }
        d = new lb5(new lb5("1.2.840.113549.1.3"), "1");
        if (!lb5.r("1.2.840.113549.1.5")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.5", " not an OID"));
        }
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        if (!lb5.p("3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3", " not a valid OID branch"));
        }
        if (!lb5.p(GlobalSetting.NATIVE_UNIFIED_AD, 0)) {
            throw new IllegalArgumentException(a.a("string ", GlobalSetting.NATIVE_UNIFIED_AD, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_REMOVE_PACKAGE, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_REMOVE_PACKAGE, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_BODY_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_BODY_NULL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_FLAG_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_FLAG_NULL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_PACK_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_NULL, " not a valid OID branch"));
        }
        if (!lb5.r("1.2.840.113549.3")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.3", " not an OID"));
        }
        if (!lb5.p(GlobalSetting.UNIFIED_BANNER_AD, 0)) {
            throw new IllegalArgumentException(a.a("string ", GlobalSetting.UNIFIED_BANNER_AD, " not a valid OID branch"));
        }
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        lb5 lb5Var2 = new lb5("1.2.840.113549.2");
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        e = new lb5(lb5Var2, "5");
        if (!lb5.p(GlobalSetting.UNIFIED_BANNER_AD, 0)) {
            throw new IllegalArgumentException(a.a("string ", GlobalSetting.UNIFIED_BANNER_AD, " not a valid OID branch"));
        }
        if (!lb5.p("8", 0)) {
            throw new IllegalArgumentException(a.a("string ", "8", " not a valid OID branch"));
        }
        if (!lb5.p("9", 0)) {
            throw new IllegalArgumentException(a.a("string ", "9", " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_REMOVE_PACKAGE, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_REMOVE_PACKAGE, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_BODY_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_BODY_NULL, " not a valid OID branch"));
        }
        if (!lb5.r("1.2.840.113549.1.7")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.7", " not an OID"));
        }
        f = new lb5("1.2.840.113549.1.7.1");
        if (!lb5.r("1.2.840.113549.1.7.2")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.7.2", " not an OID"));
        }
        if (!lb5.r("1.2.840.113549.1.7.3")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.7.3", " not an OID"));
        }
        if (!lb5.r("1.2.840.113549.1.7.4")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.7.4", " not an OID"));
        }
        if (!lb5.r("1.2.840.113549.1.7.5")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.7.5", " not an OID"));
        }
        if (!lb5.r("1.2.840.113549.1.7.6")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.7.6", " not an OID"));
        }
        lb5 lb5Var3 = new lb5("1.2.840.113549.1.9");
        g = new lb5(lb5Var3, "1");
        h = new lb5(lb5Var3, "2");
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
        i = new lb5(lb5Var3, "8");
        if (!lb5.p("9", 0)) {
            throw new IllegalArgumentException(a.a("string ", "9", " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_FLAG_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_FLAG_NULL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_PACK_NOBIND, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_NOBIND, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_PACK_ERROR, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_ERROR, " not a valid OID branch"));
        }
        if (!lb5.p("16", 0)) {
            throw new IllegalArgumentException(a.a("string ", "16", " not a valid OID branch"));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lb5Var3.t());
        sb.append(".");
        sb.append("16");
        if (!lb5.p("20", 0)) {
            throw new IllegalArgumentException(a.a("string ", "20", " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.REPORT_MESSAGE_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.REPORT_MESSAGE_NULL, " not a valid OID branch"));
        }
        if (!lb5.p("22.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "22.1", " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.REPORT_ENCRYPT_FAIL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.REPORT_ENCRYPT_FAIL, " not a valid OID branch"));
        }
        lb5Var3.t();
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.REPORT_DUPLICATE_FAIL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.REPORT_DUPLICATE_FAIL, " not a valid OID branch"));
        }
        lb5Var3.t();
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        if (!lb5.p("15.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "15.1", " not a valid OID branch"));
        }
        if (!lb5.p("15.2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "15.2", " not a valid OID branch"));
        }
        if (!lb5.p("15.3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "15.3", " not a valid OID branch"));
        }
        if (!lb5.r("1.2.840.113549.1.9.16.1")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.9.16.1", " not an OID"));
        }
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        if (!lb5.p("9", 0)) {
            throw new IllegalArgumentException(a.a("string ", "9", " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.REPORT_DUPLICATE_FAIL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.REPORT_DUPLICATE_FAIL, " not a valid OID branch"));
        }
        if (!lb5.p("31", 0)) {
            throw new IllegalArgumentException(a.a("string ", "31", " not a valid OID branch"));
        }
        if (!lb5.p("3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3", " not a valid OID branch"));
        }
        if (!lb5.p("9", 0)) {
            throw new IllegalArgumentException(a.a("string ", "9", " not a valid OID branch"));
        }
        if (!lb5.r("1.2.840.113549.1.9.16.6")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.9.16.6", " not an OID"));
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
        if (!lb5.r("1.2.840.113549.1.9.16.2")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.9.16.2", " not an OID"));
        }
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        if (!lb5.p("5", 0)) {
            throw new IllegalArgumentException(a.a("string ", "5", " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_REMOVE_PACKAGE, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_REMOVE_PACKAGE, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_BODY_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_BODY_NULL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_PACK_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_NULL, " not a valid OID branch"));
        }
        if (!lb5.p("47", 0)) {
            throw new IllegalArgumentException(a.a("string ", "47", " not a valid OID branch"));
        }
        if (!lb5.p(GlobalSetting.UNIFIED_BANNER_AD, 0)) {
            throw new IllegalArgumentException(a.a("string ", GlobalSetting.UNIFIED_BANNER_AD, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_PACK_NOBIND, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_NOBIND, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.ACK_PACK_ERROR, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_PACK_ERROR, " not a valid OID branch"));
        }
        if (!lb5.p("16", 0)) {
            throw new IllegalArgumentException(a.a("string ", "16", " not a valid OID branch"));
        }
        if (!lb5.p("17", 0)) {
            throw new IllegalArgumentException(a.a("string ", "17", " not a valid OID branch"));
        }
        if (!lb5.p("18", 0)) {
            throw new IllegalArgumentException(a.a("string ", "18", " not a valid OID branch"));
        }
        if (!lb5.p("19", 0)) {
            throw new IllegalArgumentException(a.a("string ", "19", " not a valid OID branch"));
        }
        if (!lb5.p("20", 0)) {
            throw new IllegalArgumentException(a.a("string ", "20", " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.REPORT_MESSAGE_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.REPORT_MESSAGE_NULL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.REPORT_ENCRYPT_FAIL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.REPORT_ENCRYPT_FAIL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.REPORT_DUPLICATE_FAIL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.REPORT_DUPLICATE_FAIL, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.REPORT_NOT_ENCRYPT, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.REPORT_NOT_ENCRYPT, " not a valid OID branch"));
        }
        if (!lb5.p("25", 0)) {
            throw new IllegalArgumentException(a.a("string ", "25", " not a valid OID branch"));
        }
        if (!lb5.p("26", 0)) {
            throw new IllegalArgumentException(a.a("string ", "26", " not a valid OID branch"));
        }
        if (!lb5.p("27", 0)) {
            throw new IllegalArgumentException(a.a("string ", "27", " not a valid OID branch"));
        }
        if (!lb5.r("1.2.840.113549.1.9.16.5.1")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.9.16.5.1", " not an OID"));
        }
        if (!lb5.r("1.2.840.113549.1.9.16.5.2")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.9.16.5.2", " not an OID"));
        }
        if (!lb5.r("1.2.840.113549.1.12")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.12", " not an OID"));
        }
        if (!lb5.p("10.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "10.1", " not a valid OID branch"));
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
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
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
        if (!lb5.p(GlobalSetting.NATIVE_UNIFIED_AD, 0)) {
            throw new IllegalArgumentException(a.a("string ", GlobalSetting.NATIVE_UNIFIED_AD, " not a valid OID branch"));
        }
        if (!lb5.r("1.2.840.113549.1.9.16.3.6")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.9.16.3.6", " not an OID"));
        }
        if (!lb5.r("1.2.840.113549.1.9.16.3.7")) {
            throw new IllegalArgumentException(a.a("string ", "1.2.840.113549.1.9.16.3.7", " not an OID"));
        }
    }
}
