package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;

/* JADX INFO: renamed from: androidx.core.widget.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3572e {

    /* JADX INFO: renamed from: androidx.core.widget.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static ColorStateList m14762a(ImageView imageView) {
            return imageView.getImageTintList();
        }

        /* JADX INFO: renamed from: b */
        static PorterDuff.Mode m14763b(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        /* JADX INFO: renamed from: c */
        static void m14764c(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        static void m14765d(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ColorStateList m14758a(ImageView imageView) {
        return a.m14762a(imageView);
    }

    /* JADX INFO: renamed from: b */
    public static PorterDuff.Mode m14759b(ImageView imageView) {
        return a.m14763b(imageView);
    }

    /* JADX INFO: renamed from: c */
    public static void m14760c(ImageView imageView, ColorStateList colorStateList) {
        a.m14764c(imageView, colorStateList);
    }

    /* JADX INFO: renamed from: d */
    public static void m14761d(ImageView imageView, PorterDuff.Mode mode) {
        a.m14765d(imageView, mode);
    }
}
