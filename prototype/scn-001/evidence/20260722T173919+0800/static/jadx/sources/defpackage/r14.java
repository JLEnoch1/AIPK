package defpackage;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import org.apache.commons.cli.ParseException;

/* JADX INFO: loaded from: classes5.dex */
public class r14 {
    public static Class a(String str) throws ParseException {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Unable to find the class: ");
            stringBuffer.append(str);
            throw new ParseException(stringBuffer.toString());
        }
    }

    public static Date b(String str) throws ParseException {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    public static File c(String str) throws ParseException {
        return new File(str);
    }

    public static File[] d(String str) throws ParseException {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    public static Number e(String str) throws ParseException {
        try {
            return str.indexOf(46) != -1 ? Double.valueOf(str) : Long.valueOf(str);
        } catch (NumberFormatException e) {
            throw new ParseException(e.getMessage());
        }
    }

    public static Object f(String str) throws ParseException {
        try {
            try {
                return Class.forName(str).newInstance();
            } catch (Exception e) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(e.getClass().getName());
                stringBuffer.append("; Unable to create an instance of: ");
                stringBuffer.append(str);
                throw new ParseException(stringBuffer.toString());
            }
        } catch (ClassNotFoundException unused) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Unable to find the class: ");
            stringBuffer2.append(str);
            throw new ParseException(stringBuffer2.toString());
        }
    }

    public static URL g(String str) throws ParseException {
        try {
            return new URL(str);
        } catch (MalformedURLException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Unable to parse the URL: ");
            stringBuffer.append(str);
            throw new ParseException(stringBuffer.toString());
        }
    }

    public static Object h(String str, Class cls) throws ParseException {
        if (lr2.f24000a == cls) {
            return str;
        }
        if (lr2.f24001b == cls) {
            return f(str);
        }
        if (lr2.f24002c == cls) {
            return e(str);
        }
        if (lr2.d == cls) {
            return b(str);
        }
        if (lr2.e == cls) {
            return a(str);
        }
        if (lr2.g == cls) {
            return c(str);
        }
        if (lr2.f == cls) {
            return c(str);
        }
        if (lr2.h == cls) {
            return d(str);
        }
        if (lr2.i == cls) {
            return g(str);
        }
        return null;
    }

    public static Object i(String str, Object obj) throws ParseException {
        return h(str, (Class) obj);
    }
}
