package p175O6;

import kotlin.jvm.internal.Intrinsics;
import p300Z.AbstractC3097a;

/* JADX INFO: renamed from: O6.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1819f {
    /* JADX INFO: renamed from: a */
    public static final boolean m7060a(AbstractC3097a abstractC3097a) {
        Intrinsics.checkNotNullParameter(abstractC3097a, "<this>");
        if (abstractC3097a.mo12101n()) {
            AbstractC3097a[] abstractC3097aArrMo12105r = abstractC3097a.mo12105r();
            Intrinsics.checkNotNullExpressionValue(abstractC3097aArrMo12105r, "listFiles(...)");
            for (AbstractC3097a abstractC3097a2 : abstractC3097aArrMo12105r) {
                Intrinsics.m34619d(abstractC3097a2);
                m7060a(abstractC3097a2);
            }
        }
        return abstractC3097a.mo12094e();
    }
}
