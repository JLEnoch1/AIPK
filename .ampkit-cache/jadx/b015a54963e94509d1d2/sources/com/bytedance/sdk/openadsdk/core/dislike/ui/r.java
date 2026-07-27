package com.bytedance.sdk.openadsdk.core.dislike.ui;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.i.cw.xt.m;
import com.bytedance.sdk.openadsdk.widget.FlowLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class r extends BaseAdapter {
    private j cw;
    private final List<m> j;
    private final Context xt;

    public interface j {
        void j(int i, m mVar);
    }

    private class xt {
        TextView j;
        FlowLayout xt;

        private xt() {
        }
    }

    public r(Context context, List<m> list) {
        this.j = list == null ? new ArrayList(0) : new ArrayList(list);
        this.xt = context != null ? context.getApplicationContext() : context;
    }

    private TextView xt() {
        TextView textView = new TextView(this.xt);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        com.bytedance.sdk.openadsdk.core.dislike.j.r rVarXt = com.bytedance.sdk.openadsdk.core.dislike.j.j.xt();
        marginLayoutParams.setMargins(0, 0, rVarXt.j(this.xt, 8.0f), rVarXt.j(this.xt, 8.0f));
        textView.setLayoutParams(marginLayoutParams);
        int iJ = rVarXt.j(this.xt, 21.0f);
        int iJ2 = rVarXt.j(this.xt, 6.0f);
        textView.setPadding(iJ, iJ2, iJ, iJ2);
        Drawable drawableJ = j(Color.parseColor("#0A161823"));
        ((GradientDrawable) drawableJ).setCornerRadius(rVarXt.j(this.xt, 4.0f));
        textView.setBackground(drawableJ);
        textView.setTextColor(Color.parseColor("#BF161823"));
        textView.setTextSize(14.0f);
        textView.setAlpha(0.75f);
        return textView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<m> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.j.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        View viewXt;
        xt xtVar;
        if (view == null) {
            xtVar = new xt();
            viewXt = com.bytedance.sdk.openadsdk.res.r.xt(this.xt);
            xtVar.j = (TextView) viewXt.findViewById(2047279094);
            xtVar.xt = (FlowLayout) viewXt.findViewById(2047279093);
            viewXt.setTag(xtVar);
        } else {
            viewXt = view;
            xtVar = (xt) view.getTag();
        }
        m mVar = this.j.get(i);
        xtVar.j.setText(mVar.xt());
        if (mVar.m()) {
            xtVar.xt.removeAllViews();
            List<m> listR = mVar.r();
            for (int i2 = 0; i2 < listR.size(); i2++) {
                final m mVar2 = listR.get(i2);
                TextView textViewXt = xt();
                textViewXt.setText(mVar2.xt());
                textViewXt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.dislike.ui.r.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (r.this.cw != null) {
                            r.this.cw.j(i, mVar2);
                        }
                    }
                });
                xtVar.xt.addView(textViewXt);
            }
            xtVar.xt.setVisibility(0);
        } else {
            xtVar.j.setBackground(j());
            xtVar.xt.setVisibility(8);
        }
        return viewXt;
    }

    private StateListDrawable j() {
        Drawable drawableJ = j(Color.parseColor("#FDE6E6E6"));
        Drawable drawableJ2 = j(Color.parseColor("#FDFFFFFF"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableJ);
        stateListDrawable.addState(new int[0], drawableJ2);
        return stateListDrawable;
    }

    private Drawable j(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public void j(j jVar) {
        this.cw = jVar;
    }

    public void j(List<m> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }
}
