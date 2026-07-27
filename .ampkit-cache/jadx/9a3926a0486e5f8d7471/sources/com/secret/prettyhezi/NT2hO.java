package com.secret.prettyhezi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.controls.l;
import com.secret.prettyhezi.d;
import java.util.ArrayList;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class NT2hO extends QxCkV {
    com.secret.prettyhezi.View.f A;
    com.secret.prettyhezi.View.j B;
    TextView C;
    l.f D = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    FrameLayout f6899r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f6900s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    com.secret.prettyhezi.controls.l f6901t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f6902u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.secret.prettyhezi.View.j[] f6903v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    com.secret.prettyhezi.View.k f6904w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    com.secret.prettyhezi.View.j f6905x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    com.secret.prettyhezi.View.j f6906y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    com.secret.prettyhezi.View.k f6907z;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            com.secret.prettyhezi.controls.l lVar;
            boolean z5;
            if (NT2hO.this.C.getText().toString().equals(NT2hO.this.t0(R.string.edit))) {
                NT2hO nT2hO = NT2hO.this;
                nT2hO.C.setText(nT2hO.t0(R.string.cancel));
                lVar = NT2hO.this.f6901t;
                z5 = true;
            } else {
                NT2hO nT2hO2 = NT2hO.this;
                nT2hO2.C.setText(nT2hO2.t0(R.string.edit));
                lVar = NT2hO.this.f6901t;
                z5 = false;
            }
            lVar.g(z5);
        }
    }

    class b implements l.f {
        b() {
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public int a() {
            return NT2hO.this.f6902u;
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public String b(int i6) {
            NT2hO nT2hO;
            int i7;
            switch (i6) {
                case 0:
                    nT2hO = NT2hO.this;
                    i7 = R.string.Boxes;
                    break;
                case 1:
                    nT2hO = NT2hO.this;
                    i7 = R.string.Images;
                    break;
                case 2:
                    nT2hO = NT2hO.this;
                    i7 = R.string.Gallerys;
                    break;
                case 3:
                    nT2hO = NT2hO.this;
                    i7 = R.string.Audios;
                    break;
                case 4:
                    nT2hO = NT2hO.this;
                    i7 = R.string.ShortVideos;
                    break;
                case 5:
                    nT2hO = NT2hO.this;
                    i7 = R.string.Films;
                    break;
                case 6:
                    nT2hO = NT2hO.this;
                    i7 = R.string.Novels;
                    break;
                case 7:
                    nT2hO = NT2hO.this;
                    i7 = R.string.LongVideos;
                    break;
                default:
                    return null;
            }
            return nT2hO.t0(i7);
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public String c(int i6) {
            StringBuilder sb;
            d.a aVar;
            switch (i6) {
                case 0:
                    sb = new StringBuilder();
                    aVar = d.Box;
                    break;
                case 1:
                    sb = new StringBuilder();
                    aVar = d.Photo;
                    break;
                case 2:
                    sb = new StringBuilder();
                    aVar = d.Gallery;
                    break;
                case 3:
                    sb = new StringBuilder();
                    aVar = d.Audio;
                    break;
                case 4:
                    sb = new StringBuilder();
                    aVar = d.Video;
                    break;
                case 5:
                    sb = new StringBuilder();
                    aVar = d.Film;
                    break;
                case 6:
                    sb = new StringBuilder();
                    aVar = d.Book;
                    break;
                case 7:
                    sb = new StringBuilder();
                    aVar = d.Upload;
                    break;
                default:
                    return null;
            }
            sb.append(aVar.items.size());
            sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
            return sb.toString();
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public View d(int i6) {
            if (c(i6).equals("0")) {
                return NT2hO.this.f6901t.r();
            }
            if (i6 == 0) {
                NT2hO nT2hO = NT2hO.this;
                if (nT2hO.A == null) {
                    nT2hO.A = new com.secret.prettyhezi.View.f(NT2hO.this);
                    com.secret.prettyhezi.View.f fVar = NT2hO.this.A;
                    ArrayList<com.secret.prettyhezi.Server.n> arrayList = d.Box.items;
                    fVar.setItems((com.secret.prettyhezi.Server.d[]) arrayList.toArray(new com.secret.prettyhezi.Server.d[arrayList.size()]));
                }
                return NT2hO.this.A;
            }
            if (i6 == 1 || i6 == 2) {
                com.secret.prettyhezi.View.j[] jVarArr = NT2hO.this.f6903v;
                int i7 = i6 - 1;
                if (jVarArr[i7] == null) {
                    if (i6 == 1) {
                        jVarArr[i7] = new com.secret.prettyhezi.View.j(NT2hO.this, 1);
                        com.secret.prettyhezi.View.j jVar = NT2hO.this.f6903v[i7];
                        ArrayList<com.secret.prettyhezi.Server.n> arrayList2 = d.Photo.items;
                        jVar.setItems((com.secret.prettyhezi.Server.h[]) arrayList2.toArray(new com.secret.prettyhezi.Server.h[arrayList2.size()]));
                    } else if (i6 == 2) {
                        jVarArr[i7] = new com.secret.prettyhezi.View.j(NT2hO.this, 6);
                        com.secret.prettyhezi.View.j jVar2 = NT2hO.this.f6903v[i7];
                        ArrayList<com.secret.prettyhezi.Server.n> arrayList3 = d.Gallery.items;
                        jVar2.setItems((com.secret.prettyhezi.Server.h[]) arrayList3.toArray(new com.secret.prettyhezi.Server.h[arrayList3.size()]));
                    }
                }
                return NT2hO.this.f6903v[i7];
            }
            if (i6 == 3) {
                NT2hO nT2hO2 = NT2hO.this;
                if (nT2hO2.f6904w == null) {
                    nT2hO2.f6904w = new com.secret.prettyhezi.View.k(NT2hO.this, 7);
                    com.secret.prettyhezi.View.k kVar = NT2hO.this.f6904w;
                    ArrayList<com.secret.prettyhezi.Server.n> arrayList4 = d.Audio.items;
                    kVar.setItems((com.secret.prettyhezi.Server.h[]) arrayList4.toArray(new com.secret.prettyhezi.Server.h[arrayList4.size()]));
                }
                return NT2hO.this.f6904w;
            }
            if (i6 == 4) {
                NT2hO nT2hO3 = NT2hO.this;
                if (nT2hO3.f6905x == null) {
                    nT2hO3.f6905x = new com.secret.prettyhezi.View.j(NT2hO.this, 2);
                    com.secret.prettyhezi.View.j jVar3 = NT2hO.this.f6905x;
                    ArrayList<com.secret.prettyhezi.Server.n> arrayList5 = d.Video.items;
                    jVar3.setItems((com.secret.prettyhezi.Server.h[]) arrayList5.toArray(new com.secret.prettyhezi.Server.h[arrayList5.size()]));
                }
                return NT2hO.this.f6905x;
            }
            if (i6 == 5) {
                NT2hO nT2hO4 = NT2hO.this;
                if (nT2hO4.f6906y == null) {
                    nT2hO4.f6906y = new com.secret.prettyhezi.View.j(NT2hO.this, 4);
                    com.secret.prettyhezi.View.j jVar4 = NT2hO.this.f6906y;
                    ArrayList<com.secret.prettyhezi.Server.n> arrayList6 = d.Film.items;
                    jVar4.setItems((com.secret.prettyhezi.Server.h[]) arrayList6.toArray(new com.secret.prettyhezi.Server.h[arrayList6.size()]));
                }
                return NT2hO.this.f6906y;
            }
            if (i6 == 6) {
                NT2hO nT2hO5 = NT2hO.this;
                if (nT2hO5.f6907z == null) {
                    nT2hO5.f6907z = new com.secret.prettyhezi.View.k(NT2hO.this, 3);
                    com.secret.prettyhezi.View.k kVar2 = NT2hO.this.f6907z;
                    ArrayList<com.secret.prettyhezi.Server.n> arrayList7 = d.Book.items;
                    kVar2.setItems((com.secret.prettyhezi.Server.h[]) arrayList7.toArray(new com.secret.prettyhezi.Server.h[arrayList7.size()]));
                }
                return NT2hO.this.f6907z;
            }
            if (i6 != 7) {
                return null;
            }
            NT2hO nT2hO6 = NT2hO.this;
            if (nT2hO6.B == null) {
                nT2hO6.B = new com.secret.prettyhezi.View.j(NT2hO.this, 5);
                com.secret.prettyhezi.View.j jVar5 = NT2hO.this.B;
                jVar5.R = 2;
                ArrayList<com.secret.prettyhezi.Server.n> arrayList8 = d.Upload.items;
                jVar5.setItems((com.secret.prettyhezi.Server.h[]) arrayList8.toArray(new com.secret.prettyhezi.Server.h[arrayList8.size()]));
            }
            return NT2hO.this.B;
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public View e() {
            return NT2hO.this.f6900s;
        }
    }

    int T0() {
        if (d.Box.items.size() > 0) {
            return 0;
        }
        if (d.Photo.items.size() > 0) {
            return 1;
        }
        if (d.Gallery.items.size() > 0) {
            return 2;
        }
        if (d.Audio.items.size() > 0) {
            return 3;
        }
        if (d.Video.items.size() > 0) {
            return 4;
        }
        if (d.Film.items.size() > 0) {
            return 5;
        }
        if (d.Book.items.size() > 0) {
            return 6;
        }
        return d.Upload.items.size() > 0 ? 7 : 0;
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6899r = B0(3, 4);
        this.f6900s = c0(t0(R.string.History));
        this.f6902u = g4.h.r(52.0f);
        this.f6903v = new com.secret.prettyhezi.View.j[2];
        com.secret.prettyhezi.controls.l lVar = new com.secret.prettyhezi.controls.l(this, 8, this.D);
        this.f6901t = lVar;
        this.f6899r.addView(lVar, new FrameLayout.LayoutParams(-1, -1));
        this.f6901t.f(T0());
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, t0(R.string.edit));
        this.C = textViewB;
        textViewB.setGravity(17);
        this.C.setBackground(g4.h.d(g4.h.b(-1, 12.0f), g4.h.b(-65536, 12.0f)));
        this.C.setOnClickListener(new a());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(52.0f), g4.h.r(36.0f));
        layoutParams.rightMargin = g4.h.r(12.0f);
        layoutParams.addRule(11, -1);
        layoutParams.addRule(15, -1);
        this.f6900s.addView(this.C, 0, layoutParams);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.secret.prettyhezi.View.f fVar = this.A;
        if (fVar != null) {
            fVar.b();
        }
        com.secret.prettyhezi.View.j jVar = this.f6906y;
        if (jVar != null) {
            jVar.b();
        }
        com.secret.prettyhezi.View.k kVar = this.f6907z;
        if (kVar != null) {
            kVar.b();
        }
        int i6 = 0;
        while (true) {
            com.secret.prettyhezi.View.j[] jVarArr = this.f6903v;
            if (i6 >= jVarArr.length) {
                break;
            }
            com.secret.prettyhezi.View.j jVar2 = jVarArr[i6];
            if (jVar2 != null) {
                jVar2.b();
            }
            i6++;
        }
        com.secret.prettyhezi.View.j jVar3 = this.f6905x;
        if (jVar3 != null) {
            jVar3.b();
        }
        com.secret.prettyhezi.View.j jVar4 = this.B;
        if (jVar4 != null) {
            jVar4.b();
        }
        com.secret.prettyhezi.View.k kVar2 = this.f6904w;
        if (kVar2 != null) {
            kVar2.b();
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        if (this.f6901t == null || System.currentTimeMillis() - this.f6901t.A >= 500) {
            super.startActivity(intent);
        }
    }
}
