package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface wf1 extends IInterface {

    public static abstract class a extends pt5 implements wf1 {
        public a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        @NonNull
        public static wf1 b(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof wf1 ? (wf1) iInterfaceQueryLocalInterface : new nt5(iBinder);
        }
    }
}
