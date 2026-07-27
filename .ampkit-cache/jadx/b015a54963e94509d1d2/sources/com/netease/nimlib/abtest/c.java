package com.netease.nimlib.abtest;

import android.content.Context;
import android.os.Build;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.netease.nimlib.abtest.c;
import com.netease.nimlib.e;
import com.netease.nimlib.n.b.g;
import com.netease.nimlib.n.d;
import com.netease.nimlib.net.a.d.b;
import com.netease.nimlib.network.h;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.util.NIMUtil;
import com.taobao.accs.common.Constants;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f14208a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f14209b = new a();

    public static c a() {
        return f14208a;
    }

    private long e() {
        int iC = c("abtest_expire", "default", "expire_time");
        int iC2 = c("abtest_expire", "real_time", "expire_time");
        if (iC == 0) {
            iC = iC2 != 0 ? iC2 : 0;
        }
        return ((long) iC) * 3600000;
    }

    private boolean f() {
        long jA = y.a() - com.netease.nimlib.biz.c.a();
        long j = com.netease.nimlib.biz.c.b() ? 86400000L : 0L;
        long jE = e();
        if (jA < 0) {
            return true;
        }
        if (j > 0) {
            if (jA > j) {
                com.netease.nimlib.log.b.M("pullABTest time delta > intervalFromIM，delta = " + jA + ", intervalFromIM = " + j);
                return true;
            }
            com.netease.nimlib.log.b.M("pullABTest time delta <= intervalFromIM，delta = " + jA + ", intervalFromIM = " + j);
            return false;
        }
        if (jE <= 0) {
            com.netease.nimlib.log.b.M("pullABTest time not configured in IM & ABTest, pull real time, delta = " + jA);
            return true;
        }
        if (jA > jE) {
            com.netease.nimlib.log.b.M("pullABTest time delta > intervalFromAB，delta = " + jA + ", intervalFromAB = " + jE);
            return true;
        }
        com.netease.nimlib.log.b.M("pullABTest time delta <= intervalFromAB，delta = " + jA + ", intervalFromAB = " + jE);
        return false;
    }

    private void g() {
        p();
        n();
        o();
        k();
        l();
        m();
        q();
        j();
        i();
        h();
    }

    private void h() {
        try {
            String[] strArr = {"receive_message_down_time_reliable_closed", "receive_message_down_time_reliable__no_upload__max_delay", "receive_message_down_time_reliable__upload__max_delay"};
            com.netease.nimlib.abtest.a.b bVarA = null;
            for (int i = 0; i < 3 && (bVarA = a("receive_message_down_time_reliable", strArr[i])) == null; i++) {
            }
            final boolean[] zArr = {false};
            final long[] jArr = {0};
            final boolean[] zArr2 = {false};
            if (bVarA != null) {
                f.f(bVarA.d(), new f.b() { // from class: iw4
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return c.a(zArr, jArr, zArr2, (com.netease.nimlib.abtest.a.c) obj);
                    }
                });
            }
            boolean z = zArr[0];
            long j = jArr[0];
            boolean z2 = zArr2[0];
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "processReceiveMessageDownTimeReliable, enabled = " + z + ", maxDelay = " + j + ", uploadQs = " + z2);
            b.a(z);
            b.a(j);
            b.b(z2);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processGetDiskInfoForExceptionReportOpen failed,exception = " + e, e);
        }
    }

    private void i() {
        try {
            com.netease.nimlib.abtest.a.b bVarA = a("real_reachability_aos", "open_flow");
            if (bVarA != null) {
                final com.netease.nimlib.abtest.a.a aVar = new com.netease.nimlib.abtest.a.a();
                f.f(bVarA.d(), new f.b() { // from class: xu4
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return c.a(aVar, (com.netease.nimlib.abtest.a.c) obj);
                    }
                });
                h.a().a(aVar);
            } else {
                h.a().a((com.netease.nimlib.abtest.a.a) null);
            }
        } catch (Throwable th) {
            h.a().a((com.netease.nimlib.abtest.a.a) null);
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processRealReachability failed,exception = " + th, th);
        }
    }

    private void j() {
        try {
            String[] strArr = {"exception_context_disk_info_closed", "exception_context_disk_info_no_frequency_control", "exception_context_disk_info_frequency_control_1h", "exception_context_disk_info_frequency_control_5s"};
            com.netease.nimlib.abtest.a.b bVarA = null;
            for (int i = 0; i < 4 && (bVarA = a("exception_context_disk_info", strArr[i])) == null; i++) {
            }
            final boolean[] zArr = {false};
            final long[] jArr = {0};
            if (bVarA != null) {
                f.f(bVarA.d(), new f.b() { // from class: fw4
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return c.a(zArr, jArr, (com.netease.nimlib.abtest.a.c) obj);
                    }
                });
            }
            boolean z = zArr[0];
            long j = jArr[0];
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "processGetDiskInfoForExceptionReportOpen ExceptionContextDiskInfo, enabled = " + z + ", frequencyControl = " + j);
            com.netease.nimlib.biz.a.b(z);
            com.netease.nimlib.biz.a.a(j);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processGetDiskInfoForExceptionReportOpen failed,exception = " + e, e);
        }
    }

    private void k() {
        try {
            boolean zB = b("database_function_aos", "open_flow", "open");
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "processDatabaseFunctionTransformationOpen SCHEME_DATABON_TRANSFORMATION_OPEN = " + zB);
            com.netease.nimlib.biz.a.c(zB);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processDatabaseFunctionTransformationOpen failed,exception = " + e, e);
        }
    }

    private void l() {
        try {
            boolean zB = b("database_message_parameterized_aos", "open_flow", "open");
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "processDatabaseMessageParameterizedEnable SCHEME_DATABASE_MESSAGE_PARAMETERIZED_OPEN_KEY = " + zB);
            com.netease.nimlib.biz.a.d(zB);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processDatabaseMessageParameterizedEnable failed,exception = " + e, e);
        }
    }

    private void m() {
        try {
            boolean zB = b("exception_database_transform_string_error_20231225", "exception_database_transform_string_error_20231225_enabled", "enabled");
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "processDatabaseMessageParameterizedEnable SCHEME_DATABASE_MESSAGE_PARAMETERIZED_OPEN_KEY = " + zB);
            com.netease.nimlib.biz.a.e(zB);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processDatabaseMessageParameterizedEnable failed,exception = " + e, e);
        }
    }

    private void n() {
        try {
            boolean zB = b("api_trace_collection", "open_flow", "open");
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "processApiTraceOpen apiTraceOpen = " + zB);
            com.netease.nimlib.n.a.a().a(zB);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processApiTraceOpen failed,exception = " + e, e);
        }
    }

    private void o() {
        try {
            boolean zB = b("database_api_trace_android", "open_flow", "open");
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "processDatabaseTraceOpen apiTraceOpen = " + zB);
            d.a().a(zB);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processDatabaseTraceOpen failed,exception = " + e, e);
        }
    }

    private void p() {
        try {
            boolean zB = b("yidun_test", "yidun_open", "open");
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "processEidOpen isEidOpen = " + zB);
            com.netease.nimlib.biz.a.a(zB);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processEidOpen failed,exception = " + th, th);
        }
    }

    private void q() {
        try {
            if (a("exception_report_filter", "filter_open", "open") == null && a("exception_report_filter", "filter_close", "open") == null) {
                com.netease.nimlib.log.c.b.a.d("ABTestManager", "processReportFilterOpen reportFilterOpen is not set, use default value 'true'");
                com.netease.nimlib.n.d.a.a(true);
            } else {
                boolean zB = b("exception_report_filter", "filter_open", "open");
                com.netease.nimlib.log.c.b.a.d("ABTestManager", "processReportFilterOpen reportFilterOpen = " + zB);
                com.netease.nimlib.n.d.a.a(zB);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess processReportFilterOpen failed,exception = " + th, th);
        }
    }

    private String r() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("useLocalCache", true);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("projectKey", "im_sdk_abtest_all");
            jSONObject2.put(Constants.KEY_APP_KEY, com.netease.nimlib.c.d());
            jSONObject2.put("userId", e.b());
            jSONObject2.put(Constants.KEY_SDK_VERSION, "10.2.6-beta");
            jSONObject2.put("deviceId", com.netease.nimlib.push.c.c());
            jSONObject2.put("manufacturer", com.netease.nimlib.p.a.a());
            jSONObject2.put("board", Build.BOARD);
            jSONObject2.put(Constants.KEY_MODEL, com.netease.nimlib.p.a.b());
            jSONObject2.put(ConstantHelper.LOG_DE, Build.DEVICE);
            jSONObject2.put(Constants.KEY_OS_TYPE, AnalyticsConstants.SDK_TYPE);
            jSONObject2.put("osVersion", Build.VERSION.RELEASE);
            jSONObject.put("clientInfo", jSONObject2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    public boolean b() {
        return b("real_reachability_aos", "open_flow", "open");
    }

    public boolean c() {
        return b("link_keep_exception_report", "report_open", "open");
    }

    public String d() {
        try {
            if (a("http_exception_trigger_artemis", "http_exception_trigger_artemis_default", "open") != null) {
                return "http_exception_trigger_artemis_default";
            }
            if (a("http_exception_trigger_artemis", "http_exception_trigger_artemis_high_freq", "open") != null) {
                return "http_exception_trigger_artemis_high_freq";
            }
            if (a("http_exception_trigger_artemis", "http_exception_trigger_artemis_low_freq", "open") != null) {
                return "http_exception_trigger_artemis_low_freq";
            }
            if (a("http_exception_trigger_artemis", "http_exception_trigger_artemis_close", "open") != null) {
                return "http_exception_trigger_artemis_close";
            }
            return null;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestProcess getHttpExceptionTriggerArtemisScheme failed,exception = " + th, th);
            return null;
        }
    }

    public void a(Context context) {
        try {
            if (NIMUtil.isMainProcess(context)) {
                this.f14209b.a();
                g();
                com.netease.nimlib.log.b.M("pullABTest start");
                if (f()) {
                    com.netease.nimlib.net.a.d.b.a().a(context);
                    HashMap map = new HashMap();
                    map.put("Content-Type", "application/json");
                    String strR = r();
                    com.netease.nimlib.log.b.M("pullABTest body = " + strR);
                    com.netease.nimlib.net.a.d.b.a().a("https://abt-online.netease.im/v1/api/abt/client/getExperimentInfo", map, strR, false, g.AB_TEST, new b.a() { // from class: vv4
                        @Override // com.netease.nimlib.net.a.d.b.a
                        public final void onResponse(String str, int i, Throwable th) {
                            this.f27229a.a(str, i, th);
                        }
                    });
                } else {
                    com.netease.nimlib.log.b.M("pullABTest time <= the set interval");
                }
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.b.M("pullABTest exception = " + th);
        }
    }

    public boolean b(String str, String str2, String str3) {
        boolean zBooleanValue;
        Boolean boolC;
        boolean z = false;
        try {
            com.netease.nimlib.abtest.a.c cVarA = a(str, str2, str3);
            zBooleanValue = (cVarA == null || (boolC = cVarA.c()) == null) ? false : boolC.booleanValue();
        } catch (Throwable th) {
            th = th;
        }
        try {
            com.netease.nimlib.log.b.M(String.format("abTestGetValOfBoolean, experimentKey:%s -> schemeKey:%s -> %s:%s", str, str2, str3, Boolean.valueOf(zBooleanValue)));
            return zBooleanValue;
        } catch (Throwable th2) {
            boolean z2 = zBooleanValue;
            th = th2;
            z = z2;
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestGetValOfBoolean failed,experimentKey = " + str + ",schemeKey = " + str2 + ",key = " + str3, th);
            return z;
        }
    }

    public int c(String str, String str2, String str3) {
        int iIntValue;
        Integer numA;
        int i = 0;
        try {
            com.netease.nimlib.abtest.a.c cVarA = a(str, str2, str3);
            iIntValue = (cVarA == null || (numA = cVarA.a()) == null) ? 0 : numA.intValue();
        } catch (Throwable th) {
            th = th;
        }
        try {
            com.netease.nimlib.log.b.M(String.format("abTestGetValOfInt, experimentKey:%s -> schemeKey:%s -> %s:%s", str, str2, str3, Integer.valueOf(iIntValue)));
            return iIntValue;
        } catch (Throwable th2) {
            int i2 = iIntValue;
            th = th2;
            i = i2;
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestGetValOfInt failed,experimentKey = " + str + ",schemeKey = " + str2 + ",key = " + str3, th);
            return i;
        }
    }

    public String d(String str, String str2, String str3) {
        try {
            com.netease.nimlib.abtest.a.c cVarA = a(str, str2, str3);
            strD = cVarA != null ? cVarA.d() : null;
            com.netease.nimlib.log.b.M(String.format("abTestGetValOfString, experimentKey:%s -> schemeKey:%s -> %s:%s", str, str2, str3, strD));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ABTestManager", "abTestGetValOfString failed,experimentKey = " + str + ",schemeKey = " + str2 + ",key = " + str3, th);
        }
        return strD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, int i, Throwable th) {
        com.netease.nimlib.log.b.M("pullABTest result = " + i + ",response = " + str);
        if (i != 200 || str == null) {
            return;
        }
        com.netease.nimlib.biz.c.a(y.a());
        a(str);
    }

    private void a(String str) {
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONObject("data").getJSONObject("abtInfo").getJSONArray("experiments");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(com.netease.nimlib.abtest.a.b.a(jSONArray.getJSONObject(i)));
            }
            this.f14209b.a(arrayList);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.M("pullABTest parseResponse failed,exception = " + th);
            this.f14209b.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(boolean[] zArr, long[] jArr, boolean[] zArr2, com.netease.nimlib.abtest.a.c cVar) {
        if ("enabled".equals(cVar.e())) {
            zArr[0] = cVar.c().booleanValue();
        } else if (com.umeng.ccg.a.E.equals(cVar.e())) {
            jArr[0] = cVar.b().longValue();
        } else if ("upload_qs".equals(cVar.e())) {
            zArr2[0] = cVar.c().booleanValue();
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(com.netease.nimlib.abtest.a.a aVar, com.netease.nimlib.abtest.a.c cVar) {
        if ("open".equals(cVar.e())) {
            aVar.a(Boolean.TRUE.equals(cVar.c()));
        } else if ("ping_address".equals(cVar.e())) {
            aVar.a(cVar.d());
        } else if ("telent".equals(cVar.e())) {
            aVar.b(cVar.d());
        } else if ("auto_check_min".equals(cVar.e())) {
            aVar.a(cVar.a().intValue());
        } else if ("ping_timeout".equals(cVar.e())) {
            aVar.b(cVar.a().intValue());
        } else if ("telent_timeout".equals(cVar.e())) {
            aVar.c(cVar.a().intValue());
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(boolean[] zArr, long[] jArr, com.netease.nimlib.abtest.a.c cVar) {
        if ("enabled".equals(cVar.e())) {
            zArr[0] = cVar.c().booleanValue();
        } else if ("frequency_control".equals(cVar.e())) {
            jArr[0] = cVar.b().longValue();
        }
        return Boolean.TRUE;
    }

    public com.netease.nimlib.abtest.a.b a(String str, String str2) {
        return this.f14209b.a(str, str2);
    }

    public com.netease.nimlib.abtest.a.c a(String str, String str2, String str3) {
        return this.f14209b.a(str, str2, str3);
    }
}
