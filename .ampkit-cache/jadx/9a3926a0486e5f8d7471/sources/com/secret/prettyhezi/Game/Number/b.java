package com.secret.prettyhezi.Game.Number;

import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Game.Number.k;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class b extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f6390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f6391c;

    public b(Yclh4J3zF yclh4J3zF, String str) {
        super(yclh4J3zF);
        setOrientation(1);
        setGravity(17);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = g4.h.r(6.0f);
        addView(linearLayout, layoutParams);
        TextView textViewB = g4.d.b(yclh4J3zF, 18.0f, -1, str);
        textViewB.setTextColor(g4.h.p(-1, -65536, -65536));
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(g4.d.b(yclh4J3zF, 14.0f, -1, " "), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB2 = g4.d.b(yclh4J3zF, 14.0f, -1, "1.82");
        this.f6390b = textViewB2;
        linearLayout.addView(textViewB2);
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setGravity(17);
        addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB3 = g4.d.b(yclh4J3zF, 14.0f, Color.parseColor("#ffff00"), "0");
        this.f6391c = textViewB3;
        linearLayout2.addView(textViewB3, new LinearLayout.LayoutParams(-2, -2));
    }

    public static boolean a(b[] bVarArr, k.c cVar, int i6) {
        if (bVarArr[0].isSelected()) {
            cVar.integral_1 = i6;
        } else if (bVarArr[1].isSelected()) {
            cVar.integral_2 = i6;
        } else if (bVarArr[2].isSelected()) {
            cVar.integral_3 = i6;
        } else if (bVarArr[3].isSelected()) {
            cVar.integral_4 = i6;
        } else if (bVarArr[4].isSelected()) {
            cVar.integral_5 = i6;
        } else if (bVarArr[5].isSelected()) {
            cVar.integral_6 = i6;
        } else if (bVarArr[6].isSelected()) {
            cVar.integral_7 = i6;
        } else {
            if (!bVarArr[7].isSelected()) {
                return false;
            }
            cVar.integral_8 = i6;
        }
        return true;
    }

    public static void c(b[] bVarArr, k.g.a aVar) {
        bVarArr[0].b(aVar.integral1Sum);
        bVarArr[1].b(aVar.integral2Sum);
        bVarArr[2].b(aVar.integral3Sum);
        bVarArr[3].b(aVar.integral4Sum);
        bVarArr[4].b(aVar.integral5Sum);
        bVarArr[5].b(aVar.integral6Sum);
        bVarArr[6].b(aVar.integral7Sum);
        bVarArr[7].b(aVar.integral8Sum);
    }

    public void b(int i6) {
        this.f6391c.setText(i6 + HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public void d(double d6) {
        this.f6390b.setText(g4.h.B(d6));
    }
}
