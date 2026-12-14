package com.facebook.react.uimanager;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.uimanager.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4856l {

    /* JADX INFO: renamed from: a */
    public static final C4856l f19315a = new C4856l();

    private C4856l() {
    }

    /* JADX INFO: renamed from: b */
    private final ColorMatrix m21153b(float f10) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(f10, f10, f10, 1.0f);
        return colorMatrix;
    }

    /* JADX INFO: renamed from: d */
    private final RenderEffect m21154d(ColorMatrix colorMatrix, RenderEffect renderEffect) {
        if (renderEffect == null) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            Intrinsics.m34619d(renderEffectCreateColorFilterEffect);
            return renderEffectCreateColorFilterEffect;
        }
        RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix), renderEffect);
        Intrinsics.m34619d(renderEffectCreateColorFilterEffect2);
        return renderEffectCreateColorFilterEffect2;
    }

    /* JADX INFO: renamed from: e */
    private final ColorMatrix m21155e(float f10) {
        float f11 = JfifUtil.MARKER_FIRST_BYTE * ((-(f10 / 2.0f)) + 0.5f);
        return new ColorMatrix(new float[]{f10, 0.0f, 0.0f, 0.0f, f11, 0.0f, f10, 0.0f, 0.0f, f11, 0.0f, 0.0f, f10, 0.0f, f11, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    /* JADX INFO: renamed from: h */
    private final ColorMatrix m21156h(float f10) {
        float f11 = 1 - f10;
        float f12 = 0.7152f - (f11 * 0.7152f);
        float f13 = 0.0722f - (f11 * 0.0722f);
        float f14 = 0.2126f - (f11 * 0.2126f);
        return new ColorMatrix(new float[]{(0.7874f * f11) + 0.2126f, f12, f13, 0.0f, 0.0f, f14, (0.2848f * f11) + 0.7152f, f13, 0.0f, 0.0f, f14, f12, (f11 * 0.9278f) + 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    /* JADX INFO: renamed from: j */
    private final ColorMatrix m21157j(float f10) {
        double radians = Math.toRadians(f10);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f11 = 0.715f - (fCos * 0.715f);
        float f12 = fSin * 0.715f;
        float f13 = 0.072f - (fCos * 0.072f);
        float f14 = 0.213f - (fCos * 0.213f);
        return new ColorMatrix(new float[]{((fCos * 0.787f) + 0.213f) - (fSin * 0.213f), f11 - f12, (fSin * 0.928f) + f13, 0.0f, 0.0f, (0.143f * fSin) + f14, (0.285f * fCos) + 0.715f + (0.14f * fSin), f13 - (0.283f * fSin), 0.0f, 0.0f, f14 - (0.787f * fSin), f11 + f12, (fCos * 0.928f) + 0.072f + (fSin * 0.072f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    /* JADX INFO: renamed from: l */
    private final ColorMatrix m21158l(float f10) {
        float f11 = 1 - (2 * f10);
        float f12 = f10 * JfifUtil.MARKER_FIRST_BYTE;
        return new ColorMatrix(new float[]{f11, 0.0f, 0.0f, 0.0f, f12, 0.0f, f11, 0.0f, 0.0f, f12, 0.0f, 0.0f, f11, 0.0f, f12, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    /* JADX INFO: renamed from: p */
    private final ColorMatrix m21159p(float f10) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(f10);
        return colorMatrix;
    }

    /* JADX INFO: renamed from: r */
    private final ColorMatrix m21160r(float f10) {
        float f11 = 1 - f10;
        return new ColorMatrix(new float[]{(0.607f * f11) + 0.393f, 0.769f - (f11 * 0.769f), 0.189f - (f11 * 0.189f), 0.0f, 0.0f, 0.349f - (f11 * 0.349f), (0.314f * f11) + 0.686f, 0.168f - (f11 * 0.168f), 0.0f, 0.0f, 0.272f - (f11 * 0.272f), 0.534f - (f11 * 0.534f), (f11 * 0.869f) + 0.131f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m21161t(ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            return false;
        }
        int size = readableArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = readableArray.getMap(i10);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            String key = map.getEntryIterator().next().getKey();
            if (Intrinsics.m34617b(key, "blur") || Intrinsics.m34617b(key, "dropShadow")) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: v */
    public static final ColorMatrixColorFilter m21162v(ReadableArray readableArray) {
        ColorMatrix colorMatrixM21159p;
        if (readableArray == null) {
            return null;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        int size = readableArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = readableArray.getMap(i10);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String key = next.getKey();
            Object value = next.getValue();
            Intrinsics.m34620e(value, "null cannot be cast to non-null type kotlin.Double");
            float fDoubleValue = (float) ((Double) value).doubleValue();
            switch (key.hashCode()) {
                case -2114203985:
                    if (!key.equals("saturate")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixM21159p = f19315a.m21159p(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixM21159p);
                    break;
                    break;
                case -1267206133:
                    if (!key.equals("opacity")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixM21159p = f19315a.m21171n(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixM21159p);
                    break;
                    break;
                case -1183703082:
                    if (!key.equals("invert")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixM21159p = f19315a.m21158l(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixM21159p);
                    break;
                    break;
                case -905411385:
                    if (!key.equals("grayscale")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixM21159p = f19315a.m21156h(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixM21159p);
                    break;
                    break;
                case -566947070:
                    if (!key.equals("contrast")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixM21159p = f19315a.m21155e(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixM21159p);
                    break;
                    break;
                case 109324790:
                    if (!key.equals("sepia")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixM21159p = f19315a.m21160r(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixM21159p);
                    break;
                    break;
                case 648162385:
                    if (!key.equals("brightness")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixM21159p = f19315a.m21153b(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixM21159p);
                    break;
                    break;
                case 650888307:
                    if (!key.equals("hueRotate")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixM21159p = f19315a.m21157j(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixM21159p);
                    break;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid color matrix filter: " + key);
            }
        }
        return new ColorMatrixColorFilter(colorMatrix);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: w */
    public static final RenderEffect m21163w(ReadableArray readableArray) {
        RenderEffect renderEffectM21173q = null;
        if (readableArray == null) {
            return null;
        }
        int size = readableArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = readableArray.getMap(i10);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String key = next.getKey();
            switch (key.hashCode()) {
                case -2114203985:
                    if (!key.equals("saturate")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l = f19315a;
                    Object value = next.getValue();
                    Intrinsics.m34620e(value, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectM21173q = c4856l.m21173q((float) ((Double) value).doubleValue(), renderEffectM21173q);
                    break;
                    break;
                case -1267206133:
                    if (!key.equals("opacity")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l2 = f19315a;
                    Object value2 = next.getValue();
                    Intrinsics.m34620e(value2, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectM21173q = c4856l2.m21172o((float) ((Double) value2).doubleValue(), renderEffectM21173q);
                    break;
                    break;
                case -1183703082:
                    if (!key.equals("invert")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l3 = f19315a;
                    Object value3 = next.getValue();
                    Intrinsics.m34620e(value3, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectM21173q = c4856l3.m21170m((float) ((Double) value3).doubleValue(), renderEffectM21173q);
                    break;
                    break;
                case -905411385:
                    if (!key.equals("grayscale")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l4 = f19315a;
                    Object value4 = next.getValue();
                    Intrinsics.m34620e(value4, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectM21173q = c4856l4.m21168i((float) ((Double) value4).doubleValue(), renderEffectM21173q);
                    break;
                    break;
                case -566947070:
                    if (!key.equals("contrast")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l5 = f19315a;
                    Object value5 = next.getValue();
                    Intrinsics.m34620e(value5, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectM21173q = c4856l5.m21166f((float) ((Double) value5).doubleValue(), renderEffectM21173q);
                    break;
                    break;
                case 3027047:
                    if (!key.equals("blur")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l6 = f19315a;
                    Object value6 = next.getValue();
                    Intrinsics.m34620e(value6, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectM21173q = c4856l6.m21164a((float) ((Double) value6).doubleValue(), renderEffectM21173q);
                    break;
                    break;
                case 109324790:
                    if (!key.equals("sepia")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l7 = f19315a;
                    Object value7 = next.getValue();
                    Intrinsics.m34620e(value7, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectM21173q = c4856l7.m21174s((float) ((Double) value7).doubleValue(), renderEffectM21173q);
                    break;
                    break;
                case 648162385:
                    if (!key.equals("brightness")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l8 = f19315a;
                    Object value8 = next.getValue();
                    Intrinsics.m34620e(value8, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectM21173q = c4856l8.m21165c((float) ((Double) value8).doubleValue(), renderEffectM21173q);
                    break;
                    break;
                case 650888307:
                    if (!key.equals("hueRotate")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l9 = f19315a;
                    Object value9 = next.getValue();
                    Intrinsics.m34620e(value9, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectM21173q = c4856l9.m21169k((float) ((Double) value9).doubleValue(), renderEffectM21173q);
                    break;
                    break;
                case 906978543:
                    if (!key.equals("dropShadow")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    C4856l c4856l10 = f19315a;
                    Object value10 = next.getValue();
                    Intrinsics.m34620e(value10, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                    renderEffectM21173q = c4856l10.m21175u((ReadableMap) value10, renderEffectM21173q);
                    break;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid filter name: " + key);
            }
        }
        return renderEffectM21173q;
    }

    /* JADX INFO: renamed from: a */
    public final RenderEffect m21164a(float f10, RenderEffect renderEffect) {
        if (f10 <= 0.5d) {
            return null;
        }
        float fM21176x = m21176x(f10);
        return renderEffect == null ? RenderEffect.createBlurEffect(fM21176x, fM21176x, Shader.TileMode.DECAL) : RenderEffect.createBlurEffect(fM21176x, fM21176x, renderEffect, Shader.TileMode.DECAL);
    }

    /* JADX INFO: renamed from: c */
    public final RenderEffect m21165c(float f10, RenderEffect renderEffect) {
        return m21154d(m21153b(f10), renderEffect);
    }

    /* JADX INFO: renamed from: f */
    public final RenderEffect m21166f(float f10, RenderEffect renderEffect) {
        return m21154d(m21155e(f10), renderEffect);
    }

    /* JADX INFO: renamed from: g */
    public final RenderEffect m21167g(float f10, float f11, float f12, int i10, RenderEffect renderEffect) {
        RenderEffect renderEffectCreateOffsetEffect;
        RenderEffect renderEffectCreateOffsetEffect2;
        if (renderEffect == null) {
            renderEffectCreateOffsetEffect2 = RenderEffect.createOffsetEffect(0.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(renderEffectCreateOffsetEffect2, "createOffsetEffect(...)");
            renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(f10, f11);
            Intrinsics.checkNotNullExpressionValue(renderEffectCreateOffsetEffect, "createOffsetEffect(...)");
        } else {
            RenderEffect renderEffectCreateOffsetEffect3 = RenderEffect.createOffsetEffect(0.0f, 0.0f, renderEffect);
            Intrinsics.checkNotNullExpressionValue(renderEffectCreateOffsetEffect3, "createOffsetEffect(...)");
            renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(f10, f11, renderEffect);
            Intrinsics.checkNotNullExpressionValue(renderEffectCreateOffsetEffect, "createOffsetEffect(...)");
            renderEffectCreateOffsetEffect2 = renderEffectCreateOffsetEffect3;
        }
        RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i10, BlendMode.SRC_IN), renderEffectCreateOffsetEffect);
        Intrinsics.checkNotNullExpressionValue(renderEffectCreateColorFilterEffect, "createColorFilterEffect(...)");
        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(f12, f12, renderEffectCreateColorFilterEffect, Shader.TileMode.DECAL);
        Intrinsics.checkNotNullExpressionValue(renderEffectCreateBlurEffect, "createBlurEffect(...)");
        RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(renderEffectCreateBlurEffect, renderEffectCreateOffsetEffect2, BlendMode.SRC_OVER);
        Intrinsics.checkNotNullExpressionValue(renderEffectCreateBlendModeEffect, "createBlendModeEffect(...)");
        return renderEffectCreateBlendModeEffect;
    }

    /* JADX INFO: renamed from: i */
    public final RenderEffect m21168i(float f10, RenderEffect renderEffect) {
        return m21154d(m21156h(f10), renderEffect);
    }

    /* JADX INFO: renamed from: k */
    public final RenderEffect m21169k(float f10, RenderEffect renderEffect) {
        return m21154d(m21157j(f10), renderEffect);
    }

    /* JADX INFO: renamed from: m */
    public final RenderEffect m21170m(float f10, RenderEffect renderEffect) {
        return m21154d(m21158l(f10), renderEffect);
    }

    /* JADX INFO: renamed from: n */
    public final ColorMatrix m21171n(float f10) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(1.0f, 1.0f, 1.0f, f10);
        return colorMatrix;
    }

    /* JADX INFO: renamed from: o */
    public final RenderEffect m21172o(float f10, RenderEffect renderEffect) {
        return m21154d(m21171n(f10), renderEffect);
    }

    /* JADX INFO: renamed from: q */
    public final RenderEffect m21173q(float f10, RenderEffect renderEffect) {
        return m21154d(m21159p(f10), renderEffect);
    }

    /* JADX INFO: renamed from: s */
    public final RenderEffect m21174s(float f10, RenderEffect renderEffect) {
        return m21154d(m21160r(f10), renderEffect);
    }

    /* JADX INFO: renamed from: u */
    public final RenderEffect m21175u(ReadableMap filterValues, RenderEffect renderEffect) {
        Intrinsics.checkNotNullParameter(filterValues, "filterValues");
        C4878z c4878z = C4878z.f19384a;
        return m21167g(c4878z.m21286a(filterValues.getDouble("offsetX")), c4878z.m21286a(filterValues.getDouble("offsetY")), filterValues.hasKey("standardDeviation") ? m21176x((float) filterValues.getDouble("standardDeviation")) : 0.0f, filterValues.hasKey("color") ? filterValues.getInt("color") : -16777216, renderEffect);
    }

    /* JADX INFO: renamed from: x */
    public final float m21176x(float f10) {
        float fM21281i = C4878z.m21281i(f10);
        if (fM21281i > 0.5f) {
            return (fM21281i - 0.5f) / 0.57735f;
        }
        return 0.0f;
    }
}
