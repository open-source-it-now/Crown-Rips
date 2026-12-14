package p368e5;

import android.R;
import android.content.res.ColorStateList;

/* JADX INFO: renamed from: e5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6167a {

    /* JADX INFO: renamed from: a */
    private static final int[] f23515a = {R.attr.state_pressed};

    /* JADX INFO: renamed from: b */
    private static final int[] f23516b = {R.attr.state_focused};

    /* JADX INFO: renamed from: c */
    private static final int[] f23517c = {R.attr.state_selected, R.attr.state_pressed};

    /* JADX INFO: renamed from: d */
    private static final int[] f23518d = {R.attr.state_selected};

    /* JADX INFO: renamed from: e */
    private static final int[] f23519e = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: f */
    static final String f23520f = AbstractC6167a.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m26449a(ColorStateList colorStateList) {
        return colorStateList != null ? colorStateList : ColorStateList.valueOf(0);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m26450b(int[] iArr) {
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 : iArr) {
            if (i10 == 16842910) {
                z10 = true;
            } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                z11 = true;
            }
        }
        return z10 && z11;
    }
}
