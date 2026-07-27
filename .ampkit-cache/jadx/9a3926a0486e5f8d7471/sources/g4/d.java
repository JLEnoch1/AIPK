package g4;

import android.content.Context;
import android.graphics.Color;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a[] f10702a = new a[100];

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f10703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f10705c;
    }

    static {
        int i6 = 0;
        while (true) {
            a[] aVarArr = f10702a;
            if (i6 >= aVarArr.length) {
                a aVar = aVarArr[0];
                aVar.f10703a = 18.0f;
                aVar.f10704b = -1;
                a aVar2 = aVarArr[1];
                aVar2.f10703a = 18.0f;
                aVar2.f10704b = -1;
                a aVar3 = aVarArr[2];
                aVar3.f10703a = 16.0f;
                aVar3.f10704b = -1;
                a aVar4 = aVarArr[3];
                aVar4.f10703a = 16.0f;
                aVar4.f10704b = Color.parseColor("#999999");
                a aVar5 = f10702a[4];
                aVar5.f10703a = 16.0f;
                aVar5.f10704b = Color.parseColor("#333333");
                a aVar6 = f10702a[5];
                aVar6.f10703a = 12.0f;
                aVar6.f10704b = Color.parseColor("#999999");
                f10702a[5].f10705c = 1.3333334f;
                return;
            }
            aVarArr[i6] = new a();
            a aVar7 = f10702a[i6];
            aVar7.f10704b = -65536;
            aVar7.f10703a = 20.0f;
            i6++;
        }
    }

    public static TextView a(Context context, float f6, int i6) {
        TextView textView = new TextView(context);
        textView.setTextSize(f6);
        textView.setTextColor(i6);
        return textView;
    }

    public static TextView b(Context context, float f6, int i6, String str) {
        TextView textView = new TextView(context);
        textView.setTextSize(f6);
        textView.setTextColor(i6);
        textView.setText(str);
        return textView;
    }

    public static TextView c(Context context, int i6, int i7, String str, int i8) {
        TextView textView = new TextView(context);
        textView.setTextSize(i6);
        textView.setTextColor(i7);
        textView.setText(str);
        textView.setGravity(i8);
        textView.setPadding(0, 0, 0, 0);
        return textView;
    }

    public static void d(TextView textView, float f6, int i6) {
        textView.setTextSize(f6);
        textView.setTextColor(i6);
    }
}
