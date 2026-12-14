package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* JADX INFO: renamed from: androidx.core.widget.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3570c {

    /* JADX INFO: renamed from: androidx.core.widget.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static ColorStateList m14745a(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        /* JADX INFO: renamed from: b */
        static PorterDuff.Mode m14746b(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        /* JADX INFO: renamed from: c */
        static void m14747c(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        static void m14748d(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static Drawable m14749a(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m14740a(CompoundButton compoundButton) {
        return b.m14749a(compoundButton);
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m14741b(CompoundButton compoundButton) {
        return a.m14745a(compoundButton);
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuff.Mode m14742c(CompoundButton compoundButton) {
        return a.m14746b(compoundButton);
    }

    /* JADX INFO: renamed from: d */
    public static void m14743d(CompoundButton compoundButton, ColorStateList colorStateList) {
        a.m14747c(compoundButton, colorStateList);
    }

    /* JADX INFO: renamed from: e */
    public static void m14744e(CompoundButton compoundButton, PorterDuff.Mode mode) {
        a.m14748d(compoundButton, mode);
    }
}
