package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.vm2;

/* JADX INFO: loaded from: classes4.dex */
public class RecyclerPreloadView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13152c;
    private int d;
    private int e;
    private vm2 f;

    public RecyclerPreloadView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13150a = false;
        this.f13151b = false;
        this.e = 1;
    }

    public int getFirstVisiblePosition() {
        return this.f13152c;
    }

    public int getLastVisiblePosition() {
        return this.d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 0 || i == 1) {
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                this.f13152c = gridLayoutManager.findFirstVisibleItemPosition();
                this.d = gridLayoutManager.findLastVisibleItemPosition();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // androidx.recyclerview.widget.RecyclerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onScrolled(int i, int i2) {
        boolean z;
        super.onScrolled(i, i2);
        if (this.f == null || !this.f13151b) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null) {
            throw new RuntimeException("LayoutManager is null,Please check it!");
        }
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            throw new RuntimeException("Adapter is null,Please check it!");
        }
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            z = gridLayoutManager.findLastVisibleItemPosition() / gridLayoutManager.getSpanCount() >= (adapter.getItemCount() / gridLayoutManager.getSpanCount()) - this.e;
        }
        if (!z) {
            this.f13150a = false;
            return;
        }
        if (this.f13150a) {
            if (i2 == 0) {
                this.f13150a = false;
            }
        } else {
            this.f.j();
            if (i2 > 0) {
                this.f13150a = true;
            }
        }
    }

    public void setEnabledLoadMore(boolean z) {
        this.f13151b = z;
    }

    public void setOnRecyclerViewPreloadListener(vm2 vm2Var) {
        this.f = vm2Var;
    }

    public void setReachBottomRow(int i) {
        if (i < 1) {
            i = 1;
        }
        this.e = i;
    }
}
