package p238T9;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p226S9.InterfaceC2323c;
import p250U9.AbstractC2578L;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: T9.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2401u implements InterfaceC2323c {

    /* JADX INFO: renamed from: a */
    private final CoroutineContext f8222a;

    /* JADX INFO: renamed from: b */
    private final Object f8223b;

    /* JADX INFO: renamed from: c */
    private final Function2 f8224c;

    /* JADX INFO: renamed from: T9.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8225a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f8226b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC2323c f8227c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f8227c = interfaceC2323c;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, InterfaceC8486c interfaceC8486c) {
            return ((a) create(obj, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar = new a(this.f8227c, interfaceC8486c);
            aVar.f8226b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8225a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Object obj2 = this.f8226b;
                InterfaceC2323c interfaceC2323c = this.f8227c;
                this.f8225a = 1;
                if (interfaceC2323c.mo9105b(obj2, this) == objE) {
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

    public C2401u(InterfaceC2323c interfaceC2323c, CoroutineContext coroutineContext) {
        this.f8222a = coroutineContext;
        this.f8223b = AbstractC2578L.m10024g(coroutineContext);
        this.f8224c = new a(interfaceC2323c, null);
    }

    @Override // p226S9.InterfaceC2323c
    /* JADX INFO: renamed from: b */
    public Object mo9105b(Object obj, InterfaceC8486c interfaceC8486c) {
        Object objM9326b = AbstractC2386f.m9326b(this.f8222a, obj, this.f8223b, this.f8224c, interfaceC8486c);
        return objM9326b == AbstractC8638b.m37196e() ? objM9326b : Unit.f30640a;
    }
}
