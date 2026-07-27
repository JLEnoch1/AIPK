package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.text.w;
import kotlin.text.x;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final class CacheControl {
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;
    public static final Companion Companion = new Companion(null);
    public static final CacheControl FORCE_NETWORK = new Builder().noCache().build();
    public static final CacheControl FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();

    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        private final int clampToInt(long j6) {
            if (j6 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j6;
        }

        public final CacheControl build() {
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }

        public final Builder immutable() {
            this.immutable = true;
            return this;
        }

        public final Builder maxAge(int i6, TimeUnit timeUnit) {
            l.d(timeUnit, "timeUnit");
            if (!(i6 >= 0)) {
                throw new IllegalArgumentException(l.i("maxAge < 0: ", Integer.valueOf(i6)).toString());
            }
            this.maxAgeSeconds = clampToInt(timeUnit.toSeconds(i6));
            return this;
        }

        public final Builder maxStale(int i6, TimeUnit timeUnit) {
            l.d(timeUnit, "timeUnit");
            if (!(i6 >= 0)) {
                throw new IllegalArgumentException(l.i("maxStale < 0: ", Integer.valueOf(i6)).toString());
            }
            this.maxStaleSeconds = clampToInt(timeUnit.toSeconds(i6));
            return this;
        }

        public final Builder minFresh(int i6, TimeUnit timeUnit) {
            l.d(timeUnit, "timeUnit");
            if (!(i6 >= 0)) {
                throw new IllegalArgumentException(l.i("minFresh < 0: ", Integer.valueOf(i6)).toString());
            }
            this.minFreshSeconds = clampToInt(timeUnit.toSeconds(i6));
            return this;
        }

        public final Builder noCache() {
            this.noCache = true;
            return this;
        }

        public final Builder noStore() {
            this.noStore = true;
            return this;
        }

        public final Builder noTransform() {
            this.noTransform = true;
            return this;
        }

        public final Builder onlyIfCached() {
            this.onlyIfCached = true;
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private final int indexOfElement(String str, String str2, int i6) {
            int length = str.length();
            while (i6 < length) {
                int i7 = i6 + 1;
                if (x.C(str2, str.charAt(i6), false, 2, null)) {
                    return i6;
                }
                i6 = i7;
            }
            return str.length();
        }

        static /* synthetic */ int indexOfElement$default(Companion companion, String str, String str2, int i6, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                i6 = 0;
            }
            return companion.indexOfElement(str, str2, i6);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final CacheControl parse(Headers headers) {
            int i6;
            int iIndexOfElement;
            String string;
            Headers headers2 = headers;
            l.d(headers2, "headers");
            int size = headers.size();
            boolean z5 = true;
            int i7 = 0;
            boolean z6 = true;
            String str = null;
            boolean z7 = false;
            boolean z8 = false;
            int nonNegativeInt = -1;
            int nonNegativeInt2 = -1;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            int nonNegativeInt3 = -1;
            int nonNegativeInt4 = -1;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            while (i7 < size) {
                int i8 = i7 + 1;
                String strName = headers2.name(i7);
                String strValue = headers2.value(i7);
                if (w.l(strName, "Cache-Control", z5)) {
                    if (str == null) {
                        str = strValue;
                    }
                    i6 = 0;
                    while (i6 < strValue.length()) {
                        int iIndexOfElement2 = indexOfElement(strValue, "=,;", i6);
                        String strSubstring = strValue.substring(i6, iIndexOfElement2);
                        l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        String string2 = x.v0(strSubstring).toString();
                        if (iIndexOfElement2 == strValue.length() || strValue.charAt(iIndexOfElement2) == ',' || strValue.charAt(iIndexOfElement2) == ';') {
                            iIndexOfElement = iIndexOfElement2 + 1;
                            string = null;
                        } else {
                            int iIndexOfNonWhitespace = Util.indexOfNonWhitespace(strValue, iIndexOfElement2 + 1);
                            if (iIndexOfNonWhitespace >= strValue.length() || strValue.charAt(iIndexOfNonWhitespace) != '\"') {
                                iIndexOfElement = indexOfElement(strValue, ",;", iIndexOfNonWhitespace);
                                String strSubstring2 = strValue.substring(iIndexOfNonWhitespace, iIndexOfElement);
                                l.c(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                string = x.v0(strSubstring2).toString();
                            } else {
                                int i9 = iIndexOfNonWhitespace + 1;
                                int iN = x.N(strValue, '\"', i9, false, 4, null);
                                string = strValue.substring(i9, iN);
                                l.c(string, "this as java.lang.String…ing(startIndex, endIndex)");
                                iIndexOfElement = iN + 1;
                            }
                        }
                        if (w.l("no-cache", string2, true)) {
                            i6 = iIndexOfElement;
                            z5 = true;
                            z7 = true;
                        } else if (w.l("no-store", string2, true)) {
                            i6 = iIndexOfElement;
                            z5 = true;
                            z8 = true;
                        } else {
                            if (w.l("max-age", string2, true)) {
                                nonNegativeInt = Util.toNonNegativeInt(string, -1);
                            } else if (w.l("s-maxage", string2, true)) {
                                nonNegativeInt2 = Util.toNonNegativeInt(string, -1);
                            } else if (w.l("private", string2, true)) {
                                i6 = iIndexOfElement;
                                z5 = true;
                                z9 = true;
                            } else if (w.l("public", string2, true)) {
                                i6 = iIndexOfElement;
                                z5 = true;
                                z10 = true;
                            } else if (w.l("must-revalidate", string2, true)) {
                                i6 = iIndexOfElement;
                                z5 = true;
                                z11 = true;
                            } else if (w.l("max-stale", string2, true)) {
                                nonNegativeInt3 = Util.toNonNegativeInt(string, Integer.MAX_VALUE);
                            } else if (w.l("min-fresh", string2, true)) {
                                nonNegativeInt4 = Util.toNonNegativeInt(string, -1);
                            } else if (w.l("only-if-cached", string2, true)) {
                                i6 = iIndexOfElement;
                                z5 = true;
                                z12 = true;
                            } else if (w.l("no-transform", string2, true)) {
                                i6 = iIndexOfElement;
                                z5 = true;
                                z13 = true;
                            } else if (w.l("immutable", string2, true)) {
                                i6 = iIndexOfElement;
                                z5 = true;
                                z14 = true;
                            }
                            i6 = iIndexOfElement;
                            z5 = true;
                        }
                    }
                    headers2 = headers;
                    i7 = i8;
                } else if (!w.l(strName, "Pragma", z5)) {
                    headers2 = headers;
                    i7 = i8;
                }
                z6 = false;
                i6 = 0;
                while (i6 < strValue.length()) {
                }
                headers2 = headers;
                i7 = i8;
            }
            return new CacheControl(z7, z8, nonNegativeInt, nonNegativeInt2, z9, z10, z11, nonNegativeInt3, nonNegativeInt4, z12, z13, z14, !z6 ? null : str, null);
        }
    }

    private CacheControl(boolean z5, boolean z6, int i6, int i7, boolean z7, boolean z8, boolean z9, int i8, int i9, boolean z10, boolean z11, boolean z12, String str) {
        this.noCache = z5;
        this.noStore = z6;
        this.maxAgeSeconds = i6;
        this.sMaxAgeSeconds = i7;
        this.isPrivate = z7;
        this.isPublic = z8;
        this.mustRevalidate = z9;
        this.maxStaleSeconds = i8;
        this.minFreshSeconds = i9;
        this.onlyIfCached = z10;
        this.noTransform = z11;
        this.immutable = z12;
        this.headerValue = str;
    }

    public static final CacheControl parse(Headers headers) {
        return Companion.parse(headers);
    }

    /* JADX INFO: renamed from: -deprecated_immutable, reason: not valid java name */
    public final boolean m37deprecated_immutable() {
        return this.immutable;
    }

    /* JADX INFO: renamed from: -deprecated_maxAgeSeconds, reason: not valid java name */
    public final int m38deprecated_maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    /* JADX INFO: renamed from: -deprecated_maxStaleSeconds, reason: not valid java name */
    public final int m39deprecated_maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    /* JADX INFO: renamed from: -deprecated_minFreshSeconds, reason: not valid java name */
    public final int m40deprecated_minFreshSeconds() {
        return this.minFreshSeconds;
    }

    /* JADX INFO: renamed from: -deprecated_mustRevalidate, reason: not valid java name */
    public final boolean m41deprecated_mustRevalidate() {
        return this.mustRevalidate;
    }

    /* JADX INFO: renamed from: -deprecated_noCache, reason: not valid java name */
    public final boolean m42deprecated_noCache() {
        return this.noCache;
    }

    /* JADX INFO: renamed from: -deprecated_noStore, reason: not valid java name */
    public final boolean m43deprecated_noStore() {
        return this.noStore;
    }

    /* JADX INFO: renamed from: -deprecated_noTransform, reason: not valid java name */
    public final boolean m44deprecated_noTransform() {
        return this.noTransform;
    }

    /* JADX INFO: renamed from: -deprecated_onlyIfCached, reason: not valid java name */
    public final boolean m45deprecated_onlyIfCached() {
        return this.onlyIfCached;
    }

    /* JADX INFO: renamed from: -deprecated_sMaxAgeSeconds, reason: not valid java name */
    public final int m46deprecated_sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public final boolean immutable() {
        return this.immutable;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    public final boolean noCache() {
        return this.noCache;
    }

    public final boolean noStore() {
        return this.noStore;
    }

    public final boolean noTransform() {
        return this.noTransform;
    }

    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public String toString() {
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (noCache()) {
            sb.append("no-cache, ");
        }
        if (noStore()) {
            sb.append("no-store, ");
        }
        if (maxAgeSeconds() != -1) {
            sb.append("max-age=");
            sb.append(maxAgeSeconds());
            sb.append(", ");
        }
        if (sMaxAgeSeconds() != -1) {
            sb.append("s-maxage=");
            sb.append(sMaxAgeSeconds());
            sb.append(", ");
        }
        if (isPrivate()) {
            sb.append("private, ");
        }
        if (isPublic()) {
            sb.append("public, ");
        }
        if (mustRevalidate()) {
            sb.append("must-revalidate, ");
        }
        if (maxStaleSeconds() != -1) {
            sb.append("max-stale=");
            sb.append(maxStaleSeconds());
            sb.append(", ");
        }
        if (minFreshSeconds() != -1) {
            sb.append("min-fresh=");
            sb.append(minFreshSeconds());
            sb.append(", ");
        }
        if (onlyIfCached()) {
            sb.append("only-if-cached, ");
        }
        if (noTransform()) {
            sb.append("no-transform, ");
        }
        if (immutable()) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        l.c(string, "StringBuilder().apply(builderAction).toString()");
        this.headerValue = string;
        return string;
    }

    public /* synthetic */ CacheControl(boolean z5, boolean z6, int i6, int i7, boolean z7, boolean z8, boolean z9, int i8, int i9, boolean z10, boolean z11, boolean z12, String str, g gVar) {
        this(z5, z6, i6, i7, z7, z8, z9, i8, i9, z10, z11, z12, str);
    }
}
