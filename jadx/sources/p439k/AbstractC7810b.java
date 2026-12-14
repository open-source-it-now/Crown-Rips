package p439k;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.C3503q;
import p060F.InterfaceMenuItemC0579b;

/* JADX INFO: renamed from: k.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC7810b {

    /* JADX INFO: renamed from: a */
    final Context f30197a;

    /* JADX INFO: renamed from: b */
    private C3503q f30198b;

    /* JADX INFO: renamed from: c */
    private C3503q f30199c;

    AbstractC7810b(Context context) {
        this.f30197a = context;
    }

    /* JADX INFO: renamed from: c */
    final MenuItem m33945c(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC0579b)) {
            return menuItem;
        }
        InterfaceMenuItemC0579b interfaceMenuItemC0579b = (InterfaceMenuItemC0579b) menuItem;
        if (this.f30198b == null) {
            this.f30198b = new C3503q();
        }
        MenuItem menuItem2 = (MenuItem) this.f30198b.get(interfaceMenuItemC0579b);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC7811c menuItemC7811c = new MenuItemC7811c(this.f30197a, interfaceMenuItemC0579b);
        this.f30198b.put(interfaceMenuItemC0579b, menuItemC7811c);
        return menuItemC7811c;
    }

    /* JADX INFO: renamed from: e */
    final void m33947e() {
        C3503q c3503q = this.f30198b;
        if (c3503q != null) {
            c3503q.clear();
        }
        C3503q c3503q2 = this.f30199c;
        if (c3503q2 != null) {
            c3503q2.clear();
        }
    }

    /* JADX INFO: renamed from: f */
    final void m33948f(int i10) {
        if (this.f30198b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f30198b.size()) {
            if (((InterfaceMenuItemC0579b) this.f30198b.m14196g(i11)).getGroupId() == i10) {
                this.f30198b.m14198i(i11);
                i11--;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    final void m33949g(int i10) {
        if (this.f30198b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f30198b.size(); i11++) {
            if (((InterfaceMenuItemC0579b) this.f30198b.m14196g(i11)).getItemId() == i10) {
                this.f30198b.m14198i(i11);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    final SubMenu m33946d(SubMenu subMenu) {
        return subMenu;
    }
}
