package com.bytedance.adsdk.lottie.j;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.lottie.up.tl;

/* JADX INFO: loaded from: classes2.dex */
public class j extends Paint {
    public j() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            super.setAlpha(tl.j(i, 0, 255));
        } else {
            setColor((tl.j(i, 0, 255) << 24) | (getColor() & ViewCompat.MEASURED_SIZE_MASK));
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }

    public j(int i) {
        super(i);
    }

    public j(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public j(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
