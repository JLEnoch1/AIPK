package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static SoftReference<Toast> j;

    private static Toast j(Context context) {
        if (context != null) {
            SoftReference<Toast> softReference = new SoftReference<>(Toast.makeText(context.getApplicationContext(), "", 0));
            j = softReference;
            return softReference.get();
        }
        SoftReference<Toast> softReference2 = j;
        if (softReference2 != null) {
            return softReference2.get();
        }
        return null;
    }

    public static void xt(Context context, String str, int i, int i2, int i3, int i4) {
        Toast toastJ = j(context);
        if (toastJ == null) {
            vl.j("TToast", "toast msg: ".concat(String.valueOf(str)));
            return;
        }
        toastJ.setDuration(i);
        toastJ.setGravity(i2, i3, i4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(j(context, 10.0f));
        gradientDrawable.setColor(Color.parseColor("#CC161823"));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(j(context, 20.0f), j(context, 12.0f), j(context, 20.0f), j(context, 12.0f));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(str);
        textView.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        toastJ.setView(linearLayout);
        toastJ.show();
    }

    public static Toast j(Context context, String str, int i, int i2, int i3, int i4) {
        Toast toast = new Toast(context);
        toast.setDuration(i);
        toast.setGravity(i2, i3, i4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(j(context, 10.0f));
        gradientDrawable.setColor(Color.parseColor("#CC161823"));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(j(context, 20.0f), j(context, 12.0f), j(context, 20.0f), j(context, 12.0f));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(str);
        textView.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        toast.setView(linearLayout);
        return toast;
    }

    public static void j(Context context, String str, int i) {
        xt(context, str, i, 80, 0, j(context, 40.0f));
    }

    private static int j(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
