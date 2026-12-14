package p439k;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p060F.InterfaceMenuC0578a;

/* JADX INFO: renamed from: k.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class MenuC7812d extends AbstractC7810b implements Menu {

    /* JADX INFO: renamed from: d */
    private final InterfaceMenuC0578a f30210d;

    public MenuC7812d(Context context, InterfaceMenuC0578a interfaceMenuC0578a) {
        super(context);
        if (interfaceMenuC0578a == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f30210d = interfaceMenuC0578a;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m33945c(this.f30210d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f30210d.addIntentOptions(i10, i11, i12, componentName, intentArr, intent, i13, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i14 = 0; i14 < length; i14++) {
                menuItemArr[i14] = m33945c(menuItemArr2[i14]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m33946d(this.f30210d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        m33947e();
        this.f30210d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f30210d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        return m33945c(this.f30210d.findItem(i10));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return m33945c(this.f30210d.getItem(i10));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f30210d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return this.f30210d.isShortcutKey(i10, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return this.f30210d.performIdentifierAction(i10, i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        return this.f30210d.performShortcut(i10, keyEvent, i11);
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        m33948f(i10);
        this.f30210d.removeGroup(i10);
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        m33949g(i10);
        this.f30210d.removeItem(i10);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        this.f30210d.setGroupCheckable(i10, z10, z11);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        this.f30210d.setGroupEnabled(i10, z10);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        this.f30210d.setGroupVisible(i10, z10);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f30210d.setQwertyMode(z10);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f30210d.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return m33945c(this.f30210d.add(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return m33946d(this.f30210d.addSubMenu(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return m33945c(this.f30210d.add(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        return m33946d(this.f30210d.addSubMenu(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return m33945c(this.f30210d.add(i10, i11, i12, i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return m33946d(this.f30210d.addSubMenu(i10, i11, i12, i13));
    }
}
