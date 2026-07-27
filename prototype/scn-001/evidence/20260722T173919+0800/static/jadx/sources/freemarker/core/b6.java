package freemarker.core;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.nt3;
import defpackage.ot3;
import defpackage.rz1;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
class b6 extends ot3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b6 f21025a = new b6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rz1 f21026b = rz1.j("freemarker.runtime");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap<a, DateFormat> f21027c = new ConcurrentHashMap<>();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f21029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Locale f21030c;
        private final TimeZone d;

        a(int i, String str, Locale locale, TimeZone timeZone) {
            this.f21028a = i;
            this.f21029b = str;
            this.f21030c = locale;
            this.d = timeZone;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f21028a == aVar.f21028a && aVar.f21029b.equals(this.f21029b) && aVar.f21030c.equals(this.f21030c) && aVar.d.equals(this.d);
        }

        public int hashCode() {
            return ((this.f21028a ^ this.f21029b.hashCode()) ^ this.f21030c.hashCode()) ^ this.d.hashCode();
        }
    }

    private b6() {
    }

    private DateFormat b(int i, String str, Locale locale, TimeZone timeZone) throws UnknownDateTypeFormattingUnsupportedException, InvalidFormatParametersException {
        a aVar = new a(i, str, locale, timeZone);
        ConcurrentHashMap<a, DateFormat> concurrentHashMap = f21027c;
        DateFormat simpleDateFormat = concurrentHashMap.get(aVar);
        if (simpleDateFormat == null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, HXBridgeUtil.UNDERLINE_STR);
            int iC = stringTokenizer.hasMoreTokens() ? c(stringTokenizer.nextToken()) : 2;
            boolean z = true;
            if (iC != -1) {
                if (i == 0) {
                    throw new UnknownDateTypeFormattingUnsupportedException();
                }
                if (i == 1) {
                    simpleDateFormat = DateFormat.getTimeInstance(iC, aVar.f21030c);
                } else if (i == 2) {
                    simpleDateFormat = DateFormat.getDateInstance(iC, aVar.f21030c);
                } else if (i == 3) {
                    int iC2 = stringTokenizer.hasMoreTokens() ? c(stringTokenizer.nextToken()) : iC;
                    if (iC2 != -1) {
                        simpleDateFormat = DateFormat.getDateTimeInstance(iC, iC2, aVar.f21030c);
                    }
                }
            }
            if (simpleDateFormat == null) {
                try {
                    simpleDateFormat = new SimpleDateFormat(str, aVar.f21030c);
                } catch (IllegalArgumentException e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Invalid SimpleDateFormat pattern";
                    }
                    throw new InvalidFormatParametersException(message, e);
                }
            }
            simpleDateFormat.setTimeZone(aVar.d);
            if (concurrentHashMap.size() >= 1024) {
                synchronized (b6.class) {
                    if (concurrentHashMap.size() >= 1024) {
                        concurrentHashMap.clear();
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    f21026b.y("Global Java DateFormat cache has exceeded 1024 entries => cache flushed. Typical cause: Some template generates high variety of format pattern strings.");
                }
            }
            DateFormat dateFormatPutIfAbsent = concurrentHashMap.putIfAbsent(aVar, simpleDateFormat);
            if (dateFormatPutIfAbsent != null) {
                simpleDateFormat = dateFormatPutIfAbsent;
            }
        }
        return (DateFormat) simpleDateFormat.clone();
    }

    private int c(String str) {
        if ("short".equals(str)) {
            return 3;
        }
        if ("medium".equals(str)) {
            return 2;
        }
        if ("long".equals(str)) {
            return 1;
        }
        return "full".equals(str) ? 0 : -1;
    }

    @Override // defpackage.ot3
    public nt3 a(String str, int i, Locale locale, TimeZone timeZone, boolean z, Environment environment) throws UnknownDateTypeFormattingUnsupportedException, InvalidFormatParametersException {
        return new a6(b(i, str, locale, timeZone));
    }
}
