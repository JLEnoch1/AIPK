package com.ss.android.downloadlib.addownload.compliance;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.bytedance.gromore.R;
import defpackage.pl5;
import defpackage.wy4;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AppDetailInfoActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f17739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f17740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f17741c;
    private ListView d;
    private long e;
    private long f;
    private List<Pair<String, String>> g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_detail_click_close", AppDetailInfoActivity.this.f);
            AppDetailInfoActivity.this.finish();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_detail_click_download", AppDetailInfoActivity.this.f);
            com.ss.android.downloadlib.addownload.compliance.c.a().i(AppDetailInfoActivity.this.f);
            wy4.u(AppDetailInfoActivity.this);
            wy4.u(com.ss.android.downloadlib.addownload.compliance.c.a().h());
        }
    }

    private class c extends BaseAdapter {
        private c() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return AppDetailInfoActivity.this.g.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return AppDetailInfoActivity.this.g.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            d dVar;
            if (view == null) {
                view = View.inflate(AppDetailInfoActivity.this, R.layout.ttdownloader_item_permission, null);
                dVar = new d(null);
                dVar.f17745a = (TextView) view.findViewById(R.id.tv_permission_title);
                dVar.f17746b = (TextView) view.findViewById(R.id.tv_permission_description);
                dVar.f17747c = view.findViewById(R.id.dash_line);
                view.setTag(dVar);
            } else {
                dVar = (d) view.getTag();
            }
            dVar.f17745a.setText((CharSequence) ((Pair) AppDetailInfoActivity.this.g.get(i)).first);
            dVar.f17746b.setText((CharSequence) ((Pair) AppDetailInfoActivity.this.g.get(i)).second);
            if (i == getCount() - 1) {
                dVar.f17747c.setVisibility(8);
            }
            return view;
        }

        /* synthetic */ c(AppDetailInfoActivity appDetailInfoActivity, a aVar) {
            this();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f17745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f17746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public View f17747c;

        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    public static void b(Activity activity, long j) {
        Intent intent = new Intent(activity, (Class<?>) AppDetailInfoActivity.class);
        intent.putExtra("app_info_id", j);
        activity.startActivity(intent);
    }

    private boolean c() {
        this.e = getIntent().getLongExtra("app_info_id", 0L);
        pl5 pl5VarJ = cw.j().j(this.e);
        if (pl5VarJ == null) {
            return false;
        }
        this.f = pl5VarJ.f25278b;
        this.g = pl5VarJ.h;
        return true;
    }

    private void e() {
        this.f17739a = (ImageView) findViewById(R.id.iv_detail_back);
        this.f17740b = (TextView) findViewById(R.id.tv_empty);
        this.d = (ListView) findViewById(R.id.permission_list);
        this.f17741c = (LinearLayout) findViewById(R.id.ll_download);
        if (this.g.isEmpty()) {
            this.d.setVisibility(8);
            this.f17740b.setVisibility(0);
        } else {
            this.d.setAdapter((ListAdapter) new c(this, null));
        }
        this.f17739a.setOnClickListener(new a());
        this.f17741c.setOnClickListener(new b());
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_detail_click_close", this.f);
        super.onBackPressed();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.ttdownloader_activity_app_detail_info);
        if (c()) {
            e();
        } else {
            wy4.u(this);
        }
    }
}
