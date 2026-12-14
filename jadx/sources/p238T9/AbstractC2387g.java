package p238T9;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1944I;
import p214R9.EnumC2203a;
import p214R9.InterfaceC2222t;
import p226S9.InterfaceC2322b;
import p226S9.InterfaceC2323c;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: T9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2387g extends AbstractC2385e {

    /* JADX INFO: renamed from: d */
    protected final InterfaceC2322b f8200d;

    /* JADX INFO: renamed from: T9.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8201a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f8202b;

        a(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC2323c, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar = AbstractC2387g.this.new a(interfaceC8486c);
            aVar.f8202b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8201a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2323c interfaceC2323c = (InterfaceC2323c) this.f8202b;
                AbstractC2387g abstractC2387g = AbstractC2387g.this;
                this.f8201a = 1;
                if (abstractC2387g.mo9332o(interfaceC2323c, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    public AbstractC2387g(InterfaceC2322b interfaceC2322b, CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a) {
        super(coroutineContext, i10, enumC2203a);
        this.f8200d = interfaceC2322b;
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ Object m9329l(AbstractC2387g abstractC2387g, InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
        if (abstractC2387g.f8191b == -3) {
            CoroutineContext context = interfaceC8486c.getContext();
            CoroutineContext coroutineContextM7628k = AbstractC1944I.m7628k(context, abstractC2387g.f8190a);
            if (Intrinsics.m34617b(coroutineContextM7628k, context)) {
                Object objMo9332o = abstractC2387g.mo9332o(interfaceC2323c, interfaceC8486c);
                return objMo9332o == AbstractC8638b.m37196e() ? objMo9332o : Unit.f30640a;
            }
            InterfaceC7990d.b bVar = InterfaceC7990d.f30707m;
            if (Intrinsics.m34617b(coroutineContextM7628k.get(bVar), context.get(bVar))) {
                Object objM9331n = abstractC2387g.m9331n(interfaceC2323c, coroutineContextM7628k, interfaceC8486c);
                return objM9331n == AbstractC8638b.m37196e() ? objM9331n : Unit.f30640a;
            }
        }
        Object objMo9103a = super.mo9103a(interfaceC2323c, interfaceC8486c);
        return objMo9103a == AbstractC8638b.m37196e() ? objMo9103a : Unit.f30640a;
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ Object m9330m(AbstractC2387g abstractC2387g, InterfaceC2222t interfaceC2222t, InterfaceC8486c interfaceC8486c) {
        Object objMo9332o = abstractC2387g.mo9332o(new C2399s(interfaceC2222t), interfaceC8486c);
        return objMo9332o == AbstractC8638b.m37196e() ? objMo9332o : Unit.f30640a;
    }

    /* JADX INFO: renamed from: n */
    private final Object m9331n(InterfaceC2323c interfaceC2323c, CoroutineContext coroutineContext, InterfaceC8486c interfaceC8486c) {
        return AbstractC2386f.m9327c(coroutineContext, AbstractC2386f.m9328d(interfaceC2323c, interfaceC8486c.getContext()), null, new a(null), interfaceC8486c, 4, null);
    }

    @Override // p238T9.AbstractC2385e, p226S9.InterfaceC2322b
    /* JADX INFO: renamed from: a */
    public Object mo9103a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
        return m9329l(this, interfaceC2323c, interfaceC8486c);
    }

    @Override // p238T9.AbstractC2385e
    /* JADX INFO: renamed from: g */
    protected Object mo9319g(InterfaceC2222t interfaceC2222t, InterfaceC8486c interfaceC8486c) {
        return m9330m(this, interfaceC2222t, interfaceC8486c);
    }

    /* JADX INFO: renamed from: o */
    protected abstract Object mo9332o(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c);

    @Override // p238T9.AbstractC2385e
    public String toString() {
        return this.f8200d + " -> " + super.toString();
    }
}
