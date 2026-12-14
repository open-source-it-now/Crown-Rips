package p516q0;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: q0.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8683y implements CoroutineContext.Element {

    /* JADX INFO: renamed from: c */
    public static final a f32676c = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC7990d f32677a;

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f32678b = new AtomicInteger(0);

    /* JADX INFO: renamed from: q0.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements CoroutineContext.InterfaceC7986b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8683y(InterfaceC7990d interfaceC7990d) {
        this.f32677a = interfaceC7990d;
    }

    /* JADX INFO: renamed from: a */
    public final void m37372a() {
        this.f32678b.incrementAndGet();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC7990d m37373b() {
        return this.f32677a;
    }

    /* JADX INFO: renamed from: c */
    public final void m37374c() {
        if (this.f32678b.decrementAndGet() < 0) {
            throw new IllegalStateException("Transaction was never started or was already released.");
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return CoroutineContext.Element.C7984a.m34561a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return CoroutineContext.Element.C7984a.m34562b(this, interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.InterfaceC7986b getKey() {
        return f32676c;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return CoroutineContext.Element.C7984a.m34563c(this, interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.C7984a.m34564d(this, coroutineContext);
    }
}
