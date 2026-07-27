package freemarker.cache;

import androidx.webkit.ProxyConfig;
import anet.channel.util.HttpConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.iq3;
import freemarker.template.MalformedTemplateNameException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f20910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f20911b;

    private static final class b extends d {
        private b() {
            super();
        }

        @Override // freemarker.cache.d
        String e(String str) throws MalformedTemplateNameException {
            d.c(str);
            String strSubstring = str;
            while (true) {
                int iIndexOf = strSubstring.indexOf("/../");
                if (iIndexOf == 0) {
                    throw d.d(str);
                }
                if (iIndexOf == -1) {
                    if (strSubstring.startsWith("../")) {
                        throw d.d(str);
                    }
                    while (true) {
                        int iIndexOf2 = strSubstring.indexOf("/./");
                        if (iIndexOf2 == -1) {
                            break;
                        }
                        strSubstring = strSubstring.substring(0, iIndexOf2) + strSubstring.substring((iIndexOf2 + 3) - 1);
                    }
                    if (strSubstring.startsWith("./")) {
                        strSubstring = strSubstring.substring(2);
                    }
                    return (strSubstring.length() <= 1 || strSubstring.charAt(0) != '/') ? strSubstring : strSubstring.substring(1);
                }
                strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(47, iIndexOf - 1) + 1) + strSubstring.substring(iIndexOf + 4);
            }
        }

        @Override // freemarker.cache.d
        String f(String str) throws MalformedTemplateNameException {
            if (str.indexOf(HttpConstant.SCHEME_SPLIT) > 0 || str.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                return str;
            }
            return HXBridgeUtil.SPLIT_MARK + str;
        }

        @Override // freemarker.cache.d
        String g(String str, String str2) {
            if (str2.indexOf(HttpConstant.SCHEME_SPLIT) > 0) {
                return str2;
            }
            if (!str2.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                if (!str.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                    str = str.substring(0, str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1);
                }
                return str + str2;
            }
            int iIndexOf = str.indexOf(HttpConstant.SCHEME_SPLIT);
            if (iIndexOf <= 0) {
                return str2.substring(1);
            }
            return str.substring(0, iIndexOf + 2) + str2;
        }

        public String toString() {
            return "TemplateNameFormat.DEFAULT_2_3_0";
        }
    }

    private static final class c extends d {
        private c() {
            super();
        }

        private int h(String str) {
            int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR);
            if (iIndexOf == -1 || str.lastIndexOf(47, iIndexOf - 1) != -1) {
                return 0;
            }
            int i = iIndexOf + 2;
            return (i < str.length() && str.charAt(iIndexOf + 1) == '/' && str.charAt(i) == '/') ? iIndexOf + 3 : iIndexOf + 1;
        }

        private String i(String str) {
            boolean z;
            int length = str.length() - 1;
            while (true) {
                int iLastIndexOf = str.lastIndexOf(46, length);
                if (iLastIndexOf < 0) {
                    return str;
                }
                int i = iLastIndexOf - 1;
                if (iLastIndexOf == 0 || str.charAt(i) == '/') {
                    int i2 = iLastIndexOf + 1;
                    if (i2 == str.length()) {
                        z = false;
                    } else if (str.charAt(i2) == '/') {
                        z = true;
                    }
                    if (z) {
                        str = str.substring(0, iLastIndexOf) + str.substring(iLastIndexOf + 2);
                    } else {
                        str = str.substring(0, str.length() - 1);
                    }
                }
                length = i;
            }
        }

        private String j(String str) {
            String strR;
            while (true) {
                strR = iq3.R(str, "//", HXBridgeUtil.SPLIT_MARK);
                if (str == strR) {
                    break;
                }
                str = strR;
            }
            return strR.startsWith(HXBridgeUtil.SPLIT_MARK) ? strR.substring(1) : strR;
        }

        private String k(String str) {
            int i;
            String str2;
            while (true) {
                int iIndexOf = str.indexOf("*/*");
                if (iIndexOf == -1) {
                    break;
                }
                if ((iIndexOf == 0 || str.charAt(iIndexOf - 1) == '/') && ((i = iIndexOf + 3) == str.length() || str.charAt(i) == '/')) {
                    str2 = str.substring(0, iIndexOf) + str.substring(iIndexOf + 2);
                } else {
                    str2 = str;
                }
                if (str == str2) {
                    str = str2;
                    break;
                }
                str = str2;
            }
            return str.startsWith(ProxyConfig.MATCH_ALL_SCHEMES) ? str.length() == 1 ? "" : str.charAt(1) == '/' ? str.substring(2) : str : str;
        }

        private String l(String str, String str2) throws MalformedTemplateNameException {
            boolean z;
            int i = 0;
            while (true) {
                int iIndexOf = str.indexOf("..", i);
                if (iIndexOf < 0) {
                    return str;
                }
                if (iIndexOf == 0) {
                    throw d.d(str2);
                }
                if (str.charAt(iIndexOf - 1) == '/') {
                    int i2 = iIndexOf + 2;
                    if (i2 == str.length()) {
                        z = false;
                    } else if (str.charAt(i2) == '/') {
                        z = true;
                    }
                    int i3 = iIndexOf - 2;
                    boolean z2 = false;
                    while (i3 != -1) {
                        int iLastIndexOf = str.lastIndexOf(47, i3);
                        if (iLastIndexOf == -1) {
                            if (i3 == 0 && str.charAt(0) == '*') {
                                throw d.d(str2);
                            }
                        } else if (str.charAt(iLastIndexOf + 1) == '*' && str.charAt(iLastIndexOf + 2) == '/') {
                            i3 = iLastIndexOf - 1;
                            z2 = true;
                        }
                        StringBuilder sb = new StringBuilder();
                        int i4 = iLastIndexOf + 1;
                        sb.append(str.substring(0, i4));
                        sb.append(z2 ? "*/" : "");
                        sb.append(str.substring(iIndexOf + (z ? 3 : 2)));
                        str = sb.toString();
                        i = i4;
                    }
                    throw d.d(str2);
                }
                i = iIndexOf + 3;
            }
        }

        @Override // freemarker.cache.d
        String e(String str) throws MalformedTemplateNameException {
            String strSubstring;
            String strSubstring2;
            d.c(str);
            if (str.indexOf(92) != -1) {
                throw new MalformedTemplateNameException(str, "Backslash (\"\\\") is not allowed in template names. Use slash (\"/\") instead.");
            }
            int iH = h(str);
            if (iH == 0) {
                strSubstring = null;
                strSubstring2 = str;
            } else {
                strSubstring = str.substring(0, iH);
                strSubstring2 = str.substring(iH);
            }
            if (strSubstring2.indexOf(58) != -1) {
                throw new MalformedTemplateNameException(str, "The ':' character can only be used after the scheme name (if there's any), not in the path part");
            }
            String strK = k(l(i(j(strSubstring2)), str));
            if (strSubstring == null) {
                return strK;
            }
            return strSubstring + strK;
        }

        @Override // freemarker.cache.d
        String f(String str) throws MalformedTemplateNameException {
            if (h(str) != 0 || str.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                return str;
            }
            return HXBridgeUtil.SPLIT_MARK + str;
        }

        @Override // freemarker.cache.d
        String g(String str, String str2) {
            if (h(str2) != 0) {
                return str2;
            }
            if (str2.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                String strSubstring = str2.substring(1);
                int iH = h(str);
                if (iH == 0) {
                    return strSubstring;
                }
                return str.substring(0, iH) + strSubstring;
            }
            if (!str.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                int iLastIndexOf = str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1;
                if (iLastIndexOf == 0) {
                    iLastIndexOf = h(str);
                }
                str = str.substring(0, iLastIndexOf);
            }
            return str + str2;
        }

        public String toString() {
            return "TemplateNameFormat.DEFAULT_2_4_0";
        }
    }

    static {
        f20910a = new b();
        f20911b = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str) throws MalformedTemplateNameException {
        if (str.indexOf(0) != -1) {
            throw new MalformedTemplateNameException(str, "Null character (\\u0000) in the name; possible attack attempt");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MalformedTemplateNameException d(String str) {
        return new MalformedTemplateNameException(str, "Backing out from the root directory is not allowed");
    }

    abstract String e(String str) throws MalformedTemplateNameException;

    abstract String f(String str) throws MalformedTemplateNameException;

    abstract String g(String str, String str2) throws MalformedTemplateNameException;

    private d() {
    }
}
