package io.sentry.android.replay;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.baidu.location.LocationConst;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.bt;
import defpackage.c31;
import defpackage.ce0;
import defpackage.d63;
import defpackage.e31;
import defpackage.m12;
import defpackage.pn1;
import defpackage.ut1;
import io.sentry.SentryLevel;
import io.sentry.c;
import io.sentry.rrweb.f;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.p;
import kotlin.text.r;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public class DefaultReplayBreadcrumbConverter implements d63 {
    private static final HashSet<String> supportedNetworkData;
    private String lastConnectivityState;
    public static final a Companion = new a(null);
    public static final int $stable = 8;
    private static final ut1<Regex> snakecasePattern$delegate = b.b(LazyThreadSafetyMode.NONE, new c31<Regex>() { // from class: io.sentry.android.replay.DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2
        @Override // defpackage.c31
        public final Regex invoke() {
            return new Regex("_[a-z]");
        }
    });

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Regex b() {
            return (Regex) DefaultReplayBreadcrumbConverter.snakecasePattern$delegate.getValue();
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("status_code");
        hashSet.add("method");
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add("http.response_content_length");
        hashSet.add("http.request_content_length");
        supportedNetworkData = hashSet;
    }

    private final boolean isValidForRRWebSpan(c cVar) {
        Object obj = cVar.i().get("url");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            return false;
        }
        Map<String, Object> mapI = cVar.i();
        pn1.e(mapI, "data");
        if (!mapI.containsKey("http.start_timestamp")) {
            return false;
        }
        Map<String, Object> mapI2 = cVar.i();
        pn1.e(mapI2, "data");
        return mapI2.containsKey("http.end_timestamp");
    }

    private final String snakeToCamelCase(String str) {
        return Companion.b().replace(str, new e31<m12, CharSequence>() { // from class: io.sentry.android.replay.DefaultReplayBreadcrumbConverter.snakeToCamelCase.1
            @Override // defpackage.e31
            public final CharSequence invoke(m12 m12Var) {
                pn1.f(m12Var, "it");
                String strValueOf = String.valueOf(r.F0(m12Var.getValue()));
                pn1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                pn1.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                return upperCase;
            }
        });
    }

    private final f toRRWebSpanEvent(c cVar) {
        double dLongValue;
        double dLongValue2;
        Object obj = cVar.i().get("http.start_timestamp");
        Object obj2 = cVar.i().get("http.end_timestamp");
        f fVar = new f();
        fVar.f(cVar.l().getTime());
        fVar.s("resource.http");
        Object obj3 = cVar.i().get("url");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
        fVar.q((String) obj3);
        if (obj instanceof Double) {
            dLongValue = ((Number) obj).doubleValue();
        } else {
            pn1.d(obj, "null cannot be cast to non-null type kotlin.Long");
            dLongValue = ((Long) obj).longValue();
        }
        fVar.u(dLongValue / 1000.0d);
        if (obj2 instanceof Double) {
            dLongValue2 = ((Number) obj2).doubleValue();
        } else {
            pn1.d(obj2, "null cannot be cast to non-null type kotlin.Long");
            dLongValue2 = ((Long) obj2).longValue();
        }
        fVar.r(dLongValue2 / 1000.0d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapI = cVar.i();
        pn1.e(mapI, "breadcrumb.data");
        for (Map.Entry<String, Object> entry : mapI.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (supportedNetworkData.contains(key)) {
                pn1.e(key, "key");
                linkedHashMap.put(snakeToCamelCase(StringsKt__StringsKt.t0(p.v(key, "content_length", "body_size", false, 4, null), ".", null, 2, null)), value);
            }
        }
        fVar.o(linkedHashMap);
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f2  */
    @Override // defpackage.d63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public io.sentry.rrweb.b convert(c cVar) {
        String strK;
        SentryLevel sentryLevelJ;
        Object obj;
        String strV0;
        pn1.f(cVar, "breadcrumb");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (pn1.a(cVar.h(), "http")) {
            if (isValidForRRWebSpan(cVar)) {
                return toRRWebSpanEvent(cVar);
            }
            return null;
        }
        String type = cVar.getType();
        String strH = NotificationCompat.CATEGORY_NAVIGATION;
        if (pn1.a(type, NotificationCompat.CATEGORY_NAVIGATION) && pn1.a(cVar.h(), "app.lifecycle")) {
            strH = "app." + cVar.i().get(LocationConst.HDYawConst.KEY_HD_YAW_STATE);
        } else if (pn1.a(cVar.getType(), NotificationCompat.CATEGORY_NAVIGATION) && pn1.a(cVar.h(), "device.orientation")) {
            strH = cVar.h();
            pn1.c(strH);
            Object obj2 = cVar.i().get("position");
            if (!pn1.a(obj2, "landscape") && !pn1.a(obj2, "portrait")) {
                return null;
            }
            linkedHashMap.put("position", obj2);
        } else {
            if (pn1.a(cVar.getType(), NotificationCompat.CATEGORY_NAVIGATION)) {
                if (pn1.a(cVar.i().get(LocationConst.HDYawConst.KEY_HD_YAW_STATE), "resumed")) {
                    Object obj3 = cVar.i().get("screen");
                    String str = obj3 instanceof String ? (String) obj3 : null;
                    strV0 = str != null ? StringsKt__StringsKt.v0(str, '.', null, 2, null) : null;
                    if (strV0 != null) {
                        return null;
                    }
                    linkedHashMap.put(RemoteMessageConst.TO, strV0);
                } else {
                    Map<String, Object> mapI = cVar.i();
                    pn1.e(mapI, "breadcrumb.data");
                    if (mapI.containsKey(RemoteMessageConst.TO)) {
                        Object obj4 = cVar.i().get(RemoteMessageConst.TO);
                        if (obj4 instanceof String) {
                            strV0 = (String) obj4;
                        }
                        if (strV0 != null) {
                        }
                    }
                }
                if (strH == null || strH.length() == 0) {
                    return null;
                }
                io.sentry.rrweb.a aVar = new io.sentry.rrweb.a();
                aVar.f(cVar.l().getTime());
                aVar.r(cVar.l().getTime() / 1000.0d);
                aVar.s("default");
                aVar.t(strH);
                aVar.x(strK);
                aVar.w(sentryLevelJ);
                aVar.u(linkedHashMap);
                return aVar;
            }
            if (pn1.a(cVar.h(), "ui.click")) {
                Object obj5 = cVar.i().get("view.id");
                if (obj5 == null && (obj5 = cVar.i().get("view.tag")) == null) {
                    obj5 = cVar.i().get("view.class");
                }
                strK = obj5 instanceof String ? (String) obj5 : null;
                if (strK == null) {
                    return null;
                }
                Map<String, Object> mapI2 = cVar.i();
                pn1.e(mapI2, "breadcrumb.data");
                linkedHashMap.putAll(mapI2);
                strH = "ui.tap";
                sentryLevelJ = null;
            } else if (pn1.a(cVar.getType(), "system") && pn1.a(cVar.h(), "network.event")) {
                if (!pn1.a(cVar.i().get(com.umeng.ccg.a.z), "NETWORK_LOST")) {
                    Map<String, Object> mapI3 = cVar.i();
                    pn1.e(mapI3, "breadcrumb.data");
                    if (mapI3.containsKey(bt.T)) {
                        Object obj6 = cVar.i().get(bt.T);
                        String str2 = obj6 instanceof String ? (String) obj6 : null;
                        obj = str2 == null || str2.length() == 0 ? "offline" : cVar.i().get(bt.T);
                    }
                    return null;
                }
                linkedHashMap.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, obj);
                if (pn1.a(this.lastConnectivityState, linkedHashMap.get(LocationConst.HDYawConst.KEY_HD_YAW_STATE))) {
                    return null;
                }
                Object obj7 = linkedHashMap.get(LocationConst.HDYawConst.KEY_HD_YAW_STATE);
                this.lastConnectivityState = obj7 instanceof String ? (String) obj7 : null;
                strH = "device.connectivity";
            } else if (pn1.a(cVar.i().get(com.umeng.ccg.a.z), "BATTERY_CHANGED")) {
                Map<String, Object> mapI4 = cVar.i();
                pn1.e(mapI4, "breadcrumb.data");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : mapI4.entrySet()) {
                    String key = entry.getKey();
                    if (pn1.a(key, MapBundleKey.MapObjKey.OBJ_LEVEL) || pn1.a(key, "charging")) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                linkedHashMap.putAll(linkedHashMap2);
                strH = "device.battery";
            } else {
                strH = cVar.h();
                strK = cVar.k();
                sentryLevelJ = cVar.j();
                Map<String, Object> mapI5 = cVar.i();
                pn1.e(mapI5, "breadcrumb.data");
                linkedHashMap.putAll(mapI5);
            }
            if (strH == null || strH.length() == 0) {
            }
        }
        strK = null;
        sentryLevelJ = null;
        if (strH == null || strH.length() == 0) {
        }
    }
}
