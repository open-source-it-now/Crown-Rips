package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.C3419Z;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1794j;
import p355d5.AbstractC6010b;
import p376f.AbstractC6390a;

/* JADX INFO: renamed from: com.google.android.material.internal.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5225k {

    /* JADX INFO: renamed from: a */
    private static final int[] f21069a = {AbstractC6390a.f24290w};

    /* JADX INFO: renamed from: b */
    private static final int[] f21070b = {AbstractC1785a.f5912d};

    /* JADX INFO: renamed from: a */
    public static void m23255a(Context context) {
        m23259e(context, f21069a, "Theme.AppCompat");
    }

    /* JADX INFO: renamed from: b */
    private static void m23256b(Context context, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6118B5, i10, i11);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6132D5, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z10) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(AbstractC1785a.f5919k, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m23257c(context);
            }
        }
        m23255a(context);
    }

    /* JADX INFO: renamed from: c */
    public static void m23257c(Context context) {
        m23259e(context, f21070b, "Theme.MaterialComponents");
    }

    /* JADX INFO: renamed from: d */
    private static void m23258d(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        boolean zM23260f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6118B5, i10, i11);
        if (!typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6139E5, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zM23260f = typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6125C5, -1) != -1;
        } else {
            zM23260f = m23260f(context, attributeSet, iArr, i10, i11, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zM23260f) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m23259e(Context context, int[] iArr, String str) {
        if (m23262h(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* JADX INFO: renamed from: f */
    private static boolean m23260f(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        for (int i12 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i12, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m23261g(Context context) {
        return AbstractC6010b.m25544b(context, AbstractC1785a.f5918j, false);
    }

    /* JADX INFO: renamed from: h */
    private static boolean m23262h(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static TypedArray m23263i(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        m23256b(context, attributeSet, i10, i11);
        m23258d(context, attributeSet, iArr, i10, i11, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public static C3419Z m23264j(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        m23256b(context, attributeSet, i10, i11);
        m23258d(context, attributeSet, iArr, i10, i11, iArr2);
        return C3419Z.m13661v(context, attributeSet, iArr, i10, i11);
    }
}
