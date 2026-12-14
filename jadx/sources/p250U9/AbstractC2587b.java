package p250U9;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: U9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2587b {

    /* JADX INFO: renamed from: a */
    private static final C2571E f9163a = new C2571E("CLOSED");

    /* JADX INFO: renamed from: b */
    public static final AbstractC2588c m10046b(AbstractC2588c abstractC2588c) {
        while (true) {
            Object objM10051g = abstractC2588c.m10051g();
            if (objM10051g == f9163a) {
                return abstractC2588c;
            }
            AbstractC2588c abstractC2588c2 = (AbstractC2588c) objM10051g;
            if (abstractC2588c2 != null) {
                abstractC2588c = abstractC2588c2;
            } else if (abstractC2588c.m10058m()) {
                return abstractC2588c;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Object m10047c(AbstractC2568B abstractC2568B, long j10, Function2 function2) {
        while (true) {
            if (abstractC2568B.f9142c >= j10 && !abstractC2568B.mo9994k()) {
                return AbstractC2569C.m9998a(abstractC2568B);
            }
            Object objM10051g = abstractC2568B.m10051g();
            if (objM10051g == f9163a) {
                return AbstractC2569C.m9998a(f9163a);
            }
            AbstractC2568B abstractC2568B2 = (AbstractC2568B) ((AbstractC2588c) objM10051g);
            if (abstractC2568B2 == null) {
                abstractC2568B2 = (AbstractC2568B) function2.invoke(Long.valueOf(abstractC2568B.f9142c + 1), abstractC2568B);
                if (abstractC2568B.m10060o(abstractC2568B2)) {
                    if (abstractC2568B.mo9994k()) {
                        abstractC2568B.m10059n();
                    }
                }
            }
            abstractC2568B = abstractC2568B2;
        }
    }
}
