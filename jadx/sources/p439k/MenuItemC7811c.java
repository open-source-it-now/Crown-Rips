package p439k;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.InterfaceC3348c;
import java.lang.reflect.Method;
import p060F.InterfaceMenuItemC0579b;
import p156N.AbstractC1624b;

/* JADX INFO: renamed from: k.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class MenuItemC7811c extends AbstractC7810b implements MenuItem {

    /* JADX INFO: renamed from: d */
    private final InterfaceMenuItemC0579b f30200d;

    /* JADX INFO: renamed from: e */
    private Method f30201e;

    /* JADX INFO: renamed from: k.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends AbstractC1624b implements ActionProvider.VisibilityListener {

        /* JADX INFO: renamed from: d */
        private AbstractC1624b.b f30202d;

        /* JADX INFO: renamed from: e */
        private final ActionProvider f30203e;

        a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f30203e = actionProvider;
        }

        @Override // p156N.AbstractC1624b
        /* JADX INFO: renamed from: a */
        public boolean mo6229a() {
            return this.f30203e.hasSubMenu();
        }

        @Override // p156N.AbstractC1624b
        /* JADX INFO: renamed from: b */
        public boolean mo6230b() {
            return this.f30203e.isVisible();
        }

        @Override // p156N.AbstractC1624b
        /* JADX INFO: renamed from: c */
        public View mo6231c(MenuItem menuItem) {
            return this.f30203e.onCreateActionView(menuItem);
        }

        @Override // p156N.AbstractC1624b
        /* JADX INFO: renamed from: d */
        public boolean mo6232d() {
            return this.f30203e.onPerformDefaultAction();
        }

        @Override // p156N.AbstractC1624b
        /* JADX INFO: renamed from: e */
        public void mo6233e(SubMenu subMenu) {
            this.f30203e.onPrepareSubMenu(MenuItemC7811c.this.m33946d(subMenu));
        }

        @Override // p156N.AbstractC1624b
        /* JADX INFO: renamed from: f */
        public boolean mo6234f() {
            return this.f30203e.overridesItemVisibility();
        }

        @Override // p156N.AbstractC1624b
        /* JADX INFO: renamed from: i */
        public void mo6237i(AbstractC1624b.b bVar) {
            this.f30202d = bVar;
            ActionProvider actionProvider = this.f30203e;
            if (bVar == null) {
                this = null;
            }
            actionProvider.setVisibilityListener(this);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z10) {
            AbstractC1624b.b bVar = this.f30202d;
            if (bVar != null) {
                bVar.onActionProviderVisibilityChanged(z10);
            }
        }
    }

    /* JADX INFO: renamed from: k.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends FrameLayout implements InterfaceC3348c {

        /* JADX INFO: renamed from: a */
        final CollapsibleActionView f30205a;

        /* JADX WARN: Multi-variable type inference failed */
        b(View view) {
            super(view.getContext());
            this.f30205a = (CollapsibleActionView) view;
            addView(view);
        }

        /* JADX INFO: renamed from: a */
        View m33952a() {
            return (View) this.f30205a;
        }

        @Override // androidx.appcompat.view.InterfaceC3348c
        public void onActionViewCollapsed() {
            this.f30205a.onActionViewCollapsed();
        }

        @Override // androidx.appcompat.view.InterfaceC3348c
        public void onActionViewExpanded() {
            this.f30205a.onActionViewExpanded();
        }
    }

    /* JADX INFO: renamed from: k.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c implements MenuItem.OnActionExpandListener {

        /* JADX INFO: renamed from: a */
        private final MenuItem.OnActionExpandListener f30206a;

        c(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f30206a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f30206a.onMenuItemActionCollapse(MenuItemC7811c.this.m33945c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f30206a.onMenuItemActionExpand(MenuItemC7811c.this.m33945c(menuItem));
        }
    }

    /* JADX INFO: renamed from: k.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class d implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a */
        private final MenuItem.OnMenuItemClickListener f30208a;

        d(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f30208a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f30208a.onMenuItemClick(MenuItemC7811c.this.m33945c(menuItem));
        }
    }

    public MenuItemC7811c(Context context, InterfaceMenuItemC0579b interfaceMenuItemC0579b) {
        super(context);
        if (interfaceMenuItemC0579b == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f30200d = interfaceMenuItemC0579b;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f30200d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f30200d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC1624b abstractC1624bMo2351b = this.f30200d.mo2351b();
        if (abstractC1624bMo2351b instanceof a) {
            return ((a) abstractC1624bMo2351b).f30203e;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f30200d.getActionView();
        return actionView instanceof b ? ((b) actionView).m33952a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f30200d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f30200d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f30200d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f30200d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f30200d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f30200d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f30200d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f30200d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f30200d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f30200d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f30200d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f30200d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f30200d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m33946d(this.f30200d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f30200d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f30200d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f30200d.getTooltipText();
    }

    /* JADX INFO: renamed from: h */
    public void m33950h(boolean z10) {
        try {
            if (this.f30201e == null) {
                this.f30201e = this.f30200d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f30201e.invoke(this.f30200d, Boolean.valueOf(z10));
        } catch (Exception e10) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e10);
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f30200d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f30200d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f30200d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f30200d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f30200d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f30200d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        a aVar = new a(this.f30197a, actionProvider);
        InterfaceMenuItemC0579b interfaceMenuItemC0579b = this.f30200d;
        if (actionProvider == null) {
            aVar = null;
        }
        interfaceMenuItemC0579b.mo2350a(aVar);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new b(view);
        }
        this.f30200d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f30200d.setAlphabeticShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f30200d.setCheckable(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f30200d.setChecked(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f30200d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f30200d.setEnabled(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f30200d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f30200d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f30200d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f30200d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f30200d.setNumericShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f30200d.setOnActionExpandListener(onActionExpandListener != null ? new c(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f30200d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new d(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f30200d.setShortcut(c10, c11);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i10) {
        this.f30200d.setShowAsAction(i10);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i10) {
        this.f30200d.setShowAsActionFlags(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f30200d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f30200d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f30200d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        return this.f30200d.setVisible(z10);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f30200d.setAlphabeticShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f30200d.setIcon(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f30200d.setNumericShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f30200d.setShortcut(c10, c11, i10, i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f30200d.setTitle(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i10) {
        this.f30200d.setActionView(i10);
        View actionView = this.f30200d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f30200d.setActionView(new b(actionView));
        }
        return this;
    }
}
