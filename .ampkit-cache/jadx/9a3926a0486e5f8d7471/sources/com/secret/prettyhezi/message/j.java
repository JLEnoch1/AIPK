package com.secret.prettyhezi.message;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.PullToRefresh.f;
import com.secret.prettyhezi.message.g;
import com.secret.prettyhezi.t;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j extends com.secret.prettyhezi.controls.PullToRefresh.g {
    ListView A;
    int B;
    int C;
    int D;
    boolean E;
    public ArrayList F;
    com.secret.prettyhezi.controls.PullToRefresh.b G;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    LN8s2nY f8778x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    long f8779y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    e f8780z;

    class a extends f.h {
        a() {
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.f.h
        public void a(com.secret.prettyhezi.controls.PullToRefresh.f fVar) {
            j.this.getNextPage();
        }
    }

    class b extends t.g {
        b(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            super.f(str);
            j.this.E = false;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            g gVar = (g) com.secret.prettyhezi.f.d(str, g.class);
            if (gVar.code == 200) {
                g.a aVar = gVar.data;
                j jVar = j.this;
                int i6 = aVar.pages;
                jVar.C = i6;
                if (jVar.D == i6) {
                    jVar.setPullRefreshEnabled(false);
                }
                j jVar2 = j.this;
                if (jVar2.D == 1 && jVar2.B == 5) {
                    com.secret.prettyhezi.message.c.b();
                }
                j jVar3 = j.this;
                int i7 = jVar3.D + 1;
                jVar3.D = i7;
                jVar3.U(aVar.items, i7 == 2);
            } else {
                f(gVar.err);
            }
            j.this.E = false;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.A.setSelection(r0.F.size() - 1);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f8784a;

        d(int i6) {
            this.f8784a = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.A.setSelection(this.f8784a);
        }
    }

    public class e extends c4.a {
        public e(Context context) {
            super(context);
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public int getCount() {
            return j.this.F.size();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public Object getItem(int i6) {
            return j.this.F.get(i6);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            com.secret.prettyhezi.message.e eVar = (com.secret.prettyhezi.message.e) j.this.F.get(i6);
            j jVar = j.this;
            long jG1 = jVar.B == 3 ? jVar.f8778x.g1() : MainApplication.f() > 0 ? MainApplication.f() : 0L;
            long j6 = eVar.sender;
            boolean z5 = j6 == jG1;
            boolean z6 = (j.this.B == 0 || j6 != 2 || eVar.IsImage()) ? false : true;
            if (view != null && (view instanceof i)) {
                i iVar = (i) view;
                if (iVar.f8770k != eVar) {
                    iVar.b(eVar, z5, false);
                    if (z6) {
                        iVar.a();
                    }
                }
                return view;
            }
            i iVar2 = new i(j.this.f8778x);
            if (j.this.B == 5) {
                iVar2.f8769j = true;
            }
            iVar2.b(eVar, z5, true);
            if (z6) {
                iVar2.a();
            }
            return iVar2;
        }
    }

    public j(LN8s2nY lN8s2nY, long j6, int i6) {
        super(lN8s2nY);
        this.C = 1;
        this.D = 1;
        this.E = false;
        this.F = new ArrayList();
        this.f8778x = lN8s2nY;
        this.B = i6;
        this.f8779y = j6;
        setPullRefreshEnabled(j6 > 0);
        setPullLoadEnabled(false);
        setScrollLoadEnabled(false);
        setOnRefreshListener(new a());
        this.f8780z = new e(getContext());
        ListView listView = (ListView) getRefreshableView();
        this.A = listView;
        listView.setAdapter((ListAdapter) this.f8780z);
        this.A.setDividerHeight(0);
        this.A.setVerticalScrollBarEnabled(true);
        this.A.setScrollBarSize(1);
        this.A.setBackgroundColor(Color.parseColor("#f0f0f0"));
        this.A.setTranscriptMode(2);
        if (j6 > 0) {
            getNextPage();
        }
    }

    public void T(com.secret.prettyhezi.message.e eVar) {
        this.F.add(eVar);
        this.f8780z.notifyDataSetChanged();
        postDelayed(new c(), 50L);
    }

    public void U(com.secret.prettyhezi.message.e[] eVarArr, boolean z5) {
        int size = this.F.size();
        if (this.F.isEmpty()) {
            for (com.secret.prettyhezi.message.e eVar : eVarArr) {
                this.F.add(0, eVar);
            }
        } else {
            long j6 = ((com.secret.prettyhezi.message.e) this.F.get(0)).id;
            int i6 = 0;
            while (i6 < eVarArr.length && eVarArr[i6].id >= j6) {
                i6++;
            }
            while (i6 < eVarArr.length) {
                this.F.add(0, eVarArr[i6]);
                i6++;
            }
        }
        this.f8780z.notifyDataSetChanged();
        int size2 = this.F.size();
        if (!z5) {
            size2 -= size;
        }
        int i7 = size2 - 1;
        int i8 = i7 >= 0 ? i7 : 0;
        this.A.setSelection(i8);
        postDelayed(new d(i8), 1L);
        z();
    }

    public void V() {
        this.D = 1;
        this.F.clear();
        this.f8780z.notifyDataSetChanged();
        getNextPage();
    }

    public void getNextPage() {
        if (this.E || this.D > this.C || this.f8779y <= 0) {
            return;
        }
        this.E = true;
        com.secret.prettyhezi.j.o(v.f7323a + (this.B == 0 ? "notify/message/subscription/json?id=" : "chat/show/json?id=") + this.f8779y + "&page=" + this.D, true, new b(this.f8778x));
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.f
    protected com.secret.prettyhezi.controls.PullToRefresh.e n(Context context, AttributeSet attributeSet) {
        com.secret.prettyhezi.controls.PullToRefresh.b bVar = new com.secret.prettyhezi.controls.PullToRefresh.b(context);
        this.G = bVar;
        return bVar;
    }
}
