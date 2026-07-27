package okhttp3;

import h4.j;
import h4.n;
import j$.time.Instant;
import j$.util.DateRetargetClass;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import k4.c;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.u;
import kotlin.text.w;
import kotlin.text.x;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes.dex */
public final class Headers implements Iterable<j>, q4.a {
    public static final Companion Companion = new Companion(null);
    private final String[] namesAndValues;

    public static final class Builder {
        private final List<String> namesAndValues = new ArrayList(20);

        public final Builder add(String str) {
            l.d(str, "line");
            int iN = x.N(str, ':', 0, false, 6, null);
            if (!(iN != -1)) {
                throw new IllegalArgumentException(l.i("Unexpected header: ", str).toString());
            }
            String strSubstring = str.substring(0, iN);
            l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String string = x.v0(strSubstring).toString();
            String strSubstring2 = str.substring(iN + 1);
            l.c(strSubstring2, "this as java.lang.String).substring(startIndex)");
            add(string, strSubstring2);
            return this;
        }

        public final Builder addAll(Headers headers) {
            l.d(headers, "headers");
            int size = headers.size();
            for (int i6 = 0; i6 < size; i6++) {
                addLenient$okhttp(headers.name(i6), headers.value(i6));
            }
            return this;
        }

        public final Builder addLenient$okhttp(String str) {
            l.d(str, "line");
            int iN = x.N(str, ':', 1, false, 4, null);
            if (iN != -1) {
                String strSubstring = str.substring(0, iN);
                l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iN + 1);
                l.c(strSubstring2, "this as java.lang.String).substring(startIndex)");
                addLenient$okhttp(strSubstring, strSubstring2);
            } else {
                if (str.charAt(0) == ':') {
                    str = str.substring(1);
                    l.c(str, "this as java.lang.String).substring(startIndex)");
                }
                addLenient$okhttp(HttpUrl.FRAGMENT_ENCODE_SET, str);
            }
            return this;
        }

        public final Builder addUnsafeNonAscii(String str, String str2) {
            l.d(str, "name");
            l.d(str2, "value");
            Headers.Companion.checkName(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        public final Headers build() {
            Object[] array = this.namesAndValues.toArray(new String[0]);
            if (array != null) {
                return new Headers((String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        public final String get(String str) {
            l.d(str, "name");
            int size = this.namesAndValues.size() - 2;
            int iB = c.b(size, 0, -2);
            if (iB > size) {
                return null;
            }
            while (true) {
                int i6 = size - 2;
                if (w.l(str, this.namesAndValues.get(size), true)) {
                    return this.namesAndValues.get(size + 1);
                }
                if (size == iB) {
                    return null;
                }
                size = i6;
            }
        }

        public final List<String> getNamesAndValues$okhttp() {
            return this.namesAndValues;
        }

        public final Builder removeAll(String str) {
            l.d(str, "name");
            int i6 = 0;
            while (i6 < getNamesAndValues$okhttp().size()) {
                if (w.l(str, getNamesAndValues$okhttp().get(i6), true)) {
                    getNamesAndValues$okhttp().remove(i6);
                    getNamesAndValues$okhttp().remove(i6);
                    i6 -= 2;
                }
                i6 += 2;
            }
            return this;
        }

        public final Builder set(String str, String str2) {
            l.d(str, "name");
            l.d(str2, "value");
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            removeAll(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        public final Builder add(String str, String str2) {
            l.d(str, "name");
            l.d(str2, "value");
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            addLenient$okhttp(str, str2);
            return this;
        }

        public final Builder addLenient$okhttp(String str, String str2) {
            l.d(str, "name");
            l.d(str2, "value");
            getNamesAndValues$okhttp().add(str);
            getNamesAndValues$okhttp().add(x.v0(str2).toString());
            return this;
        }

        @IgnoreJRERequirement
        public final Builder set(String str, Instant instant) {
            l.d(str, "name");
            l.d(instant, "value");
            return set(str, new Date(instant.toEpochMilli()));
        }

        @IgnoreJRERequirement
        public final Builder add(String str, Instant instant) {
            l.d(str, "name");
            l.d(instant, "value");
            add(str, new Date(instant.toEpochMilli()));
            return this;
        }

        public final Builder set(String str, Date date) {
            l.d(str, "name");
            l.d(date, "value");
            set(str, DatesKt.toHttpDateString(date));
            return this;
        }

        public final Builder add(String str, Date date) {
            l.d(str, "name");
            l.d(date, "value");
            add(str, DatesKt.toHttpDateString(date));
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkName(String str) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("name is empty".toString());
            }
            int length = str.length();
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6 + 1;
                char cCharAt = str.charAt(i6);
                if (!('!' <= cCharAt && cCharAt < 127)) {
                    throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i6), str).toString());
                }
                i6 = i7;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void checkValue(String str, String str2) {
            boolean z5;
            int length = str.length();
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6 + 1;
                char cCharAt = str.charAt(i6);
                if (cCharAt == '\t') {
                    z5 = true;
                } else {
                    if (!(' ' <= cCharAt && cCharAt < 127)) {
                        z5 = false;
                    }
                }
                if (!z5) {
                    throw new IllegalArgumentException(l.i(Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i6), str2), Util.isSensitiveHeader(str2) ? HttpUrl.FRAGMENT_ENCODE_SET : l.i(": ", str)).toString());
                }
                i6 = i7;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String get(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iB = c.b(length, 0, -2);
            if (iB > length) {
                return null;
            }
            while (true) {
                int i6 = length - 2;
                if (w.l(str, strArr[length], true)) {
                    return strArr[length + 1];
                }
                if (length == iB) {
                    return null;
                }
                length = i6;
            }
        }

        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m74deprecated_of(Map<String, String> map) {
            l.d(map, "headers");
            return of(map);
        }

        public final Headers of(Map<String, String> map) {
            l.d(map, "<this>");
            String[] strArr = new String[map.size() * 2];
            int i6 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String string = x.v0(key).toString();
                String string2 = x.v0(value).toString();
                checkName(string);
                checkValue(string2, string);
                strArr[i6] = string;
                strArr[i6 + 1] = string2;
                i6 += 2;
            }
            return new Headers(strArr, null);
        }

        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m75deprecated_of(String... strArr) {
            l.d(strArr, "namesAndValues");
            return of((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final Headers of(String... strArr) {
            l.d(strArr, "namesAndValues");
            int i6 = 0;
            if (!(strArr.length % 2 == 0)) {
                throw new IllegalArgumentException("Expected alternating header names and values".toString());
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i7 = 0;
            while (i7 < length) {
                int i8 = i7 + 1;
                String str = strArr2[i7];
                if (!(str != null)) {
                    throw new IllegalArgumentException("Headers cannot be null".toString());
                }
                strArr2[i7] = x.v0(str).toString();
                i7 = i8;
            }
            int iB = c.b(0, strArr2.length - 1, 2);
            if (iB >= 0) {
                while (true) {
                    int i9 = i6 + 2;
                    String str2 = strArr2[i6];
                    String str3 = strArr2[i6 + 1];
                    checkName(str2);
                    checkValue(str3, str2);
                    if (i6 == iB) {
                        break;
                    }
                    i6 = i9;
                }
            }
            return new Headers(strArr2, null);
        }
    }

    private Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    public static final Headers of(Map<String, String> map) {
        return Companion.of(map);
    }

    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m73deprecated_size() {
        return size();
    }

    public final long byteCount() {
        String[] strArr = this.namesAndValues;
        long length = strArr.length * 2;
        int length2 = strArr.length;
        for (int i6 = 0; i6 < length2; i6++) {
            length += (long) this.namesAndValues[i6].length();
        }
        return length;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Headers) && Arrays.equals(this.namesAndValues, ((Headers) obj).namesAndValues);
    }

    public final String get(String str) {
        l.d(str, "name");
        return Companion.get(this.namesAndValues, str);
    }

    public final Date getDate(String str) {
        l.d(str, "name");
        String str2 = get(str);
        if (str2 == null) {
            return null;
        }
        return DatesKt.toHttpDateOrNull(str2);
    }

    @IgnoreJRERequirement
    public final Instant getInstant(String str) {
        l.d(str, "name");
        Date date = getDate(str);
        if (date == null) {
            return null;
        }
        return DateRetargetClass.toInstant(date);
    }

    public int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @Override // java.lang.Iterable
    public Iterator<j> iterator() {
        int size = size();
        j[] jVarArr = new j[size];
        for (int i6 = 0; i6 < size; i6++) {
            jVarArr[i6] = n.a(name(i6), value(i6));
        }
        return kotlin.jvm.internal.b.a(jVarArr);
    }

    public final String name(int i6) {
        return this.namesAndValues[i6 * 2];
    }

    public final Set<String> names() {
        TreeSet treeSet = new TreeSet(w.m(u.f11531a));
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            treeSet.add(name(i6));
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        l.c(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        s.t(builder.getNamesAndValues$okhttp(), this.namesAndValues);
        return builder;
    }

    public final int size() {
        return this.namesAndValues.length / 2;
    }

    public final Map<String, List<String>> toMultimap() {
        TreeMap treeMap = new TreeMap(w.m(u.f11531a));
        int size = size();
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            String strName = name(i6);
            Locale locale = Locale.US;
            l.c(locale, "US");
            String lowerCase = strName.toLowerCase(locale);
            l.c(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(value(i6));
            i6 = i7;
        }
        return treeMap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            String strName = name(i6);
            String strValue = value(i6);
            sb.append(strName);
            sb.append(": ");
            if (Util.isSensitiveHeader(strName)) {
                strValue = "██";
            }
            sb.append(strValue);
            sb.append("\n");
            i6 = i7;
        }
        String string = sb.toString();
        l.c(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String value(int i6) {
        return this.namesAndValues[(i6 * 2) + 1];
    }

    public final List<String> values(String str) {
        l.d(str, "name");
        int size = size();
        ArrayList arrayList = null;
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            if (w.l(str, name(i6), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i6));
            }
            i6 = i7;
        }
        if (arrayList == null) {
            return kotlin.collections.n.f();
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        l.c(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    public /* synthetic */ Headers(String[] strArr, g gVar) {
        this(strArr);
    }

    public static final Headers of(String... strArr) {
        return Companion.of(strArr);
    }
}
