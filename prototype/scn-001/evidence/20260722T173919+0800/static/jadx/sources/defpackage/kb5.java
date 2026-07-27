package defpackage;

import com.icinfo.util.Strings;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class kb5 extends bh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f23312a;

    public kb5(String str) {
        this.f23312a = Strings.c(str);
        try {
            p();
        } catch (ParseException e) {
            StringBuilder sbA = ko4.a("invalid date string: ");
            sbA.append(e.getMessage());
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(this.f23312a);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(24, this.f23312a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof kb5) {
            return fo4.b(this.f23312a, ((kb5) bh5Var).f23312a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        int length = this.f23312a.length;
        return wl5.a(length) + 1 + length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public final String o(int i) {
        return i < 10 ? xo4.a("0", i) : Integer.toString(i);
    }

    public Date p() {
        SimpleDateFormat simpleDateFormat;
        char cCharAt;
        String strA = Strings.a(this.f23312a);
        if (strA.endsWith("Z")) {
            simpleDateFormat = t() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'") : new SimpleDateFormat("yyyyMMddHHmmss'Z'");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else if (strA.indexOf(45) > 0 || strA.indexOf(43) > 0) {
            strA = s();
            simpleDateFormat = t() ? new SimpleDateFormat("yyyyMMddHHmmss.SSSz") : new SimpleDateFormat("yyyyMMddHHmmssz");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else {
            simpleDateFormat = t() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS") : new SimpleDateFormat("yyyyMMddHHmmss");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
        }
        if (t()) {
            String strSubstring = strA.substring(14);
            int i = 1;
            while (i < strSubstring.length() && '0' <= (cCharAt = strSubstring.charAt(i)) && cCharAt <= '9') {
                i++;
            }
            int i2 = i - 1;
            if (i2 > 3) {
                strA = strA.substring(0, 14) + (strSubstring.substring(0, 4) + strSubstring.substring(i));
            } else if (i2 == 1) {
                StringBuilder sbA = oa5.a(strSubstring, 0, i, new StringBuilder(), RobotMsgType.WELCOME);
                sbA.append(strSubstring.substring(i));
                strA = strA.substring(0, 14) + sbA.toString();
            } else if (i2 == 2) {
                StringBuilder sbA2 = oa5.a(strSubstring, 0, i, new StringBuilder(), "0");
                sbA2.append(strSubstring.substring(i));
                strA = strA.substring(0, 14) + sbA2.toString();
            }
        }
        return simpleDateFormat.parse(strA);
    }

    public String s() {
        String str;
        String strA = Strings.a(this.f23312a);
        if (strA.charAt(strA.length() - 1) == 'Z') {
            return strA.substring(0, strA.length() - 1) + "GMT+00:00";
        }
        int length = strA.length() - 5;
        char cCharAt = strA.charAt(length);
        if (cCharAt == '-' || cCharAt == '+') {
            int i = length + 3;
            StringBuilder sbA = oa5.a(strA, length, i, oa5.a(strA, 0, length, new StringBuilder(), "GMT"), Constants.COLON_SEPARATOR);
            sbA.append(strA.substring(i));
            return sbA.toString();
        }
        int length2 = strA.length() - 3;
        char cCharAt2 = strA.charAt(length2);
        if (cCharAt2 == '-' || cCharAt2 == '+') {
            StringBuilder sbA2 = oa5.a(strA, 0, length2, new StringBuilder(), "GMT");
            sbA2.append(strA.substring(length2));
            sbA2.append(":00");
            return sbA2.toString();
        }
        StringBuilder sbA3 = ko4.a(strA);
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset < 0) {
            rawOffset = -rawOffset;
            str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        } else {
            str = "+";
        }
        int i2 = rawOffset / 3600000;
        int i3 = (rawOffset - (((i2 * 60) * 60) * 1000)) / 60000;
        try {
            if (timeZone.useDaylightTime() && timeZone.inDaylightTime(p())) {
                i2 += str.equals("+") ? 1 : -1;
            }
        } catch (ParseException unused) {
        }
        StringBuilder sbA4 = uo4.a("GMT", str);
        sbA4.append(o(i2));
        sbA4.append(Constants.COLON_SEPARATOR);
        sbA4.append(o(i3));
        sbA3.append(sbA4.toString());
        return sbA3.toString();
    }

    public final boolean t() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f23312a;
            if (i == bArr.length) {
                return false;
            }
            if (bArr[i] == 46 && i == 14) {
                return true;
            }
            i++;
        }
    }

    public kb5(byte[] bArr) {
        this.f23312a = bArr;
    }
}
