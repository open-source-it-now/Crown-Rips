package p355d5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.appcompat.widget.C3419Z;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: d5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6011c {
    /* JADX INFO: renamed from: a */
    public static ColorStateList m25551a(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        ColorStateList colorStateListM29022a;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListM29022a = AbstractC6628a.m29022a(context, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListM29022a;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m25552b(Context context, C3419Z c3419z, int i10) {
        int iM13675n;
        ColorStateList colorStateListM29022a;
        return (!c3419z.m13680s(i10) || (iM13675n = c3419z.m13675n(i10, 0)) == 0 || (colorStateListM29022a = AbstractC6628a.m29022a(context, iM13675n)) == null) ? c3419z.m13664c(i10) : colorStateListM29022a;
    }

    /* JADX INFO: renamed from: c */
    public static int m25553c(Context context, TypedArray typedArray, int i10, int i11) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i10, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i10, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i11);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: d */
    public static Drawable m25554d(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        Drawable drawableM29023b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (drawableM29023b = AbstractC6628a.m29023b(context, resourceId)) == null) ? typedArray.getDrawable(i10) : drawableM29023b;
    }

    /* JADX INFO: renamed from: e */
    static int m25555e(TypedArray typedArray, int i10, int i11) {
        return typedArray.hasValue(i10) ? i10 : i11;
    }

    /* JADX INFO: renamed from: f */
    public static C6012d m25556f(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return new C6012d(context, resourceId);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m25557g(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m25558h(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
