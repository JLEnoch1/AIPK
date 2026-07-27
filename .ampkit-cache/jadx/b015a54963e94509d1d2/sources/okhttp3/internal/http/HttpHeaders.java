package okhttp3.internal.http;

import androidx.webkit.ProxyConfig;
import anet.channel.request.Request;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.xp;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpHeaders {
    private static final ByteString QUOTED_STRING_DELIMITERS = ByteString.encodeUtf8("\"\\");
    private static final ByteString TOKEN_DELIMITERS = ByteString.encodeUtf8("\t ,=");

    private HttpHeaders() {
    }

    public static long contentLength(Response response) {
        return contentLength(response.headers());
    }

    public static boolean hasBody(Response response) {
        if (response.request().method().equals(Request.Method.HEAD)) {
            return false;
        }
        int iCode = response.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && contentLength(response) == -1 && !"chunked".equalsIgnoreCase(response.header("Transfer-Encoding"))) ? false : true;
    }

    public static boolean hasVaryAll(Response response) {
        return hasVaryAll(response.headers());
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x007d, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x007d, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void parseChallengeHeader(List<Challenge> list, xp xpVar) throws EOFException {
        String token;
        int iSkipAll;
        LinkedHashMap linkedHashMap;
        while (true) {
            String token2 = null;
            while (true) {
                if (token2 == null) {
                    skipWhitespaceAndCommas(xpVar);
                    token2 = readToken(xpVar);
                    if (token2 == null) {
                        return;
                    }
                }
                boolean zSkipWhitespaceAndCommas = skipWhitespaceAndCommas(xpVar);
                token = readToken(xpVar);
                if (token == null) {
                    if (xpVar.c0()) {
                        list.add(new Challenge(token2, (Map<String, String>) Collections.emptyMap()));
                        return;
                    }
                    return;
                }
                iSkipAll = skipAll(xpVar, (byte) 61);
                boolean zSkipWhitespaceAndCommas2 = skipWhitespaceAndCommas(xpVar);
                if (zSkipWhitespaceAndCommas || (!zSkipWhitespaceAndCommas2 && !xpVar.c0())) {
                    linkedHashMap = new LinkedHashMap();
                    int iSkipAll2 = iSkipAll + skipAll(xpVar, (byte) 61);
                    while (true) {
                        if (token == null) {
                            token = readToken(xpVar);
                            if (skipWhitespaceAndCommas(xpVar)) {
                                break;
                            }
                            iSkipAll2 = skipAll(xpVar, (byte) 61);
                            if (iSkipAll2 != 0) {
                                break;
                            }
                            if (iSkipAll2 > 1 || skipWhitespaceAndCommas(xpVar)) {
                                return;
                            }
                            String token3 = (xpVar.c0() || xpVar.H(0L) != 34) ? readToken(xpVar) : readQuotedString(xpVar);
                            if (token3 == null || ((String) linkedHashMap.put(token, token3)) != null) {
                                return;
                            }
                            if (!skipWhitespaceAndCommas(xpVar) && !xpVar.c0()) {
                                return;
                            } else {
                                token = null;
                            }
                        } else if (iSkipAll2 != 0) {
                        }
                    }
                }
                list.add(new Challenge(token2, linkedHashMap));
                token2 = token;
            }
            list.add(new Challenge(token2, (Map<String, String>) Collections.singletonMap(null, token + repeat('=', iSkipAll))));
        }
    }

    public static List<Challenge> parseChallenges(Headers headers, String str) throws EOFException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < headers.size(); i++) {
            if (str.equalsIgnoreCase(headers.name(i))) {
                parseChallengeHeader(arrayList, new xp().x(headers.value(i)));
            }
        }
        return arrayList;
    }

    public static int parseSeconds(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    private static String readQuotedString(xp xpVar) throws EOFException {
        if (xpVar.readByte() != 34) {
            throw new IllegalArgumentException();
        }
        xp xpVar2 = new xp();
        while (true) {
            long J = xpVar.J(QUOTED_STRING_DELIMITERS);
            if (J == -1) {
                return null;
            }
            if (xpVar.H(J) == 34) {
                xpVar2.write(xpVar, J);
                xpVar.readByte();
                return xpVar2.v0();
            }
            if (xpVar.size() == J + 1) {
                return null;
            }
            xpVar2.write(xpVar, J);
            xpVar.readByte();
            xpVar2.write(xpVar, 1L);
        }
    }

    private static String readToken(xp xpVar) {
        try {
            long J = xpVar.J(TOKEN_DELIMITERS);
            if (J == -1) {
                J = xpVar.size();
            }
            if (J != 0) {
                return xpVar.y0(J);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public static void receiveHeaders(CookieJar cookieJar, HttpUrl httpUrl, Headers headers) {
        if (cookieJar == CookieJar.NO_COOKIES) {
            return;
        }
        List<Cookie> all = Cookie.parseAll(httpUrl, headers);
        if (all.isEmpty()) {
            return;
        }
        cookieJar.saveFromResponse(httpUrl, all);
    }

    private static String repeat(char c2, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c2);
        return new String(cArr);
    }

    private static int skipAll(xp xpVar, byte b2) throws EOFException {
        int i = 0;
        while (!xpVar.c0() && xpVar.H(0L) == b2) {
            i++;
            xpVar.readByte();
        }
        return i;
    }

    public static int skipUntil(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int skipWhitespace(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    private static boolean skipWhitespaceAndCommas(xp xpVar) throws EOFException {
        boolean z = false;
        while (!xpVar.c0()) {
            byte bH = xpVar.H(0L);
            if (bH != 44) {
                if (bH != 32 && bH != 9) {
                    break;
                }
                xpVar.readByte();
            } else {
                xpVar.readByte();
                z = true;
            }
        }
        return z;
    }

    private static long stringToLong(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private static Set<String> varyFields(Response response) {
        return varyFields(response.headers());
    }

    public static Headers varyHeaders(Response response) {
        return varyHeaders(response.networkResponse().request().headers(), response.headers());
    }

    public static boolean varyMatches(Response response, Headers headers, okhttp3.Request request) {
        for (String str : varyFields(response)) {
            if (!Objects.equals(headers.values(str), request.headers(str))) {
                return false;
            }
        }
        return true;
    }

    public static long contentLength(Headers headers) {
        return stringToLong(headers.get("Content-Length"));
    }

    public static boolean hasVaryAll(Headers headers) {
        return varyFields(headers).contains(ProxyConfig.MATCH_ALL_SCHEMES);
    }

    public static Set<String> varyFields(Headers headers) {
        Set<String> setEmptySet = Collections.emptySet();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            if ("Vary".equalsIgnoreCase(headers.name(i))) {
                String strValue = headers.value(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strValue.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    public static Headers varyHeaders(Headers headers, Headers headers2) {
        Set<String> setVaryFields = varyFields(headers2);
        if (setVaryFields.isEmpty()) {
            return Util.EMPTY_HEADERS;
        }
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            if (setVaryFields.contains(strName)) {
                builder.add(strName, headers.value(i));
            }
        }
        return builder.build();
    }
}
