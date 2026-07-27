package defpackage;

import android.content.Context;
import io.sentry.SentryLevel;
import io.sentry.android.core.p;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.TreeMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class uf extends yb2 {
    private final Context d;

    public uf(Context context, mf1 mf1Var) {
        super(mf1Var);
        this.d = p.h(context);
    }

    @Override // defpackage.yb2
    protected Map<String, String> b() {
        TreeMap treeMap = new TreeMap();
        try {
            InputStream inputStreamOpen = this.d.getAssets().open("sentry-external-modules.txt");
            try {
                Map<String, String> mapC = c(inputStreamOpen);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return mapC;
            } finally {
            }
        } catch (FileNotFoundException unused) {
            this.f28371a.c(SentryLevel.INFO, "%s file was not found.", "sentry-external-modules.txt");
            return treeMap;
        } catch (IOException e) {
            this.f28371a.b(SentryLevel.ERROR, "Error extracting modules.", e);
            return treeMap;
        }
    }
}
