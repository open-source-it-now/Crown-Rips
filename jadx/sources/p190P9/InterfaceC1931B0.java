package p190P9;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import p286X9.InterfaceC2879a;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.B0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1931B0 extends CoroutineContext.Element {

    /* JADX INFO: renamed from: j */
    public static final b f6889j = b.f6890a;

    /* JADX INFO: renamed from: P9.B0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements CoroutineContext.InterfaceC7986b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ b f6890a = new b();

        private b() {
        }
    }

    InterfaceC2027u attachChild(InterfaceC2031w interfaceC2031w);

    /* synthetic */ void cancel();

    void cancel(CancellationException cancellationException);

    /* synthetic */ boolean cancel(Throwable th);

    CancellationException getCancellationException();

    Sequence getChildren();

    InterfaceC2879a getOnJoin();

    InterfaceC1931B0 getParent();

    InterfaceC2001h0 invokeOnCompletion(Function1 function1);

    InterfaceC2001h0 invokeOnCompletion(boolean z10, boolean z11, Function1 function1);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    Object join(InterfaceC8486c interfaceC8486c);

    InterfaceC1931B0 plus(InterfaceC1931B0 interfaceC1931B0);

    boolean start();

    /* JADX INFO: renamed from: P9.B0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m7488b(InterfaceC1931B0 interfaceC1931B0, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC1931B0.cancel(cancellationException);
        }

        /* JADX INFO: renamed from: c */
        public static Object m7489c(InterfaceC1931B0 interfaceC1931B0, Object obj, Function2 function2) {
            return CoroutineContext.Element.C7984a.m34561a(interfaceC1931B0, obj, function2);
        }

        /* JADX INFO: renamed from: d */
        public static CoroutineContext.Element m7490d(InterfaceC1931B0 interfaceC1931B0, CoroutineContext.InterfaceC7986b interfaceC7986b) {
            return CoroutineContext.Element.C7984a.m34562b(interfaceC1931B0, interfaceC7986b);
        }

        /* JADX INFO: renamed from: e */
        public static CoroutineContext m7491e(InterfaceC1931B0 interfaceC1931B0, CoroutineContext.InterfaceC7986b interfaceC7986b) {
            return CoroutineContext.Element.C7984a.m34563c(interfaceC1931B0, interfaceC7986b);
        }

        /* JADX INFO: renamed from: g */
        public static CoroutineContext m7493g(InterfaceC1931B0 interfaceC1931B0, CoroutineContext coroutineContext) {
            return CoroutineContext.Element.C7984a.m34564d(interfaceC1931B0, coroutineContext);
        }

        /* JADX INFO: renamed from: f */
        public static InterfaceC1931B0 m7492f(InterfaceC1931B0 interfaceC1931B0, InterfaceC1931B0 interfaceC1931B1) {
            return interfaceC1931B1;
        }
    }
}
