package p156N;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.MenuItem;
import p060F.InterfaceMenuItemC0579b;

/* JADX INFO: renamed from: N.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1670y {

    /* JADX INFO: renamed from: N.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static MenuItem m6474a(MenuItem menuItem, char c10, int i10) {
            return menuItem.setAlphabeticShortcut(c10, i10);
        }

        /* JADX INFO: renamed from: b */
        static MenuItem m6475b(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        /* JADX INFO: renamed from: c */
        static MenuItem m6476c(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        static MenuItem m6477d(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        /* JADX INFO: renamed from: e */
        static MenuItem m6478e(MenuItem menuItem, char c10, int i10) {
            return menuItem.setNumericShortcut(c10, i10);
        }

        /* JADX INFO: renamed from: f */
        static MenuItem m6479f(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: renamed from: a */
    public static MenuItem m6467a(MenuItem menuItem, AbstractC1624b abstractC1624b) {
        if (menuItem instanceof InterfaceMenuItemC0579b) {
            return ((InterfaceMenuItemC0579b) menuItem).mo2350a(abstractC1624b);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* JADX INFO: renamed from: b */
    public static void m6468b(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof InterfaceMenuItemC0579b) {
            ((InterfaceMenuItemC0579b) menuItem).setAlphabeticShortcut(c10, i10);
        } else {
            a.m6474a(menuItem, c10, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6469c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC0579b) {
            ((InterfaceMenuItemC0579b) menuItem).setContentDescription(charSequence);
        } else {
            a.m6475b(menuItem, charSequence);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m6470d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof InterfaceMenuItemC0579b) {
            ((InterfaceMenuItemC0579b) menuItem).setIconTintList(colorStateList);
        } else {
            a.m6476c(menuItem, colorStateList);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m6471e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof InterfaceMenuItemC0579b) {
            ((InterfaceMenuItemC0579b) menuItem).setIconTintMode(mode);
        } else {
            a.m6477d(menuItem, mode);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m6472f(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof InterfaceMenuItemC0579b) {
            ((InterfaceMenuItemC0579b) menuItem).setNumericShortcut(c10, i10);
        } else {
            a.m6478e(menuItem, c10, i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m6473g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC0579b) {
            ((InterfaceMenuItemC0579b) menuItem).setTooltipText(charSequence);
        } else {
            a.m6479f(menuItem, charSequence);
        }
    }
}
