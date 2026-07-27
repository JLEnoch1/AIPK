package org.apache.commons.cli;

import com.baidu.mapapi.http.HttpClient;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24960a = 74;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24961b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24962c = 3;
    public String d = "usage: ";
    public String e = System.getProperty("line.separator");
    public String f = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    public String g = HttpClient.ENDFLAG;
    public String h = "arg";
    protected Comparator i = new a();

    private static class a implements Comparator {
        private a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Option) obj).getKey().compareToIgnoreCase(((Option) obj2).getKey());
        }
    }

    protected String a(int i) {
        StringBuffer stringBuffer = new StringBuffer(i);
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append(' ');
        }
        return stringBuffer.toString();
    }

    protected int b(String str, int i, int i2) {
        char cCharAt;
        char cCharAt2;
        int iIndexOf = str.indexOf(10, i2);
        if ((iIndexOf != -1 && iIndexOf <= i) || ((iIndexOf = str.indexOf(9, i2)) != -1 && iIndexOf <= i)) {
            return iIndexOf + 1;
        }
        int i3 = i + i2;
        if (i3 >= str.length()) {
            return -1;
        }
        int i4 = i3;
        while (i4 >= i2 && (cCharAt2 = str.charAt(i4)) != ' ' && cCharAt2 != '\n' && cCharAt2 != '\r') {
            i4--;
        }
        if (i4 > i2) {
            return i4;
        }
        while (i3 <= str.length() && (cCharAt = str.charAt(i3)) != ' ' && cCharAt != '\n' && cCharAt != '\r') {
            i3++;
        }
        if (i3 == str.length()) {
            return -1;
        }
        return i3;
    }

    public int c() {
        return this.f24962c;
    }

    public int d() {
        return this.f24961b;
    }

    public Comparator e() {
        return this.i;
    }

    public int f() {
        return this.f24960a;
    }

    public void g(PrintWriter printWriter, int i, Options options, int i2, int i3) {
        StringBuffer stringBuffer = new StringBuffer();
        h(stringBuffer, i, options, i2, i3);
        printWriter.println(stringBuffer.toString());
    }

    protected StringBuffer h(StringBuffer stringBuffer, int i, Options options, int i2, int i3) {
        String strA = a(i2);
        String strA2 = a(i3);
        ArrayList arrayList = new ArrayList();
        List<Option> listHelpOptions = options.helpOptions();
        Collections.sort(listHelpOptions, e());
        int i4 = 0;
        int length = 0;
        for (Option option : listHelpOptions) {
            StringBuffer stringBuffer2 = new StringBuffer(8);
            if (option.getOpt() == null) {
                stringBuffer2.append(strA);
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("   ");
                stringBuffer3.append(this.g);
                stringBuffer2.append(stringBuffer3.toString());
                stringBuffer2.append(option.getLongOpt());
            } else {
                stringBuffer2.append(strA);
                stringBuffer2.append(this.f);
                stringBuffer2.append(option.getOpt());
                if (option.hasLongOpt()) {
                    stringBuffer2.append(',');
                    stringBuffer2.append(this.g);
                    stringBuffer2.append(option.getLongOpt());
                }
            }
            if (option.hasArg()) {
                if (option.hasArgName()) {
                    stringBuffer2.append(" <");
                    stringBuffer2.append(option.getArgName());
                    stringBuffer2.append(">");
                } else {
                    stringBuffer2.append(' ');
                }
            }
            arrayList.add(stringBuffer2);
            if (stringBuffer2.length() > length) {
                length = stringBuffer2.length();
            }
        }
        Iterator it = listHelpOptions.iterator();
        while (it.hasNext()) {
            Option option2 = (Option) it.next();
            int i5 = i4 + 1;
            StringBuffer stringBuffer4 = new StringBuffer(arrayList.get(i4).toString());
            if (stringBuffer4.length() < length) {
                stringBuffer4.append(a(length - stringBuffer4.length()));
            }
            stringBuffer4.append(strA2);
            int i6 = length + i3;
            if (option2.getDescription() != null) {
                stringBuffer4.append(option2.getDescription());
            }
            i(stringBuffer, i, i6, stringBuffer4.toString());
            if (it.hasNext()) {
                stringBuffer.append(this.e);
            }
            i4 = i5;
        }
        return stringBuffer;
    }

    protected StringBuffer i(StringBuffer stringBuffer, int i, int i2, String str) {
        int iB = b(str, i, 0);
        if (iB == -1) {
            stringBuffer.append(j(str));
            return stringBuffer;
        }
        stringBuffer.append(j(str.substring(0, iB)));
        stringBuffer.append(this.e);
        if (i2 >= i) {
            i2 = 1;
        }
        String strA = a(i2);
        while (true) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(strA);
            stringBuffer2.append(str.substring(iB).trim());
            str = stringBuffer2.toString();
            iB = b(str, i, 0);
            if (iB == -1) {
                stringBuffer.append(str);
                return stringBuffer;
            }
            if (str.length() > i && iB == i2 - 1) {
                iB = i;
            }
            stringBuffer.append(j(str.substring(0, iB)));
            stringBuffer.append(this.e);
        }
    }

    protected String j(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        int length = str.length();
        while (length > 0 && Character.isWhitespace(str.charAt(length - 1))) {
            length--;
        }
        return str.substring(0, length);
    }
}
