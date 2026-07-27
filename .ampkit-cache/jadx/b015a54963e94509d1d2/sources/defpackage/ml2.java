package defpackage;

import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import defpackage.wf1;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public final class ml2<T> extends wf1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f24265a;

    private ml2(Object obj) {
        this.f24265a = obj;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public static <T> T c(@NonNull wf1 wf1Var) {
        if (wf1Var instanceof ml2) {
            return (T) ((ml2) wf1Var).f24265a;
        }
        IBinder iBinderAsBinder = wf1Var.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + declaredFields.length);
        }
        mz2.k(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }

    @NonNull
    public static <T> wf1 e(@NonNull T t) {
        return new ml2(t);
    }
}
