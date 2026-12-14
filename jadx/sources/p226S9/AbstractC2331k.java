package p226S9;

import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.internal.C8009E;
import p190P9.AbstractC1937E0;
import p238T9.AbstractC2390j;
import p238T9.C2381a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: S9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC2331k {

    /* JADX INFO: renamed from: S9.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC2323c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C8009E f8014a;

        public a(C8009E c8009e) {
            this.f8014a = c8009e;
        }

        @Override // p226S9.InterfaceC2323c
        /* JADX INFO: renamed from: b */
        public Object mo9105b(Object obj, InterfaceC8486c interfaceC8486c) {
            this.f8014a.f30725a = obj;
            throw new C2381a(this);
        }
    }

    /* JADX INFO: renamed from: S9.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8015a;

        /* JADX INFO: renamed from: b */
        Object f8016b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8017c;

        /* JADX INFO: renamed from: d */
        int f8018d;

        b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8017c = obj;
            this.f8018d |= Integer.MIN_VALUE;
            return AbstractC2324d.m9114i(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m9134a(InterfaceC2322b interfaceC2322b, InterfaceC8486c interfaceC8486c) {
        b bVar;
        C8009E c8009e;
        C2381a e10;
        InterfaceC2323c interfaceC2323c;
        if (interfaceC8486c instanceof b) {
            bVar = (b) interfaceC8486c;
            int i10 = bVar.f8018d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8018d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC8486c);
            }
        } else {
            bVar = new b(interfaceC8486c);
        }
        Object obj = bVar.f8017c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = bVar.f8018d;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            C8009E c8009e2 = new C8009E();
            InterfaceC2323c aVar = new a(c8009e2);
            try {
                bVar.f8015a = c8009e2;
                bVar.f8016b = aVar;
                bVar.f8018d = 1;
                if (interfaceC2322b.mo9103a(aVar, bVar) == objE) {
                    return objE;
                }
                c8009e = c8009e2;
            } catch (C2381a e11) {
                c8009e = c8009e2;
                e10 = e11;
                interfaceC2323c = aVar;
                AbstractC2390j.m9334a(e10, interfaceC2323c);
                AbstractC1937E0.m7512i(bVar.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC2323c = (a) bVar.f8016b;
            c8009e = (C8009E) bVar.f8015a;
            try {
                AbstractC8209n.m35242b(obj);
            } catch (C2381a e12) {
                e10 = e12;
                AbstractC2390j.m9334a(e10, interfaceC2323c);
                AbstractC1937E0.m7512i(bVar.getContext());
            }
        }
        return c8009e.f30725a;
    }
}
