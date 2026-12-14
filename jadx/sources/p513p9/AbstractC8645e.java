package p513p9;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p022B9.C0197f;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0344E0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0425z;
import p034C9.C0342D0;
import p034C9.C0359M;
import p034C9.C0373Y;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: p9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8645e {

    /* JADX INFO: renamed from: p9.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0425z {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f32491d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC0344E0 abstractC0344E0, boolean z10) {
            super(abstractC0344E0);
            this.f32491d = z10;
        }

        @Override // p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: b */
        public boolean mo1274b() {
            return this.f32491d;
        }

        @Override // p034C9.AbstractC0425z, p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: e */
        public InterfaceC0338B0 mo1276e(AbstractC0367S key) {
            Intrinsics.checkNotNullParameter(key, "key");
            InterfaceC0338B0 interfaceC0338B0Mo1276e = super.mo1276e(key);
            if (interfaceC0338B0Mo1276e == null) {
                return null;
            }
            InterfaceC1399h interfaceC1399hMo267q = key.mo1242L0().mo267q();
            return AbstractC8645e.m37206c(interfaceC0338B0Mo1276e, interfaceC1399hMo267q instanceof InterfaceC1410m0 ? (InterfaceC1410m0) interfaceC1399hMo267q : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final InterfaceC0338B0 m37206c(InterfaceC0338B0 interfaceC0338B0, InterfaceC1410m0 interfaceC1410m0) {
        if (interfaceC1410m0 == null || interfaceC0338B0.mo1267b() == EnumC0362N0.INVARIANT) {
            return interfaceC0338B0;
        }
        if (interfaceC1410m0.mo5205n() != interfaceC0338B0.mo1267b()) {
            return new C0342D0(m37208e(interfaceC0338B0));
        }
        if (!interfaceC0338B0.mo1268c()) {
            return new C0342D0(interfaceC0338B0.getType());
        }
        InterfaceC0205n NO_LOCKS = C0197f.f704e;
        Intrinsics.checkNotNullExpressionValue(NO_LOCKS, "NO_LOCKS");
        return new C0342D0(new C0373Y(NO_LOCKS, new C8644d(interfaceC0338B0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final AbstractC0367S m37207d(InterfaceC0338B0 interfaceC0338B0) {
        AbstractC0367S type = interfaceC0338B0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC0367S m37208e(InterfaceC0338B0 typeProjection) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        return new C8641a(typeProjection, null, false, null, 14, null);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m37209f(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return abstractC0367S.mo1242L0() instanceof InterfaceC8642b;
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC0344E0 m37210g(AbstractC0344E0 abstractC0344E0, boolean z10) {
        Intrinsics.checkNotNullParameter(abstractC0344E0, "<this>");
        if (!(abstractC0344E0 instanceof C0359M)) {
            return new a(abstractC0344E0, z10);
        }
        C0359M c0359m = (C0359M) abstractC0344E0;
        InterfaceC1410m0[] interfaceC1410m0ArrM1378j = c0359m.m1378j();
        List<Pair> listA1 = AbstractC7967j.m34485a1(c0359m.m1377i(), c0359m.m1378j());
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listA1, 10));
        for (Pair pair : listA1) {
            arrayList.add(m37206c((InterfaceC0338B0) pair.m34239c(), (InterfaceC1410m0) pair.m34240d()));
        }
        return new C0359M(interfaceC1410m0ArrM1378j, (InterfaceC0338B0[]) arrayList.toArray(new InterfaceC0338B0[0]), z10);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ AbstractC0344E0 m37211h(AbstractC0344E0 abstractC0344E0, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return m37210g(abstractC0344E0, z10);
    }
}
