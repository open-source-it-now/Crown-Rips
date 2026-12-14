package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import io.sentry.C6937E1;
import io.sentry.C6950H;
import io.sentry.C7410e;
import io.sentry.C7423f4;
import io.sentry.C7439h4;
import io.sentry.EnumC7034X3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7477j0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.internal.gestures.C7469b;
import io.sentry.protocol.EnumC7544H;
import io.sentry.util.AbstractC7675H;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class GestureDetectorOnGestureListenerC7149g implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a */
    private final WeakReference f28172a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7046a0 f28173b;

    /* JADX INFO: renamed from: c */
    private final SentryAndroidOptions f28174c;

    /* JADX INFO: renamed from: d */
    private C7469b f28175d = null;

    /* JADX INFO: renamed from: e */
    private InterfaceC7477j0 f28176e = null;

    /* JADX INFO: renamed from: f */
    private b f28177f = b.Unknown;

    /* JADX INFO: renamed from: g */
    private final c f28178g = new c(null);

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f28179a;

        static {
            int[] iArr = new int[b.values().length];
            f28179a = iArr;
            try {
                iArr[b.Click.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28179a[b.Scroll.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28179a[b.Swipe.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28179a[b.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        Click,
        Scroll,
        Swipe,
        Unknown
    }

    public GestureDetectorOnGestureListenerC7149g(Activity activity, InterfaceC7046a0 interfaceC7046a0, SentryAndroidOptions sentryAndroidOptions) {
        this.f28172a = new WeakReference(activity);
        this.f28173b = interfaceC7046a0;
        this.f28174c = sentryAndroidOptions;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m31168b(GestureDetectorOnGestureListenerC7149g gestureDetectorOnGestureListenerC7149g, InterfaceC7035Y interfaceC7035Y, InterfaceC7477j0 interfaceC7477j0, InterfaceC7477j0 interfaceC7477j1) {
        if (interfaceC7477j1 != null) {
            gestureDetectorOnGestureListenerC7149g.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", interfaceC7477j0.getName());
        } else {
            gestureDetectorOnGestureListenerC7149g.getClass();
            interfaceC7035Y.mo30393O(interfaceC7477j0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m31170d(GestureDetectorOnGestureListenerC7149g gestureDetectorOnGestureListenerC7149g, InterfaceC7035Y interfaceC7035Y, InterfaceC7477j0 interfaceC7477j0) {
        if (interfaceC7477j0 == gestureDetectorOnGestureListenerC7149g.f28176e) {
            interfaceC7035Y.mo30417p();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m31171e(C7469b c7469b, b bVar, Map map, MotionEvent motionEvent) {
        if (this.f28174c.isEnableUserInteractionBreadcrumbs()) {
            String strM31174j = m31174j(bVar);
            C6950H c6950h = new C6950H();
            c6950h.m30447k("android:motionEvent", motionEvent);
            c6950h.m30447k("android:view", c7469b.m32290f());
            this.f28173b.mo30555f(C7410e.m32091E(strM31174j, c7469b.m32288d(), c7469b.m32285a(), c7469b.m32289e(), map), c6950h);
        }
    }

    /* JADX INFO: renamed from: h */
    private View m31172h(String str) {
        Activity activity = (Activity) this.f28172a.get();
        if (activity == null) {
            this.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Activity is null in " + str + ". No breadcrumb captured.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            this.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Window is null in " + str + ". No breadcrumb captured.", new Object[0]);
            return null;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            return decorView;
        }
        this.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "DecorView is null in " + str + ". No breadcrumb captured.", new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: i */
    private String m31173i(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: j */
    private static String m31174j(b bVar) {
        int i10 = a.f28179a[bVar.ordinal()];
        if (i10 == 1) {
            return "click";
        }
        if (i10 != 2) {
            return i10 != 3 ? "unknown" : "swipe";
        }
        return "scroll";
    }

    /* JADX INFO: renamed from: l */
    private void m31175l(C7469b c7469b, b bVar) {
        boolean z10 = bVar == b.Click || !(bVar == this.f28177f && c7469b.equals(this.f28175d));
        if (!this.f28174c.isTracingEnabled() || !this.f28174c.isEnableUserInteractionTracing()) {
            if (z10) {
                if (this.f28174c.isEnableAutoTraceIdGeneration()) {
                    AbstractC7675H.m33353h(this.f28173b);
                }
                this.f28175d = c7469b;
                this.f28177f = bVar;
                return;
            }
            return;
        }
        Activity activity = (Activity) this.f28172a.get();
        if (activity == null) {
            this.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Activity is null, no transaction captured.", new Object[0]);
            return;
        }
        String strM32286b = c7469b.m32286b();
        InterfaceC7477j0 interfaceC7477j0 = this.f28176e;
        if (interfaceC7477j0 != null) {
            if (!z10 && !interfaceC7477j0.mo30504a()) {
                this.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "The view with id: " + strM32286b + " already has an ongoing transaction assigned. Rescheduling finish", new Object[0]);
                if (this.f28174c.getIdleTimeout() != null) {
                    this.f28176e.mo30518o();
                    return;
                }
                return;
            }
            m31179m(EnumC7034X3.OK);
        }
        String str = m31173i(activity) + "." + strM32286b;
        String str2 = "ui.action." + m31174j(bVar);
        C7439h4 c7439h4 = new C7439h4();
        c7439h4.m32270v(true);
        long deadlineTimeout = this.f28174c.getDeadlineTimeout();
        c7439h4.m32267s(deadlineTimeout <= 0 ? null : Long.valueOf(deadlineTimeout));
        c7439h4.m32268t(this.f28174c.getIdleTimeout());
        c7439h4.m30804i(true);
        c7439h4.m30802g("auto.ui.gesture_listener." + c7469b.m32287c());
        final InterfaceC7477j0 interfaceC7477j0Mo30558i = this.f28173b.mo30558i(new C7423f4(str, EnumC7544H.COMPONENT, str2), c7439h4);
        this.f28173b.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.core.internal.gestures.d
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                this.f28165a.m31176f(interfaceC7035Y, interfaceC7477j0Mo30558i);
            }
        });
        this.f28176e = interfaceC7477j0Mo30558i;
        this.f28175d = c7469b;
        this.f28177f = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: f */
    public void m31176f(final InterfaceC7035Y interfaceC7035Y, final InterfaceC7477j0 interfaceC7477j0) {
        interfaceC7035Y.mo30391M(new C6937E1.c() { // from class: io.sentry.android.core.internal.gestures.e
            @Override // io.sentry.C6937E1.c
            /* JADX INFO: renamed from: a */
            public final void mo30430a(InterfaceC7477j0 interfaceC7477j1) {
                GestureDetectorOnGestureListenerC7149g.m31168b(this.f28167a, interfaceC7035Y, interfaceC7477j0, interfaceC7477j1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: g */
    public void m31177g(final InterfaceC7035Y interfaceC7035Y) {
        interfaceC7035Y.mo30391M(new C6937E1.c() { // from class: io.sentry.android.core.internal.gestures.f
            @Override // io.sentry.C6937E1.c
            /* JADX INFO: renamed from: a */
            public final void mo30430a(InterfaceC7477j0 interfaceC7477j0) {
                GestureDetectorOnGestureListenerC7149g.m31170d(this.f28170a, interfaceC7035Y, interfaceC7477j0);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public void m31178k(MotionEvent motionEvent) {
        View viewM31172h = m31172h("onUp");
        C7469b c7469b = this.f28178g.f28181b;
        if (viewM31172h == null || c7469b == null) {
            return;
        }
        if (this.f28178g.f28180a == b.Unknown) {
            this.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Unable to define scroll type. No breadcrumb captured.", new Object[0]);
            return;
        }
        m31171e(c7469b, this.f28178g.f28180a, Collections.singletonMap("direction", this.f28178g.m31188i(motionEvent)), motionEvent);
        m31175l(c7469b, this.f28178g.f28180a);
        this.f28178g.m31189j();
    }

    /* JADX INFO: renamed from: m */
    void m31179m(EnumC7034X3 enumC7034X3) {
        InterfaceC7477j0 interfaceC7477j0 = this.f28176e;
        if (interfaceC7477j0 != null) {
            if (interfaceC7477j0.getStatus() == null) {
                this.f28176e.mo30508e(enumC7034X3);
            } else {
                this.f28176e.mo30511h();
            }
        }
        this.f28173b.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.core.internal.gestures.c
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                this.f28164a.m31177g(interfaceC7035Y);
            }
        });
        this.f28176e = null;
        if (this.f28175d != null) {
            this.f28175d = null;
        }
        this.f28177f = b.Unknown;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        this.f28178g.m31189j();
        this.f28178g.f28182c = motionEvent.getX();
        this.f28178g.f28183d = motionEvent.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        this.f28178g.f28180a = b.Swipe;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        View viewM31172h = m31172h("onScroll");
        if (viewM31172h != null && motionEvent != null && this.f28178g.f28180a == b.Unknown) {
            C7469b c7469bM31195a = AbstractC7151i.m31195a(this.f28174c, viewM31172h, motionEvent.getX(), motionEvent.getY(), C7469b.a.SCROLLABLE);
            if (c7469bM31195a == null) {
                this.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Unable to find scroll target. No breadcrumb captured.", new Object[0]);
                this.f28178g.f28180a = b.Scroll;
                return false;
            }
            this.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Scroll target found: " + c7469bM31195a.m32286b(), new Object[0]);
            this.f28178g.m31190k(c7469bM31195a);
            this.f28178g.f28180a = b.Scroll;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        View viewM31172h = m31172h("onSingleTapUp");
        if (viewM31172h != null && motionEvent != null) {
            C7469b c7469bM31195a = AbstractC7151i.m31195a(this.f28174c, viewM31172h, motionEvent.getX(), motionEvent.getY(), C7469b.a.CLICKABLE);
            if (c7469bM31195a == null) {
                this.f28174c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Unable to find click target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            b bVar = b.Click;
            m31171e(c7469bM31195a, bVar, Collections.EMPTY_MAP, motionEvent);
            m31175l(c7469bM31195a, bVar);
        }
        return false;
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        private b f28180a;

        /* JADX INFO: renamed from: b */
        private C7469b f28181b;

        /* JADX INFO: renamed from: c */
        private float f28182c;

        /* JADX INFO: renamed from: d */
        private float f28183d;

        private c() {
            this.f28180a = b.Unknown;
            this.f28182c = 0.0f;
            this.f28183d = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public String m31188i(MotionEvent motionEvent) {
            float x10 = motionEvent.getX() - this.f28182c;
            float y10 = motionEvent.getY() - this.f28183d;
            if (Math.abs(x10) > Math.abs(y10)) {
                return x10 > 0.0f ? "right" : "left";
            }
            return y10 > 0.0f ? "down" : "up";
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public void m31189j() {
            this.f28181b = null;
            this.f28180a = b.Unknown;
            this.f28182c = 0.0f;
            this.f28183d = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public void m31190k(C7469b c7469b) {
            this.f28181b = c7469b;
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }
}
