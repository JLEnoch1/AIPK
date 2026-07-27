package com.google.android.gms.common;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.dynamic.RemoteCreator;

/* JADX INFO: loaded from: classes3.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f10336c;

    @Nullable
    private View.OnClickListener d;

    private final void b(Context context) {
        View view = this.f10336c;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f10336c = com.google.android.gms.common.internal.l.c(context, this.f10334a, this.f10335b);
        } catch (RemoteCreator.RemoteCreatorException unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i = this.f10334a;
            int i2 = this.f10335b;
            zaaa zaaaVar = new zaaa(context, null);
            zaaaVar.a(context.getResources(), i, i2);
            this.f10336c = zaaaVar;
        }
        addView(this.f10336c);
        this.f10336c.setEnabled(isEnabled());
        this.f10336c.setOnClickListener(this);
    }

    public void a(int i, int i2) {
        this.f10334a = i;
        this.f10335b = i2;
        b(getContext());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View view) {
        View.OnClickListener onClickListener = this.d;
        if (onClickListener == null || view != this.f10336c) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i) {
        a(this.f10334a, i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f10336c.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.d = onClickListener;
        View view = this.f10336c;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(@NonNull Scope[] scopeArr) {
        a(this.f10334a, this.f10335b);
    }

    public void setSize(int i) {
        a(i, this.f10335b);
    }
}
