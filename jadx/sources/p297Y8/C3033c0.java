package p297Y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0370V;
import p034C9.EnumC0352I0;
import p034C9.EnumC0362N0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p177O8.AbstractC1862b;
import p285X8.C2869g;
import p285X8.C2873k;
import p309Z8.AbstractC3160b;
import p336b9.InterfaceC4022j;
import p336b9.InterfaceC4037y;

/* JADX INFO: renamed from: Y8.c0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3033c0 extends AbstractC1862b {

    /* JADX INFO: renamed from: q */
    private final C2873k f10868q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC4037y f10869r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3033c0(C2873k c10, InterfaceC4037y javaTypeParameter, int i10, InterfaceC1409m containingDeclaration) {
        super(c10.m11230e(), containingDeclaration, new C2869g(c10, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), EnumC0362N0.INVARIANT, false, i10, InterfaceC1400h0.f4611a, c10.m11226a().m11212v());
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        this.f10868q = c10;
        this.f10869r = javaTypeParameter;
    }

    /* JADX INFO: renamed from: K0 */
    private final List m11724K0() {
        Collection upperBounds = this.f10869r.getUpperBounds();
        if (upperBounds.isEmpty()) {
            AbstractC0382d0 abstractC0382d0M3781i = this.f10868q.m11229d().mo2265o().m3781i();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3781i, "getAnyType(...)");
            AbstractC0382d0 abstractC0382d0M3764J = this.f10868q.m11229d().mo2265o().m3764J();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3764J, "getNullableAnyType(...)");
            return CollectionsKt.m34519e(C0370V.m1406e(abstractC0382d0M3781i, abstractC0382d0M3764J));
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            C3033c0 c3033c0 = this;
            arrayList.add(this.f10868q.m11232g().m12325p((InterfaceC4022j) it.next(), AbstractC3160b.m12307b(EnumC0352I0.COMMON, false, false, c3033c0, 3, null)));
            this = c3033c0;
        }
        return arrayList;
    }

    @Override // p177O8.AbstractC1868h
    /* JADX INFO: renamed from: E0 */
    protected List mo7239E0(List bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return this.f10868q.m11226a().m11208r().m18676r(this, bounds, this.f10868q);
    }

    @Override // p177O8.AbstractC1868h
    /* JADX INFO: renamed from: I0 */
    protected void mo183I0(AbstractC0367S type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // p177O8.AbstractC1868h
    /* JADX INFO: renamed from: J0 */
    protected List mo184J0() {
        return m11724K0();
    }
}
