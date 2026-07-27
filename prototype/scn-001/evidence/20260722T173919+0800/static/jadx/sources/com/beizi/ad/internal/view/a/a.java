package com.beizi.ad.internal.view.a;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.beizi.ad.lance.a.m;
import com.beizi.fusion.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class a extends Dialog {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f6883b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<c> f6884a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6885c;

    /* JADX INFO: renamed from: com.beizi.ad.internal.view.a.a$a, reason: collision with other inner class name */
    public static class C0140a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RecyclerView f6886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f6887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f6888c;
        private RelativeLayout d;
        private RelativeLayout e;
        private EditText f;
        private TextView g;
        private Button h;
        private View i;
        private a j;
        private b k;
        private boolean l;

        public C0140a(final Context context) {
            this.j = new a(context, R.style.beizi_ad_custom_dialog);
            View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.beizi_complaint_dialog, (ViewGroup) null, false);
            this.i = viewInflate;
            this.j.addContentView(viewInflate, new ViewGroup.LayoutParams(-1, -2));
            this.f6886a = (RecyclerView) this.i.findViewById(R.id.dislike_reasons_list_recycleview);
            this.f6887b = (ImageView) this.i.findViewById(R.id.complaint_dialog_close_view);
            this.f6888c = (TextView) this.i.findViewById(R.id.complaint_other_suggest_view);
            this.d = (RelativeLayout) this.i.findViewById(R.id.complaint_normal_ui);
            this.e = (RelativeLayout) this.i.findViewById(R.id.complaint_other_suggest_layout);
            this.f = (EditText) this.i.findViewById(R.id.complaint_input_other_edittext);
            this.g = (TextView) this.i.findViewById(R.id.complaint_other_suggest_number_textview);
            this.h = (Button) this.i.findViewById(R.id.complaint_other_suggest_submit);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(1);
            this.f6886a.setLayoutManager(linearLayoutManager);
            a.f6883b.a(new d() { // from class: com.beizi.ad.internal.view.a.a.a.1
                @Override // com.beizi.ad.internal.view.a.a.d
                public void a(View view, int i, String str) {
                    C0140a.this.a(str);
                }
            });
            this.f6886a.setAdapter(a.f6883b);
            this.f6888c.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.a.a.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C0140a.this.l = true;
                    C0140a c0140a = C0140a.this;
                    c0140a.a(context, c0140a.f);
                }
            });
            this.f6887b.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.a.a.a.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C0140a.this.l) {
                        C0140a.this.l = false;
                        C0140a c0140a = C0140a.this;
                        c0140a.a(context, c0140a.f);
                    } else {
                        if (C0140a.this.j != null) {
                            C0140a.this.j.dismiss();
                        }
                        if (C0140a.this.k != null) {
                            C0140a.this.k.a();
                        }
                    }
                }
            });
            this.f.addTextChangedListener(new TextWatcher() { // from class: com.beizi.ad.internal.view.a.a.a.4
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string = charSequence.toString();
                    int length = charSequence.length();
                    if (string.isEmpty()) {
                        C0140a.this.h.setBackground(ContextCompat.getDrawable(context, R.drawable.beizi_complaint_button_disable_shape));
                        C0140a.this.h.setTextColor(context.getResources().getColor(android.R.color.white));
                        C0140a.this.h.setEnabled(false);
                    } else {
                        C0140a.this.h.setBackground(ContextCompat.getDrawable(context, R.drawable.beizi_complaint_button_enable_shape));
                        C0140a.this.h.setTextColor(context.getResources().getColor(android.R.color.black));
                        C0140a.this.h.setEnabled(true);
                    }
                    C0140a.this.g.setText(String.valueOf(length));
                }
            });
            this.h.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.a.a.a.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C0140a.this.a(C0140a.this.f.getText().toString());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str) {
            b bVar;
            if (!TextUtils.isEmpty(str) && (bVar = this.k) != null) {
                bVar.a(str);
            }
            a aVar = this.j;
            if (aVar != null) {
                aVar.dismiss();
            }
            m.b("BeiZisAd", str + " 被点击了");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Context context, EditText editText) {
            if (this.l) {
                this.d.setVisibility(8);
                this.e.setVisibility(0);
                a(context, true, editText);
            } else {
                this.d.setVisibility(0);
                this.e.setVisibility(8);
                a(context, false, editText);
            }
        }

        private void a(final Context context, boolean z, final EditText editText) {
            if (z) {
                editText.requestFocus();
                new Timer().schedule(new TimerTask() { // from class: com.beizi.ad.internal.view.a.a.a.6
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
                        inputMethodManager.showSoftInput(editText, 2);
                        inputMethodManager.toggleSoftInput(2, 1);
                    }
                }, 100L);
            } else {
                editText.clearFocus();
                ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
        }

        public C0140a a(b bVar) {
            this.k = bVar;
            return this;
        }

        public a a() {
            this.j.setContentView(this.i);
            this.j.setCancelable(true);
            this.j.setCanceledOnTouchOutside(false);
            return this.j;
        }
    }

    public interface b {
        void a();

        void a(String str);
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f6901b;

        c() {
        }

        public void a(int i) {
            this.f6900a = i;
        }

        public String a() {
            return this.f6901b;
        }

        public void a(String str) {
            this.f6901b = str;
        }
    }

    public interface d {
        void a(View view, int i, String str);
    }

    class e extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f6903a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<c> f6905c;

        /* JADX INFO: renamed from: com.beizi.ad.internal.view.a.a$e$a, reason: collision with other inner class name */
        public class C0141a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextView f6910b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private View f6911c;

            public C0141a(View view) {
                super(view);
                this.f6910b = (TextView) view.findViewById(R.id.dislike_item_multi_one_title);
                this.f6911c = view.findViewById(R.id.complaint_reason_item_divider);
            }
        }

        public e(Context context, List<c> list) {
            this.f6905c = list;
        }

        public void a(d dVar) {
            this.f6903a = dVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f6905c.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return a.this.f6885c;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull final RecyclerView.ViewHolder viewHolder, int i) {
            final String strA = this.f6905c.get(i).a();
            if (viewHolder instanceof C0141a) {
                C0141a c0141a = (C0141a) viewHolder;
                c0141a.f6910b.setText(strA);
                if (this.f6905c.size() > 0 && i == this.f6905c.size() - 1) {
                    c0141a.f6911c.setVisibility(8);
                }
            }
            if (this.f6903a != null) {
                viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.a.a.e.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        e.this.f6903a.a(viewHolder.itemView, viewHolder.getLayoutPosition(), strA);
                    }
                });
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C0141a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.beizi_complaint_item_multi_one, viewGroup, false));
        }
    }

    public a(@NonNull Context context, int i) {
        super(context, i);
        this.f6884a = null;
        this.f6885c = 1;
        List<c> listB = b();
        this.f6884a = listB;
        f6883b = new e(context, listB);
    }

    private List<c> b() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"垃圾广告", "感觉有被冒犯或被歧视", "广告涉及欺诈造假", "广告涉及色情暴力", "广告涉及违禁商品/服务", "对广告内容不感兴趣"};
        for (int i = 0; i < 6; i++) {
            String str = strArr[i];
            c cVar = new c();
            cVar.a(str);
            cVar.a(this.f6885c);
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
