package p535r7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8065e;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.KTypeProjection;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: r7.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8887g {
    /* JADX INFO: renamed from: c */
    public static final C8884d m38013c(final InterfaceC8075o interfaceC8075o) {
        InterfaceC8881a aVar;
        C8884d c8884dM38013c;
        Intrinsics.checkNotNullParameter(interfaceC8075o, "<this>");
        InterfaceC8065e interfaceC8065eMo2694j = interfaceC8075o.mo2694j();
        InterfaceC8064d interfaceC8064d = interfaceC8065eMo2694j instanceof InterfaceC8064d ? (InterfaceC8064d) interfaceC8065eMo2694j : null;
        if (interfaceC8064d == null) {
            throw new IllegalStateException(("Unsupported type: " + interfaceC8075o).toString());
        }
        boolean zMo2692d = interfaceC8075o.mo2692d();
        List<KTypeProjection> listMo2693e = interfaceC8075o.mo2693e();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo2693e, 10));
        for (KTypeProjection kTypeProjection : listMo2693e) {
            if (kTypeProjection.m34726d() == null) {
                c8884dM38013c = new C8884d(InterfaceC8881a.c.f33256a, new Function0() { // from class: r7.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbstractC8887g.m38014d();
                    }
                });
            } else {
                InterfaceC8075o interfaceC8075oM34725c = kTypeProjection.m34725c();
                if (interfaceC8075oM34725c == null) {
                    throw new IllegalStateException(("Type argument is missing for " + interfaceC8075o).toString());
                }
                c8884dM38013c = m38013c(interfaceC8075oM34725c);
            }
            arrayList.add(c8884dM38013c);
        }
        if (arrayList.isEmpty()) {
            aVar = new InterfaceC8881a.b(AbstractC9303a.m39842b(interfaceC8064d), zMo2692d, null);
        } else {
            Class clsM39842b = AbstractC9303a.m39842b(interfaceC8064d);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C8884d) it.next()).m38010c());
            }
            aVar = new InterfaceC8881a.a(clsM39842b, zMo2692d, null, arrayList2);
        }
        return new C8884d(aVar, new Function0() { // from class: r7.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC8887g.m38015e(interfaceC8075o);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC8075o m38014d() {
        throw new IllegalStateException("Star projection doesn't have type");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final InterfaceC8075o m38015e(InterfaceC8075o interfaceC8075o) {
        return interfaceC8075o;
    }
}
