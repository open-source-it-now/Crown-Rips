package p439k;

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
import p036D.AbstractC0428a;
import p060F.InterfaceMenuItemC0579b;
import p156N.AbstractC1624b;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: k.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C7809a implements InterfaceMenuItemC0579b {

    /* JADX INFO: renamed from: a */
    private final int f30177a;

    /* JADX INFO: renamed from: b */
    private final int f30178b;

    /* JADX INFO: renamed from: c */
    private final int f30179c;

    /* JADX INFO: renamed from: d */
    private CharSequence f30180d;

    /* JADX INFO: renamed from: e */
    private CharSequence f30181e;

    /* JADX INFO: renamed from: f */
    private Intent f30182f;

    /* JADX INFO: renamed from: g */
    private char f30183g;

    /* JADX INFO: renamed from: i */
    private char f30185i;

    /* JADX INFO: renamed from: k */
    private Drawable f30187k;

    /* JADX INFO: renamed from: l */
    private Context f30188l;

    /* JADX INFO: renamed from: m */
    private MenuItem.OnMenuItemClickListener f30189m;

    /* JADX INFO: renamed from: n */
    private CharSequence f30190n;

    /* JADX INFO: renamed from: o */
    private CharSequence f30191o;

    /* JADX INFO: renamed from: h */
    private int f30184h = 4096;

    /* JADX INFO: renamed from: j */
    private int f30186j = 4096;

    /* JADX INFO: renamed from: p */
    private ColorStateList f30192p = null;

    /* JADX INFO: renamed from: q */
    private PorterDuff.Mode f30193q = null;

    /* JADX INFO: renamed from: r */
    private boolean f30194r = false;

    /* JADX INFO: renamed from: s */
    private boolean f30195s = false;

    /* JADX INFO: renamed from: t */
    private int f30196t = 16;

    public C7809a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f30188l = context;
        this.f30177a = i11;
        this.f30178b = i10;
        this.f30179c = i13;
        this.f30180d = charSequence;
    }

    /* JADX INFO: renamed from: c */
    private void m33941c() {
        Drawable drawable = this.f30187k;
        if (drawable != null) {
            if (this.f30194r || this.f30195s) {
                Drawable drawableM1628r = AbstractC0428a.m1628r(drawable);
                this.f30187k = drawableM1628r;
                Drawable drawableMutate = drawableM1628r.mutate();
                this.f30187k = drawableMutate;
                if (this.f30194r) {
                    AbstractC0428a.m1625o(drawableMutate, this.f30192p);
                }
                if (this.f30195s) {
                    AbstractC0428a.m1626p(this.f30187k, this.f30193q);
                }
            }
        }
    }

    @Override // p060F.InterfaceMenuItemC0579b
    /* JADX INFO: renamed from: a */
    public InterfaceMenuItemC0579b mo2350a(AbstractC1624b abstractC1624b) {
        throw new UnsupportedOperationException();
    }

    @Override // p060F.InterfaceMenuItemC0579b
    /* JADX INFO: renamed from: b */
    public AbstractC1624b mo2351b() {
        return null;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0579b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0579b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0579b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f30186j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f30185i;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f30190n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f30178b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f30187k;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f30192p;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f30193q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f30182f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f30177a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f30184h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f30183g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f30179c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f30180d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f30181e;
        return charSequence != null ? charSequence : this.f30180d;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f30191o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f30196t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f30196t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f30196t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f30196t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f30185i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f30196t = (z10 ? 1 : 0) | (this.f30196t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f30196t = (z10 ? 2 : 0) | (this.f30196t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f30196t = (z10 ? 16 : 0) | (this.f30196t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f30187k = drawable;
        m33941c();
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f30192p = colorStateList;
        this.f30194r = true;
        m33941c();
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f30193q = mode;
        this.f30195s = true;
        m33941c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f30182f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f30183g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f30189m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f30183g = c10;
        this.f30185i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f30180d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f30181e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f30196t = (this.f30196t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f30185i = Character.toLowerCase(c10);
        this.f30186j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC0579b setContentDescription(CharSequence charSequence) {
        this.f30190n = charSequence;
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f30183g = c10;
        this.f30184h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f30180d = this.f30188l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC0579b setTooltipText(CharSequence charSequence) {
        this.f30191o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f30187k = AbstractC9471b.m40257f(this.f30188l, i10);
        m33941c();
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f30183g = c10;
        this.f30184h = KeyEvent.normalizeMetaState(i10);
        this.f30185i = Character.toLowerCase(c11);
        this.f30186j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }
}
