package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import io.sentry.C7725w3;
import io.sentry.C7730x3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import io.sentry.android.replay.C7290i;
import io.sentry.android.replay.C7300s;
import io.sentry.android.replay.util.RunnableC7331l;
import io.sentry.protocol.C7574x;
import io.sentry.transport.InterfaceC7651o;
import io.sentry.util.AbstractC7686i;
import java.io.File;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7281m extends AbstractC7269a {

    /* JADX INFO: renamed from: y */
    public static final a f28686y = new a(null);

    /* JADX INFO: renamed from: z */
    public static final int f28687z = 8;

    /* JADX INFO: renamed from: v */
    private final C7725w3 f28688v;

    /* JADX INFO: renamed from: w */
    private final InterfaceC7046a0 f28689w;

    /* JADX INFO: renamed from: x */
    private final InterfaceC7651o f28690x;

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function1 {
        b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31638a(InterfaceC7276h.c segment) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            if (segment instanceof InterfaceC7276h.c.a) {
                InterfaceC7276h.c.a aVar = (InterfaceC7276h.c.a) segment;
                InterfaceC7276h.c.a.m31624b(aVar, C7281m.this.f28689w, null, 2, null);
                C7281m c7281m = C7281m.this;
                c7281m.mo31563f(c7281m.mo31564g() + 1);
                C7281m.this.mo31562e(aVar.m31626c().m33643g0());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m31638a((InterfaceC7276h.c) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8033o implements Function1 {
        c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31639a(InterfaceC7276h.c segment) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            if (segment instanceof InterfaceC7276h.c.a) {
                InterfaceC7276h.c.a.m31624b((InterfaceC7276h.c.a) segment, C7281m.this.f28689w, null, 2, null);
                C7281m c7281m = C7281m.this;
                c7281m.mo31563f(c7281m.mo31564g() + 1);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m31639a((InterfaceC7276h.c) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.m$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ File f28694b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(File file) {
            super(1);
            this.f28694b = file;
        }

        /* JADX INFO: renamed from: a */
        public final void m31640a(InterfaceC7276h.c segment) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            if (segment instanceof InterfaceC7276h.c.a) {
                InterfaceC7276h.c.a.m31624b((InterfaceC7276h.c.a) segment, C7281m.this.f28689w, null, 2, null);
            }
            C7281m.this.mo31563f(-1);
            AbstractC7686i.m33389a(this.f28694b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m31640a((InterfaceC7276h.c) obj);
            return Unit.f30640a;
        }
    }

    public /* synthetic */ C7281m(C7725w3 c7725w3, InterfaceC7046a0 interfaceC7046a0, InterfaceC7651o interfaceC7651o, ScheduledExecutorService scheduledExecutorService, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c7725w3, interfaceC7046a0, interfaceC7651o, scheduledExecutorService, (i10 & 16) != 0 ? null : function1);
    }

    /* JADX INFO: renamed from: H */
    private final void m31633H(String str, final Function1 function1) {
        final C7300s c7300sM31569r = m31569r();
        if (c7300sM31569r == null) {
            this.f28688v.getLogger().mo30530c(EnumC7422f3.DEBUG, "Recorder config is not set, not creating segment for task: " + str, new Object[0]);
            return;
        }
        long jMo31068a = this.f28690x.mo31068a();
        final Date dateM31574w = m31574w();
        if (dateM31574w == null) {
            return;
        }
        final long time = jMo31068a - dateM31574w.getTime();
        final C7574x c7574xMo31559a = mo31559a();
        m31570s().submit(new RunnableC7331l("SessionCaptureStrategy." + str, new Runnable() { // from class: io.sentry.android.replay.capture.i
            @Override // java.lang.Runnable
            public final void run() {
                C7281m.m31634I(this.f28675a, time, dateM31574w, c7574xMo31559a, c7300sM31569r, function1);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final void m31634I(C7281m c7281m, long j10, Date date, C7574x c7574x, C7300s c7300s, Function1 function1) {
        function1.invoke(AbstractC7269a.m31555n(c7281m, j10, date, c7574x, c7281m.mo31564g(), c7300s.m31717c(), c7300s.m31718d(), c7300s.m31716b(), c7300s.m31715a(), null, null, null, null, null, 7936, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final void m31635J(C7281m c7281m, Function2 function2, long j10, C7300s c7300s) {
        C7290i c7290iM31567o = c7281m.m31567o();
        if (c7290iM31567o != null) {
            function2.invoke(c7290iM31567o, Long.valueOf(j10));
        }
        Date dateM31574w = c7281m.m31574w();
        if (dateM31574w == null) {
            c7281m.f28688v.getLogger().mo30530c(EnumC7422f3.DEBUG, "Segment timestamp is not set, not recording frame", new Object[0]);
            return;
        }
        if (c7281m.m31575x().get()) {
            c7281m.f28688v.getLogger().mo30530c(EnumC7422f3.DEBUG, "Not capturing segment, because the app is terminating, will be captured on next launch", new Object[0]);
            return;
        }
        if (c7300s == null) {
            c7281m.f28688v.getLogger().mo30530c(EnumC7422f3.DEBUG, "Recorder config is not set, not capturing a segment", new Object[0]);
            return;
        }
        long jMo31068a = c7281m.f28690x.mo31068a();
        if (jMo31068a - dateM31574w.getTime() >= c7281m.f28688v.getSessionReplay().m33696r()) {
            InterfaceC7276h.c cVarM31555n = AbstractC7269a.m31555n(c7281m, c7281m.f28688v.getSessionReplay().m33696r(), dateM31574w, c7281m.mo31559a(), c7281m.mo31564g(), c7300s.m31717c(), c7300s.m31718d(), c7300s.m31716b(), c7300s.m31715a(), null, null, null, null, null, 7936, null);
            if (cVarM31555n instanceof InterfaceC7276h.c.a) {
                InterfaceC7276h.c.a aVar = (InterfaceC7276h.c.a) cVarM31555n;
                InterfaceC7276h.c.a.m31624b(aVar, c7281m.f28689w, null, 2, null);
                c7281m.mo31563f(c7281m.mo31564g() + 1);
                c7281m.mo31562e(aVar.m31626c().m33643g0());
            }
        }
        if (jMo31068a - c7281m.m31571t().get() >= c7281m.f28688v.getSessionReplay().m33694p()) {
            c7281m.f28688v.getReplayController().stop();
            c7281m.f28688v.getLogger().mo30530c(EnumC7422f3.INFO, "Session replay deadline exceeded (1h), stopping recording", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final void m31636K(C7281m c7281m, InterfaceC7035Y it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo30410i(c7281m.mo31559a());
        String strMo30390L = it.mo30390L();
        c7281m.m31558B(strMo30390L != null ? StringsKt.m34873U0(strMo30390L, '.', null, 2, null) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final void m31637L(InterfaceC7035Y it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo30410i(C7574x.f29569b);
    }

    @Override // io.sentry.android.replay.capture.AbstractC7269a, io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: d */
    public void mo31561d(int i10, C7574x replayId, C7730x3.b bVar) {
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        super.mo31561d(i10, replayId, bVar);
        InterfaceC7046a0 interfaceC7046a0 = this.f28689w;
        if (interfaceC7046a0 != null) {
            interfaceC7046a0.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.replay.capture.j
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    C7281m.m31636K(this.f28681a, interfaceC7035Y);
                }
            });
        }
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: h */
    public void mo31608h(boolean z10, Function1 onSegmentSent) {
        Intrinsics.checkNotNullParameter(onSegmentSent, "onSegmentSent");
        if (this.f28688v.getSessionReplay().m33699u()) {
            this.f28688v.getLogger().mo30530c(EnumC7422f3.DEBUG, "Replay is already running in 'session' mode, not capturing for event", new Object[0]);
        }
        m31575x().set(z10);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: i */
    public void mo31609i(Bitmap bitmap, final Function2 store) {
        Intrinsics.checkNotNullParameter(store, "store");
        final C7300s c7300sM31569r = m31569r();
        final long jMo31068a = this.f28690x.mo31068a();
        m31570s().submit(new RunnableC7331l("SessionCaptureStrategy.add_frame", new Runnable() { // from class: io.sentry.android.replay.capture.l
            @Override // java.lang.Runnable
            public final void run() {
                C7281m.m31635J(this.f28682a, store, jMo31068a, c7300sM31569r);
            }
        }));
    }

    @Override // io.sentry.android.replay.capture.AbstractC7269a, io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: k */
    public void mo31565k(C7300s recorderConfig) {
        Intrinsics.checkNotNullParameter(recorderConfig, "recorderConfig");
        m31633H("onConfigurationChanged", new b());
        super.mo31565k(recorderConfig);
    }

    @Override // io.sentry.android.replay.capture.AbstractC7269a, io.sentry.android.replay.capture.InterfaceC7276h
    public void pause() {
        m31633H("pause", new c());
        super.pause();
    }

    @Override // io.sentry.android.replay.capture.AbstractC7269a, io.sentry.android.replay.capture.InterfaceC7276h
    public void stop() throws Exception {
        C7290i c7290iM31567o = m31567o();
        m31633H("stop", new d(c7290iM31567o != null ? c7290iM31567o.m31663C0() : null));
        InterfaceC7046a0 interfaceC7046a0 = this.f28689w;
        if (interfaceC7046a0 != null) {
            interfaceC7046a0.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.replay.capture.k
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    C7281m.m31637L(interfaceC7035Y);
                }
            });
        }
        super.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7281m(C7725w3 options, InterfaceC7046a0 interfaceC7046a0, InterfaceC7651o dateProvider, ScheduledExecutorService executor, Function1 function1) {
        super(options, interfaceC7046a0, dateProvider, executor, function1);
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f28688v = options;
        this.f28689w = interfaceC7046a0;
        this.f28690x = dateProvider;
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: b */
    public InterfaceC7276h mo31607b() {
        return this;
    }
}
