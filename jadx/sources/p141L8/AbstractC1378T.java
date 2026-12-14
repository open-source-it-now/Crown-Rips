package p141L8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7919c;

/* JADX INFO: renamed from: L8.T */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1378T {
    /* JADX INFO: renamed from: a */
    public static final void m5189a(InterfaceC1374O interfaceC1374O, C7919c fqName, Collection packageFragments) {
        Intrinsics.checkNotNullParameter(interfaceC1374O, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        if (interfaceC1374O instanceof InterfaceC1379U) {
            ((InterfaceC1379U) interfaceC1374O).mo5188c(fqName, packageFragments);
        } else {
            packageFragments.addAll(interfaceC1374O.mo5181b(fqName));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m5190b(InterfaceC1374O interfaceC1374O, C7919c fqName) {
        Intrinsics.checkNotNullParameter(interfaceC1374O, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return interfaceC1374O instanceof InterfaceC1379U ? ((InterfaceC1379U) interfaceC1374O).mo5187a(fqName) : m5191c(interfaceC1374O, fqName).isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public static final List m5191c(InterfaceC1374O interfaceC1374O, C7919c fqName) {
        Intrinsics.checkNotNullParameter(interfaceC1374O, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        m5189a(interfaceC1374O, fqName, arrayList);
        return arrayList;
    }
}
