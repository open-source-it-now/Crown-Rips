package p190P9;

import kotlin.coroutines.AbstractC7987a;
import kotlin.coroutines.AbstractC7988b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p250U9.AbstractC2598m;
import p250U9.C2594i;
import p250U9.C2597l;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1948K extends AbstractC7987a implements InterfaceC7990d {

    /* JADX INFO: renamed from: b */
    public static final a f6927b = new a(null);

    /* JADX INFO: renamed from: P9.K$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC7988b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final AbstractC1948K m7646d(CoroutineContext.Element element) {
            if (element instanceof AbstractC1948K) {
                return (AbstractC1948K) element;
            }
            return null;
        }

        private a() {
            super(InterfaceC7990d.f30707m, new Function1() { // from class: P9.J
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC1948K.a.m7646d((CoroutineContext.Element) obj);
                }
            });
        }
    }

    public AbstractC1948K() {
        super(InterfaceC7990d.f30707m);
    }

    /* JADX INFO: renamed from: g1 */
    public static /* synthetic */ AbstractC1948K m7639g1(AbstractC1948K abstractC1948K, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return abstractC1948K.mo7642f1(i10, str);
    }

    /* JADX INFO: renamed from: C0 */
    public abstract void mo7640C0(CoroutineContext coroutineContext, Runnable runnable);

    /* JADX INFO: renamed from: Y0 */
    public boolean mo7641Y0(CoroutineContext coroutineContext) {
        return true;
    }

    /* JADX INFO: renamed from: f1 */
    public AbstractC1948K mo7642f1(int i10, String str) {
        AbstractC2598m.m10088a(i10);
        return new C2597l(this, i10, str);
    }

    @Override // kotlin.coroutines.AbstractC7987a, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return InterfaceC7990d.a.m34577a(this, interfaceC7986b);
    }

    @Override // kotlin.coroutines.InterfaceC7990d
    /* JADX INFO: renamed from: h */
    public final void mo7643h(InterfaceC8486c interfaceC8486c) {
        Intrinsics.m34620e(interfaceC8486c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C2594i) interfaceC8486c).m10072t();
    }

    @Override // kotlin.coroutines.AbstractC7987a, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return InterfaceC7990d.a.m34578b(this, interfaceC7986b);
    }

    public String toString() {
        return AbstractC1965T.m7664a(this) + '@' + AbstractC1965T.m7665b(this);
    }

    @Override // kotlin.coroutines.InterfaceC7990d
    /* JADX INFO: renamed from: v */
    public final InterfaceC8486c mo7644v(InterfaceC8486c interfaceC8486c) {
        return new C2594i(this, interfaceC8486c);
    }
}
