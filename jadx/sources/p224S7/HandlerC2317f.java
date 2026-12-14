package p224S7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import expo.modules.updates.C6360d;
import java.util.ArrayList;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p248U7.InterfaceC2518b;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: S7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC2317f extends Handler {

    /* JADX INFO: renamed from: h */
    public static final a f7944h = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC2315d f7945a;

    /* JADX INFO: renamed from: b */
    private final C2766g f7946b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f7947c;

    /* JADX INFO: renamed from: d */
    private boolean f7948d;

    /* JADX INFO: renamed from: e */
    private boolean f7949e;

    /* JADX INFO: renamed from: f */
    private boolean f7950f;

    /* JADX INFO: renamed from: g */
    private final ArrayList f7951g;

    /* JADX INFO: renamed from: S7.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: S7.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        WAIT_FOR_REMOTE_UPDATE,
        LAUNCH_NEW_UPDATE,
        LAUNCH_CACHED_UPDATE,
        CRASH;


        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f7957f = AbstractC8800a.m37687a(m9095a());
    }

    /* JADX INFO: renamed from: S7.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7958a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.WAIT_FOR_REMOTE_UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.LAUNCH_NEW_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.LAUNCH_CACHED_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.CRASH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f7958a = iArr;
        }
    }

    /* JADX INFO: renamed from: S7.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements InterfaceC2518b.a {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m9098c(HandlerC2317f handlerC2317f, Exception exc) {
            handlerC2317f.f7951g.add(exc);
            handlerC2317f.f7947c.removeAll(AbstractC7953V.m34369j(b.LAUNCH_NEW_UPDATE, b.LAUNCH_CACHED_UPDATE));
            handlerC2317f.m9091j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m9099d(HandlerC2317f handlerC2317f) {
            handlerC2317f.f7948d = false;
        }

        @Override // p248U7.InterfaceC2518b.a
        public void onFailure(final Exception e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            final HandlerC2317f handlerC2317f = HandlerC2317f.this;
            handlerC2317f.post(new Runnable() { // from class: S7.h
                @Override // java.lang.Runnable
                public final void run() {
                    HandlerC2317f.d.m9098c(handlerC2317f, e10);
                }
            });
        }

        @Override // p248U7.InterfaceC2518b.a
        public void onSuccess() {
            final HandlerC2317f handlerC2317f = HandlerC2317f.this;
            handlerC2317f.post(new Runnable() { // from class: S7.g
                @Override // java.lang.Runnable
                public final void run() {
                    HandlerC2317f.d.m9099d(handlerC2317f);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2317f(Looper looper, InterfaceC2315d delegate, C2766g logger) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f7945a = delegate;
        this.f7946b = logger;
        this.f7947c = CollectionsKt.m34522h(b.WAIT_FOR_REMOTE_UPDATE, b.LAUNCH_NEW_UPDATE, b.LAUNCH_CACHED_UPDATE, b.CRASH);
        this.f7951g = new ArrayList();
    }

    /* JADX INFO: renamed from: f */
    private final void m9087f() {
        InterfaceC2315d interfaceC2315d = this.f7945a;
        Object obj = this.f7951g.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        interfaceC2315d.mo9073a((Exception) obj);
    }

    /* JADX INFO: renamed from: g */
    private final void m9088g() {
        this.f7950f = true;
        this.f7947c.retainAll(AbstractC7953V.m34369j(b.WAIT_FOR_REMOTE_UPDATE, b.CRASH));
        this.f7945a.mo9076d();
    }

    /* JADX INFO: renamed from: h */
    private final void m9089h(InterfaceC2315d.a aVar) {
        if (this.f7949e) {
            this.f7949e = false;
            if (aVar != InterfaceC2315d.a.NEW_UPDATE_LOADED) {
                this.f7947c.remove(b.LAUNCH_NEW_UPDATE);
            }
            m9091j();
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m9090i(Exception exc) {
        this.f7951g.add(exc);
        if (this.f7945a.mo9077e() > 0) {
            this.f7947c.remove(b.LAUNCH_CACHED_UPDATE);
        } else if (!this.f7950f) {
            this.f7945a.mo9078f();
        }
        if (this.f7948d) {
            return;
        }
        this.f7948d = true;
        m9091j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m9091j() {
        int i10 = c.f7958a[((b) this.f7947c.remove(0)).ordinal()];
        if (i10 == 1) {
            C2766g.m10726k(this.f7946b, "UpdatesErrorRecovery: attempting to fetch a new update, waiting", null, 2, null);
            m9093l();
            return;
        }
        if (i10 == 2) {
            C2766g.m10726k(this.f7946b, "UpdatesErrorRecovery: launching new update", null, 2, null);
            m9092k();
            return;
        }
        if (i10 == 3) {
            C2766g.m10726k(this.f7946b, "UpdatesErrorRecovery: falling back to older update", null, 2, null);
            m9092k();
        } else {
            if (i10 != 4) {
                throw new C8206k();
            }
            C2766g c2766g = this.f7946b;
            Object obj = this.f7951g.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c2766g.m10733f("UpdatesErrorRecovery: could not recover from error, crashing", (Exception) obj, EnumC2761b.Unknown);
            m9087f();
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m9092k() {
        this.f7945a.mo9074b(new d());
    }

    /* JADX INFO: renamed from: l */
    private final void m9093l() {
        InterfaceC2315d.a aVarMo9079g = this.f7945a.mo9079g();
        if (aVarMo9079g == InterfaceC2315d.a.NEW_UPDATE_LOADED) {
            m9091j();
            return;
        }
        InterfaceC2315d.a aVar = InterfaceC2315d.a.NEW_UPDATE_LOADING;
        if (aVarMo9079g != aVar && this.f7945a.mo9080h() == C6360d.a.f24190a) {
            this.f7947c.remove(b.LAUNCH_NEW_UPDATE);
            m9091j();
        } else {
            this.f7949e = true;
            if (this.f7945a.mo9079g() != aVar) {
                this.f7945a.mo9075c();
            }
            postDelayed(new Runnable() { // from class: S7.e
                @Override // java.lang.Runnable
                public final void run() {
                    HandlerC2317f.m9094m(this.f7943a);
                }
            }, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m9094m(HandlerC2317f handlerC2317f) {
        handlerC2317f.m9089h(InterfaceC2315d.a.IDLE);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i10 = msg.what;
        if (i10 == 0) {
            Object obj = msg.obj;
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type java.lang.Exception");
            m9090i((Exception) obj);
        } else {
            if (i10 == 1) {
                m9088g();
                return;
            }
            if (i10 == 2) {
                Object obj2 = msg.obj;
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type expo.modules.updates.errorrecovery.ErrorRecoveryDelegate.RemoteLoadStatus");
                m9089h((InterfaceC2315d.a) obj2);
            } else {
                throw new RuntimeException("ErrorRecoveryHandler cannot handle message " + msg.what);
            }
        }
    }
}
