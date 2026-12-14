package io.sentry.android.replay.gestures;

import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.replay.AbstractC7345y;
import io.sentry.android.replay.InterfaceC7283e;
import io.sentry.android.replay.util.AbstractWindowCallbackC7326g;
import io.sentry.util.C7678a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p585v8.AbstractC9251a;

/* JADX INFO: renamed from: io.sentry.android.replay.gestures.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7286a implements InterfaceC7283e {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f28704a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7288c f28705b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f28706c;

    /* JADX INFO: renamed from: d */
    private final C7678a f28707d;

    /* JADX INFO: renamed from: io.sentry.android.replay.gestures.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractWindowCallbackC7326g {

        /* JADX INFO: renamed from: b */
        private final C7725w3 f28708b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC7288c f28709c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7725w3 options, InterfaceC7288c interfaceC7288c, Window.Callback callback) {
            super(callback);
            Intrinsics.checkNotNullParameter(options, "options");
            this.f28708b = options;
            this.f28709c = interfaceC7288c;
        }

        @Override // io.sentry.android.replay.util.AbstractWindowCallbackC7326g, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (motionEvent != null) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                Intrinsics.checkNotNullExpressionValue(motionEventObtainNoHistory, "obtainNoHistory(...)");
                try {
                    InterfaceC7288c interfaceC7288c = this.f28709c;
                    if (interfaceC7288c != null) {
                        interfaceC7288c.mo31520c(motionEventObtainNoHistory);
                    }
                } catch (Throwable th) {
                    try {
                        this.f28708b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error dispatching touch event", th);
                    } finally {
                        motionEventObtainNoHistory.recycle();
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.gestures.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f28710a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(View view) {
            super(1);
            this.f28710a = view;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(WeakReference it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(Intrinsics.m34617b(it.get(), this.f28710a));
        }
    }

    public C7286a(C7725w3 options, InterfaceC7288c touchRecorderCallback) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(touchRecorderCallback, "touchRecorderCallback");
        this.f28704a = options;
        this.f28705b = touchRecorderCallback;
        this.f28706c = new ArrayList();
        this.f28707d = new C7678a();
    }

    /* JADX INFO: renamed from: a */
    private final void m31651a(View view) {
        Window windowM31885a = AbstractC7345y.m31885a(view);
        if (windowM31885a == null) {
            this.f28704a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Window is invalid, not tracking gestures", new Object[0]);
            return;
        }
        Window.Callback callback = windowM31885a.getCallback();
        if (callback instanceof a) {
            return;
        }
        windowM31885a.setCallback(new a(this.f28704a, this.f28705b, callback));
    }

    /* JADX INFO: renamed from: c */
    private final void m31652c(View view) {
        Window windowM31885a = AbstractC7345y.m31885a(view);
        if (windowM31885a == null) {
            this.f28704a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Window was null in stopGestureTracking", new Object[0]);
            return;
        }
        Window.Callback callback = windowM31885a.getCallback();
        if (callback instanceof a) {
            windowM31885a.setCallback(((a) callback).f28845a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m31653b() throws Exception {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28707d.m33360a();
        try {
            Iterator it = this.f28706c.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    Intrinsics.m34619d(view);
                    m31652c(view);
                }
            }
            this.f28706c.clear();
            Unit unit = Unit.f30640a;
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                throw th2;
            }
        }
    }

    @Override // io.sentry.android.replay.InterfaceC7283e
    /* JADX INFO: renamed from: h */
    public void mo31649h(View root, boolean z10) throws Exception {
        Intrinsics.checkNotNullParameter(root, "root");
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28707d.m33360a();
        try {
            if (z10) {
                this.f28706c.add(new WeakReference(root));
                m31651a(root);
                Unit unit = Unit.f30640a;
            } else {
                m31652c(root);
                CollectionsKt.m34549I(this.f28706c, new b(root));
            }
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                throw th2;
            }
        }
    }
}
