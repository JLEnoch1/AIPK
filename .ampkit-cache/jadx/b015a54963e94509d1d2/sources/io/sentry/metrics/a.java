package io.sentry.metrics;

import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.xa2;
import io.sentry.MeasurementUnit;
import io.sentry.util.Random;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f22706a = Pattern.compile("\\W+");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f22707b = Pattern.compile("[^\\w\\-.]+");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f22708c = Pattern.compile("[^\\w\\-./]+");
    private static long d = (long) (new Random().nextFloat() * 10000.0f);

    public static void a(long j, Collection<xa2> collection, StringBuilder sb) {
        for (xa2 xa2Var : collection) {
            sb.append(e(xa2Var.a()));
            sb.append("@");
            sb.append(h(d(xa2Var.c())));
            for (Object obj : xa2Var.e()) {
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(obj);
            }
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(xa2Var.getType().statsdCode);
            Map<String, String> mapB = xa2Var.b();
            if (mapB != null) {
                sb.append("|#");
                boolean z = true;
                for (Map.Entry<String, String> entry : mapB.entrySet()) {
                    String strF = f(entry.getKey());
                    if (z) {
                        z = false;
                    } else {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb.append(strF);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(g(entry.getValue()));
                }
            }
            sb.append("|T");
            sb.append(j);
            sb.append("\n");
        }
    }

    public static long b(long j) {
        return (j - ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) - d;
    }

    public static long c(long j) {
        long j2 = ((j / 1000) / 10) * 10;
        return j >= 0 ? j2 : j2 - 1;
    }

    private static String d(MeasurementUnit measurementUnit) {
        return measurementUnit != null ? measurementUnit.apiName() : "none";
    }

    public static String e(String str) {
        return f22707b.matcher(str).replaceAll(HXBridgeUtil.UNDERLINE_STR);
    }

    public static String f(String str) {
        return f22708c.matcher(str).replaceAll("");
    }

    public static String g(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '|') {
                sb.append("\\u{7c}");
            } else if (cCharAt == ',') {
                sb.append("\\u{2c}");
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String h(String str) {
        return f22706a.matcher(str).replaceAll("");
    }
}
