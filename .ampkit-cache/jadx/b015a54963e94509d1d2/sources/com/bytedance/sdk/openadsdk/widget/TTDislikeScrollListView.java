package com.bytedance.sdk.openadsdk.widget;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.bytedance.sdk.openadsdk.core.dislike.j.xt;
import com.bytedance.sdk.openadsdk.i.cw.xt.m;

/* JADX INFO: loaded from: classes3.dex */
public class TTDislikeScrollListView extends ListView {
    private AdapterView.OnItemClickListener cw;
    private xt j;
    private AdapterView.OnItemClickListener xt;

    public TTDislikeScrollListView(Context context) {
        super(context);
        this.cw = new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.widget.TTDislikeScrollListView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (TTDislikeScrollListView.this.getAdapter() == null || TTDislikeScrollListView.this.getAdapter().getItem(i) == null || !(TTDislikeScrollListView.this.getAdapter().getItem(i) instanceof m)) {
                    throw new IllegalArgumentException("adapter数据异常，必须为FilterWord");
                }
                m mVar = (m) TTDislikeScrollListView.this.getAdapter().getItem(i);
                if (mVar.m()) {
                    return;
                }
                if (TTDislikeScrollListView.this.xt != null) {
                    TTDislikeScrollListView.this.xt.onItemClick(adapterView, view, i, j);
                }
                if (TTDislikeScrollListView.this.j != null) {
                    TTDislikeScrollListView.this.j.j(mVar);
                }
            }
        };
        j();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }

    public void setDislikeController(xt xtVar) {
        this.j = xtVar;
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.xt = onItemClickListener;
    }

    private void j() {
        super.setOnItemClickListener(this.cw);
    }
}
