package p190P9;

import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8009E;
import p262V9.AbstractC2739b;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: P9.c1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1987c1 {

    /* JADX INFO: renamed from: P9.c1$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        long f6958a;

        /* JADX INFO: renamed from: b */
        Object f6959b;

        /* JADX INFO: renamed from: c */
        Object f6960c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f6961d;

        /* JADX INFO: renamed from: e */
        int f6962e;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f6961d = obj;
            this.f6962e |= Integer.MIN_VALUE;
            return AbstractC1987c1.m7713d(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C1981a1 m7710a(long j10, InterfaceC1975Y interfaceC1975Y, InterfaceC1931B0 interfaceC1931B0) {
        return new C1981a1("Timed out waiting for " + j10 + " ms", interfaceC1931B0);
    }

    /* JADX INFO: renamed from: b */
    private static final Object m7711b(RunnableC1984b1 runnableC1984b1, Function2 function2) {
        AbstractC1937E0.m7510g(runnableC1984b1, AbstractC1977Z.m7690b(runnableC1984b1.f9140d.getContext()).mo7676i(runnableC1984b1.f6956e, runnableC1984b1, runnableC1984b1.getContext()));
        return AbstractC2739b.m10658e(runnableC1984b1, runnableC1984b1, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m7712c(long j10, Function2 function2, InterfaceC8486c interfaceC8486c) {
        if (j10 <= 0) {
            throw new C1981a1("Timed out immediately");
        }
        Object objM7711b = m7711b(new RunnableC1984b1(j10, interfaceC8486c), function2);
        if (objM7711b == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7711b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m7713d(long j10, Function2 function2, InterfaceC8486c interfaceC8486c) {
        a aVar;
        C8009E c8009e;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f6962e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f6962e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object obj = aVar.f6961d;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f6962e;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            if (j10 <= 0) {
                return null;
            }
            C8009E c8009e2 = new C8009E();
            try {
                aVar.f6959b = function2;
                aVar.f6960c = c8009e2;
                aVar.f6958a = j10;
                aVar.f6962e = 1;
                RunnableC1984b1 runnableC1984b1 = new RunnableC1984b1(j10, aVar);
                c8009e2.f30725a = runnableC1984b1;
                Object objM7711b = m7711b(runnableC1984b1, function2);
                if (objM7711b == AbstractC8638b.m37196e()) {
                    AbstractC7999h.m34593c(aVar);
                }
                return objM7711b == objE ? objE : objM7711b;
            } catch (C1981a1 e10) {
                e = e10;
                c8009e = c8009e2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8009e = (C8009E) aVar.f6960c;
            try {
                AbstractC8209n.m35242b(obj);
                return obj;
            } catch (C1981a1 e11) {
                e = e11;
            }
        }
        if (e.f6954a == c8009e.f30725a) {
            return null;
        }
        throw e;
    }
}
