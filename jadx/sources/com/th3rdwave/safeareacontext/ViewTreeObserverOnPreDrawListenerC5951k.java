package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.views.view.C5007f;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.C8006B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewTreeObserverOnPreDrawListenerC5951k extends C5007f implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: D */
    private EnumC5955o f22732D;

    /* JADX INFO: renamed from: E */
    private C5941a f22733E;

    /* JADX INFO: renamed from: F */
    private C5953m f22734F;

    /* JADX INFO: renamed from: G */
    private View f22735G;

    /* JADX INFO: renamed from: H */
    private InterfaceC4830W f22736H;

    public ViewTreeObserverOnPreDrawListenerC5951k(Context context) {
        super(context);
        this.f22732D = EnumC5955o.PADDING;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    private final View m25391O() {
        for (ViewParent parent = getParent(); parent != 0; parent = parent.getParent()) {
            if (parent instanceof ViewTreeObserverOnPreDrawListenerC5946f) {
                return (View) parent;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: P */
    private final boolean m25392P() {
        C5941a c5941aM25388e;
        View view = this.f22735G;
        if (view == null || (c5941aM25388e = AbstractC5948h.m25388e(view)) == null || Intrinsics.m34617b(this.f22733E, c5941aM25388e)) {
            return false;
        }
        this.f22733E = c5941aM25388e;
        m25393Q();
        return true;
    }

    /* JADX INFO: renamed from: Q */
    private final void m25393Q() {
        C5941a c5941a = this.f22733E;
        if (c5941a != null) {
            C5953m c5953m = this.f22734F;
            if (c5953m == null) {
                EnumC5952l enumC5952l = EnumC5952l.ADDITIVE;
                c5953m = new C5953m(enumC5952l, enumC5952l, enumC5952l, enumC5952l);
            }
            InterfaceC4830W stateWrapper = getStateWrapper();
            if (stateWrapper != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putMap("insets", AbstractC5957q.m25400b(c5941a));
                stateWrapper.updateState(writableMapCreateMap);
                return;
            }
            C5954n c5954n = new C5954n(c5941a, this.f22732D, c5953m);
            ReactContext reactContextM25403a = AbstractC5958r.m25403a(this);
            final UIManagerModule uIManagerModule = (UIManagerModule) reactContextM25403a.getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.setViewLocalData(getId(), c5954n);
                reactContextM25403a.runOnNativeModulesQueueThread(new Runnable() { // from class: com.th3rdwave.safeareacontext.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewTreeObserverOnPreDrawListenerC5951k.m25394R(uIManagerModule);
                    }
                });
                m25395S();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final void m25394R(UIManagerModule uIManagerModule) {
        uIManagerModule.getUIImplementation().m21106a(-1);
    }

    /* JADX INFO: renamed from: S */
    private final void m25395S() {
        final C8006B c8006b = new C8006B();
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        long jNanoTime = System.nanoTime();
        AbstractC5958r.m25403a(this).runOnNativeModulesQueueThread(new Runnable() { // from class: com.th3rdwave.safeareacontext.j
            @Override // java.lang.Runnable
            public final void run() {
                ViewTreeObserverOnPreDrawListenerC5951k.m25396T(reentrantLock, c8006b, conditionNewCondition);
            }
        });
        reentrantLock.lock();
        long jNanoTime2 = 0;
        while (!c8006b.f30722a && jNanoTime2 < 500000000) {
            try {
                try {
                    conditionNewCondition.awaitNanos(500000000L);
                } catch (InterruptedException unused) {
                    c8006b.f30722a = true;
                }
                jNanoTime2 += System.nanoTime() - jNanoTime;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        Unit unit = Unit.f30640a;
        reentrantLock.unlock();
        if (jNanoTime2 >= 500000000) {
            Log.w("SafeAreaView", "Timed out waiting for layout.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final void m25396T(ReentrantLock reentrantLock, C8006B c8006b, Condition condition) {
        reentrantLock.lock();
        try {
            if (!c8006b.f30722a) {
                c8006b.f30722a = true;
                condition.signal();
            }
            Unit unit = Unit.f30640a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final InterfaceC4830W getStateWrapper() {
        return this.f22736H;
    }

    @Override // com.facebook.react.views.view.C5007f, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onAttachedToWindow();
        View viewM25391O = m25391O();
        this.f22735G = viewM25391O;
        if (viewM25391O != null && (viewTreeObserver = viewM25391O.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        m25392P();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.f22735G;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.f22735G = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean zM25392P = m25392P();
        if (zM25392P) {
            requestLayout();
        }
        return !zM25392P;
    }

    public final void setEdges(C5953m edges) {
        Intrinsics.checkNotNullParameter(edges, "edges");
        this.f22734F = edges;
        m25393Q();
    }

    public final void setMode(EnumC5955o mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.f22732D = mode;
        m25393Q();
    }

    public final void setStateWrapper(InterfaceC4830W interfaceC4830W) {
        this.f22736H = interfaceC4830W;
    }
}
