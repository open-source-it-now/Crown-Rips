package p214R9;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.reflect.InterfaceC8067g;
import p190P9.InterfaceC2013n;
import p250U9.AbstractC2574H;
import p250U9.C2571E;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: R9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2208f {

    /* JADX INFO: renamed from: a */
    private static final C2214l f7423a = new C2214l(-1, null, null, 0);

    /* JADX INFO: renamed from: b */
    public static final int f7424b = AbstractC2574H.m10016e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c */
    private static final int f7425c = AbstractC2574H.m10016e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* JADX INFO: renamed from: d */
    public static final C2571E f7426d = new C2571E("BUFFERED");

    /* JADX INFO: renamed from: e */
    private static final C2571E f7427e = new C2571E("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f */
    private static final C2571E f7428f = new C2571E("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g */
    private static final C2571E f7429g = new C2571E("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h */
    private static final C2571E f7430h = new C2571E("POISONED");

    /* JADX INFO: renamed from: i */
    private static final C2571E f7431i = new C2571E("DONE_RCV");

    /* JADX INFO: renamed from: j */
    private static final C2571E f7432j = new C2571E("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k */
    private static final C2571E f7433k = new C2571E("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l */
    private static final C2571E f7434l = new C2571E("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m */
    private static final C2571E f7435m = new C2571E("SUSPEND");

    /* JADX INFO: renamed from: n */
    private static final C2571E f7436n = new C2571E("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o */
    private static final C2571E f7437o = new C2571E("FAILED");

    /* JADX INFO: renamed from: p */
    private static final C2571E f7438p = new C2571E("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q */
    private static final C2571E f7439q = new C2571E("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r */
    private static final C2571E f7440r = new C2571E("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s */
    private static final C2571E f7441s = new C2571E("NO_CLOSE_CAUSE");

    /* JADX INFO: renamed from: R9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final a f7442a = new a();

        a() {
            super(2, AbstractC2208f.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        /* JADX INFO: renamed from: b */
        public final C2214l m8500b(long j10, C2214l c2214l) {
            return AbstractC2208f.m8497x(j10, c2214l);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m8500b(((Number) obj).longValue(), (C2214l) obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final long m8471A(int i10) {
        if (i10 == 0) {
            return 0L;
        }
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final boolean m8472B(InterfaceC2013n interfaceC2013n, Object obj, InterfaceC9350n interfaceC9350n) {
        Object objMo7794l = interfaceC2013n.mo7794l(obj, null, interfaceC9350n);
        if (objMo7794l == null) {
            return false;
        }
        interfaceC2013n.mo7795r(objMo7794l);
        return true;
    }

    /* JADX INFO: renamed from: C */
    static /* synthetic */ boolean m8473C(InterfaceC2013n interfaceC2013n, Object obj, InterfaceC9350n interfaceC9350n, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            interfaceC9350n = null;
        }
        return m8472B(interfaceC2013n, obj, interfaceC9350n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final long m8495v(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final long m8496w(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final C2214l m8497x(long j10, C2214l c2214l) {
        return new C2214l(j10, c2214l, c2214l.m8527y(), 0);
    }

    /* JADX INFO: renamed from: y */
    public static final InterfaceC8067g m8498y() {
        return a.f7442a;
    }

    /* JADX INFO: renamed from: z */
    public static final C2571E m8499z() {
        return f7434l;
    }
}
