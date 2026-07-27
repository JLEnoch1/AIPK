package defpackage;

import android.view.MotionEvent;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public interface wl0 {
    void a(@Nullable xl0 xl0Var);

    void b();

    @Nullable
    xl0 c();

    void onDetach();

    boolean onTouchEvent(MotionEvent motionEvent);
}
