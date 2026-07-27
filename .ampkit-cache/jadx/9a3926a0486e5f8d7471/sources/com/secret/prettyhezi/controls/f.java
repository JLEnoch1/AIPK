package com.secret.prettyhezi.controls;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Yclh4J3zF f8439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f8440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f8441c = HttpUrl.FRAGMENT_ENCODE_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SpannableStringBuilder f8442d;

    public f() {
    }

    public f a(String str, int i6, float f6) {
        int length = this.f8441c.length();
        int length2 = str.length() + length;
        this.f8441c += str;
        if (length == 0) {
            this.f8442d = new SpannableStringBuilder(str);
        } else {
            this.f8442d.insert(length, (CharSequence) str);
        }
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(g4.h.r(f6));
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i6);
        this.f8442d.setSpan(absoluteSizeSpan, length, length2, 17);
        this.f8442d.setSpan(foregroundColorSpan, length, length2, 17);
        return this;
    }

    public void b() {
        this.f8440b.setText(this.f8442d);
    }

    public f(Yclh4J3zF yclh4J3zF) {
        this.f8439a = yclh4J3zF;
        this.f8440b = new TextView(yclh4J3zF);
    }
}
