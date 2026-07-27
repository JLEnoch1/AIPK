package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class N7hXgY extends QxCkV {
    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        N(linearLayoutD0, t0(R.string.Bulletin));
        W(linearLayoutD0, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(linearLayoutD0);
        Bundle extras = getIntent().getExtras();
        long j6 = extras != null ? extras.getLong("id") : 0L;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(20.0f));
        com.secret.prettyhezi.Server.q qVarGetItem = com.secret.prettyhezi.Server.r.GetItem(j6);
        TextView textViewB = g4.d.b(this, 16.0f, -16777216, qVarGetItem.name);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = g4.h.r(12.0f);
        linearLayoutE.addView(textViewB, layoutParams);
        if (!qVarGetItem.content.contains("<a")) {
            linearLayoutE.addView(g4.d.b(this, 14.0f, Color.parseColor("#333333"), qVarGetItem.content), new LinearLayout.LayoutParams(-1, -2));
            return;
        }
        WebView webView = new WebView(this);
        webView.loadData(qVarGetItem.content, "text/html; charset=UTF-8", null);
        linearLayoutE.addView(webView, new LinearLayout.LayoutParams(-1, -2));
    }
}
