package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class SubMenuC3369m extends C3361e implements SubMenu {

    /* JADX INFO: renamed from: B */
    private C3361e f12244B;

    /* JADX INFO: renamed from: C */
    private C3363g f12245C;

    public SubMenuC3369m(Context context, C3361e c3361e, C3363g c3363g) {
        super(context);
        this.f12244B = c3361e;
        this.f12245C = c3363g;
    }

    @Override // androidx.appcompat.view.menu.C3361e
    /* JADX INFO: renamed from: D */
    public C3361e mo13168D() {
        return this.f12244B.mo13168D();
    }

    @Override // androidx.appcompat.view.menu.C3361e
    /* JADX INFO: renamed from: G */
    public boolean mo13171G() {
        return this.f12244B.mo13171G();
    }

    @Override // androidx.appcompat.view.menu.C3361e
    /* JADX INFO: renamed from: H */
    public boolean mo13172H() {
        return this.f12244B.mo13172H();
    }

    @Override // androidx.appcompat.view.menu.C3361e
    /* JADX INFO: renamed from: I */
    public boolean mo13173I() {
        return this.f12244B.mo13173I();
    }

    @Override // androidx.appcompat.view.menu.C3361e
    /* JADX INFO: renamed from: S */
    public void mo13182S(C3361e.a aVar) {
        this.f12244B.mo13182S(aVar);
    }

    @Override // androidx.appcompat.view.menu.C3361e
    /* JADX INFO: renamed from: f */
    public boolean mo13198f(C3363g c3363g) {
        return this.f12244B.mo13198f(c3363g);
    }

    /* JADX INFO: renamed from: f0 */
    public Menu m13263f0() {
        return this.f12244B;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f12245C;
    }

    @Override // androidx.appcompat.view.menu.C3361e
    /* JADX INFO: renamed from: h */
    boolean mo13199h(C3361e c3361e, MenuItem menuItem) {
        return super.mo13199h(c3361e, menuItem) || this.f12244B.mo13199h(c3361e, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C3361e
    /* JADX INFO: renamed from: k */
    public boolean mo13200k(C3363g c3363g) {
        return this.f12244B.mo13200k(c3363g);
    }

    @Override // androidx.appcompat.view.menu.C3361e, android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f12244B.setGroupDividerEnabled(z10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m13186W(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m13188Z(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m13190a0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f12245C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C3361e, android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f12244B.setQwertyMode(z10);
    }

    @Override // androidx.appcompat.view.menu.C3361e
    /* JADX INFO: renamed from: t */
    public String mo13208t() {
        C3363g c3363g = this.f12245C;
        int itemId = c3363g != null ? c3363g.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo13208t() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i10) {
        return (SubMenu) super.m13185V(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i10) {
        return (SubMenu) super.m13187Y(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i10) {
        this.f12245C.setIcon(i10);
        return this;
    }
}
