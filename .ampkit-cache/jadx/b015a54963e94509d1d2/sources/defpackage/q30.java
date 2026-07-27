package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q30 {
    public static long a(r30 r30Var) {
        return r30Var.a("exo_len", -1L);
    }

    @Nullable
    public static Uri b(r30 r30Var) {
        String str = r30Var.get("exo_redir", null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }
}
