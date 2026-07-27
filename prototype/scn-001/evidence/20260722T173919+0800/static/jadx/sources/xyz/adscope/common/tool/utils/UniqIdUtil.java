package xyz.adscope.common.tool.utils;

import android.text.TextUtils;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import xyz.adscope.common.tool.security.Base64Util;

/* JADX INFO: loaded from: classes6.dex */
public class UniqIdUtil {
    private static UniqIdUtil f = new UniqIdUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Random f28224b = new SecureRandom();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final UniqTimer f28225c = new UniqTimer();
    private boolean d = false;
    private final String e = "MTI3LjAuMC4x";

    private class UniqTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicLong f28226a;

        private UniqTimer() {
            this.f28226a = new AtomicLong(System.currentTimeMillis());
        }

        public String getCurrentTime() {
            if (!UniqIdUtil.timestamp2Date(this.f28226a.incrementAndGet()).equals(UniqIdUtil.timestamp2Date(System.currentTimeMillis()))) {
                this.f28226a.set(System.currentTimeMillis() + ((long) UniqIdUtil.this.f28224b.nextInt(10000)));
            }
            return UniqIdUtil.b(this.f28226a.incrementAndGet());
        }
    }

    private UniqIdUtil() {
        String strDecode = Base64Util.decode("MTI3LjAuMC4x");
        String str = this.f28223a;
        if (str == null || str.trim().length() == 0 || strDecode.equals(this.f28223a)) {
            this.f28223a = String.valueOf(System.currentTimeMillis());
        }
        this.f28223a = this.f28223a.substring(r0.length() - 2).replace(".", "0");
        if (this.d) {
            System.out.println("[UniqID]hostAddr is:" + this.f28223a + "----length:" + this.f28223a.length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(long j) {
        return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(j));
    }

    public static UniqIdUtil getInstance() {
        UniqIdUtil uniqIdUtil = f;
        uniqIdUtil.d = false;
        return uniqIdUtil;
    }

    public static UniqIdUtil getInstanceWithLog() {
        UniqIdUtil uniqIdUtil = f;
        uniqIdUtil.d = true;
        return uniqIdUtil;
    }

    public static String left(String str, int i) {
        if (str == null) {
            return null;
        }
        return i < 0 ? "" : str.length() <= i ? str : str.substring(0, i);
    }

    public static String leftPad(String str, int i, String str2) {
        if (str == null) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        int length = str2.length();
        int length2 = i - str.length();
        if (length2 <= 0) {
            return str;
        }
        if (length == 1 && length2 <= 8192) {
            return leftPad(str, i, str2.charAt(0));
        }
        if (length2 == length) {
            return str2.concat(str);
        }
        if (length2 < length) {
            return str2.substring(0, length2).concat(str);
        }
        char[] cArr = new char[length2];
        char[] charArray = str2.toCharArray();
        for (int i2 = 0; i2 < length2; i2++) {
            cArr[i2] = charArray[i2 % length];
        }
        return new String(cArr).concat(str);
    }

    public static String repeat(char c2, int i) {
        if (i <= 0) {
            return "";
        }
        char[] cArr = new char[i];
        Arrays.fill(cArr, c2);
        return new String(cArr);
    }

    public static String timestamp2Date(long j) {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(j * 1000));
    }

    public String getUniqID() {
        StringBuffer stringBuffer = new StringBuffer();
        String uniqTime = getUniqTime();
        int iNextInt = this.f28224b.nextInt(8999999) + 1000000;
        stringBuffer.append(uniqTime);
        stringBuffer.append(this.f28223a);
        stringBuffer.append(getUniqThreadCode());
        stringBuffer.append(iNextInt);
        if (this.d) {
            System.out.println("[UniqID.randomNumber]" + iNextInt + "----length:" + String.valueOf(iNextInt).length());
            System.out.println("[UniqID.getUniqID]" + stringBuffer.toString() + "----length:" + String.valueOf(stringBuffer).length());
        }
        return stringBuffer.toString();
    }

    public String getUniqThreadCode() {
        String strLeft = left(String.valueOf(Thread.currentThread().hashCode()), 9);
        if (this.d) {
            System.out.println("[UniqID.getUniqThreadCode]" + strLeft + "----length:" + strLeft.length());
        }
        return leftPad(strLeft, 9, "0");
    }

    public String getUniqTime() {
        String currentTime = this.f28225c.getCurrentTime();
        if (this.d) {
            System.out.println("[UniqID.getUniqTime]" + currentTime + "----length:" + currentTime.length());
        }
        return currentTime;
    }

    public static String leftPad(String str, int i, char c2) {
        if (str == null) {
            return null;
        }
        int length = i - str.length();
        if (length <= 0) {
            return str;
        }
        if (length > 8192) {
            return leftPad(str, i, String.valueOf(c2));
        }
        return repeat(c2, length).concat(str);
    }
}
