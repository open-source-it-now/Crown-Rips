package com.facebook.react.views.view;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C4878z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p110J1.AbstractC1026a;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: com.facebook.react.views.view.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5005d {

    /* JADX INFO: renamed from: a */
    public static final C5005d f19976a = new C5005d();

    /* JADX INFO: renamed from: b */
    private static final TypedValue f19977b = new TypedValue();

    /* JADX INFO: renamed from: com.facebook.react.views.view.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19978a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19978a = iArr;
        }
    }

    private C5005d() {
    }

    /* JADX INFO: renamed from: a */
    public static final Drawable m21924a(Context context, ReadableMap drawableDescriptionDict) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawableDescriptionDict, "drawableDescriptionDict");
        String string = drawableDescriptionDict.getString("type");
        if (!Intrinsics.m34617b("ThemeAttrAndroid", string)) {
            if (Intrinsics.m34617b("RippleAndroid", string)) {
                C5005d c5005d = f19976a;
                return c5005d.m21931h(drawableDescriptionDict, c5005d.m21930g(context, drawableDescriptionDict));
            }
            throw new JSApplicationIllegalArgumentException("Invalid type for android drawable: " + string);
        }
        String string2 = drawableDescriptionDict.getString("attribute");
        if (string2 == null) {
            throw new JSApplicationIllegalArgumentException("JS description missing 'attribute' field");
        }
        C5005d c5005d2 = f19976a;
        int iM21925b = c5005d2.m21925b(context, string2);
        if (context.getTheme().resolveAttribute(iM21925b, f19977b, true)) {
            return c5005d2.m21931h(drawableDescriptionDict, c5005d2.m21927d(context));
        }
        throw new JSApplicationIllegalArgumentException("Attribute " + string2 + " with id " + iM21925b + " couldn't be resolved into a drawable");
    }

    /* JADX INFO: renamed from: b */
    private final int m21925b(Context context, String str) {
        if (Intrinsics.m34617b("selectableItemBackground", str)) {
            return R.attr.selectableItemBackground;
        }
        return Intrinsics.m34617b("selectableItemBackgroundBorderless", str) ? R.attr.selectableItemBackgroundBorderless : context.getResources().getIdentifier(str, "attr", "android");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX INFO: renamed from: c */
    private final Integer m21926c(Context context, ReadableMap readableMap) {
        Object objValueOf;
        if (!readableMap.hasKey("color") || readableMap.isNull("color")) {
            objValueOf = null;
        } else {
            int i10 = a.f19978a[readableMap.getType("color").ordinal()];
            if (i10 == 1) {
                objValueOf = Double.valueOf(readableMap.getDouble("color"));
            } else if (i10 != 2) {
                objValueOf = null;
            } else {
                objValueOf = readableMap.getMap("color");
            }
        }
        try {
            return ColorPropConverter.getColor(objValueOf, context);
        } catch (JSApplicationCausedNativeException e10) {
            AbstractC1026a.m3947I("ReactNative", e10, "android_ripple: color resource not found, using colorControlHighlight", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final Drawable m21927d(Context context) {
        return context.getResources().getDrawable(f19977b.resourceId, context.getTheme());
    }

    /* JADX INFO: renamed from: e */
    private final int m21928e(Context context) {
        Resources.Theme theme = context.getTheme();
        TypedValue typedValue = f19977b;
        if (theme.resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
            return context.getResources().getColor(typedValue.resourceId, context.getTheme());
        }
        throw new JSApplicationIllegalArgumentException("Attribute colorControlHighlight couldn't be resolved into a drawable");
    }

    /* JADX INFO: renamed from: f */
    private final Drawable m21929f(ReadableMap readableMap) {
        if (readableMap.hasKey("borderless") && !readableMap.isNull("borderless") && readableMap.getBoolean("borderless")) {
            return null;
        }
        return new ColorDrawable(-1);
    }

    /* JADX INFO: renamed from: g */
    private final RippleDrawable m21930g(Context context, ReadableMap readableMap) {
        Integer numM21926c = m21926c(context, readableMap);
        int iIntValue = numM21926c != null ? numM21926c.intValue() : m21928e(context);
        if (numM21926c != null && readableMap.hasKey("alpha") && !readableMap.isNull("alpha")) {
            iIntValue = Color.argb(AbstractC9503a.m40370b(((double) Color.alpha(iIntValue)) * AbstractC8056f.m34714i(readableMap.getDouble("alpha"), 0.0d, 1.0d)), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        }
        return new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{iIntValue}), null, m21929f(readableMap));
    }

    /* JADX INFO: renamed from: h */
    private final Drawable m21931h(ReadableMap readableMap, Drawable drawable) {
        if (readableMap.hasKey("rippleRadius") && (drawable instanceof RippleDrawable)) {
            ((RippleDrawable) drawable).setRadius((int) C4878z.m21280h(readableMap.getDouble("rippleRadius")));
        }
        return drawable;
    }
}
