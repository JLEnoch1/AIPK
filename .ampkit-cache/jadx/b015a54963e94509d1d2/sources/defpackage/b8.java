package defpackage;

import android.os.Looper;
import java.util.List;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: loaded from: classes5.dex */
public final class b8 implements t02 {
    @Override // defpackage.t02
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // defpackage.t02
    public s02 b(List<? extends t02> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new HandlerContext(oc1.a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // defpackage.t02
    public int c() {
        return 1073741823;
    }
}
