package com.beizi.fusion.widget.dialog.dislike;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.beizi.fusion.R;
import com.beizi.fusion.tool.am;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a extends Dialog {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static h f7548b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<b> f7549a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7550c;
    private int d;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.dialog.dislike.a$a, reason: collision with other inner class name */
    public static class C0163a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RecyclerView f7551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f7552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f7553c;
        private c d;

        public C0163a(Context context) {
            this.f7553c = new a(context, R.style.beizi_custom_dialog);
            View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.beizi_dislike_dialog, (ViewGroup) null, false);
            this.f7552b = viewInflate;
            this.f7553c.addContentView(viewInflate, new ViewGroup.LayoutParams(-1, -2));
            this.f7551a = (RecyclerView) this.f7552b.findViewById(R.id.beizi_dislike_reasons_list_recycleview);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(1);
            this.f7551a.setLayoutManager(linearLayoutManager);
            a.f7548b.a(new e() { // from class: com.beizi.fusion.widget.dialog.dislike.a.a.1
                @Override // com.beizi.fusion.widget.dialog.dislike.a.e
                public void a(View view, int i) {
                    if (C0163a.this.f7553c != null) {
                        C0163a.this.f7553c.dismiss();
                    }
                    if (C0163a.this.d != null) {
                        C0163a.this.d.a();
                    }
                }
            });
            this.f7551a.setAdapter(a.f7548b);
            WindowManager.LayoutParams attributes = this.f7553c.getWindow().getAttributes();
            Point point = new Point();
            this.f7553c.getWindow().getWindowManager().getDefaultDisplay().getSize(point);
            attributes.width = (int) (((double) point.x) * 0.85d);
            attributes.gravity = 17;
            this.f7553c.getWindow().setAttributes(attributes);
        }

        public C0163a a(c cVar) {
            this.d = cVar;
            return this;
        }

        public a a() {
            this.f7553c.setContentView(this.f7552b);
            this.f7553c.setCancelable(true);
            this.f7553c.setCanceledOnTouchOutside(true);
            return this.f7553c;
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f7556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<d> f7557c;

        b() {
        }

        public List<d> a() {
            return this.f7557c;
        }

        public String b() {
            return this.f7556b;
        }

        public void a(List<d> list) {
            this.f7557c = list;
        }

        public void a(int i) {
            this.f7555a = i;
        }

        public void a(String str) {
            this.f7556b = str;
        }
    }

    public interface c {
        void a();
    }

    class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f7558a;

        d() {
        }

        public String a() {
            return this.f7558a;
        }

        public void a(String str) {
            this.f7558a = str;
        }
    }

    public interface e {
        void a(View view, int i);
    }

    public interface f {
        void a(View view, int i);
    }

    public class g extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<d> f7561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Context f7562c;
        private f d;

        /* JADX INFO: renamed from: com.beizi.fusion.widget.dialog.dislike.a$g$a, reason: collision with other inner class name */
        class C0164a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            TextView f7565a;

            public C0164a(View view) {
                super(view);
                this.f7565a = (TextView) view.findViewById(R.id.beizi_dislike_item_multi_two_recycleview_item);
            }
        }

        public g(Context context, List<d> list) {
            this.f7562c = context;
            this.f7561b = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f7561b.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) final int i) {
            C0164a c0164a = (C0164a) viewHolder;
            c0164a.f7565a.setText(this.f7561b.get(i).a());
            am.a(c0164a.itemView, "#FFFAF6F6", 0, "", 10);
            c0164a.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.widget.dialog.dislike.a.g.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (g.this.d != null) {
                        g.this.d.a(view, i);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C0164a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.beizi_dislike_item_multi_two_recycle_item, viewGroup, false));
        }

        public void a(f fVar) {
            this.d = fVar;
        }
    }

    class h extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f7567a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Context f7569c;
        private List<b> d;

        /* JADX INFO: renamed from: com.beizi.fusion.widget.dialog.dislike.a$h$a, reason: collision with other inner class name */
        public class C0165a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextView f7575b;

            public C0165a(View view) {
                super(view);
                this.f7575b = (TextView) view.findViewById(R.id.beizi_dislike_item_multi_one_title);
            }
        }

        public class b extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextView f7577b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private RecyclerView f7578c;

            public b(View view) {
                super(view);
                this.f7577b = (TextView) view.findViewById(R.id.beizi_dislike_item_multi_two_title);
                this.f7578c = (RecyclerView) view.findViewById(R.id.beizi_dislike_item_multi_two_recycleview);
            }
        }

        public h(Context context, List<b> list) {
            this.f7569c = context;
            this.d = list;
        }

        public void a(e eVar) {
            this.f7567a = eVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return (this.d.get(i).a() == null || this.d.get(i).a().size() <= 0) ? a.this.f7550c : a.this.d;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull final RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder instanceof C0165a) {
                ((C0165a) viewHolder).f7575b.setText(this.d.get(i).b());
            } else {
                b bVar = (b) viewHolder;
                bVar.f7577b.setText(this.d.get(i).b());
                bVar.f7578c.setLayoutManager(new FlowLayoutManager());
                a aVar = a.this;
                g gVar = aVar.new g(aVar.getContext(), this.d.get(i).a());
                bVar.f7578c.setAdapter(gVar);
                gVar.a(new f() { // from class: com.beizi.fusion.widget.dialog.dislike.a.h.1
                    @Override // com.beizi.fusion.widget.dialog.dislike.a.f
                    public void a(View view, int i2) {
                        e eVar = h.this.f7567a;
                        if (eVar != null) {
                            eVar.a(view, i2);
                        }
                    }
                });
                bVar.f7578c.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.beizi.fusion.widget.dialog.dislike.a.h.2
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
                        super.getItemOffsets(rect, view, recyclerView, state);
                        rect.bottom = 30;
                        rect.left = 60;
                    }
                });
            }
            if (this.f7567a != null) {
                viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.widget.dialog.dislike.a.h.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        int layoutPosition = viewHolder.getLayoutPosition();
                        if (a.this.d != h.this.getItemViewType(layoutPosition)) {
                            h.this.f7567a.a(viewHolder.itemView, layoutPosition);
                        }
                    }
                });
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return i == a.this.f7550c ? new C0165a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.beizi_dislike_item_multi_one, viewGroup, false)) : new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.beizi_dislike_item_multi_two, viewGroup, false));
        }
    }

    public a(@NonNull Context context, int i) {
        super(context, i);
        this.f7549a = null;
        this.f7550c = 1;
        this.d = 2;
        List<b> listB = b();
        this.f7549a = listB;
        f7548b = new h(context, listB);
    }

    private List<b> b() {
        ArrayList arrayList = new ArrayList();
        b bVar = new b();
        bVar.a("内容无法正常展示（卡顿、黑白屏）");
        bVar.a(this.f7550c);
        arrayList.add(bVar);
        b bVar2 = new b();
        bVar2.a("不感兴趣");
        bVar2.a(this.f7550c);
        arrayList.add(bVar2);
        b bVar3 = new b();
        bVar3.a("无法关闭");
        bVar3.a(this.f7550c);
        arrayList.add(bVar3);
        ArrayList arrayList2 = new ArrayList();
        d dVar = new d();
        dVar.a("疑似抄袭");
        arrayList2.add(dVar);
        d dVar2 = new d();
        dVar2.a("虚假欺诈");
        arrayList2.add(dVar2);
        d dVar3 = new d();
        dVar3.a("违法违规");
        arrayList2.add(dVar3);
        d dVar4 = new d();
        dVar4.a("低俗色情");
        arrayList2.add(dVar4);
        b bVar4 = new b();
        bVar4.a("举报广告");
        bVar4.a(arrayList2);
        bVar4.a(this.f7550c);
        arrayList.add(bVar4);
        return arrayList;
    }
}
