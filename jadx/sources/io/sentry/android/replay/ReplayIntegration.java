package io.sentry.android.replay;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import io.sentry.C6950H;
import io.sentry.C6991P0;
import io.sentry.C7408d3;
import io.sentry.C7725w3;
import io.sentry.C7735y3;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7482k;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC6975M;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7405d0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7527p0;
import io.sentry.InterfaceC7733y1;
import io.sentry.InterfaceC7738z1;
import io.sentry.android.replay.capture.C7274f;
import io.sentry.android.replay.capture.C7281m;
import io.sentry.android.replay.capture.InterfaceC7276h;
import io.sentry.android.replay.gestures.C7286a;
import io.sentry.android.replay.gestures.InterfaceC7288c;
import io.sentry.android.replay.util.AbstractC7322c;
import io.sentry.android.replay.util.AbstractC7325f;
import io.sentry.android.replay.util.AbstractC7332m;
import io.sentry.android.replay.util.C7327h;
import io.sentry.android.replay.util.ScheduledExecutorServiceC7330k;
import io.sentry.cache.C7380t;
import io.sentry.hints.InterfaceC7442c;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7662z;
import io.sentry.transport.InterfaceC7651o;
import io.sentry.util.AbstractC7686i;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.C7678a;
import io.sentry.util.C7709z;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p462l8.AbstractC8202g;
import p585v8.AbstractC9251a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0098\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0003VXKBA\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u0019\u0010 \u001a\u00020\u00172\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u0019J\u001f\u0010'\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b,\u0010\u0019J\u000f\u0010-\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010\u0019J\u0019\u0010/\u001a\u00020\u00172\b\u0010.\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0011H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00172\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u000203H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0017H\u0016¢\u0006\u0004\b9\u0010\u0019J\u000f\u0010:\u001a\u00020)H\u0016¢\u0006\u0004\b:\u0010+J\u000f\u0010;\u001a\u00020\u0017H\u0016¢\u0006\u0004\b;\u0010\u0019J\u0017\u0010>\u001a\u00020\u00172\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0017H\u0016¢\u0006\u0004\b@\u0010\u0019J\u0017\u0010C\u001a\u00020\u00172\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00172\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00172\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010P\u001a\u00020\u00172\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020MH\u0016¢\u0006\u0004\bP\u0010QJ\u0015\u0010T\u001a\u00020\u00172\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010ZR\"\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010b\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010cR\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010iR\u001b\u0010p\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001b\u0010u\u001a\u00020q8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\br\u0010m\u001a\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020v8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010m\u001a\u0004\bx\u0010yR\u001b\u0010\u0080\u0001\u001a\u00020{8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001d\u0010\u0083\u0001\u001a\u00020{8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010}\u001a\u0005\b\u0082\u0001\u0010\u007fR\u001b\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b>\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R'\u0010\u008b\u0001\u001a\u0011\u0012\u0004\u0012\u00020)\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010\\R\u001a\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0091\u0001\u001a\n\u0012\u0004\u0012\u00020h\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010ZR\u0017\u0010\u0094\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010\u0093\u0001R\u0017\u0010\u0097\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010\u0096\u0001¨\u0006\u0099\u0001"}, m34231d2 = {"Lio/sentry/android/replay/ReplayIntegration;", "Lio/sentry/p0;", "Ljava/io/Closeable;", "Lio/sentry/android/replay/r;", "Lio/sentry/android/replay/gestures/c;", "Lio/sentry/z1;", "Lio/sentry/M$b;", "Lio/sentry/transport/z$b;", "Lio/sentry/android/replay/u;", "Landroid/content/Context;", "context", "Lio/sentry/transport/o;", "dateProvider", "Lkotlin/Function0;", "Lio/sentry/android/replay/g;", "recorderProvider", "Lkotlin/Function1;", "Lio/sentry/protocol/x;", "Lio/sentry/android/replay/i;", "replayCacheProvider", "<init>", "(Landroid/content/Context;Lio/sentry/transport/o;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "(Landroid/content/Context;Lio/sentry/transport/o;)V", "", "N1", "()V", "L1", "Y0", "M1", "O1", "", "unfinishedReplayId", "f1", "(Ljava/lang/String;)V", "k1", "Lio/sentry/a0;", "scopes", "Lio/sentry/w3;", "options", "i", "(Lio/sentry/a0;Lio/sentry/w3;)V", "", "J1", "()Z", "start", "resume", "isTerminating", "g", "(Ljava/lang/Boolean;)V", "H1", "()Lio/sentry/protocol/x;", "Lio/sentry/y1;", "converter", "A", "(Lio/sentry/y1;)V", "B", "()Lio/sentry/y1;", "pause", "p", "stop", "Landroid/graphics/Bitmap;", "bitmap", "v", "(Landroid/graphics/Bitmap;)V", "close", "Lio/sentry/M$a;", "status", "h", "(Lio/sentry/M$a;)V", "Lio/sentry/transport/z;", "rateLimiter", "o", "(Lio/sentry/transport/z;)V", "Landroid/view/MotionEvent;", "event", "c", "(Landroid/view/MotionEvent;)V", "", "width", "height", "j", "(II)V", "Lio/sentry/android/replay/s;", "config", "k", "(Lio/sentry/android/replay/s;)V", "a", "Landroid/content/Context;", "b", "Lio/sentry/transport/o;", "Lkotlin/jvm/functions/Function0;", "d", "Lkotlin/jvm/functions/Function1;", "e", "Lio/sentry/M$a;", "lastKnownConnectionStatus", "f", "Z", "debugMaskingEnabled", "Lio/sentry/w3;", "n", "Lio/sentry/a0;", "Lio/sentry/android/replay/g;", "recorder", "Lio/sentry/android/replay/gestures/a;", "Lio/sentry/android/replay/gestures/a;", "gestureRecorder", "Lio/sentry/util/z;", "q", "Lkotlin/Lazy;", "q1", "()Lio/sentry/util/z;", "random", "Lio/sentry/android/replay/p;", "r", "I1", "()Lio/sentry/android/replay/p;", "rootViewsSpy", "Lio/sentry/android/replay/util/k;", "s", "v1", "()Lio/sentry/android/replay/util/k;", "replayExecutor", "Ljava/util/concurrent/atomic/AtomicBoolean;", "t", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled$sentry_android_replay_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled", "u", "isManualPause$sentry_android_replay_release", "isManualPause", "Lio/sentry/android/replay/capture/h;", "Lio/sentry/android/replay/capture/h;", "captureStrategy", "w", "Lio/sentry/y1;", "replayBreadcrumbConverter", "x", "replayCaptureStrategyProvider", "Lio/sentry/android/replay/util/h;", "y", "Lio/sentry/android/replay/util/h;", "mainLooperHandler", "z", "gestureRecorderProvider", "Lio/sentry/util/a;", "Lio/sentry/util/a;", "lifecycleLock", "Lio/sentry/android/replay/m;", "Lio/sentry/android/replay/m;", "lifecycle", "C", "sentry-android-replay_release"}, m34232k = 1, m34233mv = {1, 9, 0}, m34235xi = 48)
public final class ReplayIntegration implements InterfaceC7527p0, Closeable, InterfaceC7299r, InterfaceC7288c, InterfaceC7738z1, InterfaceC6975M.b, C7662z.b, InterfaceC7319u {

    /* JADX INFO: renamed from: C */
    private static final C7258a f28512C = new C7258a(null);

    /* JADX INFO: renamed from: D */
    public static final int f28513D = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final C7678a lifecycleLock;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final C7294m lifecycle;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InterfaceC7651o dateProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function0 recorderProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function1 replayCacheProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private volatile InterfaceC6975M.a lastKnownConnectionStatus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean debugMaskingEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private C7725w3 options;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private InterfaceC7046a0 scopes;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private InterfaceC7285g recorder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private C7286a gestureRecorder;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Lazy random;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Lazy rootViewsSpy;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Lazy replayExecutor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final AtomicBoolean isEnabled;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final AtomicBoolean isManualPause;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private InterfaceC7276h captureStrategy;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private InterfaceC7733y1 replayBreadcrumbConverter;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private Function1 replayCaptureStrategyProvider;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private C7327h mainLooperHandler;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Function0 gestureRecorderProvider;

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C7258a {
        public /* synthetic */ C7258a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7258a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C7259b implements InterfaceC7442c {
        @Override // io.sentry.hints.InterfaceC7442c
        /* JADX INFO: renamed from: b */
        public boolean mo30897b() {
            return false;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class ThreadFactoryC7260c implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private int f28536a;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            Intrinsics.checkNotNullParameter(r10, "r");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SentryReplayIntegration-");
            int i10 = this.f28536a;
            this.f28536a = i10 + 1;
            sb2.append(i10);
            Thread thread = new Thread(r10, sb2.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C7261d extends AbstractC8033o implements Function1 {
        C7261d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m31524a(Date newTimestamp) {
            Intrinsics.checkNotNullParameter(newTimestamp, "newTimestamp");
            InterfaceC7276h interfaceC7276h = ReplayIntegration.this.captureStrategy;
            if (interfaceC7276h != null) {
                InterfaceC7276h interfaceC7276h2 = ReplayIntegration.this.captureStrategy;
                Integer numValueOf = interfaceC7276h2 != null ? Integer.valueOf(interfaceC7276h2.mo31564g()) : null;
                Intrinsics.m34619d(numValueOf);
                interfaceC7276h.mo31563f(numValueOf.intValue() + 1);
            }
            InterfaceC7276h interfaceC7276h3 = ReplayIntegration.this.captureStrategy;
            if (interfaceC7276h3 == null) {
                return;
            }
            interfaceC7276h3.mo31562e(newTimestamp);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m31524a((Date) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C7262e extends AbstractC8033o implements Function2 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bitmap f28538a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8009E f28539b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7262e(Bitmap bitmap, C8009E c8009e) {
            super(2);
            this.f28538a = bitmap;
            this.f28539b = c8009e;
        }

        /* JADX INFO: renamed from: a */
        public final void m31525a(C7290i onScreenshotRecorded, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(onScreenshotRecorded, "$this$onScreenshotRecorded");
            onScreenshotRecorded.m31669o(this.f28538a, j10, (String) this.f28539b.f30725a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
            m31525a((C7290i) obj, ((Number) obj2).longValue());
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C7263f extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C7263f f28540a = new C7263f();

        C7263f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C7709z invoke() {
            return new C7709z();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C7264g extends AbstractC8033o implements Function0 {
        C7264g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorServiceC7330k invoke() {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC7260c());
            Intrinsics.m34619d(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
            C7725w3 c7725w3 = ReplayIntegration.this.options;
            if (c7725w3 == null) {
                Intrinsics.m34635t("options");
                c7725w3 = null;
            }
            return new ScheduledExecutorServiceC7330k(scheduledExecutorServiceNewSingleThreadScheduledExecutor, c7725w3);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ReplayIntegration$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C7265h extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C7265h f28542a = new C7265h();

        C7265h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C7297p invoke() {
            return C7297p.f28745e.m31693b();
        }
    }

    static {
        C7408d3.m32082d().m32084b("maven:io.sentry:sentry-android-replay", "8.31.0");
    }

    public ReplayIntegration(Context context, InterfaceC7651o dateProvider, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        this.context = context;
        this.dateProvider = dateProvider;
        this.recorderProvider = function0;
        this.replayCacheProvider = function1;
        this.lastKnownConnectionStatus = InterfaceC6975M.a.UNKNOWN;
        this.random = AbstractC8202g.m35228a(C7263f.f28540a);
        this.rootViewsSpy = AbstractC8202g.m35228a(C7265h.f28542a);
        this.replayExecutor = AbstractC8202g.m35228a(new C7264g());
        this.isEnabled = new AtomicBoolean(false);
        this.isManualPause = new AtomicBoolean(false);
        C6991P0 c6991p0M30598b = C6991P0.m30598b();
        Intrinsics.checkNotNullExpressionValue(c6991p0M30598b, "getInstance(...)");
        this.replayBreadcrumbConverter = c6991p0M30598b;
        this.mainLooperHandler = new C7327h(null, 1, null);
        this.lifecycleLock = new C7678a();
        this.lifecycle = new C7294m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public static final void m31503K1(C8009E c8009e, InterfaceC7035Y it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strMo30390L = it.mo30390L();
        c8009e.f30725a = strMo30390L != null ? StringsKt.m34873U0(strMo30390L, '.', null, 2, null) : null;
    }

    /* JADX INFO: renamed from: L1 */
    private final void m31504L1() throws Exception {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.lifecycleLock.m33360a();
        try {
            if (this.isEnabled.get()) {
                C7294m c7294m = this.lifecycle;
                EnumC7295n enumC7295n = EnumC7295n.PAUSED;
                if (c7294m.m31684b(enumC7295n)) {
                    InterfaceC7285g interfaceC7285g = this.recorder;
                    if (interfaceC7285g != null) {
                        interfaceC7285g.pause();
                    }
                    InterfaceC7276h interfaceC7276h = this.captureStrategy;
                    if (interfaceC7276h != null) {
                        interfaceC7276h.pause();
                    }
                    this.lifecycle.m31686d(enumC7295n);
                    Unit unit = Unit.f30640a;
                    AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                    return;
                }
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

    /* JADX INFO: renamed from: M1 */
    private final void m31505M1() {
        if (this.recorder instanceof InterfaceC7283e) {
            CopyOnWriteArrayList copyOnWriteArrayListM31690i = m31518I1().m31690i();
            InterfaceC7285g interfaceC7285g = this.recorder;
            Intrinsics.m34620e(interfaceC7285g, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            copyOnWriteArrayListM31690i.add((InterfaceC7283e) interfaceC7285g);
        }
        m31518I1().m31690i().add(this.gestureRecorder);
    }

    /* JADX INFO: renamed from: N1 */
    private final void m31506N1() throws Exception {
        InterfaceC7046a0 interfaceC7046a0;
        InterfaceC7046a0 interfaceC7046a1;
        C7662z c7662zMo30553d;
        C7662z c7662zMo30553d2;
        InterfaceC7411e0 interfaceC7411e0M33360a = this.lifecycleLock.m33360a();
        try {
            if (this.isEnabled.get()) {
                C7294m c7294m = this.lifecycle;
                EnumC7295n enumC7295n = EnumC7295n.RESUMED;
                if (c7294m.m31684b(enumC7295n)) {
                    if (!this.isManualPause.get() && this.lastKnownConnectionStatus != InterfaceC6975M.a.DISCONNECTED && (((interfaceC7046a0 = this.scopes) == null || (c7662zMo30553d2 = interfaceC7046a0.mo30553d()) == null || !c7662zMo30553d2.m33321A(EnumC7482k.All)) && ((interfaceC7046a1 = this.scopes) == null || (c7662zMo30553d = interfaceC7046a1.mo30553d()) == null || !c7662zMo30553d.m33321A(EnumC7482k.Replay)))) {
                        this.lifecycle.m31686d(enumC7295n);
                        InterfaceC7276h interfaceC7276h = this.captureStrategy;
                        if (interfaceC7276h != null) {
                            interfaceC7276h.resume();
                        }
                        InterfaceC7285g interfaceC7285g = this.recorder;
                        if (interfaceC7285g != null) {
                            interfaceC7285g.resume();
                            Unit unit = Unit.f30640a;
                        }
                        AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                        return;
                    }
                    AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                    return;
                }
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

    /* JADX INFO: renamed from: O1 */
    private final void m31507O1() {
        if (this.recorder instanceof InterfaceC7283e) {
            CopyOnWriteArrayList copyOnWriteArrayListM31690i = m31518I1().m31690i();
            InterfaceC7285g interfaceC7285g = this.recorder;
            Intrinsics.m34620e(interfaceC7285g, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            copyOnWriteArrayListM31690i.remove((InterfaceC7283e) interfaceC7285g);
        }
        m31518I1().m31690i().remove(this.gestureRecorder);
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m31509Y0() throws Exception {
        InterfaceC7046a0 interfaceC7046a0;
        InterfaceC7046a0 interfaceC7046a1;
        C7662z c7662zMo30553d;
        C7662z c7662zMo30553d2;
        if (this.captureStrategy instanceof C7281m) {
            if (this.lastKnownConnectionStatus == InterfaceC6975M.a.DISCONNECTED || !(((interfaceC7046a0 = this.scopes) == null || (c7662zMo30553d2 = interfaceC7046a0.mo30553d()) == null || !c7662zMo30553d2.m33321A(EnumC7482k.All)) && ((interfaceC7046a1 = this.scopes) == null || (c7662zMo30553d = interfaceC7046a1.mo30553d()) == null || !c7662zMo30553d.m33321A(EnumC7482k.Replay)))) {
                m31504L1();
            }
        }
    }

    /* JADX INFO: renamed from: f1 */
    private final void m31510f1(String unfinishedReplayId) {
        File[] fileArrListFiles;
        C7725w3 c7725w3 = this.options;
        if (c7725w3 == null) {
            Intrinsics.m34635t("options");
            c7725w3 = null;
        }
        String cacheDirPath = c7725w3.getCacheDirPath();
        if (cacheDirPath == null || (fileArrListFiles = new File(cacheDirPath).listFiles()) == null) {
            return;
        }
        Intrinsics.m34619d(fileArrListFiles);
        for (File file : fileArrListFiles) {
            String name = file.getName();
            Intrinsics.m34619d(name);
            if (StringsKt.m35015K(name, "replay_", false, 2, null)) {
                String string = m31517H1().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (!StringsKt.m34864Q(name, string, false, 2, null) && (StringsKt.m34894f0(unfinishedReplayId) || !StringsKt.m34864Q(name, unfinishedReplayId, false, 2, null))) {
                    AbstractC7686i.m33389a(file);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g1 */
    static /* synthetic */ void m31511g1(ReplayIntegration replayIntegration, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        replayIntegration.m31510f1(str);
    }

    /* JADX INFO: renamed from: k1 */
    private final void m31512k1() {
        C7725w3 c7725w3 = this.options;
        C7725w3 c7725w4 = null;
        if (c7725w3 == null) {
            Intrinsics.m34635t("options");
            c7725w3 = null;
        }
        InterfaceC7405d0 executorService = c7725w3.getExecutorService();
        Intrinsics.checkNotNullExpressionValue(executorService, "getExecutorService(...)");
        C7725w3 c7725w5 = this.options;
        if (c7725w5 == null) {
            Intrinsics.m34635t("options");
        } else {
            c7725w4 = c7725w5;
        }
        AbstractC7325f.m31785b(executorService, c7725w4, "ReplayIntegration.finalize_previous_replay", new Runnable() { // from class: io.sentry.android.replay.k
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                ReplayIntegration.m31513m1(this.f28740a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public static final void m31513m1(ReplayIntegration replayIntegration) throws IOException {
        C7725w3 c7725w3;
        C7725w3 c7725w4 = replayIntegration.options;
        if (c7725w4 == null) {
            Intrinsics.m34635t("options");
            c7725w4 = null;
        }
        C7380t c7380tFindPersistingScopeObserver = c7725w4.findPersistingScopeObserver();
        if (c7380tFindPersistingScopeObserver != null) {
            C7725w3 c7725w5 = replayIntegration.options;
            if (c7725w5 == null) {
                Intrinsics.m34635t("options");
                c7725w5 = null;
            }
            String str = (String) c7380tFindPersistingScopeObserver.m31967B(c7725w5, "replay.json", String.class);
            if (str != null) {
                C7574x c7574x = new C7574x(str);
                if (Intrinsics.m34617b(c7574x, C7574x.f29569b)) {
                    m31511g1(replayIntegration, null, 1, null);
                    return;
                }
                C7290i.a aVar = C7290i.f28718r;
                C7725w3 c7725w6 = replayIntegration.options;
                if (c7725w6 == null) {
                    Intrinsics.m34635t("options");
                    c7725w6 = null;
                }
                C7282d c7282dM31674c = aVar.m31674c(c7725w6, c7574x, replayIntegration.replayCacheProvider);
                if (c7282dM31674c == null) {
                    m31511g1(replayIntegration, null, 1, null);
                    return;
                }
                C7725w3 c7725w7 = replayIntegration.options;
                if (c7725w7 == null) {
                    Intrinsics.m34635t("options");
                    c7725w7 = null;
                }
                Object objM31967B = c7380tFindPersistingScopeObserver.m31967B(c7725w7, "breadcrumbs.json", List.class);
                List list = objM31967B instanceof List ? (List) objM31967B : null;
                InterfaceC7276h.a aVar2 = InterfaceC7276h.f28668a;
                InterfaceC7046a0 interfaceC7046a0 = replayIntegration.scopes;
                C7725w3 c7725w8 = replayIntegration.options;
                if (c7725w8 == null) {
                    Intrinsics.m34635t("options");
                    c7725w3 = null;
                } else {
                    c7725w3 = c7725w8;
                }
                InterfaceC7276h.c cVarM31620c = aVar2.m31620c(interfaceC7046a0, c7725w3, c7282dM31674c.m31642b(), c7282dM31674c.m31648h(), c7574x, c7282dM31674c.m31644d(), c7282dM31674c.m31645e().m31717c(), c7282dM31674c.m31645e().m31718d(), c7282dM31674c.m31646f(), c7282dM31674c.m31641a(), c7282dM31674c.m31645e().m31716b(), c7282dM31674c.m31645e().m31715a(), c7282dM31674c.m31647g(), list, new LinkedList(c7282dM31674c.m31643c()));
                if (cVarM31620c instanceof InterfaceC7276h.c.a) {
                    C6950H c6950hM33394c = AbstractC7689l.m33394c(new C7259b());
                    InterfaceC7046a0 interfaceC7046a1 = replayIntegration.scopes;
                    Intrinsics.m34619d(c6950hM33394c);
                    ((InterfaceC7276h.c.a) cVarM31620c).m31625a(interfaceC7046a1, c6950hM33394c);
                }
                replayIntegration.m31510f1(str);
                return;
            }
        }
        m31511g1(replayIntegration, null, 1, null);
    }

    /* JADX INFO: renamed from: q1 */
    private final C7709z m31514q1() {
        return (C7709z) this.random.getValue();
    }

    /* JADX INFO: renamed from: v1 */
    private final ScheduledExecutorServiceC7330k m31515v1() {
        return (ScheduledExecutorServiceC7330k) this.replayExecutor.getValue();
    }

    @Override // io.sentry.InterfaceC7738z1
    /* JADX INFO: renamed from: A */
    public void mo30632A(InterfaceC7733y1 converter) {
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.replayBreadcrumbConverter = converter;
    }

    @Override // io.sentry.InterfaceC7738z1
    /* JADX INFO: renamed from: B, reason: from getter */
    public InterfaceC7733y1 getReplayBreadcrumbConverter() {
        return this.replayBreadcrumbConverter;
    }

    /* JADX INFO: renamed from: H1 */
    public C7574x m31517H1() {
        C7574x c7574xMo31559a;
        InterfaceC7276h interfaceC7276h = this.captureStrategy;
        if (interfaceC7276h != null && (c7574xMo31559a = interfaceC7276h.mo31559a()) != null) {
            return c7574xMo31559a;
        }
        C7574x EMPTY_ID = C7574x.f29569b;
        Intrinsics.checkNotNullExpressionValue(EMPTY_ID, "EMPTY_ID");
        return EMPTY_ID;
    }

    /* JADX INFO: renamed from: I1 */
    public final C7297p m31518I1() {
        return (C7297p) this.rootViewsSpy.getValue();
    }

    /* JADX INFO: renamed from: J1 */
    public boolean m31519J1() {
        return this.lifecycle.m31683a().compareTo(EnumC7295n.STARTED) >= 0 && this.lifecycle.m31683a().compareTo(EnumC7295n.STOPPED) < 0;
    }

    @Override // io.sentry.android.replay.gestures.InterfaceC7288c
    /* JADX INFO: renamed from: c */
    public void mo31520c(MotionEvent event) {
        InterfaceC7276h interfaceC7276h;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isEnabled.get() && this.lifecycle.m31685c() && (interfaceC7276h = this.captureStrategy) != null) {
            interfaceC7276h.mo31560c(event);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        C7662z c7662zMo30553d;
        InterfaceC7411e0 interfaceC7411e0M33360a = this.lifecycleLock.m33360a();
        try {
            if (this.isEnabled.get()) {
                C7294m c7294m = this.lifecycle;
                EnumC7295n enumC7295n = EnumC7295n.CLOSED;
                if (c7294m.m31684b(enumC7295n)) {
                    C7725w3 c7725w3 = this.options;
                    if (c7725w3 == null) {
                        Intrinsics.m34635t("options");
                        c7725w3 = null;
                    }
                    c7725w3.getConnectionStatusProvider().mo30472o1(this);
                    InterfaceC7046a0 interfaceC7046a0 = this.scopes;
                    if (interfaceC7046a0 != null && (c7662zMo30553d = interfaceC7046a0.mo30553d()) != null) {
                        c7662zMo30553d.m33323Y0(this);
                    }
                    stop();
                    InterfaceC7285g interfaceC7285g = this.recorder;
                    if (interfaceC7285g != null) {
                        interfaceC7285g.close();
                    }
                    this.recorder = null;
                    m31518I1().close();
                    m31515v1().shutdown();
                    this.lifecycle.m31686d(enumC7295n);
                    Unit unit = Unit.f30640a;
                    AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                    return;
                }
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

    @Override // io.sentry.InterfaceC7738z1
    /* JADX INFO: renamed from: g */
    public void mo30634g(Boolean isTerminating) {
        if (this.isEnabled.get() && m31519J1()) {
            C7574x c7574x = C7574x.f29569b;
            InterfaceC7276h interfaceC7276h = this.captureStrategy;
            C7725w3 c7725w3 = null;
            if (c7574x.equals(interfaceC7276h != null ? interfaceC7276h.mo31559a() : null)) {
                C7725w3 c7725w4 = this.options;
                if (c7725w4 == null) {
                    Intrinsics.m34635t("options");
                } else {
                    c7725w3 = c7725w4;
                }
                c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
                return;
            }
            InterfaceC7276h interfaceC7276h2 = this.captureStrategy;
            if (interfaceC7276h2 != null) {
                interfaceC7276h2.mo31608h(Intrinsics.m34617b(isTerminating, Boolean.TRUE), new C7261d());
            }
            InterfaceC7276h interfaceC7276h3 = this.captureStrategy;
            this.captureStrategy = interfaceC7276h3 != null ? interfaceC7276h3.mo31607b() : null;
        }
    }

    @Override // io.sentry.InterfaceC6975M.b
    /* JADX INFO: renamed from: h */
    public void mo30592h(InterfaceC6975M.a status) throws Exception {
        Intrinsics.checkNotNullParameter(status, "status");
        this.lastKnownConnectionStatus = status;
        if (this.captureStrategy instanceof C7281m) {
            if (status == InterfaceC6975M.a.DISCONNECTED) {
                m31504L1();
            } else {
                m31506N1();
            }
        }
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 scopes, C7725w3 options) {
        ReplayIntegration replayIntegration;
        C7725w3 c7725w3;
        InterfaceC7285g c7343w;
        C7286a c7286a;
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        if (!options.getSessionReplay().m33701w() && !options.getSessionReplay().m33702x()) {
            options.getLogger().mo30530c(EnumC7422f3.INFO, "Session replay is disabled, no sample rate specified", new Object[0]);
            return;
        }
        this.scopes = scopes;
        Function0 function0 = this.recorderProvider;
        if (function0 == null || (c7343w = (InterfaceC7285g) function0.invoke()) == null) {
            replayIntegration = this;
            c7725w3 = options;
            c7343w = new C7343w(c7725w3, replayIntegration, this, this.mainLooperHandler, m31515v1());
        } else {
            replayIntegration = this;
            c7725w3 = options;
        }
        replayIntegration.recorder = c7343w;
        Function0 function1 = replayIntegration.gestureRecorderProvider;
        if (function1 == null || (c7286a = (C7286a) function1.invoke()) == null) {
            c7286a = new C7286a(c7725w3, replayIntegration);
        }
        replayIntegration.gestureRecorder = c7286a;
        replayIntegration.isEnabled.set(true);
        c7725w3.getConnectionStatusProvider().mo30471T0(replayIntegration);
        C7662z c7662zMo30553d = scopes.mo30553d();
        if (c7662zMo30553d != null) {
            c7662zMo30553d.m33325j(replayIntegration);
        }
        AbstractC7691n.m33412a("Replay");
        replayIntegration.m31512k1();
    }

    @Override // io.sentry.android.replay.InterfaceC7319u
    /* JADX INFO: renamed from: j */
    public void mo31521j(int width, int height) {
        if (this.isEnabled.get() && m31519J1()) {
            C7725w3 c7725w3 = this.options;
            C7725w3 c7725w4 = null;
            if (c7725w3 == null) {
                Intrinsics.m34635t("options");
                c7725w3 = null;
            }
            if (c7725w3.getSessionReplay().m33703y()) {
                C7300s.a aVar = C7300s.f28763g;
                Context context = this.context;
                C7725w3 c7725w5 = this.options;
                if (c7725w5 == null) {
                    Intrinsics.m34635t("options");
                } else {
                    c7725w4 = c7725w5;
                }
                C7735y3 sessionReplay = c7725w4.getSessionReplay();
                Intrinsics.checkNotNullExpressionValue(sessionReplay, "getSessionReplay(...)");
                m31522k(aVar.m31722b(context, sessionReplay, width, height));
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m31522k(C7300s config) {
        InterfaceC7285g interfaceC7285g;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.isEnabled.get() && m31519J1()) {
            InterfaceC7276h interfaceC7276h = this.captureStrategy;
            if (interfaceC7276h != null) {
                interfaceC7276h.mo31565k(config);
            }
            InterfaceC7285g interfaceC7285g2 = this.recorder;
            if (interfaceC7285g2 != null) {
                interfaceC7285g2.mo31650k(config);
            }
            if (this.lifecycle.m31683a() != EnumC7295n.PAUSED || (interfaceC7285g = this.recorder) == null) {
                return;
            }
            interfaceC7285g.pause();
        }
    }

    @Override // io.sentry.transport.C7662z.b
    /* JADX INFO: renamed from: o */
    public void mo31479o(C7662z rateLimiter) throws Exception {
        Intrinsics.checkNotNullParameter(rateLimiter, "rateLimiter");
        if (this.captureStrategy instanceof C7281m) {
            if (rateLimiter.m33321A(EnumC7482k.All) || rateLimiter.m33321A(EnumC7482k.Replay)) {
                m31504L1();
            } else {
                m31506N1();
            }
        }
    }

    @Override // io.sentry.InterfaceC7738z1
    /* JADX INFO: renamed from: p, reason: from getter */
    public boolean getDebugMaskingEnabled() {
        return this.debugMaskingEnabled;
    }

    @Override // io.sentry.InterfaceC7738z1
    public void pause() throws Exception {
        this.isManualPause.set(true);
        m31504L1();
    }

    @Override // io.sentry.InterfaceC7738z1
    public void resume() throws Exception {
        this.isManualPause.set(false);
        m31506N1();
    }

    @Override // io.sentry.InterfaceC7738z1
    public void start() throws Exception {
        InterfaceC7276h c7274f;
        C7725w3 c7725w3;
        C7725w3 c7725w4;
        InterfaceC7411e0 interfaceC7411e0M33360a = this.lifecycleLock.m33360a();
        try {
            if (!this.isEnabled.get()) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                return;
            }
            C7294m c7294m = this.lifecycle;
            EnumC7295n enumC7295n = EnumC7295n.STARTED;
            if (!c7294m.m31684b(enumC7295n)) {
                C7725w3 c7725w5 = this.options;
                if (c7725w5 == null) {
                    Intrinsics.m34635t("options");
                    c7725w5 = null;
                }
                c7725w5.getLogger().mo30530c(EnumC7422f3.DEBUG, "Session replay is already being recorded, not starting a new one", new Object[0]);
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                return;
            }
            C7709z c7709zM31514q1 = m31514q1();
            C7725w3 c7725w6 = this.options;
            if (c7725w6 == null) {
                Intrinsics.m34635t("options");
                c7725w6 = null;
            }
            boolean zM31798a = AbstractC7332m.m31798a(c7709zM31514q1, c7725w6.getSessionReplay().m33695q());
            if (!zM31798a) {
                C7725w3 c7725w7 = this.options;
                if (c7725w7 == null) {
                    Intrinsics.m34635t("options");
                    c7725w7 = null;
                }
                if (!c7725w7.getSessionReplay().m33702x()) {
                    C7725w3 c7725w8 = this.options;
                    if (c7725w8 == null) {
                        Intrinsics.m34635t("options");
                        c7725w8 = null;
                    }
                    c7725w8.getLogger().mo30530c(EnumC7422f3.INFO, "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified", new Object[0]);
                    AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                    return;
                }
            }
            this.lifecycle.m31686d(enumC7295n);
            Function1 function1 = this.replayCaptureStrategyProvider;
            if (function1 == null || (c7274f = (InterfaceC7276h) function1.invoke(Boolean.valueOf(zM31798a))) == null) {
                if (zM31798a) {
                    C7725w3 c7725w9 = this.options;
                    if (c7725w9 == null) {
                        Intrinsics.m34635t("options");
                        c7725w4 = null;
                    } else {
                        c7725w4 = c7725w9;
                    }
                    c7274f = new C7281m(c7725w4, this.scopes, this.dateProvider, m31515v1(), this.replayCacheProvider);
                } else {
                    C7725w3 c7725w10 = this.options;
                    if (c7725w10 == null) {
                        Intrinsics.m34635t("options");
                        c7725w3 = null;
                    } else {
                        c7725w3 = c7725w10;
                    }
                    c7274f = new C7274f(c7725w3, this.scopes, this.dateProvider, m31514q1(), m31515v1(), this.replayCacheProvider);
                }
            }
            this.captureStrategy = c7274f;
            InterfaceC7285g interfaceC7285g = this.recorder;
            if (interfaceC7285g != null) {
                interfaceC7285g.start();
            }
            InterfaceC7276h interfaceC7276h = this.captureStrategy;
            if (interfaceC7276h != null) {
                InterfaceC7276h.b.m31623a(interfaceC7276h, 0, null, null, 7, null);
            }
            m31505M1();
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

    @Override // io.sentry.InterfaceC7738z1
    public void stop() throws Exception {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.lifecycleLock.m33360a();
        try {
            if (this.isEnabled.get()) {
                C7294m c7294m = this.lifecycle;
                EnumC7295n enumC7295n = EnumC7295n.STOPPED;
                if (c7294m.m31684b(enumC7295n)) {
                    m31507O1();
                    InterfaceC7285g interfaceC7285g = this.recorder;
                    if (interfaceC7285g != null) {
                        interfaceC7285g.reset();
                    }
                    InterfaceC7285g interfaceC7285g2 = this.recorder;
                    if (interfaceC7285g2 != null) {
                        interfaceC7285g2.stop();
                    }
                    C7286a c7286a = this.gestureRecorder;
                    if (c7286a != null) {
                        c7286a.m31653b();
                    }
                    InterfaceC7276h interfaceC7276h = this.captureStrategy;
                    if (interfaceC7276h != null) {
                        interfaceC7276h.stop();
                    }
                    this.captureStrategy = null;
                    this.lifecycle.m31686d(enumC7295n);
                    Unit unit = Unit.f30640a;
                    AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                    return;
                }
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

    @Override // io.sentry.android.replay.InterfaceC7299r
    /* JADX INFO: renamed from: v */
    public void mo31523v(Bitmap bitmap) throws Exception {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final C8009E c8009e = new C8009E();
        InterfaceC7046a0 interfaceC7046a0 = this.scopes;
        if (interfaceC7046a0 != null) {
            interfaceC7046a0.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.replay.l
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    ReplayIntegration.m31503K1(c8009e, interfaceC7035Y);
                }
            });
        }
        InterfaceC7276h interfaceC7276h = this.captureStrategy;
        if (interfaceC7276h != null) {
            interfaceC7276h.mo31609i(bitmap, new C7262e(bitmap, c8009e));
        }
        m31509Y0();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration(Context context, InterfaceC7651o dateProvider) {
        this(AbstractC7322c.m31781a(context), dateProvider, null, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
    }
}
