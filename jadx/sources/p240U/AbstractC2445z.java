package p240U;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import p190P9.AbstractC2037z;
import p190P9.InterfaceC2033x;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: U.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2445z {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3057a f8530a = AbstractC3063g.m11855b(false, 1, null);

    /* JADX INFO: renamed from: b */
    private final InterfaceC2033x f8531b = AbstractC2037z.m7851b(null, 1, null);

    /* JADX INFO: renamed from: U.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8532a;

        /* JADX INFO: renamed from: b */
        Object f8533b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8534c;

        /* JADX INFO: renamed from: e */
        int f8536e;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8534c = obj;
            this.f8536e |= Integer.MIN_VALUE;
            return AbstractC2445z.this.m9470c(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m9469a(InterfaceC8486c interfaceC8486c) {
        Object objAwait = this.f8531b.await(interfaceC8486c);
        return objAwait == AbstractC8638b.m37196e() ? objAwait : Unit.f30640a;
    }

    /* JADX INFO: renamed from: b */
    protected abstract Object mo9423b(InterfaceC8486c interfaceC8486c);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m9470c(InterfaceC8486c interfaceC8486c) throws Throwable {
        a aVar;
        InterfaceC3057a interfaceC3057a;
        Throwable th;
        InterfaceC3057a interfaceC3057a2;
        AbstractC2445z abstractC2445z;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f8536e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8536e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object obj = aVar.f8534c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f8536e;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                if (this.f8531b.isCompleted()) {
                    return Unit.f30640a;
                }
                interfaceC3057a = this.f8530a;
                aVar.f8532a = this;
                aVar.f8533b = interfaceC3057a;
                aVar.f8536e = 1;
                if (interfaceC3057a.mo11831a(null, aVar) != objE) {
                }
                return objE;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC3057a2 = (InterfaceC3057a) aVar.f8533b;
                abstractC2445z = (AbstractC2445z) aVar.f8532a;
                try {
                    AbstractC8209n.m35242b(obj);
                    InterfaceC2033x interfaceC2033x = abstractC2445z.f8531b;
                    Unit unit = Unit.f30640a;
                    interfaceC2033x.mo7848A(unit);
                    interfaceC3057a2.mo11833c(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC3057a2.mo11833c(null);
                    throw th;
                }
            }
            InterfaceC3057a interfaceC3057a3 = (InterfaceC3057a) aVar.f8533b;
            AbstractC2445z abstractC2445z2 = (AbstractC2445z) aVar.f8532a;
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = interfaceC3057a3;
            this = abstractC2445z2;
            if (this.f8531b.isCompleted()) {
                Unit unit2 = Unit.f30640a;
                interfaceC3057a.mo11833c(null);
                return unit2;
            }
            aVar.f8532a = this;
            aVar.f8533b = interfaceC3057a;
            aVar.f8536e = 2;
            if (this.mo9423b(aVar) != objE) {
                abstractC2445z = this;
                interfaceC3057a2 = interfaceC3057a;
                InterfaceC2033x interfaceC2033x2 = abstractC2445z.f8531b;
                Unit unit3 = Unit.f30640a;
                interfaceC2033x2.mo7848A(unit3);
                interfaceC3057a2.mo11833c(null);
                return unit3;
            }
            return objE;
        } catch (Throwable th3) {
            InterfaceC3057a interfaceC3057a4 = interfaceC3057a;
            th = th3;
            interfaceC3057a2 = interfaceC3057a4;
            interfaceC3057a2.mo11833c(null);
            throw th;
        }
    }
}
