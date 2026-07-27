package a;

import a.a;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f3a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f4b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a.a f5c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i6) {
            return new b[i6];
        }
    }

    /* JADX INFO: renamed from: a.b$b, reason: collision with other inner class name */
    class BinderC0002b extends a.AbstractBinderC0000a {
        BinderC0002b() {
        }

        @Override // a.a
        public void m(int i6, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f4b;
            if (handler != null) {
                handler.post(bVar.new c(i6, bundle));
            } else {
                bVar.e(i6, bundle);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f8b;

        c(int i6, Bundle bundle) {
            this.f7a = i6;
            this.f8b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.e(this.f7a, this.f8b);
        }
    }

    b(Parcel parcel) {
        this.f5c = a.AbstractBinderC0000a.o(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected void e(int i6, Bundle bundle) {
    }

    public void f(int i6, Bundle bundle) {
        if (this.f3a) {
            Handler handler = this.f4b;
            if (handler != null) {
                handler.post(new c(i6, bundle));
                return;
            } else {
                e(i6, bundle);
                return;
            }
        }
        a.a aVar = this.f5c;
        if (aVar != null) {
            try {
                aVar.m(i6, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        synchronized (this) {
            if (this.f5c == null) {
                this.f5c = new BinderC0002b();
            }
            parcel.writeStrongBinder(this.f5c.asBinder());
        }
    }
}
