package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class hu1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final xa1 f21994b = new xa1("LibraryVersion", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final hu1 f21995c = new hu1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f21996a = new ConcurrentHashMap();

    @VisibleForTesting
    protected hu1() {
    }

    @NonNull
    public static hu1 a() {
        return f21995c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    @NonNull
    @Deprecated
    public String b(@NonNull String str) throws Throwable {
        ?? r4;
        InputStream resourceAsStream;
        mz2.f(str, "Please provide a valid libraryName");
        if (this.f21996a.containsKey(str)) {
            return (String) this.f21996a.get(str);
        }
        Properties properties = new Properties();
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        InputStream inputStream = null;
        try {
            try {
                resourceAsStream = hu1.class.getResourceAsStream(String.format("/%s.properties", str));
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
            r4 = 0;
        }
        try {
            if (resourceAsStream != null) {
                properties.load(resourceAsStream);
                String property = properties.getProperty("version", null);
                f21994b.e("LibraryVersion", str + " version is " + property);
                r3 = property;
            } else {
                f21994b.f("LibraryVersion", "Failed to get app version for libraryName: " + str);
            }
        } catch (IOException e2) {
            e = e2;
            r4 = r3;
            inputStream = resourceAsStream;
            f21994b.d("LibraryVersion", "Failed to get app version for libraryName: " + str, e);
            ?? r7 = r4;
            resourceAsStream = inputStream;
            r3 = r7;
        } catch (Throwable th2) {
            th = th2;
            r3 = resourceAsStream;
            if (r3 != 0) {
                vf1.a(r3);
            }
            throw th;
        }
        if (resourceAsStream != null) {
            vf1.a(resourceAsStream);
        }
        if (r3 == 0) {
            f21994b.b("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            r3 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        this.f21996a.put(str, r3);
        return r3;
    }
}
