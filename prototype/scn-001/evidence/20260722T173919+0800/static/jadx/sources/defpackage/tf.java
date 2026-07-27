package defpackage;

import android.content.Context;
import io.sentry.SentryLevel;
import io.sentry.android.core.p;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Properties;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class tf implements df1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mf1 f26482b;

    public tf(Context context, mf1 mf1Var) {
        this.f26481a = p.h(context);
        this.f26482b = mf1Var;
    }

    @Override // defpackage.df1
    public List<Properties> a() {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f26481a.getAssets().open(i90.f22132a));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                List<Properties> listSingletonList = Collections.singletonList(properties);
                bufferedInputStream.close();
                return listSingletonList;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            this.f26482b.a(SentryLevel.INFO, e, "%s file was not found.", i90.f22132a);
            return null;
        } catch (IOException e2) {
            this.f26482b.b(SentryLevel.ERROR, "Error getting Proguard UUIDs.", e2);
            return null;
        } catch (RuntimeException e3) {
            this.f26482b.a(SentryLevel.ERROR, e3, "%s file is malformed.", i90.f22132a);
            return null;
        }
    }
}
