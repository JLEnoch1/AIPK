package com.bytedance.pangle.activity;

import android.app.Activity;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class j implements View.OnClickListener {
    private final int cw;
    private final Activity j;
    private Method r;
    private final String xt;

    public j(@NonNull Activity activity, int i, @NonNull String str) {
        this.j = activity;
        this.xt = str;
        this.cw = i;
    }

    @NonNull
    private void j(@Nullable Activity activity, @NonNull String str) {
        try {
            Method method = activity.getClass().getMethod(this.xt, View.class);
            if (method != null) {
                this.r = method;
                return;
            }
        } catch (NoSuchMethodException unused) {
        }
        throw new IllegalStateException("Could not find method " + this.xt + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.cw);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View view) {
        if (this.r == null) {
            j(this.j, this.xt);
        }
        try {
            this.r.invoke(this.j, view);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException("Could not execute method for android:onClick", e2);
        }
    }
}
