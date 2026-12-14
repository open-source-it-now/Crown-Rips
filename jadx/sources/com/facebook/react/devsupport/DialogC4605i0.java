package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.react.AbstractC4775o;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p024C.C0226e;
import p156N.AbstractC1618W;
import p156N.C1669x0;
import p156N.InterfaceC1593F;

/* JADX INFO: renamed from: com.facebook.react.devsupport.i0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC4605i0 extends Dialog {

    /* JADX INFO: renamed from: a */
    private final View f18570a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC4605i0(Activity context, View view) {
        super(context, AbstractC4775o.f19024b);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18570a = view;
        requestWindowFeature(1);
        if (view != null) {
            setContentView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final C1669x0 m20369c(int i10, View view, C1669x0 windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        C0226e c0226eM6400f = windowInsets.m6400f(i10);
        Intrinsics.checkNotNullExpressionValue(c0226eM6400f, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.m34620e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).setMargins(c0226eM6400f.f886a, c0226eM6400f.f887b, c0226eM6400f.f888c, c0226eM6400f.f889d);
        return C1669x0.f5461b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final C1669x0 m20370d(Function2 function2, View p10, C1669x0 p11) {
        Intrinsics.checkNotNullParameter(p10, "p0");
        Intrinsics.checkNotNullParameter(p11, "p1");
        return (C1669x0) function2.invoke(p10, p11);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        View view = this.f18570a;
        if (view != null) {
            final int iM6462h = C1669x0.o.m6462h() | C1669x0.o.m6456b();
            final Function2 function2 = new Function2() { // from class: com.facebook.react.devsupport.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DialogC4605i0.m20369c(iM6462h, (View) obj, (C1669x0) obj2);
                }
            };
            AbstractC1618W.m6128u0(view, new InterfaceC1593F() { // from class: com.facebook.react.devsupport.h0
                @Override // p156N.InterfaceC1593F
                /* JADX INFO: renamed from: a */
                public final C1669x0 mo1123a(View view2, C1669x0 c1669x0) {
                    return DialogC4605i0.m20370d(function2, view2, c1669x0);
                }
            });
        }
    }
}
