package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.d;
import defpackage.mz2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RemoteCreator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f10607b;

    public static class RemoteCreatorException extends Exception {
        public RemoteCreatorException(@NonNull String str) {
            super(str);
        }

        public RemoteCreatorException(@NonNull String str, @NonNull Throwable th) {
            super(str, th);
        }
    }

    protected RemoteCreator(@NonNull String str) {
        this.f10606a = str;
    }

    @NonNull
    protected abstract T a(@NonNull IBinder iBinder);

    @NonNull
    protected final T b(@NonNull Context context) throws RemoteCreatorException {
        if (this.f10607b == null) {
            mz2.k(context);
            Context contextC = d.c(context);
            if (contextC == null) {
                throw new RemoteCreatorException("Could not get remote context.");
            }
            try {
                this.f10607b = a((IBinder) contextC.getClassLoader().loadClass(this.f10606a).newInstance());
            } catch (ClassNotFoundException e) {
                throw new RemoteCreatorException("Could not load creator class.", e);
            } catch (IllegalAccessException e2) {
                throw new RemoteCreatorException("Could not access creator.", e2);
            } catch (InstantiationException e3) {
                throw new RemoteCreatorException("Could not instantiate creator.", e3);
            }
        }
        return (T) this.f10607b;
    }
}
