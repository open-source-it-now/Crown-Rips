package p064F3;

import android.os.SystemClock;
import com.facebook.react.bridge.ReactIgnorableMountingException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.internal.tracing.PerformanceTracer;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p076G3.AbstractC0786c;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p593w4.C9295a;

/* JADX INFO: renamed from: F3.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0608g {

    /* JADX INFO: renamed from: j */
    private static final a f2047j = new a(null);

    /* JADX INFO: renamed from: a */
    private final C0609h f2048a;

    /* JADX INFO: renamed from: b */
    private final b f2049b;

    /* JADX INFO: renamed from: c */
    private final Queue f2050c;

    /* JADX INFO: renamed from: d */
    private final Queue f2051d;

    /* JADX INFO: renamed from: e */
    private final Queue f2052e;

    /* JADX INFO: renamed from: f */
    private boolean f2053f;

    /* JADX INFO: renamed from: g */
    private long f2054g;

    /* JADX INFO: renamed from: h */
    private long f2055h;

    /* JADX INFO: renamed from: i */
    private long f2056i;

    /* JADX INFO: renamed from: F3.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final List m2421c(Queue queue) {
            if (queue.isEmpty()) {
                return null;
            }
            List listC = CollectionsKt.m34517c();
            do {
                Object objPoll = queue.poll();
                if (objPoll != null) {
                    listC.add(objPoll);
                }
            } while (!queue.isEmpty());
            List listA = CollectionsKt.m34515a(listC);
            if (listA.isEmpty()) {
                return null;
            }
            return listA;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final void m2422d(MountItem mountItem, String str) {
            List listM;
            List listSplit$default = StringsKt.split$default(mountItem.toString(), new String[]{"\n"}, false, 0, 6, null);
            if (!listSplit$default.isEmpty()) {
                ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listM = CollectionsKt.m34527m();
                        break;
                    } else if (((String) listIterator.previous()).length() != 0) {
                        listM = CollectionsKt.m34255M0(listSplit$default, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listM = CollectionsKt.m34527m();
                break;
            }
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                AbstractC1026a.m3959j("MountItemDispatcher", str + ": " + ((String) it.next()));
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: F3.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo2423a(List list);

        /* JADX INFO: renamed from: b */
        void mo2424b();

        /* JADX INFO: renamed from: c */
        void mo2425c(List list);
    }

    public C0608g(C0609h mountingManager, b itemDispatchListener) {
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        Intrinsics.checkNotNullParameter(itemDispatchListener, "itemDispatchListener");
        this.f2048a = mountingManager;
        this.f2049b = itemDispatchListener;
        this.f2050c = new ConcurrentLinkedQueue();
        this.f2051d = new ConcurrentLinkedQueue();
        this.f2052e = new ConcurrentLinkedQueue();
    }

    /* JADX INFO: renamed from: i */
    private final void m2400i() {
        this.f2054g = 0L;
        this.f2055h = SystemClock.uptimeMillis();
        final List listM2410u = m2410u();
        final List listM2408s = m2408s();
        if (listM2408s == null && listM2410u == null) {
            return;
        }
        this.f2049b.mo2423a(listM2408s);
        final Function1 function1 = new Function1() { // from class: F3.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0608g.m2401k(this.f2037a, (AbstractC0786c) obj);
            }
        };
        if (listM2410u != null) {
            C9295a.m39818b(0L, "MountItemDispatcher::mountViews viewCommandMountItems");
            PerformanceTracer.f18774a.m20561b("view commands", "Renderer", "⚛ Native", new Function0() { // from class: F3.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0608g.m2402l(listM2410u, function1);
                }
            });
            C9295a.m39822f(0L);
        }
        final List listM2409t = m2409t();
        if (listM2409t != null) {
            C9295a.m39818b(0L, "MountItemDispatcher::mountViews preMountItems");
            PerformanceTracer.f18774a.m20561b("premount", "Renderer", "⚛ Native", new Function0() { // from class: F3.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0608g.m2403m(listM2409t, this);
                }
            });
            C9295a.m39822f(0L);
        }
        if (listM2408s != null) {
            C9295a.m39818b(0L, "MountItemDispatcher::mountViews mountItems to execute");
            PerformanceTracer.f18774a.m20561b("mount", "Renderer", "⚛ Native", new Function0() { // from class: F3.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0608g.m2404n(listM2408s, function1, this);
                }
            });
            C9295a.m39822f(0L);
        }
        this.f2049b.mo2425c(listM2408s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m2401k(C0608g c0608g, AbstractC0786c command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (C1212b.m4554m()) {
            f2047j.m2422d(command, "dispatchMountItems: Executing viewCommandMountItem");
        }
        try {
            c0608g.m2407r(command);
        } catch (RetryableMountingLayerException e10) {
            if (command.m3131b() == 0) {
                command.m3132c();
                c0608g.m2413h(command);
            } else {
                ReactSoftExceptionLogger.logSoftException("MountItemDispatcher", new ReactNoCrashSoftException("Caught exception executing ViewCommand: " + command, e10));
            }
        } catch (Throwable th) {
            ReactSoftExceptionLogger.logSoftException("MountItemDispatcher", new RuntimeException("Caught exception executing ViewCommand: " + command, th));
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m2402l(List list, Function1 function1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            function1.invoke((AbstractC0786c) it.next());
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m2403m(List list, C0608g c0608g) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MountItem mountItem = (MountItem) it.next();
            if (C1212b.m4554m()) {
                f2047j.m2422d(mountItem, "dispatchMountItems: Executing preMountItem");
            }
            c0608g.m2407r(mountItem);
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m2404n(List list, Function1 function1, C0608g c0608g) throws Throwable {
        C0614m c0614mM2431e;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MountItem mountItem = (MountItem) it.next();
            if (C1212b.m4554m()) {
                f2047j.m2422d(mountItem, "dispatchMountItems: Executing mountItem");
            }
            AbstractC0786c abstractC0786c = mountItem instanceof AbstractC0786c ? (AbstractC0786c) mountItem : null;
            if (abstractC0786c != null) {
                function1.invoke(abstractC0786c);
            } else {
                try {
                    c0608g.m2407r(mountItem);
                } catch (Throwable th) {
                    AbstractC1026a.m3960k("MountItemDispatcher", "dispatchMountItems: caught exception, displaying mount state", th);
                    if (C1212b.m4554m()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            MountItem mountItem2 = (MountItem) it2.next();
                            if (mountItem2 == mountItem) {
                                AbstractC1026a.m3959j("MountItemDispatcher", "dispatchMountItems: mountItem: next mountItem triggered exception!");
                            }
                            f2047j.m2422d(mountItem2, "dispatchMountItems: mountItem");
                        }
                    }
                    if (mountItem.getSurfaceId() != -1 && (c0614mM2431e = c0608g.f2048a.m2431e(mountItem.getSurfaceId())) != null) {
                        c0614mM2431e.m2471E();
                    }
                    if (!ReactIgnorableMountingException.INSTANCE.isIgnorable(th)) {
                        throw th;
                    }
                    ReactSoftExceptionLogger.logSoftException("MountItemDispatcher", th);
                }
            }
        }
        c0608g.f2054g += SystemClock.uptimeMillis() - jUptimeMillis;
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: p */
    private final void m2405p(final long j10) {
        C9295a.m39818b(0L, "MountItemDispatcher::premountViews");
        PerformanceTracer.f18774a.m20561b("premount", "Renderer", "⚛ Native", new Function0() { // from class: F3.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0608g.m2406q(this.f2045a, j10);
            }
        });
        C9295a.m39822f(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m2406q(C0608g c0608g, long j10) {
        MountItem mountItem;
        c0608g.f2053f = true;
        while (System.nanoTime() <= j10 && (mountItem = (MountItem) c0608g.f2052e.poll()) != null) {
            try {
                if (C1212b.m4554m()) {
                    f2047j.m2422d(mountItem, "dispatchPreMountItems");
                }
                c0608g.m2407r(mountItem);
            } catch (Throwable th) {
                c0608g.f2053f = false;
                throw th;
            }
        }
        c0608g.f2053f = false;
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: r */
    private final void m2407r(MountItem mountItem) {
        if (!this.f2048a.m2436k(mountItem.getSurfaceId())) {
            mountItem.execute(this.f2048a);
            return;
        }
        if (C1212b.m4554m()) {
            AbstractC1026a.m3961l("MountItemDispatcher", "executeOrEnqueue: Item execution delayed, surface %s is not ready yet", Integer.valueOf(mountItem.getSurfaceId()));
        }
        this.f2048a.m2432f(mountItem.getSurfaceId(), "MountItemDispatcher::executeOrEnqueue").m2475N(mountItem);
    }

    /* JADX INFO: renamed from: s */
    private final List m2408s() {
        return f2047j.m2421c(this.f2051d);
    }

    /* JADX INFO: renamed from: t */
    private final List m2409t() {
        return f2047j.m2421c(this.f2052e);
    }

    /* JADX INFO: renamed from: u */
    private final List m2410u() {
        return f2047j.m2421c(this.f2050c);
    }

    /* JADX INFO: renamed from: f */
    public final void m2411f(MountItem mountItem) {
        Intrinsics.checkNotNullParameter(mountItem, "mountItem");
        this.f2051d.add(mountItem);
    }

    /* JADX INFO: renamed from: g */
    public final void m2412g(MountItem mountItem) {
        Intrinsics.checkNotNullParameter(mountItem, "mountItem");
        if (!this.f2048a.m2444s(mountItem.getSurfaceId())) {
            this.f2052e.add(mountItem);
        } else if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT) {
            AbstractC1026a.m3961l("MountItemDispatcher", "Not queueing PreAllocateMountItem: surfaceId stopped: [%d] - %s", Integer.valueOf(mountItem.getSurfaceId()), mountItem.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m2413h(AbstractC0786c mountItem) {
        Intrinsics.checkNotNullParameter(mountItem, "mountItem");
        if (C1212b.m4545d()) {
            this.f2051d.add(mountItem);
        } else {
            this.f2050c.add(mountItem);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2414j(Queue mountItems) {
        Intrinsics.checkNotNullParameter(mountItems, "mountItems");
        while (!mountItems.isEmpty()) {
            Object objPoll = mountItems.poll();
            if (objPoll == null) {
                throw new IllegalArgumentException("MountItem should not be null");
            }
            MountItem mountItem = (MountItem) objPoll;
            try {
                mountItem.execute(this.f2048a);
            } catch (RetryableMountingLayerException e10) {
                if (mountItem instanceof AbstractC0786c) {
                    AbstractC0786c abstractC0786c = (AbstractC0786c) mountItem;
                    if (abstractC0786c.m3131b() == 0) {
                        abstractC0786c.m3132c();
                        m2413h(abstractC0786c);
                    }
                } else if (C1212b.m4554m()) {
                    f2047j.m2422d(mountItem, "dispatchExternalMountItems: mounting failed with " + e10.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m2415o(long j10) {
        this.f2056i = j10;
        if (this.f2052e.isEmpty()) {
            return;
        }
        m2405p(this.f2056i + 8333333);
    }

    /* JADX INFO: renamed from: v */
    public final long m2416v() {
        return this.f2054g;
    }

    /* JADX INFO: renamed from: w */
    public final long m2417w() {
        return this.f2055h;
    }

    /* JADX INFO: renamed from: x */
    public final void m2418x() {
        if (this.f2053f) {
            return;
        }
        this.f2053f = true;
        try {
            m2400i();
            this.f2053f = false;
            this.f2049b.mo2424b();
        } catch (Throwable th) {
            this.f2053f = false;
            throw th;
        }
    }
}
