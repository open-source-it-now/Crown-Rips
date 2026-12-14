package p309Z8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p034C9.AbstractC0351I;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0336A0;
import p034C9.C0410r0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0380c0;
import p046D9.AbstractC0473g;
import p046D9.InterfaceC0471e;
import p094H9.AbstractC0889d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p486n9.AbstractC8369n;
import p486n9.InterfaceC8378w;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: Z8.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3169k extends AbstractC0351I implements InterfaceC0380c0 {
    private C3169k(AbstractC0382d0 abstractC0382d0, AbstractC0382d0 abstractC0382d1, boolean z10) {
        super(abstractC0382d0, abstractC0382d1);
        if (z10) {
            return;
        }
        InterfaceC0471e.f1558a.mo1862b(abstractC0382d0, abstractC0382d1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static final CharSequence m12334Z0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "(raw) " + it;
    }

    /* JADX INFO: renamed from: a1 */
    private static final boolean m12335a1(String str, String str2) {
        return Intrinsics.m34617b(str, StringsKt.m34915z0(str2, "out ")) || Intrinsics.m34617b(str2, "*");
    }

    /* JADX INFO: renamed from: b1 */
    private static final List m12336b1(AbstractC8369n abstractC8369n, AbstractC0367S abstractC0367S) {
        List listMo1240J0 = abstractC0367S.mo1240J0();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo1240J0, 10));
        Iterator it = listMo1240J0.iterator();
        while (it.hasNext()) {
            arrayList.add(abstractC8369n.mo35975T((InterfaceC0338B0) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c1 */
    private static final String m12337c1(String str, String str2) {
        if (!StringsKt.m34862P(str, '<', false, 2, null)) {
            return str;
        }
        return StringsKt.m34881Y0(str, '<', null, 2, null) + '<' + str2 + '>' + StringsKt.m34873U0(str, '>', null, 2, null);
    }

    @Override // p034C9.AbstractC0351I
    /* JADX INFO: renamed from: S0 */
    public AbstractC0382d0 mo1331S0() {
        return m1332T0();
    }

    @Override // p034C9.AbstractC0351I
    /* JADX INFO: renamed from: V0 */
    public String mo1334V0(AbstractC8369n renderer, InterfaceC8378w options) {
        Pair pair;
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        String strMo35974S = renderer.mo35974S(m1332T0());
        String strMo35974S2 = renderer.mo35974S(m1333U0());
        if (options.mo36126m()) {
            return "raw (" + strMo35974S + ".." + strMo35974S2 + ')';
        }
        if (m1333U0().mo1240J0().isEmpty()) {
            return renderer.mo35971P(strMo35974S, strMo35974S2, AbstractC0889d.m3417n(this));
        }
        List listM12336b1 = m12336b1(renderer, m1332T0());
        List listM12336b2 = m12336b1(renderer, m1333U0());
        String strS0 = CollectionsKt.m34297s0(listM12336b1, ", ", null, null, 0, null, C3168j.f11296a, 30, null);
        List listD1 = CollectionsKt.m34282d1(listM12336b1, listM12336b2);
        if (listD1 != null && listD1.isEmpty()) {
            strMo35974S2 = m12337c1(strMo35974S2, strS0);
            break;
        }
        Iterator it = listD1.iterator();
        do {
            if (!it.hasNext()) {
                strMo35974S2 = m12337c1(strMo35974S2, strS0);
                break;
            }
            pair = (Pair) it.next();
        } while (m12335a1((String) pair.m34239c(), (String) pair.m34240d()));
        String strM12337c1 = m12337c1(strMo35974S, strS0);
        return Intrinsics.m34617b(strM12337c1, strMo35974S2) ? strM12337c1 : renderer.mo35971P(strM12337c1, strMo35974S2, AbstractC0889d.m3417n(this));
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public C3169k mo1262P0(boolean z10) {
        return new C3169k(m1332T0().mo1262P0(z10), m1333U0().mo1262P0(z10));
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public AbstractC0351I mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0367S abstractC0367SMo1549a = kotlinTypeRefiner.mo1549a(m1332T0());
        Intrinsics.m34620e(abstractC0367SMo1549a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC0367S abstractC0367SMo1549a2 = kotlinTypeRefiner.mo1549a(m1333U0());
        Intrinsics.m34620e(abstractC0367SMo1549a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C3169k((AbstractC0382d0) abstractC0367SMo1549a, (AbstractC0382d0) abstractC0367SMo1549a2, true);
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public C3169k mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C3169k(m1332T0().mo1263R0(newAttributes), m1333U0().mo1263R0(newAttributes));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034C9.AbstractC0351I, p034C9.AbstractC0367S
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo1249p() {
        InterfaceC1399h interfaceC1399hMo267q = mo1242L0().mo267q();
        C0336A0 c0336a0 = null;
        Object[] objArr = 0;
        InterfaceC1393e interfaceC1393e = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
        if (interfaceC1393e != null) {
            InterfaceC9262k interfaceC9262kMo5208w = interfaceC1393e.mo5208w(new C3167i(c0336a0, 1, objArr == true ? 1 : 0));
            Intrinsics.checkNotNullExpressionValue(interfaceC9262kMo5208w, "getMemberScope(...)");
            return interfaceC9262kMo5208w;
        }
        throw new IllegalStateException(("Incorrect classifier: " + mo1242L0().mo267q()).toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3169k(AbstractC0382d0 lowerBound, AbstractC0382d0 upperBound) {
        this(lowerBound, upperBound, false);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
    }
}
