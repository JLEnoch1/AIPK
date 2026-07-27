package h;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f10737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f10738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f10739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f10740e;

    public d(Context context, int i6) {
        super(context);
        this.f10736a = i6;
    }

    private Resources b() {
        if (this.f10740e == null) {
            Configuration configuration = this.f10739d;
            this.f10740e = configuration == null ? super.getResources() : createConfigurationContext(configuration).getResources();
        }
        return this.f10740e;
    }

    private void d() {
        boolean z5 = this.f10737b == null;
        if (z5) {
            this.f10737b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f10737b.setTo(theme);
            }
        }
        e(this.f10737b, this.f10736a, z5);
    }

    public void a(Configuration configuration) {
        if (this.f10740e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f10739d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f10739d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f10736a;
    }

    protected void e(Resources.Theme theme, int i6, boolean z5) {
        theme.applyStyle(i6, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f10738c == null) {
            this.f10738c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f10738c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f10737b;
        if (theme != null) {
            return theme;
        }
        if (this.f10736a == 0) {
            this.f10736a = b.i.f2839d;
        }
        d();
        return this.f10737b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        if (this.f10736a != i6) {
            this.f10736a = i6;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f10737b = theme;
    }
}
