package p498o9;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p237T8.EnumC2380d;
import p449k9.C7922f;
import p485n8.AbstractC8343a;
import p550s9.AbstractC9005e;
import p586v9.C9255d;
import p586v9.InterfaceC9262k;
import p586v9.InterfaceC9265n;

/* JADX INFO: renamed from: o9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8490a extends AbstractC8509t {

    /* JADX INFO: renamed from: a */
    public static final C8490a f32181a = new C8490a();

    /* JADX INFO: renamed from: o9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC8343a.m35919a(AbstractC9005e.m38597o((InterfaceC1393e) obj).m34147a(), AbstractC9005e.m38597o((InterfaceC1393e) obj2).m34147a());
        }
    }

    private C8490a() {
    }

    /* JADX INFO: renamed from: b */
    private static final void m36675b(InterfaceC1393e interfaceC1393e, LinkedHashSet linkedHashSet, InterfaceC9262k interfaceC9262k, boolean z10) {
        for (InterfaceC1409m interfaceC1409m : InterfaceC9265n.a.m39737a(interfaceC9262k, C9255d.f34802t, null, 2, null)) {
            if (interfaceC1409m instanceof InterfaceC1393e) {
                InterfaceC1393e interfaceC1393eMo179q = (InterfaceC1393e) interfaceC1409m;
                if (interfaceC1393eMo179q.mo225K()) {
                    C7922f name = interfaceC1393eMo179q.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    InterfaceC1399h interfaceC1399hMo153e = interfaceC9262k.mo153e(name, EnumC2380d.WHEN_GET_ALL_DESCRIPTORS);
                    interfaceC1393eMo179q = interfaceC1399hMo153e instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo153e : interfaceC1399hMo153e instanceof InterfaceC1408l0 ? ((InterfaceC1408l0) interfaceC1399hMo153e).mo179q() : null;
                }
                if (interfaceC1393eMo179q != null) {
                    if (AbstractC8498i.m36752z(interfaceC1393eMo179q, interfaceC1393e)) {
                        linkedHashSet.add(interfaceC1393eMo179q);
                    }
                    if (z10) {
                        InterfaceC9262k interfaceC9262kMo5209w0 = interfaceC1393eMo179q.mo5209w0();
                        Intrinsics.checkNotNullExpressionValue(interfaceC9262kMo5209w0, "getUnsubstitutedInnerClassesScope(...)");
                        m36675b(interfaceC1393e, linkedHashSet, interfaceC9262kMo5209w0, z10);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Collection m36676a(InterfaceC1393e sealedClass, boolean z10) {
        Object next;
        InterfaceC1409m interfaceC1409mMo230b;
        Intrinsics.checkNotNullParameter(sealedClass, "sealedClass");
        if (sealedClass.mo241l() != EnumC1364E.SEALED) {
            return CollectionsKt.m34527m();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z10) {
            Iterator it = AbstractC9005e.m38603u(sealedClass).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((InterfaceC1409m) next) instanceof InterfaceC1373N));
            interfaceC1409mMo230b = (InterfaceC1409m) next;
        } else {
            interfaceC1409mMo230b = sealedClass.mo230b();
        }
        if (interfaceC1409mMo230b instanceof InterfaceC1373N) {
            m36675b(sealedClass, linkedHashSet, ((InterfaceC1373N) interfaceC1409mMo230b).mo4761p(), z10);
        }
        InterfaceC9262k interfaceC9262kMo5209w0 = sealedClass.mo5209w0();
        Intrinsics.checkNotNullExpressionValue(interfaceC9262kMo5209w0, "getUnsubstitutedInnerClassesScope(...)");
        m36675b(sealedClass, linkedHashSet, interfaceC9262kMo5209w0, true);
        return CollectionsKt.m34253K0(linkedHashSet, new a());
    }
}
