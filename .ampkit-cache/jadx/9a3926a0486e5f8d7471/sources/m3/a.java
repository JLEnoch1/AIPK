package m3;

import io.jsonwebtoken.JwtParser;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeZone f12218a = TimeZone.getTimeZone("UTC");

    private static boolean a(String str, int i6, char c6) {
        return i6 < str.length() && str.charAt(i6) == c6;
    }

    private static int b(String str, int i6) {
        while (i6 < str.length()) {
            char cCharAt = str.charAt(i6);
            if (cCharAt < '0' || cCharAt > '9') {
                return i6;
            }
            i6++;
        }
        return str.length();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf A[Catch: IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, NumberFormatException -> 0x01be, IndexOutOfBoundsException -> 0x01c0, TryCatch #2 {IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, blocks: (B:3:0x0004, B:5:0x0016, B:6:0x0018, B:8:0x0024, B:9:0x0026, B:11:0x0035, B:13:0x003b, B:17:0x0050, B:19:0x0060, B:20:0x0062, B:22:0x006e, B:23:0x0070, B:25:0x0076, B:29:0x0080, B:34:0x0090, B:36:0x0098, B:47:0x00c9, B:49:0x00cf, B:51:0x00d6, B:75:0x0183, B:55:0x00e0, B:56:0x00fb, B:57:0x00fc, B:61:0x0118, B:63:0x0125, B:66:0x012e, B:68:0x014d, B:71:0x015c, B:72:0x017e, B:74:0x0181, B:60:0x0107, B:77:0x01b4, B:78:0x01bb, B:40:0x00b0, B:41:0x00b3), top: B:94:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b4 A[Catch: IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, NumberFormatException -> 0x01be, IndexOutOfBoundsException -> 0x01c0, TryCatch #2 {IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, blocks: (B:3:0x0004, B:5:0x0016, B:6:0x0018, B:8:0x0024, B:9:0x0026, B:11:0x0035, B:13:0x003b, B:17:0x0050, B:19:0x0060, B:20:0x0062, B:22:0x006e, B:23:0x0070, B:25:0x0076, B:29:0x0080, B:34:0x0090, B:36:0x0098, B:47:0x00c9, B:49:0x00cf, B:51:0x00d6, B:75:0x0183, B:55:0x00e0, B:56:0x00fb, B:57:0x00fc, B:61:0x0118, B:63:0x0125, B:66:0x012e, B:68:0x014d, B:71:0x015c, B:72:0x017e, B:74:0x0181, B:60:0x0107, B:77:0x01b4, B:78:0x01bb, B:40:0x00b0, B:41:0x00b3), top: B:94:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date c(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int i6;
        int i7;
        int i8;
        int iD;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i9 = index + 4;
            int iD2 = d(str, index, i9);
            if (a(str, i9, '-')) {
                i9++;
            }
            int i10 = i9 + 2;
            int iD3 = d(str, i9, i10);
            if (a(str, i10, '-')) {
                i10++;
            }
            int i11 = i10 + 2;
            int iD4 = d(str, i10, i11);
            boolean zA = a(str, i11, 'T');
            if (!zA && str.length() <= i11) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iD2, iD3 - 1, iD4);
                parsePosition.setIndex(i11);
                return gregorianCalendar.getTime();
            }
            if (zA) {
                int i12 = i11 + 1;
                int i13 = i12 + 2;
                int iD5 = d(str, i12, i13);
                if (a(str, i13, ':')) {
                    i13++;
                }
                int i14 = i13 + 2;
                int iD6 = d(str, i13, i14);
                if (a(str, i14, ':')) {
                    i14++;
                }
                if (str.length() > i14 && (cCharAt = str.charAt(i14)) != 'Z' && cCharAt != '+' && cCharAt != '-') {
                    int i15 = i14 + 2;
                    iD = d(str, i14, i15);
                    if (iD > 59 && iD < 63) {
                        iD = 59;
                    }
                    if (a(str, i15, JwtParser.SEPARATOR_CHAR)) {
                        int i16 = i15 + 1;
                        int iB = b(str, i16 + 1);
                        int iMin = Math.min(iB, i16 + 3);
                        int iD7 = d(str, i16, iMin);
                        int i17 = iMin - i16;
                        if (i17 == 1) {
                            iD7 *= 100;
                        } else if (i17 == 2) {
                            iD7 *= 10;
                        }
                        i7 = iD6;
                        i8 = iD7;
                        i6 = iD5;
                        i11 = iB;
                    } else {
                        i7 = iD6;
                        i6 = iD5;
                        i11 = i15;
                        i8 = 0;
                    }
                    if (str.length() > i11) {
                        throw new IllegalArgumentException("No time zone indicator");
                    }
                    char cCharAt2 = str.charAt(i11);
                    if (cCharAt2 == 'Z') {
                        timeZone = f12218a;
                        length = i11 + 1;
                    } else {
                        if (cCharAt2 != '+' && cCharAt2 != '-') {
                            throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                        }
                        String strSubstring = str.substring(i11);
                        if (strSubstring.length() < 5) {
                            strSubstring = strSubstring + "00";
                        }
                        length = i11 + strSubstring.length();
                        if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                            timeZone = f12218a;
                        } else {
                            String str3 = "GMT" + strSubstring;
                            TimeZone timeZone2 = TimeZone.getTimeZone(str3);
                            String id = timeZone2.getID();
                            if (!id.equals(str3) && !id.replace(":", HttpUrl.FRAGMENT_ENCODE_SET).equals(str3)) {
                                throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone2.getID());
                            }
                            timeZone = timeZone2;
                        }
                    }
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                    gregorianCalendar2.setLenient(false);
                    gregorianCalendar2.set(1, iD2);
                    gregorianCalendar2.set(2, iD3 - 1);
                    gregorianCalendar2.set(5, iD4);
                    gregorianCalendar2.set(11, i6);
                    gregorianCalendar2.set(12, i7);
                    gregorianCalendar2.set(13, iD);
                    gregorianCalendar2.set(14, i8);
                    parsePosition.setIndex(length);
                    return gregorianCalendar2.getTime();
                }
                i7 = iD6;
                i8 = 0;
                i6 = iD5;
                i11 = i14;
            } else {
                i6 = 0;
                i7 = 0;
                i8 = 0;
            }
            iD = 0;
            if (str.length() > i11) {
            }
        } catch (IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException e6) {
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + '\"';
            }
            String message = e6.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e6.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e6);
            throw parseException;
        }
    }

    private static int d(String str, int i6, int i7) {
        int i8;
        int i9;
        if (i6 < 0 || i7 > str.length() || i6 > i7) {
            throw new NumberFormatException(str);
        }
        if (i6 < i7) {
            i9 = i6 + 1;
            int iDigit = Character.digit(str.charAt(i6), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i6, i7));
            }
            i8 = -iDigit;
        } else {
            i8 = 0;
            i9 = i6;
        }
        while (i9 < i7) {
            int i10 = i9 + 1;
            int iDigit2 = Character.digit(str.charAt(i9), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i6, i7));
            }
            i8 = (i8 * 10) - iDigit2;
            i9 = i10;
        }
        return -i8;
    }
}
