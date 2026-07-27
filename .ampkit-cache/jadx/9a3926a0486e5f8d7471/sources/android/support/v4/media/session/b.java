package android.support.v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        private static class C0007a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f212a;

            C0007a(IBinder iBinder) {
                this.f212a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f212a;
            }
        }

        public static b o(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new C0007a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }
    }
}
