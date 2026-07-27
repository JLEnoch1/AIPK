package defpackage;

import java.util.HashMap;
import java.util.Map;
import org.dmfs.rfc5545.calendarmetrics.IslamicCalendarMetrics;
import org.dmfs.rfc5545.calendarmetrics.a;
import org.dmfs.rfc5545.calendarmetrics.b;
import org.dmfs.rfc5545.calendarmetrics.c;

/* JADX INFO: loaded from: classes4.dex */
public final class i34 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, a.AbstractC0711a> f22085a;

    static {
        HashMap map = new HashMap(10);
        f22085a = map;
        a.AbstractC0711a abstractC0711a = b.d;
        map.put("GREGORIAN", abstractC0711a);
        map.put("GREGORY", abstractC0711a);
        a.AbstractC0711a abstractC0711a2 = c.i;
        map.put("JULIAN", abstractC0711a2);
        map.put("JULIUS", abstractC0711a2);
        IslamicCalendarMetrics.LeapYearPattern leapYearPattern = IslamicCalendarMetrics.LeapYearPattern.II;
        map.put("ISLAMIC-TLBA", new IslamicCalendarMetrics.a("ISLAMIC-TLBA", leapYearPattern, false));
        map.put("ISLAMIC-CIVIL", new IslamicCalendarMetrics.a("ISLAMIC-CIVIL", leapYearPattern, true));
        map.put("ISLAMICC", map.get("ISLAMIC-CIVIL"));
    }

    public static a.AbstractC0711a a(String str) {
        return f22085a.get(str);
    }
}
