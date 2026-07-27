package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextInputLayout f5570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f5571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    CheckableImageButton f5572c;

    e(TextInputLayout textInputLayout) {
        this.f5570a = textInputLayout;
        this.f5571b = textInputLayout.getContext();
        this.f5572c = textInputLayout.getEndIconView();
    }

    abstract void a();

    boolean b(int i6) {
        return true;
    }

    void c(boolean z5) {
    }

    boolean d() {
        return false;
    }
}
