package com.beizi.ad.internal.download;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.beizi.ad.lance.a.j;
import com.beizi.fusion.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<com.beizi.ad.internal.download.b> f6474b;

    /* JADX INFO: renamed from: com.beizi.ad.internal.download.a$a, reason: collision with other inner class name */
    public class C0129a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f6475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        BeiZiWebView f6476b;

        public C0129a() {
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f6478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f6479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f6480c;

        public b() {
        }
    }

    public a(Context context, List<com.beizi.ad.internal.download.b> list) {
        ArrayList arrayList = new ArrayList();
        this.f6474b = arrayList;
        this.f6473a = context;
        arrayList.clear();
        this.f6474b.addAll(list);
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i, int i2) {
        return this.f6474b.get(i).c();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f6473a).inflate(R.layout.beizi_download_dialog_expand_child_item, (ViewGroup) null);
        C0129a c0129a = new C0129a();
        c0129a.f6475a = (TextView) viewInflate.findViewById(R.id.beizi_addeci_content_tv);
        c0129a.f6476b = (BeiZiWebView) viewInflate.findViewById(R.id.beizi_addeci_content_wb);
        viewInflate.setTag(c0129a);
        if ("text".equals(this.f6474b.get(i).b())) {
            c0129a.f6475a.setVisibility(0);
            c0129a.f6476b.setVisibility(8);
            c0129a.f6475a.setText(this.f6474b.get(i).c());
        } else if ("h5".equals(this.f6474b.get(i).b())) {
            c0129a.f6475a.setVisibility(8);
            c0129a.f6476b.setVisibility(0);
            c0129a.f6476b.loadUrl(this.f6474b.get(i).c(), j.a());
        }
        return viewInflate;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i) {
        return this.f6474b.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f6474b.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(this.f6473a).inflate(R.layout.beizi_download_dialog_expand_parent_item, (ViewGroup) null);
            bVar = new b();
            bVar.f6478a = (TextView) view.findViewById(R.id.beizi_addep_title_tv);
            bVar.f6479b = (ImageView) view.findViewById(R.id.beizi_addep_fold_iv);
            bVar.f6480c = view.findViewById(R.id.beizi_addep_item_divider_view);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        bVar.f6478a.setText(this.f6474b.get(i).a());
        if (z) {
            bVar.f6478a.setTextColor(Color.parseColor("#FF8E15"));
            bVar.f6479b.setBackgroundResource(R.mipmap.beizi_icon_arrow_unfold);
        } else {
            bVar.f6478a.setTextColor(Color.parseColor("#333333"));
            bVar.f6479b.setBackgroundResource(R.mipmap.beizi_icon_arrow_fold);
        }
        if (i == 0) {
            bVar.f6480c.setVisibility(8);
        } else {
            bVar.f6480c.setVisibility(0);
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return false;
    }
}
