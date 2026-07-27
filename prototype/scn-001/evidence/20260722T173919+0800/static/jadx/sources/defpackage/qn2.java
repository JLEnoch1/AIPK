package defpackage;

import androidx.core.location.LocationRequestCompat;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class qn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BigInteger f25639a = new BigInteger(Integer.toString(Integer.MIN_VALUE));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BigInteger f25640b = new BigInteger(Integer.toString(Integer.MAX_VALUE));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f25641c = new BigInteger(Long.toString(Long.MIN_VALUE));
    private static final BigInteger d = new BigInteger(Long.toString(LocationRequestCompat.PASSIVE_INTERVAL));

    public static Number a(Number number) {
        if (number instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) number;
            if (bigDecimal.scale() == 0) {
                number = bigDecimal.unscaledValue();
            } else {
                double dDoubleValue = bigDecimal.doubleValue();
                if (dDoubleValue != Double.POSITIVE_INFINITY && dDoubleValue != Double.NEGATIVE_INFINITY) {
                    return Double.valueOf(dDoubleValue);
                }
            }
        }
        if (!(number instanceof BigInteger)) {
            return number;
        }
        BigInteger bigInteger = (BigInteger) number;
        return (bigInteger.compareTo(f25640b) > 0 || bigInteger.compareTo(f25639a) < 0) ? (bigInteger.compareTo(d) > 0 || bigInteger.compareTo(f25641c) < 0) ? number : Long.valueOf(bigInteger.longValue()) : Integer.valueOf(bigInteger.intValue());
    }
}
