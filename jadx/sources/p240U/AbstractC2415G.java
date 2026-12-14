package p240U;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: U.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2415G {

    /* JADX INFO: renamed from: U.G$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f8301a;

        /* JADX INFO: renamed from: b */
        private /* synthetic */ Object f8302b;

        a(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        /* JADX INFO: renamed from: a */
        public final Object m9372a(InterfaceC2444y interfaceC2444y, boolean z10, InterfaceC8486c interfaceC8486c) {
            a aVar = new a(interfaceC8486c);
            aVar.f8302b = interfaceC2444y;
            return aVar.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8301a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            InterfaceC2444y interfaceC2444y = (InterfaceC2444y) this.f8302b;
            this.f8301a = 1;
            Object objMo9449c = interfaceC2444y.mo9449c(this);
            return objMo9449c == objE ? objE : objMo9449c;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo741k(Object obj, Object obj2, Object obj3) {
            return m9372a((InterfaceC2444y) obj, ((Boolean) obj2).booleanValue(), (InterfaceC8486c) obj3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m9371a(InterfaceC2414F interfaceC2414F, InterfaceC8486c interfaceC8486c) {
        return interfaceC2414F.mo9368a(new a(null), interfaceC8486c);
    }
}
