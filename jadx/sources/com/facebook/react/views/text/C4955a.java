package com.facebook.react.views.text;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.text.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4955a {

    /* JADX INFO: renamed from: a */
    public static final C4955a f19767a = new C4955a();

    private C4955a() {
    }

    /* JADX INFO: renamed from: a */
    private final ColorStateList m21663a(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i10});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        return typedArrayObtainStyledAttributes.getColorStateList(0);
    }

    /* JADX INFO: renamed from: b */
    public static final ColorStateList m21664b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return f19767a.m21663a(context, R.attr.textColor);
    }

    /* JADX INFO: renamed from: c */
    public static final int m21665c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ColorStateList colorStateListM21663a = f19767a.m21663a(context, R.attr.textColorHighlight);
        if (colorStateListM21663a != null) {
            return colorStateListM21663a.getDefaultColor();
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static final ColorStateList m21666d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return f19767a.m21663a(context, R.attr.textColorHint);
    }

    /* JADX INFO: renamed from: e */
    public static final ColorStateList m21667e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return f19767a.m21663a(context, R.attr.textColorSecondary);
    }
}
