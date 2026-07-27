package com.bytedance.adsdk.ugeno.m;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.CompoundButton;
import com.bytedance.sdk.component.utils.vl;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static Field j;
    private static boolean xt;

    public static Drawable j(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return compoundButton.getButtonDrawable();
        }
        if (!xt) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                j = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                vl.j("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e);
            }
            xt = true;
        }
        Field field = j;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e2) {
                vl.j("CompoundButtonCompat", "Failed to get button drawable via reflection", e2);
                j = null;
            }
        }
        return null;
    }
}
