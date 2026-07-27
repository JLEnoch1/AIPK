package defpackage;

import android.app.Activity;

/* JADX INFO: loaded from: classes3.dex */
public final class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f20013a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final boolean a(Activity activity) {
            return (activity == null || activity.isFinishing() || !(activity.isDestroyed() ^ true)) ? false : true;
        }
    }
}
