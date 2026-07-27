package i;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public class a implements y.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f11002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f11003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f11004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f11005g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f11007i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f11009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f11010l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f11011m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f11012n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f11013o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11006h = _BufferKt.SEGMENTING_THRESHOLD;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11008j = _BufferKt.SEGMENTING_THRESHOLD;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f11014p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f11015q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11016r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11017s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11018t = 16;

    public a(Context context, int i6, int i7, int i8, int i9, CharSequence charSequence) {
        this.f11010l = context;
        this.f10999a = i7;
        this.f11000b = i6;
        this.f11001c = i9;
        this.f11002d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f11009k;
        if (drawable != null) {
            if (this.f11016r || this.f11017s) {
                Drawable drawableR = x.b.r(drawable);
                this.f11009k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f11009k = drawableMutate;
                if (this.f11016r) {
                    x.b.o(drawableMutate, this.f11014p);
                }
                if (this.f11017s) {
                    x.b.p(this.f11009k, this.f11015q);
                }
            }
        }
    }

    @Override // y.b
    public y.b a(e0.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // y.b
    public e0.b b() {
        return null;
    }

    @Override // y.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // y.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public y.b setActionView(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // y.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public y.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // y.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // y.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public y.b setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // y.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // y.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f11008j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f11007i;
    }

    @Override // y.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f11012n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f11000b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f11009k;
    }

    @Override // y.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f11014p;
    }

    @Override // y.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f11015q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f11004f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f10999a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // y.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f11006h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f11005g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f11001c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f11002d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f11003e;
        return charSequence != null ? charSequence : this.f11002d;
    }

    @Override // y.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f11013o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // y.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f11018t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f11018t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f11018t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f11018t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6) {
        this.f11007i = Character.toLowerCase(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        this.f11018t = (z5 ? 1 : 0) | (this.f11018t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        this.f11018t = (z5 ? 2 : 0) | (this.f11018t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        this.f11018t = (z5 ? 16 : 0) | (this.f11018t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f11009k = u.c.c(this.f11010l, i6);
        c();
        return this;
    }

    @Override // y.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f11014p = colorStateList;
        this.f11016r = true;
        c();
        return this;
    }

    @Override // y.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f11015q = mode;
        this.f11017s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f11004f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6) {
        this.f11005g = c6;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f11011m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7) {
        this.f11005g = c6;
        this.f11007i = Character.toLowerCase(c7);
        return this;
    }

    @Override // y.b, android.view.MenuItem
    public void setShowAsAction(int i6) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        this.f11002d = this.f11010l.getResources().getString(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f11003e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        this.f11018t = (this.f11018t & 8) | (z5 ? 0 : 8);
        return this;
    }

    @Override // y.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6, int i6) {
        this.f11007i = Character.toLowerCase(c6);
        this.f11008j = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public y.b setContentDescription(CharSequence charSequence) {
        this.f11012n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f11009k = drawable;
        c();
        return this;
    }

    @Override // y.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c6, int i6) {
        this.f11005g = c6;
        this.f11006h = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // y.b, android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f11005g = c6;
        this.f11006h = KeyEvent.normalizeMetaState(i6);
        this.f11007i = Character.toLowerCase(c7);
        this.f11008j = KeyEvent.normalizeMetaState(i7);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f11002d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public y.b setTooltipText(CharSequence charSequence) {
        this.f11013o = charSequence;
        return this;
    }
}
