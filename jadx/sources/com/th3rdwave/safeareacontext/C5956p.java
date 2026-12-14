package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C4871s0;
import com.facebook.react.uimanager.C4873u;
import kotlin.jvm.internal.Intrinsics;
import p342c4.InterfaceC4074b;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5956p extends C4873u {

    /* JADX INFO: renamed from: o */
    private final float[] f22753o;

    /* JADX INFO: renamed from: p */
    private final float[] f22754p;

    /* JADX INFO: renamed from: q */
    private boolean f22755q;

    public C5956p() {
        int[] iArr = C4871s0.f19354c;
        this.f22753o = new float[iArr.length];
        this.f22754p = new float[iArr.length];
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f22753o[i10] = Float.NaN;
            this.f22754p[i10] = Float.NaN;
        }
    }

    @Override // com.facebook.react.uimanager.C4873u
    @InterfaceC4074b(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i10, Dynamic margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
        this.f22754p[C4871s0.f19354c[i10]] = margin.getType() == ReadableType.Number ? (float) margin.asDouble() : Float.NaN;
        super.setMargins(i10, margin);
        this.f22755q = true;
    }

    @Override // com.facebook.react.uimanager.C4873u
    @InterfaceC4074b(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i10, Dynamic padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f22753o[C4871s0.f19354c[i10]] = padding.getType() == ReadableType.Number ? (float) padding.asDouble() : Float.NaN;
        super.setPaddings(i10, padding);
        this.f22755q = true;
    }
}
