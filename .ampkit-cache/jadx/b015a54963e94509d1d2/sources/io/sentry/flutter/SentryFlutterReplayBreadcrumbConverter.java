package io.sentry.flutter;

import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import defpackage.ce0;
import defpackage.k14;
import defpackage.pn1;
import io.sentry.android.replay.DefaultReplayBreadcrumbConverter;
import io.sentry.c;
import io.sentry.rrweb.a;
import io.sentry.rrweb.b;
import io.sentry.rrweb.f;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class SentryFlutterReplayBreadcrumbConverter extends DefaultReplayBreadcrumbConverter {
    public static final Companion Companion = new Companion(null);
    private static final Map<String, String> supportedNetworkData = b0.k(k14.a("status_code", HiAnalyticsConstant.HaKey.BI_KEY_RESULT), k14.a("method", "method"), k14.a("response_body_size", "responseBodySize"), k14.a("request_body_size", "requestBodySize"));

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ce0 ce0Var) {
            this();
        }
    }

    private final b convertNetworkBreadcrumb(c cVar) {
        b bVarConvert = super.convert(cVar);
        b bVar = bVarConvert;
        if (bVarConvert == null) {
            bVar = bVarConvert;
            if (cVar.i().containsKey("start_timestamp")) {
                bVar = bVarConvert;
                if (cVar.i().containsKey("end_timestamp")) {
                    f fVar = new f();
                    fVar.s("resource.http");
                    fVar.f(cVar.l().getTime());
                    Object obj = cVar.i().get("url");
                    pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
                    fVar.q((String) obj);
                    Object obj2 = cVar.i().get("start_timestamp");
                    pn1.d(obj2, "null cannot be cast to non-null type kotlin.Long");
                    fVar.u(doubleTimestamp(((Long) obj2).longValue()));
                    Object obj3 = cVar.i().get("end_timestamp");
                    pn1.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                    fVar.r(doubleTimestamp(((Long) obj3).longValue()));
                    Map<String, Object> mapI = cVar.i();
                    pn1.e(mapI, "breadcrumb.data");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, Object> entry : mapI.entrySet()) {
                        if (supportedNetworkData.containsKey(entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(a0.e(linkedHashMap.size()));
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        linkedHashMap2.put(supportedNetworkData.get((String) entry2.getKey()), entry2.getValue());
                    }
                    fVar.o(linkedHashMap2);
                    bVar = fVar;
                }
            }
        }
        return bVar;
    }

    private final double doubleTimestamp(long j) {
        return j / 1000.0d;
    }

    private final double doubleTimestamp(Date date) {
        return doubleTimestamp(date.getTime());
    }

    private final String getTouchPathMessage(Object obj) {
        if (!(obj instanceof List)) {
            return null;
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int iMin = Math.min(4, list.size()) - 1; -1 < iMin; iMin--) {
            Object obj2 = list.get(iMin);
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("element");
                if (obj3 == null) {
                    obj3 = "?";
                }
                sb.append(obj3);
                Object string = map.get("label");
                if (string == null) {
                    string = map.get("name");
                }
                if (string instanceof String) {
                    if (((CharSequence) string).length() > 0) {
                        String str = (String) string;
                        if (str.length() > 20) {
                            StringBuilder sb2 = new StringBuilder();
                            String strSubstring = str.substring(0, 17);
                            pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            sb2.append(strSubstring);
                            sb2.append("...");
                            string = sb2.toString();
                        }
                        sb.append("(");
                        sb.append((String) string);
                        sb.append(")");
                    }
                }
                if (iMin > 0) {
                    sb.append(" > ");
                }
            }
        }
        return sb.toString();
    }

    private final a newRRWebBreadcrumb(c cVar) {
        a aVar = new a();
        aVar.t(cVar.h());
        aVar.w(cVar.j());
        aVar.u(cVar.i());
        aVar.f(cVar.l().getTime());
        Date dateL = cVar.l();
        pn1.e(dateL, "breadcrumb.timestamp");
        aVar.r(doubleTimestamp(dateL));
        aVar.s("default");
        return aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    @Override // io.sentry.android.replay.DefaultReplayBreadcrumbConverter, defpackage.d63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b convert(c cVar) {
        b bVarConvert;
        pn1.f(cVar, "breadcrumb");
        String strH = cVar.h();
        if (strH == null) {
            return null;
        }
        switch (strH.hashCode()) {
            case -2139323986:
                if (strH.equals("ui.click")) {
                    a aVarNewRRWebBreadcrumb = newRRWebBreadcrumb(cVar);
                    aVarNewRRWebBreadcrumb.t("ui.tap");
                    aVarNewRRWebBreadcrumb.x(getTouchPathMessage(cVar.i().get(FileAttachment.KEY_PATH)));
                    return aVarNewRRWebBreadcrumb;
                }
                bVarConvert = super.convert(cVar);
                if ((bVarConvert instanceof a) && pn1.a(((a) bVarConvert).n(), NotificationCompat.CATEGORY_NAVIGATION)) {
                    return null;
                }
                return bVarConvert;
            case -252308533:
                if (strH.equals("sentry.event")) {
                    return null;
                }
                bVarConvert = super.convert(cVar);
                if (bVarConvert instanceof a) {
                    return null;
                }
                return bVarConvert;
            case -152761521:
                if (strH.equals("sentry.transaction")) {
                    return null;
                }
                bVarConvert = super.convert(cVar);
                if (bVarConvert instanceof a) {
                }
                return bVarConvert;
            case 3213448:
                if (strH.equals("http")) {
                    return convertNetworkBreadcrumb(cVar);
                }
                bVarConvert = super.convert(cVar);
                if (bVarConvert instanceof a) {
                }
                return bVarConvert;
            case 1862666772:
                if (!strH.equals(NotificationCompat.CATEGORY_NAVIGATION)) {
                    bVarConvert = super.convert(cVar);
                    if (bVarConvert instanceof a) {
                    }
                } else {
                    if (!cVar.i().containsKey(RemoteMessageConst.TO) || !(cVar.i().get(RemoteMessageConst.TO) instanceof String)) {
                        return null;
                    }
                    bVarConvert = newRRWebBreadcrumb(cVar);
                }
                return bVarConvert;
        }
    }
}
