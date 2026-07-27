package freemarker.core;

import defpackage.ju3;
import defpackage.ku3;
import defpackage.rz1;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
class d6 extends ku3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final d6 f21037a = new d6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rz1 f21038b = rz1.j("freemarker.runtime");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap<a, NumberFormat> f21039c = new ConcurrentHashMap<>();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Locale f21041b;

        a(String str, Locale locale) {
            this.f21040a = str;
            this.f21041b = locale;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.f21040a.equals(this.f21040a) && aVar.f21041b.equals(this.f21041b);
        }

        public int hashCode() {
            return this.f21040a.hashCode() ^ this.f21041b.hashCode();
        }
    }

    private d6() {
    }

    @Override // defpackage.ku3
    public ju3 a(String str, Locale locale, Environment environment) throws InvalidFormatParametersException {
        NumberFormat numberFormatM;
        boolean z;
        a aVar = new a(str, locale);
        ConcurrentHashMap<a, NumberFormat> concurrentHashMap = f21039c;
        NumberFormat numberFormat = concurrentHashMap.get(aVar);
        if (numberFormat == null) {
            if ("number".equals(str)) {
                numberFormatM = NumberFormat.getNumberInstance(locale);
            } else if ("currency".equals(str)) {
                numberFormatM = NumberFormat.getCurrencyInstance(locale);
            } else if ("percent".equals(str)) {
                numberFormatM = NumberFormat.getPercentInstance(locale);
            } else if ("computer".equals(str)) {
                numberFormatM = environment.c2();
            } else {
                try {
                    numberFormatM = ExtendedDecimalFormatParser.m(str, locale);
                } catch (java.text.ParseException e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Invalid DecimalFormat pattern";
                    }
                    throw new InvalidFormatParametersException(message, e);
                }
            }
            numberFormat = numberFormatM;
            if (concurrentHashMap.size() >= 1024) {
                synchronized (d6.class) {
                    if (concurrentHashMap.size() >= 1024) {
                        concurrentHashMap.clear();
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    f21038b.y("Global Java NumberFormat cache has exceeded 1024 entries => cache flushed. Typical cause: Some template generates high variety of format pattern strings.");
                }
            }
            NumberFormat numberFormatPutIfAbsent = concurrentHashMap.putIfAbsent(aVar, numberFormat);
            if (numberFormatPutIfAbsent != null) {
                numberFormat = numberFormatPutIfAbsent;
            }
        }
        return new c6((NumberFormat) numberFormat.clone(), str);
    }
}
