package com.facebook.react;

import android.app.Service;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p124K3.C1219i;
import p148M3.C1517a;
import p148M3.C1521e;
import p148M3.InterfaceC1522f;

/* JADX INFO: renamed from: com.facebook.react.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC4675g extends Service implements InterfaceC1522f {

    /* JADX INFO: renamed from: b */
    public static final a f18760b = new a(null);

    /* JADX INFO: renamed from: c */
    private static PowerManager.WakeLock f18761c;

    /* JADX INFO: renamed from: a */
    private final Set f18762a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: com.facebook.react.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m20553a(Context context) {
            PowerManager.WakeLock wakeLock;
            Intrinsics.checkNotNullParameter(context, "context");
            if (AbstractServiceC4675g.f18761c == null || !((wakeLock = AbstractServiceC4675g.f18761c) == null || wakeLock.isHeld())) {
                Object systemService = context.getSystemService("power");
                Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, AbstractServiceC4675g.class.getCanonicalName());
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire();
                AbstractServiceC4675g.f18761c = wakeLockNewWakeLock;
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC5017y {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C1517a f18764b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC5016x f18765c;

        b(C1517a c1517a, InterfaceC5016x interfaceC5016x) {
            this.f18764b = c1517a;
            this.f18765c = interfaceC5016x;
        }

        @Override // com.facebook.react.InterfaceC5017y
        /* JADX INFO: renamed from: a */
        public void mo20554a(ReactContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractServiceC4675g.this.m20546m(context, this.f18764b);
            this.f18765c.mo20870g(this);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements InterfaceC5017y {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C1517a f18767b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4480G f18768c;

        c(C1517a c1517a, C4480G c4480g) {
            this.f18767b = c1517a;
            this.f18768c = c4480g;
        }

        @Override // com.facebook.react.InterfaceC5017y
        /* JADX INFO: renamed from: a */
        public void mo20554a(ReactContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractServiceC4675g.this.m20546m(context, this.f18767b);
            this.f18768c.m20037e0(this);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m20544g(Context context) {
        f18760b.m20553a(context);
    }

    /* JADX INFO: renamed from: h */
    private final void m20545h(C1517a c1517a) {
        if (!C1219i.m4569a()) {
            C4480G c4480gM20073c = m20550k().m20073c();
            Intrinsics.checkNotNullExpressionValue(c4480gM20073c, "getReactInstanceManager(...)");
            c4480gM20073c.m20039p(new c(c1517a, c4480gM20073c));
            c4480gM20073c.m20041w();
            return;
        }
        InterfaceC5016x interfaceC5016xM20549j = m20549j();
        if (interfaceC5016xM20549j == null) {
            throw new IllegalStateException("Required value was null.");
        }
        interfaceC5016xM20549j.mo20880o(new b(c1517a, interfaceC5016xM20549j));
        interfaceC5016xM20549j.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m20546m(ReactContext reactContext, final C1517a c1517a) {
        final C1521e c1521eM5778a = C1521e.f5062g.m5778a(reactContext);
        c1521eM5778a.m5771e(this);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.f
            @Override // java.lang.Runnable
            public final void run() {
                AbstractServiceC4675g.m20547n(c1521eM5778a, c1517a, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m20547n(C1521e c1521e, C1517a c1517a, AbstractServiceC4675g abstractServiceC4675g) {
        abstractServiceC4675g.f18762a.add(Integer.valueOf(c1521e.m5777p(c1517a)));
    }

    @Override // p148M3.InterfaceC1522f
    /* JADX INFO: renamed from: a */
    public void mo5779a(int i10) {
        this.f18762a.remove(Integer.valueOf(i10));
        if (this.f18762a.isEmpty()) {
            stopSelf();
        }
    }

    /* JADX INFO: renamed from: i */
    protected final ReactContext m20548i() {
        if (!C1219i.m4569a()) {
            C4480G c4480gM20073c = m20550k().m20073c();
            Intrinsics.checkNotNullExpressionValue(c4480gM20073c, "getReactInstanceManager(...)");
            return c4480gM20073c.m20043z();
        }
        InterfaceC5016x interfaceC5016xM20549j = m20549j();
        if (interfaceC5016xM20549j != null) {
            return interfaceC5016xM20549j.mo20873j();
        }
        throw new IllegalStateException("ReactHost is not initialized in New Architecture");
    }

    /* JADX INFO: renamed from: j */
    protected InterfaceC5016x m20549j() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.m34620e(application, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
        return ((InterfaceC4799u) application).mo18935a();
    }

    /* JADX INFO: renamed from: k */
    protected AbstractC4485L m20550k() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.m34620e(application, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
        return ((InterfaceC4799u) application).m20947b();
    }

    /* JADX INFO: renamed from: l */
    protected abstract C1517a mo20551l(Intent intent);

    /* JADX INFO: renamed from: o */
    protected final void m20552o(C1517a taskConfig) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        UiThreadUtil.assertOnUiThread();
        f18760b.m20553a(this);
        ReactContext reactContextM20548i = m20548i();
        if (reactContextM20548i == null) {
            m20545h(taskConfig);
        } else {
            m20546m(reactContextM20548i, taskConfig);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ReactContext reactContextM20548i = m20548i();
        if (reactContextM20548i != null) {
            C1521e.f5062g.m5778a(reactContextM20548i).m5775j(this);
        }
        PowerManager.WakeLock wakeLock = f18761c;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        C1517a c1517aMo20551l = mo20551l(intent);
        if (c1517aMo20551l == null) {
            return 2;
        }
        m20552o(c1517aMo20551l);
        return 3;
    }

    @Override // p148M3.InterfaceC1522f
    /* JADX INFO: renamed from: b */
    public void mo5780b(int i10) {
    }
}
