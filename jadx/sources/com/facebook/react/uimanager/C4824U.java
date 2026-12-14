package com.facebook.react.uimanager;

import android.graphics.Point;
import android.view.View;
import com.facebook.react.views.view.WindowUtilKt;
import kotlin.jvm.internal.Intrinsics;
import p024C.C0226e;
import p156N.AbstractC1618W;
import p156N.C1669x0;
import p353d3.AbstractC6007a;

/* JADX INFO: renamed from: com.facebook.react.uimanager.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4824U {

    /* JADX INFO: renamed from: a */
    public static final C4824U f19269a = new C4824U();

    private C4824U() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4821T m21052a(View reactView) {
        Intrinsics.checkNotNullParameter(reactView, "reactView");
        View view = reactView;
        while (!(view instanceof InterfaceC4821T)) {
            Object parent = view.getParent();
            if (parent == null) {
                return null;
            }
            AbstractC6007a.m25535a(parent instanceof View);
            view = (View) parent;
        }
        return (InterfaceC4821T) view;
    }

    /* JADX INFO: renamed from: b */
    public static final Point m21053b(View v10) {
        C1669x0 c1669x0M6064D;
        Intrinsics.checkNotNullParameter(v10, "v");
        int[] iArr = new int[2];
        v10.getLocationInWindow(iArr);
        if (!WindowUtilKt.isEdgeToEdgeFeatureFlagOn() && (c1669x0M6064D = AbstractC1618W.m6064D(v10)) != null) {
            C0226e c0226eM6400f = c1669x0M6064D.m6400f(C1669x0.o.m6461g() | C1669x0.o.m6456b());
            Intrinsics.checkNotNullExpressionValue(c0226eM6400f, "getInsets(...)");
            iArr[0] = iArr[0] - c0226eM6400f.f886a;
            iArr[1] = iArr[1] - c0226eM6400f.f887b;
        }
        return new Point(iArr[0], iArr[1]);
    }
}
