package defpackage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zt1 implements bd1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<yt1>> f28775c;
    private volatile Map<String, String> d;

    public static final class a {
        private static final String d;
        private static final Map<String, List<yt1>> e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f28776a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<yt1>> f28777b = e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f28778c = true;

        static {
            String strB = b();
            d = strB;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strB)) {
                map.put("User-Agent", Collections.singletonList(new b(strB)));
            }
            e = Collections.unmodifiableMap(map);
        }

        @VisibleForTesting
        static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        public zt1 a() {
            this.f28776a = true;
            return new zt1(this.f28777b);
        }
    }

    static final class b implements yt1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final String f28779a;

        b(@NonNull String str) {
            this.f28779a = str;
        }

        @Override // defpackage.yt1
        public String a() {
            return this.f28779a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f28779a.equals(((b) obj).f28779a);
            }
            return false;
        }

        public int hashCode() {
            return this.f28779a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f28779a + "'}";
        }
    }

    zt1(Map<String, List<yt1>> map) {
        this.f28775c = Collections.unmodifiableMap(map);
    }

    @NonNull
    private String a(@NonNull List<yt1> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strA = list.get(i).a();
            if (!TextUtils.isEmpty(strA)) {
                sb.append(strA);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    private Map<String, String> b() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<yt1>> entry : this.f28775c.entrySet()) {
            String strA = a(entry.getValue());
            if (!TextUtils.isEmpty(strA)) {
                map.put(entry.getKey(), strA);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof zt1) {
            return this.f28775c.equals(((zt1) obj).f28775c);
        }
        return false;
    }

    @Override // defpackage.bd1
    public Map<String, String> getHeaders() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.d = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.d;
    }

    public int hashCode() {
        return this.f28775c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f28775c + '}';
    }
}
