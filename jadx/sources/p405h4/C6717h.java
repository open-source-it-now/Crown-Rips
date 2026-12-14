package p405h4;

import android.content.Context;
import android.graphics.RectF;
import com.facebook.react.modules.i18nmanager.C4734a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h4.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6717h {

    /* JADX INFO: renamed from: a */
    private final Float[] f26569a = new Float[EnumC6729t.values().length];

    /* JADX INFO: renamed from: a */
    public final RectF m29486a(int i10, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float fFloatValue = 0.0f;
        if (i10 == 0) {
            Float f10 = this.f26569a[EnumC6729t.START.ordinal()];
            float fFloatValue2 = (f10 == null && (f10 = this.f26569a[EnumC6729t.LEFT.ordinal()]) == null && (f10 = this.f26569a[EnumC6729t.HORIZONTAL.ordinal()]) == null && (f10 = this.f26569a[EnumC6729t.ALL.ordinal()]) == null) ? 0.0f : f10.floatValue();
            Float f11 = this.f26569a[EnumC6729t.BLOCK_START.ordinal()];
            float fFloatValue3 = (f11 == null && (f11 = this.f26569a[EnumC6729t.TOP.ordinal()]) == null && (f11 = this.f26569a[EnumC6729t.BLOCK.ordinal()]) == null && (f11 = this.f26569a[EnumC6729t.VERTICAL.ordinal()]) == null && (f11 = this.f26569a[EnumC6729t.ALL.ordinal()]) == null) ? 0.0f : f11.floatValue();
            Float f12 = this.f26569a[EnumC6729t.END.ordinal()];
            float fFloatValue4 = (f12 == null && (f12 = this.f26569a[EnumC6729t.RIGHT.ordinal()]) == null && (f12 = this.f26569a[EnumC6729t.HORIZONTAL.ordinal()]) == null && (f12 = this.f26569a[EnumC6729t.ALL.ordinal()]) == null) ? 0.0f : f12.floatValue();
            Float f13 = this.f26569a[EnumC6729t.BLOCK_END.ordinal()];
            if (f13 == null && (f13 = this.f26569a[EnumC6729t.BOTTOM.ordinal()]) == null && (f13 = this.f26569a[EnumC6729t.BLOCK.ordinal()]) == null && (f13 = this.f26569a[EnumC6729t.VERTICAL.ordinal()]) == null) {
                Float f14 = this.f26569a[EnumC6729t.ALL.ordinal()];
                if (f14 != null) {
                    fFloatValue = f14.floatValue();
                }
            } else {
                fFloatValue = f13.floatValue();
            }
            return new RectF(fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue);
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Expected resolved layout direction");
        }
        if (C4734a.f18910a.m20693b().m20688d(context)) {
            Float f15 = this.f26569a[EnumC6729t.END.ordinal()];
            float fFloatValue5 = (f15 == null && (f15 = this.f26569a[EnumC6729t.RIGHT.ordinal()]) == null && (f15 = this.f26569a[EnumC6729t.HORIZONTAL.ordinal()]) == null && (f15 = this.f26569a[EnumC6729t.ALL.ordinal()]) == null) ? 0.0f : f15.floatValue();
            Float f16 = this.f26569a[EnumC6729t.BLOCK_START.ordinal()];
            float fFloatValue6 = (f16 == null && (f16 = this.f26569a[EnumC6729t.TOP.ordinal()]) == null && (f16 = this.f26569a[EnumC6729t.BLOCK.ordinal()]) == null && (f16 = this.f26569a[EnumC6729t.VERTICAL.ordinal()]) == null && (f16 = this.f26569a[EnumC6729t.ALL.ordinal()]) == null) ? 0.0f : f16.floatValue();
            Float f17 = this.f26569a[EnumC6729t.START.ordinal()];
            float fFloatValue7 = (f17 == null && (f17 = this.f26569a[EnumC6729t.LEFT.ordinal()]) == null && (f17 = this.f26569a[EnumC6729t.HORIZONTAL.ordinal()]) == null && (f17 = this.f26569a[EnumC6729t.ALL.ordinal()]) == null) ? 0.0f : f17.floatValue();
            Float f18 = this.f26569a[EnumC6729t.BLOCK_END.ordinal()];
            if (f18 == null && (f18 = this.f26569a[EnumC6729t.BOTTOM.ordinal()]) == null && (f18 = this.f26569a[EnumC6729t.BLOCK.ordinal()]) == null && (f18 = this.f26569a[EnumC6729t.VERTICAL.ordinal()]) == null) {
                Float f19 = this.f26569a[EnumC6729t.ALL.ordinal()];
                if (f19 != null) {
                    fFloatValue = f19.floatValue();
                }
            } else {
                fFloatValue = f18.floatValue();
            }
            return new RectF(fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue);
        }
        Float f20 = this.f26569a[EnumC6729t.END.ordinal()];
        float fFloatValue8 = (f20 == null && (f20 = this.f26569a[EnumC6729t.LEFT.ordinal()]) == null && (f20 = this.f26569a[EnumC6729t.HORIZONTAL.ordinal()]) == null && (f20 = this.f26569a[EnumC6729t.ALL.ordinal()]) == null) ? 0.0f : f20.floatValue();
        Float f21 = this.f26569a[EnumC6729t.BLOCK_START.ordinal()];
        float fFloatValue9 = (f21 == null && (f21 = this.f26569a[EnumC6729t.TOP.ordinal()]) == null && (f21 = this.f26569a[EnumC6729t.BLOCK.ordinal()]) == null && (f21 = this.f26569a[EnumC6729t.VERTICAL.ordinal()]) == null && (f21 = this.f26569a[EnumC6729t.ALL.ordinal()]) == null) ? 0.0f : f21.floatValue();
        Float f22 = this.f26569a[EnumC6729t.START.ordinal()];
        float fFloatValue10 = (f22 == null && (f22 = this.f26569a[EnumC6729t.RIGHT.ordinal()]) == null && (f22 = this.f26569a[EnumC6729t.HORIZONTAL.ordinal()]) == null && (f22 = this.f26569a[EnumC6729t.ALL.ordinal()]) == null) ? 0.0f : f22.floatValue();
        Float f23 = this.f26569a[EnumC6729t.BLOCK_END.ordinal()];
        if (f23 == null && (f23 = this.f26569a[EnumC6729t.BOTTOM.ordinal()]) == null && (f23 = this.f26569a[EnumC6729t.BLOCK.ordinal()]) == null && (f23 = this.f26569a[EnumC6729t.VERTICAL.ordinal()]) == null) {
            Float f24 = this.f26569a[EnumC6729t.ALL.ordinal()];
            if (f24 != null) {
                fFloatValue = f24.floatValue();
            }
        } else {
            fFloatValue = f23.floatValue();
        }
        return new RectF(fFloatValue8, fFloatValue9, fFloatValue10, fFloatValue);
    }

    /* JADX INFO: renamed from: b */
    public final void m29487b(EnumC6729t edge, Float f10) {
        Intrinsics.checkNotNullParameter(edge, "edge");
        this.f26569a[edge.ordinal()] = f10;
    }
}
