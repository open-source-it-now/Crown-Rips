package p381f4;

import android.view.Choreographer;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.C4713b;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import p593w4.C9295a;

/* JADX INFO: renamed from: f4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6462j implements EventDispatcher, LifecycleEventListener {

    /* JADX INFO: renamed from: a */
    private final ReactApplicationContext f24917a;

    /* JADX INFO: renamed from: b */
    private final RCTModernEventEmitter f24918b;

    /* JADX INFO: renamed from: c */
    private final CopyOnWriteArrayList f24919c;

    /* JADX INFO: renamed from: d */
    private final CopyOnWriteArrayList f24920d;

    /* JADX INFO: renamed from: e */
    private final a f24921e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f4.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class a implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a */
        private volatile boolean f24922a;

        /* JADX INFO: renamed from: b */
        private boolean f24923b;

        public a() {
        }

        /* JADX INFO: renamed from: b */
        private final void m27495b() {
            C4713b.f18865f.m20639a().m20634k(C4713b.a.TIMERS_EVENTS, C6462j.this.f24921e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final void m27496e(a aVar) {
            aVar.m27497c();
        }

        /* JADX INFO: renamed from: c */
        public final void m27497c() {
            if (this.f24922a) {
                return;
            }
            this.f24922a = true;
            m27495b();
        }

        /* JADX INFO: renamed from: d */
        public final void m27498d() {
            if (this.f24922a) {
                return;
            }
            if (C6462j.this.f24917a.isOnUiQueueThread()) {
                m27497c();
            } else {
                C6462j.this.f24917a.runOnUiQueueThread(new Runnable() { // from class: f4.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6462j.a.m27496e(this.f24916a);
                    }
                });
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            UiThreadUtil.assertOnUiThread();
            if (this.f24923b) {
                this.f24922a = false;
            } else {
                m27495b();
            }
            C9295a.m39818b(0L, "BatchEventDispatchedListeners");
            try {
                Iterator it = C6462j.this.f24920d.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    ((InterfaceC6453a) it.next()).onBatchEventDispatched();
                }
                C9295a.m39822f(0L);
            } catch (Throwable th) {
                C9295a.m39822f(0L);
                throw th;
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m27499f() {
            this.f24923b = false;
        }

        /* JADX INFO: renamed from: g */
        public final void m27500g() {
            this.f24923b = true;
        }
    }

    public C6462j(ReactApplicationContext reactContext, RCTModernEventEmitter eventEmitter) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(eventEmitter, "eventEmitter");
        this.f24917a = reactContext;
        this.f24918b = eventEmitter;
        this.f24919c = new CopyOnWriteArrayList();
        this.f24920d = new CopyOnWriteArrayList();
        this.f24921e = new a();
        reactContext.addLifecycleEventListener(this);
    }

    /* JADX INFO: renamed from: i */
    private final void m27486i() {
        UiThreadUtil.assertOnUiThread();
        this.f24921e.m27500g();
    }

    /* JADX INFO: renamed from: k */
    private final void m27487k(AbstractC6457e abstractC6457e) {
        C9295a.m39818b(0L, "FabricEventDispatcher.dispatchSynchronous('" + abstractC6457e.mo4910j() + "')");
        try {
            UIManager uIManagerM21114g = C4837b0.m21114g(this.f24917a, 2);
            if (uIManagerM21114g instanceof InterfaceC6474v) {
                ((InterfaceC6474v) uIManagerM21114g).receiveEvent(abstractC6457e.m27470k(), abstractC6457e.m27472m(), abstractC6457e.mo4910j(), abstractC6457e.mo18476a(), abstractC6457e.m27478s(), abstractC6457e.m27477r(), true, abstractC6457e.m27471l());
            } else {
                ReactSoftExceptionLogger.logSoftException("FabricEventDispatcher", new IllegalStateException("Fabric UIManager expected to implement SynchronousEventReceiver."));
            }
        } finally {
            C9295a.m39822f(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m27488m(C6462j c6462j) {
        c6462j.m27486i();
    }

    /* JADX INFO: renamed from: o */
    private final void m27489o() {
        this.f24921e.m27498d();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* JADX INFO: renamed from: a */
    public void mo21135a(InterfaceC6458f listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f24919c.add(listener);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* JADX INFO: renamed from: b */
    public void mo21136b(AbstractC6457e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = this.f24919c.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ((InterfaceC6458f) it.next()).mo27481a(event);
        }
        if (event.m27476q()) {
            m27487k(event);
        } else {
            event.mo27465c(this.f24918b);
        }
        event.m27466d();
        m27489o();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* JADX INFO: renamed from: c */
    public void mo21137c(InterfaceC6458f listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f24919c.remove(listener);
    }

    /* JADX INFO: renamed from: h */
    public void m27490h(InterfaceC6453a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f24920d.add(listener);
    }

    /* JADX INFO: renamed from: j */
    public void m27491j() {
        m27489o();
    }

    /* JADX INFO: renamed from: l */
    public final void m27492l() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: f4.h
            @Override // java.lang.Runnable
            public final void run() {
                C6462j.m27488m(this.f24915a);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public void m27493n(InterfaceC6453a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f24920d.remove(listener);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        m27486i();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        m27486i();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        m27489o();
        this.f24921e.m27499f();
    }
}
