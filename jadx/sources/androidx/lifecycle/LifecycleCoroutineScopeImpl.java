package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1939F0;
import p190P9.AbstractC2007k;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34231d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Landroidx/lifecycle/g;", "Landroidx/lifecycle/i;", "Landroidx/lifecycle/f;", "lifecycle", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Landroidx/lifecycle/f;Lkotlin/coroutines/CoroutineContext;)V", "", "c", "()V", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/f$a;", "event", "a", "(Landroidx/lifecycle/m;Landroidx/lifecycle/f$a;)V", "Landroidx/lifecycle/f;", "b", "()Landroidx/lifecycle/f;", "Lkotlin/coroutines/CoroutineContext;", "j", "()Lkotlin/coroutines/CoroutineContext;", "lifecycle-common"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final class LifecycleCoroutineScopeImpl extends AbstractC3746g implements InterfaceC3748i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AbstractC3745f lifecycle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C3732a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f14882a;

        /* JADX INFO: renamed from: b */
        private /* synthetic */ Object f14883b;

        C3732a(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            C3732a c3732a = LifecycleCoroutineScopeImpl.this.new C3732a(interfaceC8486c);
            c3732a.f14883b = obj;
            return c3732a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C3732a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f14882a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            InterfaceC1956O interfaceC1956O = (InterfaceC1956O) this.f14883b;
            if (LifecycleCoroutineScopeImpl.this.getLifecycle().mo16259b().compareTo(AbstractC3745f.b.INITIALIZED) >= 0) {
                LifecycleCoroutineScopeImpl.this.getLifecycle().mo16258a(LifecycleCoroutineScopeImpl.this);
            } else {
                AbstractC1939F0.m7519d(interfaceC1956O.getCoroutineContext(), null, 1, null);
            }
            return Unit.f30640a;
        }
    }

    public LifecycleCoroutineScopeImpl(AbstractC3745f lifecycle, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = coroutineContext;
        if (getLifecycle().mo16259b() == AbstractC3745f.b.DESTROYED) {
            AbstractC1939F0.m7519d(getCoroutineContext(), null, 1, null);
        }
    }

    @Override // androidx.lifecycle.InterfaceC3748i
    /* JADX INFO: renamed from: a */
    public void mo6378a(InterfaceC3752m source, AbstractC3745f.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (getLifecycle().mo16259b().compareTo(AbstractC3745f.b.DESTROYED) <= 0) {
            getLifecycle().mo16261d(this);
            AbstractC1939F0.m7519d(getCoroutineContext(), null, 1, null);
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public AbstractC3745f getLifecycle() {
        return this.lifecycle;
    }

    /* JADX INFO: renamed from: c */
    public final void m16211c() {
        AbstractC2007k.m7755d(this, C1995f0.m7740c().mo7648k1(), null, new C3732a(null), 2, null);
    }

    @Override // p190P9.InterfaceC1956O
    /* JADX INFO: renamed from: j, reason: from getter */
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }
}
