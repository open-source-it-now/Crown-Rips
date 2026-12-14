package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import p144M.AbstractC1455f;
import p173O4.AbstractC1794j;
import p355d5.AbstractC6011c;
import p395g5.C6671h;
import p395g5.C6675l;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5191b {

    /* JADX INFO: renamed from: a */
    private final Rect f20802a;

    /* JADX INFO: renamed from: b */
    private final ColorStateList f20803b;

    /* JADX INFO: renamed from: c */
    private final ColorStateList f20804c;

    /* JADX INFO: renamed from: d */
    private final ColorStateList f20805d;

    /* JADX INFO: renamed from: e */
    private final int f20806e;

    /* JADX INFO: renamed from: f */
    private final C6675l f20807f;

    private C5191b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, C6675l c6675l, Rect rect) {
        AbstractC1455f.m5374d(rect.left);
        AbstractC1455f.m5374d(rect.top);
        AbstractC1455f.m5374d(rect.right);
        AbstractC1455f.m5374d(rect.bottom);
        this.f20802a = rect;
        this.f20803b = colorStateList2;
        this.f20804c = colorStateList;
        this.f20805d = colorStateList3;
        this.f20806e = i10;
        this.f20807f = c6675l;
    }

    /* JADX INFO: renamed from: a */
    static C5191b m22998a(Context context, int i10) {
        AbstractC1455f.m5372b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, AbstractC1794j.f6291d2);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC1794j.f6298e2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC1794j.f6312g2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC1794j.f6305f2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC1794j.f6319h2, 0));
        ColorStateList colorStateListM25551a = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC1794j.f6326i2);
        ColorStateList colorStateListM25551a2 = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC1794j.f6361n2);
        ColorStateList colorStateListM25551a3 = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC1794j.f6347l2);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6354m2, 0);
        C6675l c6675lM29325m = C6675l.m29279b(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6333j2, 0), typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6340k2, 0)).m29325m();
        typedArrayObtainStyledAttributes.recycle();
        return new C5191b(colorStateListM25551a, colorStateListM25551a2, colorStateListM25551a3, dimensionPixelSize, c6675lM29325m, rect);
    }

    /* JADX INFO: renamed from: b */
    void m22999b(TextView textView) {
        m23000c(textView, null, null);
    }

    /* JADX INFO: renamed from: c */
    void m23000c(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        C6671h c6671h = new C6671h();
        C6671h c6671h2 = new C6671h();
        c6671h.setShapeAppearanceModel(this.f20807f);
        c6671h2.setShapeAppearanceModel(this.f20807f);
        if (colorStateList == null) {
            colorStateList = this.f20804c;
        }
        c6671h.m29250a0(colorStateList);
        c6671h.m29257h0(this.f20806e, this.f20805d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f20803b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f20803b.withAlpha(30), c6671h, c6671h2);
        Rect rect = this.f20802a;
        textView.setBackground(new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
