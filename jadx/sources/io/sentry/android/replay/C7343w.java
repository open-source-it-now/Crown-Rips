package io.sentry.android.replay;

import android.graphics.Point;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.view.ViewTreeObserver;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.replay.util.AbstractC7336q;
import io.sentry.android.replay.util.C7327h;
import io.sentry.util.C7678a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p585v8.AbstractC9251a;

/* JADX INFO: renamed from: io.sentry.android.replay.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7343w implements InterfaceC7285g, InterfaceC7283e, InterfaceC7267b {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f28912a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7299r f28913b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7319u f28914c;

    /* JADX INFO: renamed from: d */
    private final C7327h f28915d;

    /* JADX INFO: renamed from: e */
    private final ScheduledExecutorService f28916e;

    /* JADX INFO: renamed from: f */
    private final AtomicBoolean f28917f;

    /* JADX INFO: renamed from: i */
    private final ArrayList f28918i;

    /* JADX INFO: renamed from: n */
    private Point f28919n;

    /* JADX INFO: renamed from: o */
    private final C7678a f28920o;

    /* JADX INFO: renamed from: p */
    private final C7678a f28921p;

    /* JADX INFO: renamed from: q */
    private final C7678a f28922q;

    /* JADX INFO: renamed from: r */
    private volatile a f28923r;

    /* JADX INFO: renamed from: s */
    private volatile HandlerThread f28924s;

    /* JADX INFO: renamed from: t */
    private volatile Handler f28925t;

    /* JADX INFO: renamed from: io.sentry.android.replay.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C7725w3 f28926a;

        /* JADX INFO: renamed from: b */
        private final C7327h f28927b;

        /* JADX INFO: renamed from: c */
        private ViewTreeObserverOnDrawListenerC7298q f28928c;

        /* JADX INFO: renamed from: d */
        private C7300s f28929d;

        /* JADX INFO: renamed from: e */
        private final AtomicBoolean f28930e;

        public a(C7725w3 options, C7327h mainLooperHandler) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(mainLooperHandler, "mainLooperHandler");
            this.f28926a = options;
            this.f28927b = mainLooperHandler;
            this.f28930e = new AtomicBoolean(true);
        }

        /* JADX INFO: renamed from: a */
        public final ViewTreeObserverOnDrawListenerC7298q m31872a() {
            return this.f28928c;
        }

        /* JADX INFO: renamed from: b */
        public final void m31873b() {
            ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298q = this.f28928c;
            if (viewTreeObserverOnDrawListenerC7298q != null) {
                viewTreeObserverOnDrawListenerC7298q.m31712d();
            }
            this.f28930e.getAndSet(false);
        }

        /* JADX INFO: renamed from: c */
        public final void m31874c() {
            if (this.f28926a.getSessionReplay().m33699u()) {
                this.f28926a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Resuming the capture runnable.", new Object[0]);
            }
            ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298q = this.f28928c;
            if (viewTreeObserverOnDrawListenerC7298q != null) {
                viewTreeObserverOnDrawListenerC7298q.m31713e();
            }
            this.f28930e.getAndSet(true);
            this.f28927b.m31790d(this);
            if (this.f28927b.m31788b(this)) {
                return;
            }
            this.f28926a.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to post the capture runnable, main looper is not ready.", new Object[0]);
        }

        /* JADX INFO: renamed from: d */
        public final void m31875d(C7300s c7300s) {
            this.f28929d = c7300s;
        }

        /* JADX INFO: renamed from: e */
        public final void m31876e(ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298q) {
            this.f28928c = viewTreeObserverOnDrawListenerC7298q;
        }

        /* JADX INFO: renamed from: f */
        public final void m31877f() {
            ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298q = this.f28928c;
            if (viewTreeObserverOnDrawListenerC7298q != null) {
                viewTreeObserverOnDrawListenerC7298q.m31711c();
            }
            this.f28928c = null;
            this.f28930e.getAndSet(false);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f28930e.get()) {
                if (this.f28926a.getSessionReplay().m33699u()) {
                    this.f28926a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Not capturing frames, recording is not running.", new Object[0]);
                    return;
                }
                return;
            }
            try {
                if (this.f28926a.getSessionReplay().m33699u()) {
                    this.f28926a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Capturing a frame.", new Object[0]);
                }
                ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298q = this.f28928c;
                if (viewTreeObserverOnDrawListenerC7298q != null) {
                    viewTreeObserverOnDrawListenerC7298q.m31710b();
                }
            } catch (Throwable th) {
                this.f28926a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to capture a frame", th);
            }
            if (this.f28926a.getSessionReplay().m33699u()) {
                ILogger logger = this.f28926a.getLogger();
                EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Posting the capture runnable again, frame rate is ");
                C7300s c7300s = this.f28929d;
                sb2.append(c7300s != null ? c7300s.m31716b() : 1);
                sb2.append(" fps.");
                logger.mo30530c(enumC7422f3, sb2.toString(), new Object[0]);
            }
            C7327h c7327h = this.f28927b;
            C7300s c7300s2 = this.f28929d;
            if (c7327h.m31789c(this, 1000 / ((long) (c7300s2 != null ? c7300s2.m31716b() : 1)))) {
                return;
            }
            this.f28926a.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f28932b;

        b(View view) {
            this.f28932b = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            WeakReference weakReference = (WeakReference) CollectionsKt.m34301w0(C7343w.this.f28918i);
            if (!Intrinsics.m34617b(this.f28932b, weakReference != null ? (View) weakReference.get() : null)) {
                AbstractC7336q.m31811i(this.f28932b, this);
                return true;
            }
            if (AbstractC7336q.m31807e(this.f28932b)) {
                AbstractC7336q.m31811i(this.f28932b, this);
                if (this.f28932b.getWidth() != C7343w.this.f28919n.x && this.f28932b.getHeight() != C7343w.this.f28919n.y) {
                    C7343w.this.f28919n.set(this.f28932b.getWidth(), this.f28932b.getHeight());
                    C7343w.this.f28914c.mo31521j(this.f28932b.getWidth(), this.f28932b.getHeight());
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.w$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f28933a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(View view) {
            super(1);
            this.f28933a = view;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(WeakReference it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(Intrinsics.m34617b(it.get(), this.f28933a));
        }
    }

    public C7343w(C7725w3 options, InterfaceC7299r interfaceC7299r, InterfaceC7319u windowCallback, C7327h mainLooperHandler, ScheduledExecutorService replayExecutor) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(windowCallback, "windowCallback");
        Intrinsics.checkNotNullParameter(mainLooperHandler, "mainLooperHandler");
        Intrinsics.checkNotNullParameter(replayExecutor, "replayExecutor");
        this.f28912a = options;
        this.f28913b = interfaceC7299r;
        this.f28914c = windowCallback;
        this.f28915d = mainLooperHandler;
        this.f28916e = replayExecutor;
        this.f28917f = new AtomicBoolean(false);
        this.f28918i = new ArrayList();
        this.f28919n = new Point();
        this.f28920o = new C7678a();
        this.f28921p = new C7678a();
        this.f28922q = new C7678a();
    }

    @Override // io.sentry.android.replay.InterfaceC7267b
    /* JADX INFO: renamed from: c */
    public ScheduledExecutorService mo31547c() {
        return this.f28916e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        reset();
        this.f28915d.m31790d(this.f28923r);
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28922q.m33360a();
        try {
            Handler handler = this.f28925t;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            HandlerThread handlerThread = this.f28924s;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
            stop();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                throw th2;
            }
        }
    }

    @Override // io.sentry.android.replay.InterfaceC7267b
    /* JADX INFO: renamed from: g */
    public Handler mo31548g() throws Exception {
        if (this.f28925t == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f28922q.m33360a();
            try {
                if (this.f28925t == null) {
                    this.f28924s = new HandlerThread("SentryReplayBackgroundProcessing");
                    HandlerThread handlerThread = this.f28924s;
                    if (handlerThread != null) {
                        handlerThread.start();
                    }
                    HandlerThread handlerThread2 = this.f28924s;
                    Intrinsics.m34619d(handlerThread2);
                    this.f28925t = new Handler(handlerThread2.getLooper());
                }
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
        Handler handler = this.f28925t;
        Intrinsics.m34619d(handler);
        return handler;
    }

    @Override // io.sentry.android.replay.InterfaceC7283e
    /* JADX INFO: renamed from: h */
    public void mo31649h(View root, boolean z10) throws Exception {
        ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298qM31872a;
        ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298qM31872a2;
        ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298qM31872a3;
        Intrinsics.checkNotNullParameter(root, "root");
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28920o.m33360a();
        try {
            if (!z10) {
                a aVar = this.f28923r;
                if (aVar != null && (viewTreeObserverOnDrawListenerC7298qM31872a2 = aVar.m31872a()) != null) {
                    viewTreeObserverOnDrawListenerC7298qM31872a2.m31714f(root);
                }
                CollectionsKt.m34549I(this.f28918i, new c(root));
                WeakReference weakReference = (WeakReference) CollectionsKt.m34301w0(this.f28918i);
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null && !Intrinsics.m34617b(root, view)) {
                    a aVar2 = this.f28923r;
                    if (aVar2 != null && (viewTreeObserverOnDrawListenerC7298qM31872a = aVar2.m31872a()) != null) {
                        viewTreeObserverOnDrawListenerC7298qM31872a.m31709a(view);
                    }
                    m31871v(view);
                }
            } else {
                if (AbstractC7345y.m31885a(root) == null) {
                    this.f28912a.getLogger().mo30530c(EnumC7422f3.WARNING, "Root view does not have a phone window, skipping.", new Object[0]);
                    AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                    return;
                }
                this.f28918i.add(new WeakReference(root));
                a aVar3 = this.f28923r;
                if (aVar3 != null && (viewTreeObserverOnDrawListenerC7298qM31872a3 = aVar3.m31872a()) != null) {
                    viewTreeObserverOnDrawListenerC7298qM31872a3.m31709a(root);
                }
                m31871v(root);
            }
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

    @Override // io.sentry.android.replay.InterfaceC7267b
    /* JADX INFO: renamed from: i */
    public C7327h mo31549i() {
        return this.f28915d;
    }

    @Override // io.sentry.android.replay.InterfaceC7285g
    /* JADX INFO: renamed from: k */
    public void mo31650k(C7300s config) throws Exception {
        a aVar;
        ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298qM31872a;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.f28917f.get()) {
            if (this.f28923r == null) {
                InterfaceC7411e0 interfaceC7411e0M33360a = this.f28921p.m33360a();
                try {
                    if (this.f28923r == null) {
                        this.f28923r = new a(this.f28912a, this.f28915d);
                    }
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
            a aVar2 = this.f28923r;
            if (aVar2 != null) {
                aVar2.m31875d(config);
            }
            a aVar3 = this.f28923r;
            if (aVar3 != null) {
                aVar3.m31876e(new ViewTreeObserverOnDrawListenerC7298q(config, this.f28912a, this, this.f28913b));
            }
            WeakReference weakReference = (WeakReference) CollectionsKt.m34301w0(this.f28918i);
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view != null && (aVar = this.f28923r) != null && (viewTreeObserverOnDrawListenerC7298qM31872a = aVar.m31872a()) != null) {
                viewTreeObserverOnDrawListenerC7298qM31872a.m31709a(view);
            }
            this.f28915d.m31790d(this.f28923r);
            if (this.f28915d.m31789c(this.f28923r, 100L)) {
                return;
            }
            this.f28912a.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
        }
    }

    @Override // io.sentry.android.replay.InterfaceC7285g
    public void pause() {
        a aVar = this.f28923r;
        if (aVar != null) {
            aVar.m31873b();
        }
    }

    @Override // io.sentry.android.replay.InterfaceC7285g
    public void reset() throws Exception {
        ViewTreeObserverOnDrawListenerC7298q viewTreeObserverOnDrawListenerC7298qM31872a;
        this.f28919n.set(0, 0);
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28920o.m33360a();
        try {
            for (WeakReference weakReference : this.f28918i) {
                a aVar = this.f28923r;
                if (aVar != null && (viewTreeObserverOnDrawListenerC7298qM31872a = aVar.m31872a()) != null) {
                    viewTreeObserverOnDrawListenerC7298qM31872a.m31714f((View) weakReference.get());
                }
            }
            this.f28918i.clear();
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

    @Override // io.sentry.android.replay.InterfaceC7285g
    public void resume() {
        a aVar = this.f28923r;
        if (aVar != null) {
            aVar.m31874c();
        }
    }

    @Override // io.sentry.android.replay.InterfaceC7285g
    public void start() {
        this.f28917f.getAndSet(true);
    }

    @Override // io.sentry.android.replay.InterfaceC7285g
    public void stop() throws Exception {
        a aVar = this.f28923r;
        if (aVar != null) {
            aVar.m31877f();
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28921p.m33360a();
        try {
            this.f28923r = null;
            Unit unit = Unit.f30640a;
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
            this.f28917f.set(false);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m31871v(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (!AbstractC7336q.m31807e(root)) {
            AbstractC7336q.m31804b(root, new b(root));
            return;
        }
        if (root.getWidth() != this.f28919n.x) {
            int height = root.getHeight();
            Point point = this.f28919n;
            if (height != point.y) {
                point.set(root.getWidth(), root.getHeight());
                this.f28914c.mo31521j(root.getWidth(), root.getHeight());
            }
        }
    }
}
