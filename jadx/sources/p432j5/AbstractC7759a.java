package p432j5;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.view.C3349d;
import p173O4.AbstractC1785a;
import p376f.AbstractC6390a;

/* JADX INFO: renamed from: j5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7759a {

    /* JADX INFO: renamed from: a */
    private static final int[] f30079a = {R.attr.theme, AbstractC6390a.f24265K};

    /* JADX INFO: renamed from: b */
    private static final int[] f30080b = {AbstractC1785a.f5926r};

    /* JADX INFO: renamed from: a */
    private static int m33788a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f30079a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* JADX INFO: renamed from: b */
    private static int[] m33789b(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        int[] iArr2 = new int[iArr.length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
            for (int i12 = 0; i12 < iArr.length; i12++) {
                iArr2[i12] = typedArrayObtainStyledAttributes.getResourceId(i12, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: c */
    private static int m33790c(Context context, AttributeSet attributeSet, int i10, int i11) {
        return m33789b(context, attributeSet, f30080b, i10, i11)[0];
    }

    /* JADX INFO: renamed from: d */
    public static Context m33791d(Context context, AttributeSet attributeSet, int i10, int i11) {
        return m33792e(context, attributeSet, i10, i11, new int[0]);
    }

    /* JADX INFO: renamed from: e */
    public static Context m33792e(Context context, AttributeSet attributeSet, int i10, int i11, int[] iArr) {
        int iM33790c = m33790c(context, attributeSet, i10, i11);
        boolean z10 = (context instanceof C3349d) && ((C3349d) context).m13064c() == iM33790c;
        if (iM33790c == 0 || z10) {
            return context;
        }
        C3349d c3349d = new C3349d(context, iM33790c);
        for (int i12 : m33789b(context, attributeSet, iArr, i10, i11)) {
            if (i12 != 0) {
                c3349d.getTheme().applyStyle(i12, true);
            }
        }
        int iM33788a = m33788a(context, attributeSet);
        if (iM33788a != 0) {
            c3349d.getTheme().applyStyle(iM33788a, true);
        }
        return c3349d;
    }
}
