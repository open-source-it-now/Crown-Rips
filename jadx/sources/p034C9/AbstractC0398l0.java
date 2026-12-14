package p034C9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1401i;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1434z;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: C9.l0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0398l0 {

    /* JADX INFO: renamed from: C9.l0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0420w0 {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ List f1405d;

        a(List list) {
            this.f1405d = list;
        }

        @Override // p034C9.AbstractC0420w0
        /* JADX INFO: renamed from: k */
        public InterfaceC0338B0 mo1492k(InterfaceC0418v0 key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (!this.f1405d.contains(key)) {
                return null;
            }
            InterfaceC1399h interfaceC1399hMo267q = key.mo267q();
            Intrinsics.m34620e(interfaceC1399hMo267q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            return AbstractC0354J0.m1358s((InterfaceC1410m0) interfaceC1399hMo267q);
        }
    }

    /* JADX INFO: renamed from: a */
    private static final AbstractC0367S m1490a(List list, List list2, AbstractC0989i abstractC0989i) {
        AbstractC0367S abstractC0367SM1315p = C0348G0.m1303g(new a(list)).m1315p((AbstractC0367S) CollectionsKt.m34288j0(list2), EnumC0362N0.OUT_VARIANCE);
        if (abstractC0367SM1315p != null) {
            return abstractC0367SM1315p;
        }
        AbstractC0382d0 abstractC0382d0M3796z = abstractC0989i.m3796z();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3796z, "getDefaultBound(...)");
        return abstractC0382d0M3796z;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0367S m1491b(InterfaceC1410m0 interfaceC1410m0) {
        Intrinsics.checkNotNullParameter(interfaceC1410m0, "<this>");
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1410m0.mo230b();
        Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
        if (interfaceC1409mMo230b instanceof InterfaceC1401i) {
            List parameters = ((InterfaceC1401i) interfaceC1409mMo230b).mo240k().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters, 10));
            Iterator it = parameters.iterator();
            while (it.hasNext()) {
                InterfaceC0418v0 interfaceC0418v0Mo240k = ((InterfaceC1410m0) it.next()).mo240k();
                Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
                arrayList.add(interfaceC0418v0Mo240k);
            }
            List upperBounds = interfaceC1410m0.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            return m1490a(arrayList, upperBounds, AbstractC9005e.m38595m(interfaceC1410m0));
        }
        if (!(interfaceC1409mMo230b instanceof InterfaceC1434z)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((InterfaceC1434z) interfaceC1409mMo230b).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(typeParameters, 10));
        Iterator it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            InterfaceC0418v0 interfaceC0418v0Mo240k2 = ((InterfaceC1410m0) it2.next()).mo240k();
            Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k2, "getTypeConstructor(...)");
            arrayList2.add(interfaceC0418v0Mo240k2);
        }
        List upperBounds2 = interfaceC1410m0.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
        return m1490a(arrayList2, upperBounds2, AbstractC9005e.m38595m(interfaceC1410m0));
    }
}
