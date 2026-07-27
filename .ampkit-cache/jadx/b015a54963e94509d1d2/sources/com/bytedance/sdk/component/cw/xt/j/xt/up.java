package com.bytedance.sdk.component.cw.xt.j.xt;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class up extends RuntimeException {
    private static final Method j;
    private IOException xt;

    static {
        Method declaredMethod;
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            declaredMethod = null;
        }
        j = declaredMethod;
    }

    public up(IOException iOException) {
        super(iOException);
        this.xt = iOException;
    }

    public IOException j() {
        return this.xt;
    }

    public void j(IOException iOException) {
        j(iOException, this.xt);
        this.xt = iOException;
    }

    private void j(IOException iOException, IOException iOException2) {
        Method method = j;
        if (method != null) {
            try {
                method.invoke(iOException, iOException2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }
}
