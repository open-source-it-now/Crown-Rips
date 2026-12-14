package com.facebook.react.views.image;

import android.graphics.Matrix;
import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p379f2.AbstractC6440p;
import p379f2.InterfaceC6441q;

/* JADX INFO: renamed from: com.facebook.react.views.image.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4897j extends AbstractC6440p {

    /* JADX INFO: renamed from: l */
    public static final a f19450l = new a(null);

    /* JADX INFO: renamed from: m */
    private static final InterfaceC6441q f19451m = new C4897j();

    /* JADX INFO: renamed from: com.facebook.react.views.image.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC6441q m21334a() {
            return C4897j.f19451m;
        }

        private a() {
        }
    }

    @Override // p379f2.AbstractC6440p
    /* JADX INFO: renamed from: b */
    public void mo21333b(Matrix outTransform, Rect parentRect, int i10, int i11, float f10, float f11, float f12, float f13) {
        Intrinsics.checkNotNullParameter(outTransform, "outTransform");
        Intrinsics.checkNotNullParameter(parentRect, "parentRect");
        float f14 = AbstractC8056f.m34711f(Math.min(f12, f13), 1.0f);
        float f15 = parentRect.left;
        float f16 = parentRect.top;
        outTransform.setScale(f14, f14);
        outTransform.postTranslate(Math.round(f15), Math.round(f16));
    }

    public String toString() {
        return "start_inside";
    }
}
