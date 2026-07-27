package io.sentry.flutter;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.rrweb.b convert(io.sentry.c r5) {
        /*
            r4 = this;
            java.lang.String r0 = "breadcrumb"
            defpackage.pn1.f(r5, r0)
            java.lang.String r0 = r5.h()
            r1 = 0
            if (r0 == 0) goto L96
            int r2 = r0.hashCode()
            java.lang.String r3 = "navigation"
            switch(r2) {
                case -2139323986: goto L5b;
                case -252308533: goto L52;
                case -152761521: goto L49;
                case 3213448: goto L3b;
                case 1862666772: goto L17;
                default: goto L15;
            }
        L15:
            goto L7f
        L17:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L1e
            goto L7f
        L1e:
            java.util.Map r0 = r5.i()
            java.lang.String r2 = "to"
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L96
            java.util.Map r0 = r5.i()
            java.lang.Object r0 = r0.get(r2)
            boolean r0 = r0 instanceof java.lang.String
            if (r0 == 0) goto L96
            io.sentry.rrweb.a r5 = r4.newRRWebBreadcrumb(r5)
            goto L95
        L3b:
            java.lang.String r2 = "http"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L44
            goto L7f
        L44:
            io.sentry.rrweb.b r1 = r4.convertNetworkBreadcrumb(r5)
            goto L96
        L49:
            java.lang.String r2 = "sentry.transaction"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L96
            goto L7f
        L52:
            java.lang.String r2 = "sentry.event"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L96
            goto L7f
        L5b:
            java.lang.String r2 = "ui.click"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L64
            goto L7f
        L64:
            io.sentry.rrweb.a r1 = r4.newRRWebBreadcrumb(r5)
            java.lang.String r0 = "ui.tap"
            r1.t(r0)
            java.util.Map r5 = r5.i()
            java.lang.String r0 = "path"
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = r4.getTouchPathMessage(r5)
            r1.x(r5)
            goto L96
        L7f:
            io.sentry.rrweb.b r5 = super.convert(r5)
            boolean r0 = r5 instanceof io.sentry.rrweb.a
            if (r0 == 0) goto L95
            r0 = r5
            io.sentry.rrweb.a r0 = (io.sentry.rrweb.a) r0
            java.lang.String r0 = r0.n()
            boolean r0 = defpackage.pn1.a(r0, r3)
            if (r0 == 0) goto L95
            return r1
        L95:
            r1 = r5
        L96:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.flutter.SentryFlutterReplayBreadcrumbConverter.convert(io.sentry.c):io.sentry.rrweb.b");
    }
}
