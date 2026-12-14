package io.sentry.android.replay.capture;

import android.view.MotionEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import io.sentry.AbstractC7487l;
import io.sentry.C7725w3;
import io.sentry.C7730x3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7046a0;
import io.sentry.android.replay.C7290i;
import io.sentry.android.replay.C7300s;
import io.sentry.android.replay.gestures.C7287b;
import io.sentry.android.replay.util.RunnableC7331l;
import io.sentry.android.replay.util.ScheduledExecutorServiceC7330k;
import io.sentry.protocol.C7574x;
import io.sentry.transport.InterfaceC7651o;
import java.util.Date;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8036r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p009A8.InterfaceC0042d;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7269a implements InterfaceC7276h {

    /* JADX INFO: renamed from: b */
    private final C7725w3 f28560b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7046a0 f28561c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7651o f28562d;

    /* JADX INFO: renamed from: e */
    private final ScheduledExecutorService f28563e;

    /* JADX INFO: renamed from: f */
    private final Function1 f28564f;

    /* JADX INFO: renamed from: g */
    private final Lazy f28565g;

    /* JADX INFO: renamed from: h */
    private final C7287b f28566h;

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f28567i;

    /* JADX INFO: renamed from: j */
    private C7290i f28568j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC0042d f28569k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC0042d f28570l;

    /* JADX INFO: renamed from: m */
    private final AtomicLong f28571m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC0042d f28572n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC0042d f28573o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC0042d f28574p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC0042d f28575q;

    /* JADX INFO: renamed from: r */
    private final Deque f28576r;

    /* JADX INFO: renamed from: t */
    static final /* synthetic */ InterfaceC8071k[] f28558t = {C8010F.m34601d(new C8036r(AbstractC7269a.class, "recorderConfig", "getRecorderConfig$sentry_android_replay_release()Lio/sentry/android/replay/ScreenshotRecorderConfig;", 0)), C8010F.m34601d(new C8036r(AbstractC7269a.class, "segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;", 0)), C8010F.m34601d(new C8036r(AbstractC7269a.class, "screenAtStart", "getScreenAtStart()Ljava/lang/String;", 0)), C8010F.m34601d(new C8036r(AbstractC7269a.class, "currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;", 0)), C8010F.m34601d(new C8036r(AbstractC7269a.class, "currentSegment", "getCurrentSegment()I", 0)), C8010F.m34601d(new C8036r(AbstractC7269a.class, "replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;", 0))};

    /* JADX INFO: renamed from: s */
    public static final a f28557s = new a(null);

    /* JADX INFO: renamed from: u */
    public static final int f28559u = 8;

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private int f28577a;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            Intrinsics.checkNotNullParameter(r10, "r");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SentryReplayPersister-");
            int i10 = this.f28577a;
            this.f28577a = i10 + 1;
            sb2.append(i10);
            Thread thread = new Thread(r10, sb2.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8033o implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorServiceC7330k invoke() {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new b());
            Intrinsics.m34619d(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
            return new ScheduledExecutorServiceC7330k(scheduledExecutorServiceNewSingleThreadScheduledExecutor, AbstractC7269a.this.f28560b);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements InterfaceC0042d {

        /* JADX INFO: renamed from: a */
        private final AtomicReference f28579a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC7269a f28580b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f28581c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC7269a f28582d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f28583e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Function0 f28584a;

            public a(Function0 function0) {
                this.f28584a = function0;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f28584a.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$d$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8033o implements Function0 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f28585a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Object f28586b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Object f28587c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ AbstractC7269a f28588d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ String f28589e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, AbstractC7269a abstractC7269a, String str2) {
                super(0);
                this.f28585a = str;
                this.f28586b = obj;
                this.f28587c = obj2;
                this.f28588d = abstractC7269a;
                this.f28589e = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m31580a() throws Exception {
                Object obj = this.f28587c;
                C7290i c7290iM31567o = this.f28588d.m31567o();
                if (c7290iM31567o != null) {
                    c7290iM31567o.m31666Y0(this.f28589e, String.valueOf(obj));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                m31580a();
                return Unit.f30640a;
            }
        }

        public d(Object obj, AbstractC7269a abstractC7269a, String str, AbstractC7269a abstractC7269a2, String str2) {
            this.f28580b = abstractC7269a;
            this.f28581c = str;
            this.f28582d = abstractC7269a2;
            this.f28583e = str2;
            this.f28579a = new AtomicReference(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31579c(Function0 function0) {
            if (this.f28580b.f28560b.getThreadChecker().mo31311c()) {
                this.f28580b.m31556q().submit(new RunnableC7331l("CaptureStrategy.runInBackground", new a(function0)));
                return;
            }
            try {
                function0.invoke();
            } catch (Throwable th) {
                this.f28580b.f28560b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }

        @Override // p009A8.InterfaceC0042d, p009A8.InterfaceC0041c
        /* JADX INFO: renamed from: a */
        public Object mo147a(Object obj, InterfaceC8071k property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return this.f28579a.get();
        }

        @Override // p009A8.InterfaceC0042d
        /* JADX INFO: renamed from: b */
        public void mo148b(Object obj, InterfaceC8071k property, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            Object andSet = this.f28579a.getAndSet(obj2);
            if (Intrinsics.m34617b(andSet, obj2)) {
                return;
            }
            m31579c(new b(this.f28581c, andSet, obj2, this.f28582d, this.f28583e));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements InterfaceC0042d {

        /* JADX INFO: renamed from: a */
        private final AtomicReference f28590a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC7269a f28591b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f28592c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC7269a f28593d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f28594e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Function0 f28595a;

            public a(Function0 function0) {
                this.f28595a = function0;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f28595a.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$e$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8033o implements Function0 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f28596a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Object f28597b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Object f28598c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ AbstractC7269a f28599d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ String f28600e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, AbstractC7269a abstractC7269a, String str2) {
                super(0);
                this.f28596a = str;
                this.f28597b = obj;
                this.f28598c = obj2;
                this.f28599d = abstractC7269a;
                this.f28600e = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m31582a() throws Exception {
                Object obj = this.f28598c;
                C7290i c7290iM31567o = this.f28599d.m31567o();
                if (c7290iM31567o != null) {
                    c7290iM31567o.m31666Y0(this.f28600e, String.valueOf(obj));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                m31582a();
                return Unit.f30640a;
            }
        }

        public e(Object obj, AbstractC7269a abstractC7269a, String str, AbstractC7269a abstractC7269a2, String str2) {
            this.f28591b = abstractC7269a;
            this.f28592c = str;
            this.f28593d = abstractC7269a2;
            this.f28594e = str2;
            this.f28590a = new AtomicReference(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31581c(Function0 function0) {
            if (this.f28591b.f28560b.getThreadChecker().mo31311c()) {
                this.f28591b.m31556q().submit(new RunnableC7331l("CaptureStrategy.runInBackground", new a(function0)));
                return;
            }
            try {
                function0.invoke();
            } catch (Throwable th) {
                this.f28591b.f28560b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }

        @Override // p009A8.InterfaceC0042d, p009A8.InterfaceC0041c
        /* JADX INFO: renamed from: a */
        public Object mo147a(Object obj, InterfaceC8071k property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return this.f28590a.get();
        }

        @Override // p009A8.InterfaceC0042d
        /* JADX INFO: renamed from: b */
        public void mo148b(Object obj, InterfaceC8071k property, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            Object andSet = this.f28590a.getAndSet(obj2);
            if (Intrinsics.m34617b(andSet, obj2)) {
                return;
            }
            m31581c(new b(this.f28592c, andSet, obj2, this.f28593d, this.f28594e));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements InterfaceC0042d {

        /* JADX INFO: renamed from: a */
        private final AtomicReference f28601a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC7269a f28602b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f28603c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC7269a f28604d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f28605e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Function0 f28606a;

            public a(Function0 function0) {
                this.f28606a = function0;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f28606a.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$f$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8033o implements Function0 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f28607a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Object f28608b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Object f28609c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ AbstractC7269a f28610d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ String f28611e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, AbstractC7269a abstractC7269a, String str2) {
                super(0);
                this.f28607a = str;
                this.f28608b = obj;
                this.f28609c = obj2;
                this.f28610d = abstractC7269a;
                this.f28611e = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m31584a() throws Exception {
                Object obj = this.f28609c;
                C7290i c7290iM31567o = this.f28610d.m31567o();
                if (c7290iM31567o != null) {
                    c7290iM31567o.m31666Y0(this.f28611e, String.valueOf(obj));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                m31584a();
                return Unit.f30640a;
            }
        }

        public f(Object obj, AbstractC7269a abstractC7269a, String str, AbstractC7269a abstractC7269a2, String str2) {
            this.f28602b = abstractC7269a;
            this.f28603c = str;
            this.f28604d = abstractC7269a2;
            this.f28605e = str2;
            this.f28601a = new AtomicReference(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31583c(Function0 function0) {
            if (this.f28602b.f28560b.getThreadChecker().mo31311c()) {
                this.f28602b.m31556q().submit(new RunnableC7331l("CaptureStrategy.runInBackground", new a(function0)));
                return;
            }
            try {
                function0.invoke();
            } catch (Throwable th) {
                this.f28602b.f28560b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }

        @Override // p009A8.InterfaceC0042d, p009A8.InterfaceC0041c
        /* JADX INFO: renamed from: a */
        public Object mo147a(Object obj, InterfaceC8071k property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return this.f28601a.get();
        }

        @Override // p009A8.InterfaceC0042d
        /* JADX INFO: renamed from: b */
        public void mo148b(Object obj, InterfaceC8071k property, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            Object andSet = this.f28601a.getAndSet(obj2);
            if (Intrinsics.m34617b(andSet, obj2)) {
                return;
            }
            m31583c(new b(this.f28603c, andSet, obj2, this.f28604d, this.f28605e));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements InterfaceC0042d {

        /* JADX INFO: renamed from: a */
        private final AtomicReference f28612a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC7269a f28613b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f28614c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC7269a f28615d;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$g$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Function0 f28616a;

            public a(Function0 function0) {
                this.f28616a = function0;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f28616a.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$g$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8033o implements Function0 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f28617a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Object f28618b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Object f28619c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ AbstractC7269a f28620d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, AbstractC7269a abstractC7269a) {
                super(0);
                this.f28617a = str;
                this.f28618b = obj;
                this.f28619c = obj2;
                this.f28620d = abstractC7269a;
            }

            /* JADX INFO: renamed from: a */
            public final void m31586a() throws Exception {
                Object obj = this.f28618b;
                C7300s c7300s = (C7300s) this.f28619c;
                if (c7300s == null) {
                    return;
                }
                C7290i c7290iM31567o = this.f28620d.m31567o();
                if (c7290iM31567o != null) {
                    c7290iM31567o.m31666Y0("config.height", String.valueOf(c7300s.m31717c()));
                }
                C7290i c7290iM31567o2 = this.f28620d.m31567o();
                if (c7290iM31567o2 != null) {
                    c7290iM31567o2.m31666Y0("config.width", String.valueOf(c7300s.m31718d()));
                }
                C7290i c7290iM31567o3 = this.f28620d.m31567o();
                if (c7290iM31567o3 != null) {
                    c7290iM31567o3.m31666Y0("config.frame-rate", String.valueOf(c7300s.m31716b()));
                }
                C7290i c7290iM31567o4 = this.f28620d.m31567o();
                if (c7290iM31567o4 != null) {
                    c7290iM31567o4.m31666Y0("config.bit-rate", String.valueOf(c7300s.m31715a()));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                m31586a();
                return Unit.f30640a;
            }
        }

        public g(Object obj, AbstractC7269a abstractC7269a, String str, AbstractC7269a abstractC7269a2) {
            this.f28613b = abstractC7269a;
            this.f28614c = str;
            this.f28615d = abstractC7269a2;
            this.f28612a = new AtomicReference(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31585c(Function0 function0) {
            if (this.f28613b.f28560b.getThreadChecker().mo31311c()) {
                this.f28613b.m31556q().submit(new RunnableC7331l("CaptureStrategy.runInBackground", new a(function0)));
                return;
            }
            try {
                function0.invoke();
            } catch (Throwable th) {
                this.f28613b.f28560b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }

        @Override // p009A8.InterfaceC0042d, p009A8.InterfaceC0041c
        /* JADX INFO: renamed from: a */
        public Object mo147a(Object obj, InterfaceC8071k property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return this.f28612a.get();
        }

        @Override // p009A8.InterfaceC0042d
        /* JADX INFO: renamed from: b */
        public void mo148b(Object obj, InterfaceC8071k property, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            Object andSet = this.f28612a.getAndSet(obj2);
            if (Intrinsics.m34617b(andSet, obj2)) {
                return;
            }
            m31585c(new b(this.f28614c, andSet, obj2, this.f28615d));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements InterfaceC0042d {

        /* JADX INFO: renamed from: a */
        private final AtomicReference f28621a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC7269a f28622b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f28623c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC7269a f28624d;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$h$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Function0 f28625a;

            public a(Function0 function0) {
                this.f28625a = function0;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f28625a.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$h$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8033o implements Function0 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f28626a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Object f28627b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Object f28628c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ AbstractC7269a f28629d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, AbstractC7269a abstractC7269a) {
                super(0);
                this.f28626a = str;
                this.f28627b = obj;
                this.f28628c = obj2;
                this.f28629d = abstractC7269a;
            }

            /* JADX INFO: renamed from: a */
            public final void m31588a() throws Exception {
                Object obj = this.f28627b;
                Date date = (Date) this.f28628c;
                C7290i c7290iM31567o = this.f28629d.m31567o();
                if (c7290iM31567o != null) {
                    c7290iM31567o.m31666Y0("segment.timestamp", date == null ? null : AbstractC7487l.m32411h(date));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                m31588a();
                return Unit.f30640a;
            }
        }

        public h(Object obj, AbstractC7269a abstractC7269a, String str, AbstractC7269a abstractC7269a2) {
            this.f28622b = abstractC7269a;
            this.f28623c = str;
            this.f28624d = abstractC7269a2;
            this.f28621a = new AtomicReference(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31587c(Function0 function0) {
            if (this.f28622b.f28560b.getThreadChecker().mo31311c()) {
                this.f28622b.m31556q().submit(new RunnableC7331l("CaptureStrategy.runInBackground", new a(function0)));
                return;
            }
            try {
                function0.invoke();
            } catch (Throwable th) {
                this.f28622b.f28560b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }

        @Override // p009A8.InterfaceC0042d, p009A8.InterfaceC0041c
        /* JADX INFO: renamed from: a */
        public Object mo147a(Object obj, InterfaceC8071k property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return this.f28621a.get();
        }

        @Override // p009A8.InterfaceC0042d
        /* JADX INFO: renamed from: b */
        public void mo148b(Object obj, InterfaceC8071k property, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            Object andSet = this.f28621a.getAndSet(obj2);
            if (Intrinsics.m34617b(andSet, obj2)) {
                return;
            }
            m31587c(new b(this.f28623c, andSet, obj2, this.f28624d));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements InterfaceC0042d {

        /* JADX INFO: renamed from: a */
        private final AtomicReference f28630a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC7269a f28631b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f28632c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC7269a f28633d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f28634e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$i$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Function0 f28635a;

            public a(Function0 function0) {
                this.f28635a = function0;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f28635a.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$i$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8033o implements Function0 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f28636a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Object f28637b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Object f28638c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ AbstractC7269a f28639d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ String f28640e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, AbstractC7269a abstractC7269a, String str2) {
                super(0);
                this.f28636a = str;
                this.f28637b = obj;
                this.f28638c = obj2;
                this.f28639d = abstractC7269a;
                this.f28640e = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m31590a() throws Exception {
                Object obj = this.f28638c;
                C7290i c7290iM31567o = this.f28639d.m31567o();
                if (c7290iM31567o != null) {
                    c7290iM31567o.m31666Y0(this.f28640e, String.valueOf(obj));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                m31590a();
                return Unit.f30640a;
            }
        }

        public i(Object obj, AbstractC7269a abstractC7269a, String str, AbstractC7269a abstractC7269a2, String str2) {
            this.f28631b = abstractC7269a;
            this.f28632c = str;
            this.f28633d = abstractC7269a2;
            this.f28634e = str2;
            this.f28630a = new AtomicReference(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31589c(Function0 function0) {
            if (this.f28631b.f28560b.getThreadChecker().mo31311c()) {
                this.f28631b.m31556q().submit(new RunnableC7331l("CaptureStrategy.runInBackground", new a(function0)));
                return;
            }
            try {
                function0.invoke();
            } catch (Throwable th) {
                this.f28631b.f28560b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }

        @Override // p009A8.InterfaceC0042d, p009A8.InterfaceC0041c
        /* JADX INFO: renamed from: a */
        public Object mo147a(Object obj, InterfaceC8071k property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return this.f28630a.get();
        }

        @Override // p009A8.InterfaceC0042d
        /* JADX INFO: renamed from: b */
        public void mo148b(Object obj, InterfaceC8071k property, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            Object andSet = this.f28630a.getAndSet(obj2);
            if (Intrinsics.m34617b(andSet, obj2)) {
                return;
            }
            m31589c(new b(this.f28632c, andSet, obj2, this.f28633d, this.f28634e));
        }
    }

    public AbstractC7269a(C7725w3 options, InterfaceC7046a0 interfaceC7046a0, InterfaceC7651o dateProvider, ScheduledExecutorService replayExecutor, Function1 function1) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        Intrinsics.checkNotNullParameter(replayExecutor, "replayExecutor");
        this.f28560b = options;
        this.f28561c = interfaceC7046a0;
        this.f28562d = dateProvider;
        this.f28563e = replayExecutor;
        this.f28564f = function1;
        this.f28565g = AbstractC8202g.m35228a(new c());
        this.f28566h = new C7287b(dateProvider);
        this.f28567i = new AtomicBoolean(false);
        this.f28569k = new g(null, this, "", this);
        this.f28570l = new h(null, this, "segment.timestamp", this);
        this.f28571m = new AtomicLong();
        this.f28572n = new i(null, this, "replay.screen-at-start", this, "replay.screen-at-start");
        this.f28573o = new d(C7574x.f29569b, this, "replay.id", this, "replay.id");
        this.f28574p = new e(-1, this, "segment.id", this, "segment.id");
        this.f28575q = new f(null, this, "replay.type", this, "replay.type");
        this.f28576r = new ConcurrentLinkedDeque();
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ InterfaceC7276h.c m31555n(AbstractC7269a abstractC7269a, long j10, Date date, C7574x c7574x, int i10, int i11, int i12, int i13, int i14, C7730x3.b bVar, C7290i c7290i, String str, List list, Deque deque, int i15, Object obj) {
        if (obj == null) {
            return abstractC7269a.m31566m(j10, date, c7574x, i10, i11, i12, i13, i14, (i15 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? abstractC7269a.m31572u() : bVar, (i15 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? abstractC7269a.f28568j : c7290i, (i15 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? abstractC7269a.m31573v() : str, (i15 & 2048) != 0 ? null : list, (i15 & 4096) != 0 ? abstractC7269a.f28576r : deque);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSegmentInternal");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final ScheduledExecutorService m31556q() {
        return (ScheduledExecutorService) this.f28565g.getValue();
    }

    /* JADX INFO: renamed from: A */
    public void m31557A(C7730x3.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.f28575q.mo148b(this, f28558t[5], bVar);
    }

    /* JADX INFO: renamed from: B */
    protected final void m31558B(String str) {
        this.f28572n.mo148b(this, f28558t[2], str);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: a */
    public C7574x mo31559a() {
        return (C7574x) this.f28573o.mo147a(this, f28558t[3]);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: c */
    public void mo31560c(MotionEvent event) {
        List listM31655a;
        Intrinsics.checkNotNullParameter(event, "event");
        C7300s c7300sM31569r = m31569r();
        if (c7300sM31569r == null || (listM31655a = this.f28566h.m31655a(event, c7300sM31569r)) == null) {
            return;
        }
        CollectionsKt.m34543C(this.f28576r, listM31655a);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: d */
    public void mo31561d(int i10, C7574x replayId, C7730x3.b bVar) {
        C7290i c7290i;
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        Function1 function1 = this.f28564f;
        if (function1 == null || (c7290i = (C7290i) function1.invoke(replayId)) == null) {
            c7290i = new C7290i(this.f28560b, replayId);
        }
        this.f28568j = c7290i;
        m31576y(replayId);
        mo31563f(i10);
        if (bVar == null) {
            bVar = this instanceof C7281m ? C7730x3.b.SESSION : C7730x3.b.BUFFER;
        }
        m31557A(bVar);
        mo31562e(AbstractC7487l.m32407d());
        this.f28571m.set(this.f28562d.mo31068a());
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: e */
    public void mo31562e(Date date) {
        this.f28570l.mo148b(this, f28558t[1], date);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: f */
    public void mo31563f(int i10) {
        this.f28574p.mo148b(this, f28558t[4], Integer.valueOf(i10));
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: g */
    public int mo31564g() {
        return ((Number) this.f28574p.mo147a(this, f28558t[4])).intValue();
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    /* JADX INFO: renamed from: k */
    public void mo31565k(C7300s recorderConfig) {
        Intrinsics.checkNotNullParameter(recorderConfig, "recorderConfig");
        m31577z(recorderConfig);
    }

    /* JADX INFO: renamed from: m */
    protected final InterfaceC7276h.c m31566m(long j10, Date currentSegmentTimestamp, C7574x replayId, int i10, int i11, int i12, int i13, int i14, C7730x3.b replayType, C7290i c7290i, String str, List list, Deque events) {
        Intrinsics.checkNotNullParameter(currentSegmentTimestamp, "currentSegmentTimestamp");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        Intrinsics.checkNotNullParameter(replayType, "replayType");
        Intrinsics.checkNotNullParameter(events, "events");
        return InterfaceC7276h.f28668a.m31620c(this.f28561c, this.f28560b, j10, currentSegmentTimestamp, replayId, i10, i11, i12, replayType, c7290i, i13, i14, str, list, events);
    }

    /* JADX INFO: renamed from: o */
    protected final C7290i m31567o() {
        return this.f28568j;
    }

    /* JADX INFO: renamed from: p */
    protected final Deque m31568p() {
        return this.f28576r;
    }

    /* JADX INFO: renamed from: r */
    public final C7300s m31569r() {
        return (C7300s) this.f28569k.mo147a(this, f28558t[0]);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    public void resume() {
        mo31562e(AbstractC7487l.m32407d());
    }

    /* JADX INFO: renamed from: s */
    protected final ScheduledExecutorService m31570s() {
        return this.f28563e;
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    public void stop() throws Exception {
        C7290i c7290i = this.f28568j;
        if (c7290i != null) {
            c7290i.close();
        }
        this.f28571m.set(0L);
        mo31562e(null);
        C7574x EMPTY_ID = C7574x.f29569b;
        Intrinsics.checkNotNullExpressionValue(EMPTY_ID, "EMPTY_ID");
        m31576y(EMPTY_ID);
    }

    /* JADX INFO: renamed from: t */
    protected final AtomicLong m31571t() {
        return this.f28571m;
    }

    /* JADX INFO: renamed from: u */
    public C7730x3.b m31572u() {
        return (C7730x3.b) this.f28575q.mo147a(this, f28558t[5]);
    }

    /* JADX INFO: renamed from: v */
    protected final String m31573v() {
        return (String) this.f28572n.mo147a(this, f28558t[2]);
    }

    /* JADX INFO: renamed from: w */
    public Date m31574w() {
        return (Date) this.f28570l.mo147a(this, f28558t[1]);
    }

    /* JADX INFO: renamed from: x */
    protected final AtomicBoolean m31575x() {
        return this.f28567i;
    }

    /* JADX INFO: renamed from: y */
    public void m31576y(C7574x c7574x) {
        Intrinsics.checkNotNullParameter(c7574x, "<set-?>");
        this.f28573o.mo148b(this, f28558t[3], c7574x);
    }

    /* JADX INFO: renamed from: z */
    public final void m31577z(C7300s c7300s) {
        this.f28569k.mo148b(this, f28558t[0], c7300s);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7276h
    public void pause() {
    }
}
