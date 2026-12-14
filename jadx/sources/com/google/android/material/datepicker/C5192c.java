package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1794j;
import p355d5.AbstractC6010b;
import p355d5.AbstractC6011c;

/* JADX INFO: renamed from: com.google.android.material.datepicker.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5192c {

    /* JADX INFO: renamed from: a */
    final C5191b f20808a;

    /* JADX INFO: renamed from: b */
    final C5191b f20809b;

    /* JADX INFO: renamed from: c */
    final C5191b f20810c;

    /* JADX INFO: renamed from: d */
    final C5191b f20811d;

    /* JADX INFO: renamed from: e */
    final C5191b f20812e;

    /* JADX INFO: renamed from: f */
    final C5191b f20813f;

    /* JADX INFO: renamed from: g */
    final C5191b f20814g;

    /* JADX INFO: renamed from: h */
    final Paint f20815h;

    C5192c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC6010b.m25548f(context, AbstractC1785a.f5922n, C5198i.class.getCanonicalName()), AbstractC1794j.f6227T1);
        this.f20808a = C5191b.m22998a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6251X1, 0));
        this.f20814g = C5191b.m22998a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6239V1, 0));
        this.f20809b = C5191b.m22998a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6245W1, 0));
        this.f20810c = C5191b.m22998a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6257Y1, 0));
        ColorStateList colorStateListM25551a = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC1794j.f6263Z1);
        this.f20811d = C5191b.m22998a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6277b2, 0));
        this.f20812e = C5191b.m22998a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6270a2, 0));
        this.f20813f = C5191b.m22998a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6284c2, 0));
        Paint paint = new Paint();
        this.f20815h = paint;
        paint.setColor(colorStateListM25551a.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
