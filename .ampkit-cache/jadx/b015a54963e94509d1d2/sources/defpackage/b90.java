package defpackage;

import com.bykv.vk.component.ttvideo.player.C;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class b90 {
    public static long a(Date date) {
        return h(date.getTime());
    }

    public static double b(Date date) {
        return i(date.getTime());
    }

    public static Date c() {
        return Calendar.getInstance(bg1.f2102a).getTime();
    }

    public static Date d(long j) {
        Calendar calendar = Calendar.getInstance(bg1.f2102a);
        calendar.setTimeInMillis(j);
        return calendar.getTime();
    }

    public static Date e(String str) throws IllegalArgumentException {
        try {
            return bg1.f(str, new ParsePosition(0));
        } catch (ParseException unused) {
            throw new IllegalArgumentException("timestamp is not ISO format " + str);
        }
    }

    public static Date f(String str) throws IllegalArgumentException {
        try {
            return d(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException("timestamp is not millis format " + str);
        }
    }

    public static String g(Date date) {
        return bg1.b(date, true);
    }

    public static long h(long j) {
        return j * C.MICROS_PER_SECOND;
    }

    public static double i(double d) {
        return d / 1000.0d;
    }

    public static Date j(long j) {
        return d(Double.valueOf(k(Double.valueOf(j).doubleValue())).longValue());
    }

    public static double k(double d) {
        return d / 1000000.0d;
    }

    public static double l(long j) {
        return Double.valueOf(j).doubleValue() / 1.0E9d;
    }

    public static long m(long j) {
        return j * C.NANOS_PER_SECOND;
    }

    public static Date n(gf3 gf3Var) {
        if (gf3Var == null) {
            return null;
        }
        return o(gf3Var);
    }

    public static Date o(gf3 gf3Var) {
        return j(gf3Var.g());
    }
}
