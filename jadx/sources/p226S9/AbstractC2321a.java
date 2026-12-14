package p226S9;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import p238T9.C2395o;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: S9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2321a implements InterfaceC2322b {

    /* JADX INFO: renamed from: S9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f7963a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f7964b;

        /* JADX INFO: renamed from: d */
        int f7966d;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f7964b = obj;
            this.f7966d |= Integer.MIN_VALUE;
            return AbstractC2321a.this.mo9103a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p226S9.InterfaceC2322b
    /* JADX INFO: renamed from: a */
    public final Object mo9103a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) throws Throwable {
        a aVar;
        C2395o c2395o;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f7966d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f7966d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object obj = aVar.f7964b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f7966d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2395o = (C2395o) aVar.f7963a;
            try {
                AbstractC8209n.m35242b(obj);
                c2395o.releaseIntercepted();
                return Unit.f30640a;
            } catch (Throwable th) {
                th = th;
                c2395o.releaseIntercepted();
                throw th;
            }
        }
        AbstractC8209n.m35242b(obj);
        C2395o c2395o2 = new C2395o(interfaceC2323c, aVar.getContext());
        try {
            aVar.f7963a = c2395o2;
            aVar.f7966d = 1;
            if (mo9104e(c2395o2, aVar) == objE) {
                return objE;
            }
            c2395o = c2395o2;
            c2395o.releaseIntercepted();
            return Unit.f30640a;
        } catch (Throwable th2) {
            th = th2;
            c2395o = c2395o2;
            c2395o.releaseIntercepted();
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo9104e(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c);
}
