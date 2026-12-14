package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p058E9.C0561i;

/* JADX INFO: renamed from: C9.W */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0371W {
    /* JADX INFO: renamed from: a */
    public static final boolean m1420a(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        if (abstractC0360M0Mo1379O0 instanceof C0561i) {
            return true;
        }
        return (abstractC0360M0Mo1379O0 instanceof AbstractC0351I) && (((AbstractC0351I) abstractC0360M0Mo1379O0).mo1331S0() instanceof C0561i);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m1421b(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return AbstractC0354J0.m1351l(abstractC0367S);
    }
}
