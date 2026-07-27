package com.baidu.mapapi.map.bmsdk.ui;

import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseUI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BmBaseUI f4899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4900b;
    protected onBaseUIListener listener;

    public interface onBaseUIListener {
        void onBaseUIRemove(BaseUI baseUI);

        void onBaseUIUpdate(BaseUI baseUI);
    }

    public BmBaseUI getBmBaseUI() {
        return this.f4899a;
    }

    public String getClickAction() {
        return this.f4900b;
    }

    public void remove() {
        onBaseUIListener onbaseuilistener = this.listener;
        if (onbaseuilistener != null) {
            onbaseuilistener.onBaseUIRemove(this);
        }
    }

    public void setClickAction(String str) {
        this.f4900b = str;
    }

    public void setListener(onBaseUIListener onbaseuilistener) {
        this.listener = onbaseuilistener;
    }
}
