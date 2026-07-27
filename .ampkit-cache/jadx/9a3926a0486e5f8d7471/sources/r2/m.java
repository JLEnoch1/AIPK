package r2;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class m {
    public static long a(n nVar) {
        return nVar.b("exo_len", -1L);
    }

    public static Uri b(n nVar) {
        String strA = nVar.a("exo_redir", null);
        if (strA == null) {
            return null;
        }
        return Uri.parse(strA);
    }
}
