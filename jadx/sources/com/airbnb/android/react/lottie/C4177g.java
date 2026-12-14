package com.airbnb.android.react.lottie;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p156N.AbstractC1618W;
import p217S0.C2276j;
import p217S0.C2277k;
import p217S0.EnumC2265a0;
import p555t3.C9037c;

/* JADX INFO: renamed from: com.airbnb.android.react.lottie.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4177g {

    /* JADX INFO: renamed from: a */
    public static final C4177g f16974a = new C4177g();

    /* JADX INFO: renamed from: com.airbnb.android.react.lottie.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f16975a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C2276j f16976b;

        a(boolean z10, C2276j c2276j) {
            this.f16975a = z10;
            this.f16976b = c2276j;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            C2276j c2276j = (C2276j) v10;
            if (this.f16975a) {
                this.f16976b.m8879u();
            } else {
                this.f16976b.m8880v();
            }
            c2276j.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            ((C2276j) v10).removeOnAttachStateChangeListener(this);
        }
    }

    private C4177g() {
    }

    /* JADX INFO: renamed from: A */
    public static final void m18749A(boolean z10, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18797m(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: B */
    public static final void m18750B(float f10, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18798n(Float.valueOf(f10));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX INFO: renamed from: C */
    public static final void m18751C(String str, C4178h viewManager) {
        EnumC2265a0 enumC2265a0;
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        if (str == null) {
            enumC2265a0 = null;
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != 165298699) {
                if (iHashCode != 899536360) {
                    if (iHashCode == 2101957031 && str.equals("SOFTWARE")) {
                        enumC2265a0 = EnumC2265a0.SOFTWARE;
                    } else {
                        enumC2265a0 = null;
                    }
                } else if (str.equals("HARDWARE")) {
                    enumC2265a0 = EnumC2265a0.HARDWARE;
                } else {
                    enumC2265a0 = null;
                }
            } else if (str.equals("AUTOMATIC")) {
                enumC2265a0 = EnumC2265a0.AUTOMATIC;
            } else {
                enumC2265a0 = null;
            }
        }
        viewManager.m18799o(enumC2265a0);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX INFO: renamed from: D */
    public static final void m18752D(String str, C4178h viewManager) {
        ImageView.ScaleType scaleType;
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        if (str == null) {
            scaleType = null;
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612 && str.equals("contain")) {
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                    } else {
                        scaleType = null;
                    }
                } else if (str.equals("cover")) {
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                } else {
                    scaleType = null;
                }
            } else if (str.equals("center")) {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            } else {
                scaleType = null;
            }
        }
        viewManager.m18800p(scaleType);
    }

    /* JADX INFO: renamed from: E */
    public static final void m18753E(String str, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18801q(str);
        viewManager.m18786a();
    }

    /* JADX INFO: renamed from: F */
    public static final void m18754F(String str, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18787c(str);
        viewManager.m18786a();
    }

    /* JADX INFO: renamed from: G */
    public static final void m18755G(String str, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        if (str != null && !StringsKt.m34864Q(str, ".", false, 2, null)) {
            str = str + ".json";
        }
        viewManager.m18788d(str);
        viewManager.m18786a();
    }

    /* JADX INFO: renamed from: H */
    public static final void m18756H(String str, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18789e(str);
        viewManager.m18786a();
    }

    /* JADX INFO: renamed from: I */
    public static final void m18757I(double d10, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18802r(Float.valueOf((float) d10));
    }

    /* JADX INFO: renamed from: J */
    public static final void m18758J(ReadableArray readableArray, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18803s(readableArray);
    }

    /* JADX INFO: renamed from: e */
    public static final C2276j m18763e(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2276j c2276j = new C2276j(context);
        c2276j.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        return c2276j;
    }

    /* JADX INFO: renamed from: f */
    public static final Map m18764f() {
        return C9037c.m38748e("topAnimationFinish", C9037c.m38746c("registrationName", "onAnimationFinish"), "topAnimationFailure", C9037c.m38746c("registrationName", "onAnimationFailure"), "topAnimationLoaded", C9037c.m38746c("registrationName", "onAnimationLoaded"));
    }

    /* JADX INFO: renamed from: g */
    public static final Map m18765g() {
        return C9037c.m38744a().m38750b("VERSION", 1).m38749a();
    }

    /* JADX INFO: renamed from: h */
    public static final void m18766h(final C2276j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.airbnb.android.react.lottie.f
            @Override // java.lang.Runnable
            public final void run() {
                C4177g.m18767i(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m18767i(C2276j c2276j) {
        if (AbstractC1618W.m6074N(c2276j)) {
            c2276j.m8878t();
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m18768j(final C2276j view, final int i10, final int i11) {
        Intrinsics.checkNotNullParameter(view, "view");
        final boolean z10 = (i10 == -1 || i11 == -1) ? false : true;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.airbnb.android.react.lottie.e
            @Override // java.lang.Runnable
            public final void run() {
                C4177g.m18769k(z10, i10, i11, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m18769k(boolean z10, int i10, int i11, C2276j c2276j) {
        if (!z10) {
            C2277k composition = c2276j.getComposition();
            Integer numValueOf = composition != null ? Integer.valueOf((int) composition.m8905p()) : null;
            C2277k composition2 = c2276j.getComposition();
            Integer numValueOf2 = composition2 != null ? Integer.valueOf((int) composition2.m8895f()) : null;
            int minFrame = (int) c2276j.getMinFrame();
            int maxFrame = (int) c2276j.getMaxFrame();
            if (numValueOf != null && numValueOf2 != null && (minFrame != numValueOf.intValue() || maxFrame != numValueOf2.intValue())) {
                c2276j.m8871C(numValueOf.intValue(), numValueOf2.intValue());
            }
        } else if (i10 > i11) {
            c2276j.m8871C(i11, i10);
            if (c2276j.getSpeed() > 0.0f) {
                c2276j.m8881w();
            }
        } else {
            c2276j.m8871C(i10, i11);
            if (c2276j.getSpeed() < 0.0f) {
                c2276j.m8881w();
            }
        }
        if (!AbstractC1618W.m6074N(c2276j)) {
            c2276j.addOnAttachStateChangeListener(new a(z10, c2276j));
        } else if (z10) {
            c2276j.m8879u();
        } else {
            c2276j.m8880v();
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m18770l(final C2276j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.airbnb.android.react.lottie.c
            @Override // java.lang.Runnable
            public final void run() {
                C4177g.m18771m(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m18771m(C2276j c2276j) {
        if (AbstractC1618W.m6074N(c2276j)) {
            c2276j.m8875l();
            c2276j.setProgress(0.0f);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m18772n(final C2276j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.airbnb.android.react.lottie.d
            @Override // java.lang.Runnable
            public final void run() {
                C4177g.m18773o(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m18773o(C2276j c2276j) {
        if (AbstractC1618W.m6074N(c2276j)) {
            c2276j.m8880v();
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m18774p(C2276j view, Throwable error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(error, "error");
        Context context = view.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        C4831X c4831x = (C4831X) context;
        EventDispatcher eventDispatcherM21110c = C4837b0.m21110c(c4831x, view.getId());
        if (eventDispatcherM21110c != null) {
            eventDispatcherM21110c.mo21136b(new C4180j(c4831x.m21062c(), view.getId(), error));
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m18775q(C2276j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        C4831X c4831x = (C4831X) context;
        EventDispatcher eventDispatcherM21110c = C4837b0.m21110c(c4831x, view.getId());
        if (eventDispatcherM21110c != null) {
            eventDispatcherM21110c.mo21136b(new C4182l(c4831x.m21062c(), view.getId()));
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m18776r(C2276j view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        C4831X c4831x = (C4831X) context;
        EventDispatcher eventDispatcherM21110c = C4837b0.m21110c(c4831x, view.getId());
        if (eventDispatcherM21110c != null) {
            eventDispatcherM21110c.mo21136b(new C4181k(c4831x.m21062c(), view.getId(), z10));
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m18777s(boolean z10, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18790f(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: t */
    public static final void m18778t(boolean z10, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18791g(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: u */
    public static final void m18779u(C2276j view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setCacheComposition(z10);
    }

    /* JADX INFO: renamed from: v */
    public static final void m18780v(ReadableArray readableArray, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18792h(readableArray);
    }

    /* JADX INFO: renamed from: w */
    public static final void m18781w(boolean z10, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18793i(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: x */
    public static final void m18782x(boolean z10, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18794j(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: y */
    public static final void m18783y(boolean z10, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18796l(z10 ? 2 : 1);
    }

    /* JADX INFO: renamed from: z */
    public static final void m18784z(String str, C4178h viewManager) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        viewManager.m18795k(str);
    }
}
