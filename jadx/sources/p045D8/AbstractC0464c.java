package p045D8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8073m;
import p069F8.AbstractC0639A;
import p069F8.C0684X;
import p069F8.C0715i0;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1434z;

/* JADX INFO: renamed from: D8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0464c {
    /* JADX INFO: renamed from: a */
    public static final Collection m1767a(InterfaceC8064d interfaceC8064d) {
        Intrinsics.checkNotNullParameter(interfaceC8064d, "<this>");
        Collection collectionM2773L = ((C0684X.a) ((C0684X) interfaceC8064d).m2715Z().getValue()).m2773L();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM2773L) {
            AbstractC0639A abstractC0639A = (AbstractC0639A) obj;
            if (m1771e(abstractC0639A) && (abstractC0639A instanceof InterfaceC8073m)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final Collection m1768b(InterfaceC8064d interfaceC8064d) {
        Intrinsics.checkNotNullParameter(interfaceC8064d, "<this>");
        Collection collectionM2769H = ((C0684X.a) ((C0684X) interfaceC8064d).m2715Z().getValue()).m2769H();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM2769H) {
            AbstractC0639A abstractC0639A = (AbstractC0639A) obj;
            if (m1771e(abstractC0639A) && (abstractC0639A instanceof InterfaceC8073m)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC8067g m1769c(InterfaceC8064d interfaceC8064d) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC8064d, "<this>");
        Iterator it = ((C0684X) interfaceC8064d).mo2721f().iterator();
        while (it.hasNext()) {
            next = it.next();
            InterfaceC8067g interfaceC8067g = (InterfaceC8067g) next;
            Intrinsics.m34620e(interfaceC8067g, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            InterfaceC1434z interfaceC1434zMo2664Z = ((C0715i0) interfaceC8067g).mo2664Z();
            Intrinsics.m34620e(interfaceC1434zMo2664Z, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if (((InterfaceC1407l) interfaceC1434zMo2664Z).mo5224A()) {
                return (InterfaceC8067g) next;
            }
        }
        next = null;
        return (InterfaceC8067g) next;
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m1770d(AbstractC0639A abstractC0639A) {
        return abstractC0639A.mo2664Z().mo2279h0() != null;
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m1771e(AbstractC0639A abstractC0639A) {
        return !m1770d(abstractC0639A);
    }
}
