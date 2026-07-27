package com.bytedance.adsdk.ugeno.viewpager;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xt {
    private final DataSetObservable j = new DataSetObservable();
    private DataSetObserver xt;

    public void cw() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.xt;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.j.notifyChanged();
    }

    public float j(int i) {
        return 1.0f;
    }

    public abstract int j();

    public int j(Object obj) {
        return -1;
    }

    public Object j(ViewGroup viewGroup, int i) {
        return j((View) viewGroup, i);
    }

    public abstract boolean j(View view, Object obj);

    public Parcelable xt() {
        return null;
    }

    public void j(ViewGroup viewGroup, int i, Object obj) {
        j((View) viewGroup, i, obj);
    }

    @Deprecated
    public Object j(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void j(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    void j(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.xt = dataSetObserver;
        }
    }
}
