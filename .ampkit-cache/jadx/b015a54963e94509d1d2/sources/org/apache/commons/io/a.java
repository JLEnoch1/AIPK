package org.apache.commons.io;

import androidx.webkit.ProxyConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f24966a = Character.toString('.');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f24967b = File.separatorChar;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char f24968c;

    static {
        if (d()) {
            f24968c = '/';
        } else {
            f24968c = '\\';
        }
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        int iB = b(str);
        return iB == -1 ? "" : str.substring(iB + 1);
    }

    public static int b(String str) {
        int iLastIndexOf;
        if (str != null && c(str) <= (iLastIndexOf = str.lastIndexOf(46))) {
            return iLastIndexOf;
        }
        return -1;
    }

    public static int c(String str) {
        if (str == null) {
            return -1;
        }
        return Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
    }

    static boolean d() {
        return f24967b == '\\';
    }

    static String[] e(String str) {
        if (str.indexOf(63) == -1 && str.indexOf(42) == -1) {
            return new String[]{str};
        }
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = charArray.length;
        int i = 0;
        char c2 = 0;
        while (i < length) {
            char c3 = charArray[i];
            if (c3 == '?' || c3 == '*') {
                if (sb.length() != 0) {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
                if (c3 == '?') {
                    arrayList.add("?");
                } else if (c2 != '*') {
                    arrayList.add(ProxyConfig.MATCH_ALL_SCHEMES);
                }
            } else {
                sb.append(c3);
            }
            i++;
            c2 = c3;
        }
        if (sb.length() != 0) {
            arrayList.add(sb.toString());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean f(String str, String str2) {
        return g(str, str2, IOCase.SENSITIVE);
    }

    public static boolean g(String str, String str2, IOCase iOCase) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            if (iOCase == null) {
                iOCase = IOCase.SENSITIVE;
            }
            String[] strArrE = e(str2);
            Stack stack = new Stack();
            boolean z = false;
            int length = 0;
            int i = 0;
            do {
                if (stack.size() > 0) {
                    int[] iArr = (int[]) stack.pop();
                    i = iArr[0];
                    length = iArr[1];
                    z = true;
                }
                while (i < strArrE.length) {
                    if (strArrE[i].equals("?")) {
                        length++;
                        if (length > str.length()) {
                            break;
                        }
                        z = false;
                        i++;
                    } else if (strArrE[i].equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                        if (i == strArrE.length - 1) {
                            length = str.length();
                        }
                        z = true;
                        i++;
                    } else {
                        if (z) {
                            length = iOCase.checkIndexOf(str, length, strArrE[i]);
                            if (length == -1) {
                                break;
                            }
                            int iCheckIndexOf = iOCase.checkIndexOf(str, length + 1, strArrE[i]);
                            if (iCheckIndexOf >= 0) {
                                stack.push(new int[]{i, iCheckIndexOf});
                            }
                            length += strArrE[i].length();
                            z = false;
                        } else {
                            if (!iOCase.checkRegionMatches(str, length, strArrE[i])) {
                                break;
                            }
                            length += strArrE[i].length();
                            z = false;
                        }
                        i++;
                    }
                }
                if (i == strArrE.length && length == str.length()) {
                    return true;
                }
            } while (stack.size() > 0);
        }
        return false;
    }
}
