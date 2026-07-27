package defpackage;

import com.icinfo.util.Strings;
import java.io.IOException;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes4.dex */
public class m25 {
    public static int a(char c2) {
        if ('0' > c2 || c2 > '9') {
            return (('a' > c2 || c2 > 'f') ? c2 - 'A' : c2 - 'a') + 10;
        }
        return c2 - '0';
    }

    public static String b(l65 l65Var) {
        StringBuffer stringBuffer = new StringBuffer();
        if (!(l65Var instanceof em5) || (l65Var instanceof ib5)) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("#");
                byte[] bArrB = eu4.b(l65Var.b().a("DER"));
                int length = bArrB.length;
                char[] cArr = new char[length];
                for (int i = 0; i != length; i++) {
                    cArr[i] = (char) (bArrB[i] & 255);
                }
                sb.append(new String(cArr));
                stringBuffer.append(sb.toString());
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        } else {
            String strC = ((em5) l65Var).c();
            if (strC.length() <= 0 || strC.charAt(0) != '#') {
                stringBuffer.append(strC);
            } else {
                stringBuffer.append("\\" + strC);
            }
        }
        int length2 = stringBuffer.length();
        int i2 = (stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#') ? 2 : 0;
        while (i2 != length2) {
            if (stringBuffer.charAt(i2) == ',' || stringBuffer.charAt(i2) == '\"' || stringBuffer.charAt(i2) == '\\' || stringBuffer.charAt(i2) == '+' || stringBuffer.charAt(i2) == '=' || stringBuffer.charAt(i2) == '<' || stringBuffer.charAt(i2) == '>' || stringBuffer.charAt(i2) == ';') {
                stringBuffer.insert(i2, "\\");
                i2++;
                length2++;
            }
            i2++;
        }
        if (stringBuffer.length() > 0) {
            for (int i3 = 0; stringBuffer.length() > i3 && stringBuffer.charAt(i3) == ' '; i3 += 2) {
                stringBuffer.insert(i3, "\\");
            }
        }
        for (int length3 = stringBuffer.length() - 1; length3 >= 0 && stringBuffer.charAt(length3) == ' '; length3--) {
            stringBuffer.insert(length3, '\\');
        }
        return stringBuffer.toString();
    }

    public static String c(String str) {
        String strD = Strings.d(str);
        int i = 1;
        if (strD.length() > 0 && strD.charAt(0) == '#') {
            try {
                l65 l65VarF = bh5.f(eu4.a(strD.substring(1)));
                if (l65VarF instanceof em5) {
                    strD = Strings.d(((em5) l65VarF).c());
                }
            } catch (IOException e) {
                throw new IllegalStateException("unknown encoding in name: " + e);
            }
        }
        if (strD.length() > 1) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i3 >= strD.length() || strD.charAt(i2) != '\\' || strD.charAt(i3) != ' ') {
                    break;
                }
                i2 += 2;
            }
            int length = strD.length() - 1;
            while (true) {
                int i4 = length - 1;
                if (i4 <= 0 || strD.charAt(i4) != '\\' || strD.charAt(length) != ' ') {
                    break;
                }
                length -= 2;
            }
            if (i2 > 0 || length < strD.length() - 1) {
                strD = strD.substring(i2, length + 1);
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strD.length() != 0) {
            char cCharAt = strD.charAt(0);
            stringBuffer.append(cCharAt);
            while (i < strD.length()) {
                char cCharAt2 = strD.charAt(i);
                if (cCharAt != ' ' || cCharAt2 != ' ') {
                    stringBuffer.append(cCharAt2);
                }
                i++;
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    public static void d(StringBuffer stringBuffer, vp4 vp4Var, Hashtable hashtable) {
        String str = (String) hashtable.get(vp4Var.f27181a);
        if (str != null) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(vp4Var.f27181a.f24209a);
        }
        stringBuffer.append('=');
        stringBuffer.append(b(vp4Var.f27182b));
    }

    public static void e(StringBuffer stringBuffer, du4 du4Var, Hashtable hashtable) {
        if (!du4Var.k()) {
            if (du4Var.i() != null) {
                d(stringBuffer, du4Var.i(), hashtable);
                return;
            }
            return;
        }
        vp4[] vp4VarArrJ = du4Var.j();
        boolean z = true;
        for (int i = 0; i != vp4VarArrJ.length; i++) {
            if (z) {
                z = false;
            } else {
                stringBuffer.append('+');
            }
            d(stringBuffer, vp4VarArrJ[i], hashtable);
        }
    }

    public static boolean f(vp4 vp4Var, vp4 vp4Var2) {
        if (vp4Var == vp4Var2) {
            return true;
        }
        return vp4Var != null && vp4Var2 != null && vp4Var.f27181a.equals(vp4Var2.f27181a) && c(b(vp4Var.f27182b)).equals(c(b(vp4Var2.f27182b)));
    }
}
