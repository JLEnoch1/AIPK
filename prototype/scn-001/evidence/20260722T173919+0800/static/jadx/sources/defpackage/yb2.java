package defpackage;

import io.sentry.SentryLevel;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.TreeMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public abstract class yb2 implements sf1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Charset f28370c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final mf1 f28371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f28372b = null;

    public yb2(mf1 mf1Var) {
        this.f28371a = mf1Var;
    }

    @Override // defpackage.sf1
    public Map<String, String> a() {
        Map<String, String> map = this.f28372b;
        if (map != null) {
            return map;
        }
        Map<String, String> mapB = b();
        this.f28372b = mapB;
        return mapB;
    }

    protected abstract Map<String, String> b();

    protected Map<String, String> c(InputStream inputStream) {
        TreeMap treeMap = new TreeMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, f28370c));
            try {
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    int iLastIndexOf = line.lastIndexOf(58);
                    treeMap.put(line.substring(0, iLastIndexOf), line.substring(iLastIndexOf + 1));
                }
                this.f28371a.c(SentryLevel.DEBUG, "Extracted %d modules from resources.", Integer.valueOf(treeMap.size()));
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            this.f28371a.b(SentryLevel.ERROR, "Error extracting modules.", e);
        } catch (RuntimeException e2) {
            this.f28371a.a(SentryLevel.ERROR, e2, "%s file is malformed.", "sentry-external-modules.txt");
        }
        return treeMap;
    }
}
