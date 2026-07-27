package com.bytedance.sdk.openadsdk.core.ugeno.component.xt;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.cw.g;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.xt.j;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m extends com.bytedance.adsdk.ugeno.xt.j<RecyclerView> {
    private up.cw d;
    private RecyclerView.g ll;
    private Map<Integer, g.j> oy;
    private up px;
    private xt qe;
    private r xw;
    private List<cw> yl;

    private static class j extends RecyclerView.tl implements up.j {
        private int j;

        public j(int i) {
            this.j = i;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up.j
        public void J_() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up.j
        public void K_() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up.j
        public View cw() {
            return null;
        }

        @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.tl
        public void j(Rect rect, View view, RecyclerView recyclerView, RecyclerView.kt ktVar) {
            super.j(rect, view, recyclerView, ktVar);
            int i = this.j;
            rect.left = i;
            rect.right = i;
            rect.bottom = i;
            if (recyclerView.m(view) == 0) {
                rect.top = this.j;
            }
        }
    }

    public interface xt {
        void j();

        void j(int i, int i2);

        void j(int i, View view, cw cwVar);

        void j(RecyclerView recyclerView, int i);
    }

    public m(Context context) {
        super(context);
        this.oy = new HashMap();
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(ViewGroup.LayoutParams layoutParams) {
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j
    public j.C0206j tl() {
        return null;
    }

    public void j(r rVar) {
        this.xw = rVar;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        up upVar = new up(this.xt);
        this.px = upVar;
        upVar.j(this.ki);
        this.px.j(this.t);
        this.px.j(this.uq);
        this.px.j(this.xw);
        this.px.j(this.d);
        this.px.j(this.oy);
        this.px.j(this.yl);
        ((RecyclerView) this.up).setLayoutManager(this.ll);
        ((RecyclerView) this.up).setAdapter(this.px);
        ((RecyclerView) this.up).j((RecyclerView.tl) new j((int) tl.j(this.xt, 10.0f)));
        ((RecyclerView) this.up).j((RecyclerView.ws) new com.bytedance.sdk.openadsdk.core.ugeno.component.xt.xt(new com.bytedance.sdk.openadsdk.core.ugeno.component.xt.j()) { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m.1
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.xt
            public void j(int i, int i2) {
                if (m.this.qe != null) {
                    m.this.qe.j(i, i2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.xt
            public void xt(RecyclerView recyclerView, int i) {
                if (m.this.qe != null) {
                    m.this.qe.j(recyclerView, i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.xt
            public void j(int i, View view) {
                if (m.this.qe == null || i < 0 || m.this.yl == null || i >= m.this.yl.size()) {
                    return;
                }
                m.this.qe.j(i, view, (cw) m.this.yl.get(i));
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.xt
            public void j() {
                if (m.this.qe != null) {
                    m.this.qe.j();
                }
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public View j() {
        return new RecyclerView(this.xt);
    }

    public void j(xt xtVar) {
        this.qe = xtVar;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(JSONObject jSONObject) {
        super.j(jSONObject);
    }

    public void j(List<cw> list) {
        this.yl = list;
    }

    public void j(int i, Object obj) {
        up upVar = this.px;
        if (upVar != null) {
            upVar.j(obj);
            this.px.j(i, obj);
        }
    }

    public void j(up.r rVar) {
        this.px.j(rVar);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        if (cwVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.xt.j) this).j.add(cwVar);
        if (cwVar.la() != null) {
            this.oy.put(Integer.valueOf(cwVar.la().hashCode()), cwVar.l());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        if (str.equals("layoutType") && !TextUtils.equals("grid", str2)) {
            this.ll = new com.bytedance.sdk.component.widget.recycler.up(this.xt);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void xt(List<cw> list) {
        if (this.px == null || list == null || list.isEmpty()) {
            return;
        }
        if (this.yl == null) {
            this.yl = new ArrayList();
        }
        int size = this.yl.size();
        this.yl.addAll(list);
        this.px.j(list);
        this.px.j(size, this.yl.size());
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, ViewGroup.LayoutParams layoutParams) {
        ((com.bytedance.adsdk.ugeno.xt.j) this).j.add(cwVar);
        this.oy.put(Integer.valueOf(cwVar.la().hashCode()), cwVar.l());
    }
}
