package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import io.sentry.AbstractC7487l;
import io.sentry.C7725w3;
import io.sentry.C7730x3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import io.sentry.android.replay.C7290i;
import io.sentry.android.replay.C7300s;
import io.sentry.android.replay.util.AbstractC7332m;
import io.sentry.android.replay.util.RunnableC7331l;
import io.sentry.protocol.C7574x;
import io.sentry.transport.InterfaceC7651o;
import io.sentry.util.AbstractC7686i;
import io.sentry.util.C7709z;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8006B;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7274f extends AbstractC7269a {

    /* JADX INFO: renamed from: A */
    public static final a f28653A = new a(null);

    /* JADX INFO: renamed from: B */
    public static final int f28654B = 8;

    /* JADX INFO: renamed from: v */
    private final C7725w3 f28655v;

    /* JADX INFO: renamed from: w */
    private final InterfaceC7046a0 f28656w;

    /* JADX INFO: renamed from: x */
    private final InterfaceC7651o f28657x;

    /* JADX INFO: renamed from: y */
    private final C7709z f28658y;

    /* JADX INFO: renamed from: z */
    private final List f28659z;

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function1 f28661b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1 function1) {
            super(1);
            this.f28661b = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m31610a(InterfaceC7276h.c segment) throws InterruptedException {
            Intrinsics.checkNotNullParameter(segment, "segment");
            C7274f c7274f = C7274f.this;
            c7274f.m31599K(c7274f.f28659z);
            if (segment instanceof InterfaceC7276h.c.a) {
                InterfaceC7276h.c.a aVar = (InterfaceC7276h.c.a) segment;
                InterfaceC7276h.c.a.m31624b(aVar, C7274f.this.f28656w, null, 2, null);
                Function1 function1 = this.f28661b;
                Date dateM33643g0 = aVar.m31626c().m33643g0();
                Intrinsics.checkNotNullExpressionValue(dateM33643g0, "getTimestamp(...)");
                function1.invoke(dateM33643g0);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InterruptedException {
            m31610a((InterfaceC7276h.c) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8033o implements Function1 {
        c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31611a(InterfaceC7276h.c segment) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            if (segment instanceof InterfaceC7276h.c.a) {
                C7274f.this.f28659z.add(segment);
                C7274f c7274f = C7274f.this;
                c7274f.mo31563f(c7274f.mo31564g() + 1);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m31611a((InterfaceC7276h.c) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8033o implements Function1 {
        d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31612a(InterfaceC7276h.c segment) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            if (segment instanceof InterfaceC7276h.c.a) {
                C7274f.this.f28659z.add(segment);
                C7274f c7274f = C7274f.this;
                c7274f.mo31563f(c7274f.mo31564g() + 1);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m31612a((InterfaceC7276h.c) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.f$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f28664a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C7274f f28665b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8006B f28666c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j10, C7274f c7274f, C8006B c8006b) {
            super(1);
            this.f28664a = j10;
            this.f28665b = c7274f;
            this.f28666c = c8006b;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC7276h.c.a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.m31626c().m33643g0().getTime() >= this.f28664a) {
                return Boolean.FALSE;
            }
            C7274f c7274f = this.f28665b;
            c7274f.mo31563f(c7274f.mo31564g() - 1);
            this.f28665b.m31603O(it.m31626c().m33644h0());
            this.f28666c.f30722a = true;
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7274f(C7725w3 options, InterfaceC7046a0 interfaceC7046a0, InterfaceC7651o dateProvider, C7709z random, ScheduledExecutorService executor, Function1 function1) {
        super(options, interfaceC7046a0, dateProvider, executor, function1);
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f28655v = options;
        this.f28656w = interfaceC7046a0;
        this.f28657x = dateProvider;
        this.f28658y = random;
        this.f28659z = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m31599K(List list) throws InterruptedException {
        InterfaceC7276h.c.a aVar = (InterfaceC7276h.c.a) CollectionsKt.m34550J(list);
        while (aVar != null) {
            InterfaceC7276h.c.a.m31624b(aVar, this.f28656w, null, 2, null);
            aVar = (InterfaceC7276h.c.a) CollectionsKt.m34550J(list);
            Thread.sleep(100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final void m31600L(C7274f c7274f, InterfaceC7035Y it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo30410i(c7274f.mo31559a());
    }

    /* JADX INFO: renamed from: M */
    private final void m31601M(String str, final Function1 function1) {
        final Date dateM32408e;
        Long lM31664F;
        final C7300s c7300sM31569r = m31569r();
        if (c7300sM31569r == null) {
            this.f28655v.getLogger().mo30530c(EnumC7422f3.DEBUG, "Recorder config is not set, not creating segment for task: " + str, new Object[0]);
            return;
        }
        long jM33682c = this.f28655v.getSessionReplay().m33682c();
        long jMo31068a = this.f28657x.mo31068a();
        C7290i c7290iM31567o = m31567o();
        if (c7290iM31567o == null || (lM31664F = c7290iM31567o.m31664F()) == null || (dateM32408e = AbstractC7487l.m32408e(lM31664F.longValue())) == null) {
            dateM32408e = AbstractC7487l.m32408e(jMo31068a - jM33682c);
        }
        Intrinsics.m34619d(dateM32408e);
        final long time = jMo31068a - dateM32408e.getTime();
        final C7574x c7574xMo31559a = mo31559a();
        m31570s().submit(new RunnableC7331l("BufferCaptureStrategy." + str, new Runnable() { // from class: io.sentry.android.replay.capture.b
            @Override // java.lang.Runnable
            public final void run() {
                C7274f.m31602N(this.f28641a, time, dateM32408e, c7574xMo31559a, c7300sM31569r, function1);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final void m31602N(C7274f c7274f, long j10, Date date, C7574x c7574x, C7300s c7300s, Function1 function1) {
        function1.invoke(AbstractC7269a.m31555n(c7274f, j10, date, c7574x, c7274f.mo31564g(), c7300s.m31717c(), c7300s.m31718d(), c7300s.m31716b(), c7300s.m31715a(), null, null, null, null, null, 7936, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final void m31603O(File file) {
        if (file == null) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            this.f28655v.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to delete replay segment: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.f28655v.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Failed to delete replay segment: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final void m31604P(C7274f c7274f, Function2 function2, long j10) {
        C7290i c7290iM31567o = c7274f.m31567o();
        if (c7290iM31567o != null) {
            function2.invoke(c7290iM31567o, Long.valueOf(j10));
        }
        long jMo31068a = c7274f.f28657x.mo31068a() - c7274f.f28655v.getSessionReplay().m33682c();
        C7290i c7290iM31567o2 = c7274f.m31567o();
        c7274f.m31558B(c7290iM31567o2 != null ? c7290iM31567o2.m31667f1(jMo31068a) : null);
        c7274f.m31605Q(c7274f.f28659z, jMo31068a);
    }

    /* JADX INFO: renamed from: Q */
    private final void m31605Q(List list, long j10) {
        C8006B c8006b = new C8006B();
        CollectionsKt.m34549I(list, new e(j10, this, c8006b));
        if (c8006b.f30722a) {
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                ((InterfaceC7276h.c.a) obj).m31627d(i10);
                i10 = i11;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final void m31606R(File file, C7274f c7274f) {
        AbstractC7686i.m33389a(file);
        c7274f.mo31563f(-1);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: b */
    public InterfaceC7276h mo31607b() {
        if (m31575x().get()) {
            this.f28655v.getLogger().mo30530c(EnumC7422f3.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        C7281m c7281m = new C7281m(this.f28655v, this.f28656w, this.f28657x, m31570s(), null, 16, null);
        c7281m.m31577z(m31569r());
        c7281m.mo31561d(mo31564g(), mo31559a(), C7730x3.b.BUFFER);
        return c7281m;
    }

    @Override // io.sentry.android.replay.capture.AbstractC7269a, io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: c */
    public void mo31560c(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.mo31560c(event);
        InterfaceC7276h.a.m31619h(InterfaceC7276h.f28668a, m31568p(), this.f28657x.mo31068a() - this.f28655v.getSessionReplay().m33682c(), null, 4, null);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: h */
    public void mo31608h(boolean z10, Function1 onSegmentSent) {
        Intrinsics.checkNotNullParameter(onSegmentSent, "onSegmentSent");
        if (!AbstractC7332m.m31798a(this.f28658y, this.f28655v.getSessionReplay().m33690l())) {
            this.f28655v.getLogger().mo30530c(EnumC7422f3.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
            return;
        }
        InterfaceC7046a0 interfaceC7046a0 = this.f28656w;
        if (interfaceC7046a0 != null) {
            interfaceC7046a0.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.replay.capture.c
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    C7274f.m31600L(this.f28647a, interfaceC7035Y);
                }
            });
        }
        if (!z10) {
            m31601M("capture_replay", new b(onSegmentSent));
        } else {
            m31575x().set(true);
            this.f28655v.getLogger().mo30530c(EnumC7422f3.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
        }
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: i */
    public void mo31609i(Bitmap bitmap, final Function2 store) {
        Intrinsics.checkNotNullParameter(store, "store");
        final long jMo31068a = this.f28657x.mo31068a();
        m31570s().submit(new RunnableC7331l("BufferCaptureStrategy.add_frame", new Runnable() { // from class: io.sentry.android.replay.capture.e
            @Override // java.lang.Runnable
            public final void run() {
                C7274f.m31604P(this.f28650a, store, jMo31068a);
            }
        }));
    }

    @Override // io.sentry.android.replay.capture.AbstractC7269a, io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: k */
    public void mo31565k(C7300s recorderConfig) {
        Intrinsics.checkNotNullParameter(recorderConfig, "recorderConfig");
        m31601M("configuration_changed", new c());
        super.mo31565k(recorderConfig);
    }

    @Override // io.sentry.android.replay.capture.AbstractC7269a, io.sentry.android.replay.capture.InterfaceC7276h
    public void pause() {
        m31601M("pause", new d());
        super.pause();
    }

    @Override // io.sentry.android.replay.capture.AbstractC7269a, io.sentry.android.replay.capture.InterfaceC7276h
    public void stop() throws Exception {
        C7290i c7290iM31567o = m31567o();
        final File fileM31663C0 = c7290iM31567o != null ? c7290iM31567o.m31663C0() : null;
        m31570s().submit(new RunnableC7331l("BufferCaptureStrategy.stop", new Runnable() { // from class: io.sentry.android.replay.capture.d
            @Override // java.lang.Runnable
            public final void run() {
                C7274f.m31606R(fileM31663C0, this);
            }
        }));
        super.stop();
    }
}
