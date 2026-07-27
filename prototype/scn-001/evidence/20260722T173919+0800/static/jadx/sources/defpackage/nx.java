package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.umeng.analytics.pro.f;

/* JADX INFO: loaded from: classes3.dex */
public final class nx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24676a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final void a(Context context, String str, String str2) {
            pn1.f(context, f.X);
            pn1.f(str, "label");
            Object systemService = context.getSystemService("clipboard");
            pn1.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str, str2));
        }
    }
}
