package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import p036D.AbstractC0428a;
import p060F.InterfaceMenuItemC0579b;
import p156N.AbstractC1624b;
import p376f.AbstractC6397h;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3363g implements InterfaceMenuItemC0579b {

    /* JADX INFO: renamed from: A */
    private View f12175A;

    /* JADX INFO: renamed from: B */
    private AbstractC1624b f12176B;

    /* JADX INFO: renamed from: C */
    private MenuItem.OnActionExpandListener f12177C;

    /* JADX INFO: renamed from: E */
    private ContextMenu.ContextMenuInfo f12179E;

    /* JADX INFO: renamed from: a */
    private final int f12180a;

    /* JADX INFO: renamed from: b */
    private final int f12181b;

    /* JADX INFO: renamed from: c */
    private final int f12182c;

    /* JADX INFO: renamed from: d */
    private final int f12183d;

    /* JADX INFO: renamed from: e */
    private CharSequence f12184e;

    /* JADX INFO: renamed from: f */
    private CharSequence f12185f;

    /* JADX INFO: renamed from: g */
    private Intent f12186g;

    /* JADX INFO: renamed from: h */
    private char f12187h;

    /* JADX INFO: renamed from: j */
    private char f12189j;

    /* JADX INFO: renamed from: l */
    private Drawable f12191l;

    /* JADX INFO: renamed from: n */
    C3361e f12193n;

    /* JADX INFO: renamed from: o */
    private SubMenuC3369m f12194o;

    /* JADX INFO: renamed from: p */
    private Runnable f12195p;

    /* JADX INFO: renamed from: q */
    private MenuItem.OnMenuItemClickListener f12196q;

    /* JADX INFO: renamed from: r */
    private CharSequence f12197r;

    /* JADX INFO: renamed from: s */
    private CharSequence f12198s;

    /* JADX INFO: renamed from: z */
    private int f12205z;

    /* JADX INFO: renamed from: i */
    private int f12188i = 4096;

    /* JADX INFO: renamed from: k */
    private int f12190k = 4096;

    /* JADX INFO: renamed from: m */
    private int f12192m = 0;

    /* JADX INFO: renamed from: t */
    private ColorStateList f12199t = null;

    /* JADX INFO: renamed from: u */
    private PorterDuff.Mode f12200u = null;

    /* JADX INFO: renamed from: v */
    private boolean f12201v = false;

    /* JADX INFO: renamed from: w */
    private boolean f12202w = false;

    /* JADX INFO: renamed from: x */
    private boolean f12203x = false;

    /* JADX INFO: renamed from: y */
    private int f12204y = 16;

    /* JADX INFO: renamed from: D */
    private boolean f12178D = false;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements AbstractC1624b.b {
        a() {
        }

        @Override // p156N.AbstractC1624b.b
        public void onActionProviderVisibilityChanged(boolean z10) {
            C3363g c3363g = C3363g.this;
            c3363g.f12193n.m13175K(c3363g);
        }
    }

    C3363g(C3361e c3361e, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f12193n = c3361e;
        this.f12180a = i11;
        this.f12181b = i10;
        this.f12182c = i12;
        this.f12183d = i13;
        this.f12184e = charSequence;
        this.f12205z = i14;
    }

    /* JADX INFO: renamed from: d */
    private static void m13217d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    /* JADX INFO: renamed from: e */
    private Drawable m13218e(Drawable drawable) {
        if (drawable != null && this.f12203x && (this.f12201v || this.f12202w)) {
            drawable = AbstractC0428a.m1628r(drawable).mutate();
            if (this.f12201v) {
                AbstractC0428a.m1625o(drawable, this.f12199t);
            }
            if (this.f12202w) {
                AbstractC0428a.m1626p(drawable, this.f12200u);
            }
            this.f12203x = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: A */
    boolean m13219A() {
        return this.f12193n.mo13173I() && m13223g() != 0;
    }

    /* JADX INFO: renamed from: B */
    public boolean m13220B() {
        return (this.f12205z & 4) == 4;
    }

    @Override // p060F.InterfaceMenuItemC0579b
    /* JADX INFO: renamed from: a */
    public InterfaceMenuItemC0579b mo2350a(AbstractC1624b abstractC1624b) {
        AbstractC1624b abstractC1624b2 = this.f12176B;
        if (abstractC1624b2 != null) {
            abstractC1624b2.m6235g();
        }
        this.f12175A = null;
        this.f12176B = abstractC1624b;
        this.f12193n.m13176L(true);
        AbstractC1624b abstractC1624b3 = this.f12176B;
        if (abstractC1624b3 != null) {
            abstractC1624b3.mo6237i(new a());
        }
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b
    /* JADX INFO: renamed from: b */
    public AbstractC1624b mo2351b() {
        return this.f12176B;
    }

    /* JADX INFO: renamed from: c */
    public void m13221c() {
        this.f12193n.m13174J(this);
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f12205z & 8) == 0) {
            return false;
        }
        if (this.f12175A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f12177C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f12193n.mo13198f(this);
        }
        return false;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public boolean expandActionView() {
        if (!m13226j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f12177C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f12193n.mo13200k(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m13222f() {
        return this.f12183d;
    }

    /* JADX INFO: renamed from: g */
    char m13223g() {
        return this.f12193n.mo13172H() ? this.f12189j : this.f12187h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public View getActionView() {
        View view = this.f12175A;
        if (view != null) {
            return view;
        }
        AbstractC1624b abstractC1624b = this.f12176B;
        if (abstractC1624b == null) {
            return null;
        }
        View viewMo6231c = abstractC1624b.mo6231c(this);
        this.f12175A = viewMo6231c;
        return viewMo6231c;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f12190k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f12189j;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f12197r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f12181b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f12191l;
        if (drawable != null) {
            return m13218e(drawable);
        }
        if (this.f12192m == 0) {
            return null;
        }
        Drawable drawableM29023b = AbstractC6628a.m29023b(this.f12193n.m13209u(), this.f12192m);
        this.f12192m = 0;
        this.f12191l = drawableM29023b;
        return m13218e(drawableM29023b);
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f12199t;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f12200u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f12186g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f12180a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f12179E;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f12188i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f12187h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f12182c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f12194o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f12184e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f12185f;
        return charSequence != null ? charSequence : this.f12184e;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f12198s;
    }

    /* JADX INFO: renamed from: h */
    String m13224h() {
        char cM13223g = m13223g();
        if (cM13223g == 0) {
            return "";
        }
        Resources resources = this.f12193n.m13209u().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f12193n.m13209u()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(AbstractC6397h.f24413m));
        }
        int i10 = this.f12193n.mo13172H() ? this.f12190k : this.f12188i;
        m13217d(sb2, i10, 65536, resources.getString(AbstractC6397h.f24409i));
        m13217d(sb2, i10, 4096, resources.getString(AbstractC6397h.f24405e));
        m13217d(sb2, i10, 2, resources.getString(AbstractC6397h.f24404d));
        m13217d(sb2, i10, 1, resources.getString(AbstractC6397h.f24410j));
        m13217d(sb2, i10, 4, resources.getString(AbstractC6397h.f24412l));
        m13217d(sb2, i10, 8, resources.getString(AbstractC6397h.f24408h));
        if (cM13223g == '\b') {
            sb2.append(resources.getString(AbstractC6397h.f24406f));
        } else if (cM13223g == '\n') {
            sb2.append(resources.getString(AbstractC6397h.f24407g));
        } else if (cM13223g != ' ') {
            sb2.append(cM13223g);
        } else {
            sb2.append(resources.getString(AbstractC6397h.f24411k));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f12194o != null;
    }

    /* JADX INFO: renamed from: i */
    CharSequence m13225i(InterfaceC3367k.a aVar) {
        return (aVar == null || !aVar.mo13098d()) ? getTitle() : getTitleCondensed();
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f12178D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f12204y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f12204y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f12204y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC1624b abstractC1624b = this.f12176B;
        if (abstractC1624b == null || !abstractC1624b.mo6234f()) {
            return (this.f12204y & 8) == 0;
        }
        return (this.f12204y & 8) == 0 && this.f12176B.mo6230b();
    }

    /* JADX INFO: renamed from: j */
    public boolean m13226j() {
        AbstractC1624b abstractC1624b;
        if ((this.f12205z & 8) != 0) {
            if (this.f12175A == null && (abstractC1624b = this.f12176B) != null) {
                this.f12175A = abstractC1624b.mo6231c(this);
            }
            if (this.f12175A != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m13227k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f12196q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C3361e c3361e = this.f12193n;
        if (c3361e.mo13199h(c3361e, this)) {
            return true;
        }
        Runnable runnable = this.f12195p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f12186g != null) {
            try {
                this.f12193n.m13209u().startActivity(this.f12186g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        AbstractC1624b abstractC1624b = this.f12176B;
        return abstractC1624b != null && abstractC1624b.mo6232d();
    }

    /* JADX INFO: renamed from: l */
    public boolean m13228l() {
        return (this.f12204y & 32) == 32;
    }

    /* JADX INFO: renamed from: m */
    public boolean m13229m() {
        return (this.f12204y & 4) != 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m13230n() {
        return (this.f12205z & 1) == 1;
    }

    /* JADX INFO: renamed from: o */
    public boolean m13231o() {
        return (this.f12205z & 2) == 2;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0579b setActionView(int i10) {
        Context contextM13209u = this.f12193n.m13209u();
        setActionView(LayoutInflater.from(contextM13209u).inflate(i10, (ViewGroup) new LinearLayout(contextM13209u), false));
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0579b setActionView(View view) {
        int i10;
        this.f12175A = view;
        this.f12176B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f12180a) > 0) {
            view.setId(i10);
        }
        this.f12193n.m13174J(this);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public void m13234r(boolean z10) {
        this.f12178D = z10;
        this.f12193n.m13176L(false);
    }

    /* JADX INFO: renamed from: s */
    void m13235s(boolean z10) {
        int i10 = this.f12204y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f12204y = i11;
        if (i10 != i11) {
            this.f12193n.m13176L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f12189j == c10) {
            return this;
        }
        this.f12189j = Character.toLowerCase(c10);
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f12204y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f12204y = i11;
        if (i10 != i11) {
            this.f12193n.m13176L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f12204y & 4) != 0) {
            this.f12193n.m13184U(this);
            return this;
        }
        m13235s(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f12204y |= 16;
        } else {
            this.f12204y &= -17;
        }
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f12192m = 0;
        this.f12191l = drawable;
        this.f12203x = true;
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f12199t = colorStateList;
        this.f12201v = true;
        this.f12203x = true;
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f12200u = mode;
        this.f12202w = true;
        this.f12203x = true;
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f12186g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f12187h == c10) {
            return this;
        }
        this.f12187h = c10;
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f12177C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f12196q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f12187h = c10;
        this.f12189j = Character.toLowerCase(c11);
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f12205z = i10;
        this.f12193n.m13174J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f12184e = charSequence;
        this.f12193n.m13176L(false);
        SubMenuC3369m subMenuC3369m = this.f12194o;
        if (subMenuC3369m != null) {
            subMenuC3369m.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f12185f = charSequence;
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (m13241y(z10)) {
            this.f12193n.m13175K(this);
        }
        return this;
    }

    /* JADX INFO: renamed from: t */
    public void m13236t(boolean z10) {
        this.f12204y = (z10 ? 4 : 0) | (this.f12204y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f12184e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public void m13237u(boolean z10) {
        if (z10) {
            this.f12204y |= 32;
        } else {
            this.f12204y &= -33;
        }
    }

    /* JADX INFO: renamed from: v */
    void m13238v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f12179E = contextMenuInfo;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0579b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    /* JADX INFO: renamed from: x */
    public void m13240x(SubMenuC3369m subMenuC3369m) {
        this.f12194o = subMenuC3369m;
        subMenuC3369m.setHeaderTitle(getTitle());
    }

    /* JADX INFO: renamed from: y */
    boolean m13241y(boolean z10) {
        int i10 = this.f12204y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f12204y = i11;
        return i10 != i11;
    }

    /* JADX INFO: renamed from: z */
    public boolean m13242z() {
        return this.f12193n.m13166A();
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC0579b setContentDescription(CharSequence charSequence) {
        this.f12197r = charSequence;
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC0579b setTooltipText(CharSequence charSequence) {
        this.f12198s = charSequence;
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f12189j == c10 && this.f12190k == i10) {
            return this;
        }
        this.f12189j = Character.toLowerCase(c10);
        this.f12190k = KeyEvent.normalizeMetaState(i10);
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f12187h == c10 && this.f12188i == i10) {
            return this;
        }
        this.f12187h = c10;
        this.f12188i = KeyEvent.normalizeMetaState(i10);
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // p060F.InterfaceMenuItemC0579b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f12187h = c10;
        this.f12188i = KeyEvent.normalizeMetaState(i10);
        this.f12189j = Character.toLowerCase(c11);
        this.f12190k = KeyEvent.normalizeMetaState(i11);
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f12191l = null;
        this.f12192m = i10;
        this.f12203x = true;
        this.f12193n.m13176L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f12193n.m13209u().getString(i10));
    }
}
