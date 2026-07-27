package defpackage;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.haoge.easyandroid.easy.EasyPermissions;

/* JADX INFO: loaded from: classes3.dex */
public class wr2 {

    public interface a {
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k34 b(a aVar, Boolean bool) {
        if (aVar != null) {
            aVar.a(bool.booleanValue());
        }
        return k34.f23233a;
    }

    public static void c(@NonNull Activity activity, final a aVar, @NonNull String... strArr) {
        EasyPermissions.h(strArr).g(new e31() { // from class: vr2
            @Override // defpackage.e31
            public final Object invoke(Object obj) {
                return wr2.b(aVar, (Boolean) obj);
            }
        }).i(activity);
    }
}
