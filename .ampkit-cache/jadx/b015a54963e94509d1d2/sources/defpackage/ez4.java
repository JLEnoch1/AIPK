package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class ez4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f20645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f20646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f20647c;
    public String d;
    public String e;
    public boolean f;
    public Drawable g;
    public c h;
    public View i;
    public int j;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f20648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f20650c;
        private String d;
        private String e;
        private boolean f;
        private Drawable g;
        private c h;
        public View i;
        public int j;

        public b(Context context) {
            this.f20648a = context;
        }

        public b b(String str) {
            this.d = str;
            return this;
        }

        public b e(int i) {
            this.j = i;
            return this;
        }

        public b f(Drawable drawable) {
            this.g = drawable;
            return this;
        }

        public b g(c cVar) {
            this.h = cVar;
            return this;
        }

        public b h(String str) {
            this.f20649b = str;
            return this;
        }

        public b i(boolean z) {
            this.f = z;
            return this;
        }

        public ez4 j() {
            return new ez4(this);
        }

        public b l(String str) {
            this.e = str;
            return this;
        }

        public b p(String str) {
            this.f20650c = str;
            return this;
        }
    }

    public interface c {
        void cw(DialogInterface dialogInterface);

        void j(DialogInterface dialogInterface);

        void xt(DialogInterface dialogInterface);
    }

    private ez4(b bVar) {
        this.f = true;
        this.f20645a = bVar.f20648a;
        this.f20646b = bVar.f20649b;
        this.f20647c = bVar.f20650c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
    }
}
