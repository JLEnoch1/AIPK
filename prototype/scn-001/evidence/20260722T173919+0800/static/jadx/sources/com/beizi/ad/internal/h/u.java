package com.beizi.ad.internal.h;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Point;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.beizi.ad.internal.f.c;
import com.beizi.fusion.R;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes2.dex */
public class u {
    public static ImageView a(Context context) {
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.banner_da_close);
        com.beizi.ad.internal.h hVarA = com.beizi.ad.internal.h.a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b(context, 18), b(context, 18), BadgeDrawable.TOP_END);
        layoutParams.setMargins((int) TypedValue.applyDimension(1, 5.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 0.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 0.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 5.0f, hVarA.j()));
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public static AppCompatTextView b(Context context) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setBackgroundDrawable(ContextCompat.getDrawable(context, R.drawable.button_close_background));
        appCompatTextView.setTextColor(ContextCompat.getColorStateList(context, R.color.button_text_selector));
        appCompatTextView.setTextSize(2, 12.0f);
        appCompatTextView.setGravity(17);
        appCompatTextView.setText(R.string.beizi_skip_ad);
        com.beizi.ad.internal.h hVarA = com.beizi.ad.internal.h.a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, BadgeDrawable.TOP_END);
        layoutParams.setMargins((int) TypedValue.applyDimension(1, 5.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 10.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 42.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 10.0f, hVarA.j()));
        appCompatTextView.setLayoutParams(layoutParams);
        return appCompatTextView;
    }

    public static AppCompatTextView a(Context context, int i, int i2, int i3, int i4) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setBackgroundDrawable(ContextCompat.getDrawable(context, R.drawable.button_close_background));
        appCompatTextView.setTextColor(ContextCompat.getColorStateList(context, R.color.button_text_selector));
        appCompatTextView.setTextSize(2, 12.0f);
        appCompatTextView.setGravity(17);
        appCompatTextView.setText(R.string.beizi_skip_ad);
        com.beizi.ad.internal.h hVarA = com.beizi.ad.internal.h.a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, BadgeDrawable.TOP_END);
        layoutParams.setMargins((int) TypedValue.applyDimension(1, i + 5, hVarA.j()), (int) TypedValue.applyDimension(1, i2 + 10, hVarA.j()), (int) TypedValue.applyDimension(1, i3 + 42, hVarA.j()), (int) TypedValue.applyDimension(1, i4 + 10, hVarA.j()));
        appCompatTextView.setLayoutParams(layoutParams);
        return appCompatTextView;
    }

    public static FrameLayout b(Context context, c.a aVar) {
        try {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setVisibility(4);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            if (aVar != null) {
                if (aVar.b() == c.a.f6541a) {
                    ImageView imageView = new ImageView(context);
                    imageView.setLayoutParams(new FrameLayout.LayoutParams(85, 42, 17));
                    imageView.setVisibility(0);
                    i.a(context).a(aVar.a()).a(imageView);
                    frameLayout.addView(imageView);
                } else if (aVar.b() == c.a.f6542b) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                    appCompatTextView.setTextColor(ContextCompat.getColorStateList(context, R.color.button_text_selector));
                    appCompatTextView.setTextSize(2, 12.0f);
                    appCompatTextView.setGravity(17);
                    appCompatTextView.setText(aVar.a());
                    appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, 42, 17));
                    frameLayout.addView(appCompatTextView);
                }
            }
            return frameLayout;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static FrameLayout a(Context context, c.a aVar) {
        try {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setVisibility(4);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            if (aVar != null) {
                if (aVar.b() == c.a.f6541a) {
                    ImageView imageView = new ImageView(context);
                    imageView.setLayoutParams(new FrameLayout.LayoutParams(42, 42, 17));
                    imageView.setVisibility(0);
                    i.a(context).a(aVar.a()).a(imageView);
                    frameLayout.addView(imageView);
                } else if (aVar.b() == c.a.f6542b) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                    appCompatTextView.setTextColor(ContextCompat.getColorStateList(context, R.color.button_text_selector));
                    appCompatTextView.setTextSize(2, 12.0f);
                    appCompatTextView.setGravity(17);
                    appCompatTextView.setText(aVar.a());
                    appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, 42, 17));
                    frameLayout.addView(appCompatTextView);
                }
            }
            return frameLayout;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Context b(View view) {
        if (view == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            boolean z = parent instanceof View;
            ViewParent parent2 = parent;
            if (z) {
                while (parent2.getParent() != null && (parent2.getParent() instanceof View)) {
                    parent2 = parent2.getParent();
                }
                return ((View) parent2).getContext();
            }
        }
        if (view.getContext() instanceof MutableContextWrapper) {
            return ((MutableContextWrapper) view.getContext()).getBaseContext();
        }
        return view.getContext();
    }

    public static int[] b(Activity activity) {
        int[] iArrA = a(activity);
        a(activity, iArrA);
        return iArrA;
    }

    public static int b(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static AppCompatImageView a(Context context, boolean z) {
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        appCompatImageView.setImageResource(z ? R.drawable.voice_off : R.drawable.voice_on);
        com.beizi.ad.internal.h hVarA = com.beizi.ad.internal.h.a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, BadgeDrawable.TOP_START);
        layoutParams.setMargins((int) TypedValue.applyDimension(1, 5.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 15.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 15.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 15.0f, hVarA.j()));
        appCompatImageView.setLayoutParams(layoutParams);
        return appCompatImageView;
    }

    public static int b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static AppCompatTextView a(Context context, int i, int i2, int i3, int i4, int i5) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setBackgroundDrawable(ContextCompat.getDrawable(context, R.drawable.button_count_down_background));
        appCompatTextView.setTextColor(ContextCompat.getColorStateList(context, R.color.button_text_selector));
        appCompatTextView.setTextSize(2, 12.0f);
        com.beizi.ad.internal.h hVarA = com.beizi.ad.internal.h.a();
        appCompatTextView.setGravity(17);
        appCompatTextView.setText(Integer.toString(i));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, hVarA.j()), -2, 53);
        layoutParams.setMargins((int) TypedValue.applyDimension(1, i2 + 5, hVarA.j()), (int) TypedValue.applyDimension(1, i3 + 10, hVarA.j()), (int) TypedValue.applyDimension(1, i4 + 5, hVarA.j()), (int) TypedValue.applyDimension(1, i5 + 10, hVarA.j()));
        appCompatTextView.setLayoutParams(layoutParams);
        appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.h.u.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        return appCompatTextView;
    }

    public static AppCompatTextView a(Context context, int i) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setBackgroundDrawable(ContextCompat.getDrawable(context, R.drawable.button_count_down_interstitial_background));
        appCompatTextView.setTextColor(ContextCompat.getColorStateList(context, R.color.button_text_selector));
        appCompatTextView.setTextSize(2, 12.0f);
        com.beizi.ad.internal.h hVarA = com.beizi.ad.internal.h.a();
        appCompatTextView.setGravity(17);
        appCompatTextView.setText(Integer.toString(i));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, hVarA.j()), -2, 53);
        layoutParams.setMargins((int) TypedValue.applyDimension(1, 0.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 0.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 0.0f, hVarA.j()), (int) TypedValue.applyDimension(1, 0.0f, hVarA.j()));
        appCompatTextView.setLayoutParams(layoutParams);
        appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.h.u.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        return appCompatTextView;
    }

    public static void a(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) view.getParent()).removeView(view);
    }

    public static int[] a(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return new int[]{point.x, point.y};
    }

    public static void a(Activity activity, int[] iArr) {
        float f = activity.getResources().getDisplayMetrics().density;
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = (int) ((iArr[i] / f) + 0.5f);
        }
    }

    public static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
