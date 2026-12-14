package p069F8;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.Intrinsics;
import p010A9.C0056N;
import p034C9.AbstractC0354J0;
import p081G8.AbstractC0815i;
import p081G8.AbstractC0817k;
import p081G8.AbstractC0821o;
import p081G8.C0818l;
import p081G8.InterfaceC0814h;
import p141L8.AbstractC1423t;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1409m;
import p423i9.AbstractC6878a;
import p436j9.C7802h;
import p462l8.C8206k;
import p498o9.AbstractC8498i;
import p498o9.AbstractC8500k;

/* JADX INFO: renamed from: F8.P0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0670P0 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    /* JADX INFO: renamed from: b */
    public static final InterfaceC0814h m2676b(AbstractC0660K0.a aVar, boolean z10) {
        AbstractC0727n.e eVarM2958c;
        Method methodM2950c;
        InterfaceC0814h aVar2;
        AbstractC6878a.c cVarM30043D;
        InterfaceC0814h cVar;
        Method methodM3265m;
        if (AbstractC0700d0.f2289a.m2823a().m34834d(aVar.mo2639b().m2663j0())) {
            return C0818l.f2690a;
        }
        AbstractC0731p abstractC0731pM2850f = C0707f1.f2310a.m2850f(aVar.mo2639b().mo2664Z());
        if (abstractC0731pM2850f instanceof AbstractC0731p.c) {
            AbstractC0731p.c cVar2 = (AbstractC0731p.c) abstractC0731pM2850f;
            AbstractC6878a.d dVarM2955f = cVar2.m2955f();
            if (z10) {
                if (dVarM2955f.m30047H()) {
                    cVarM30043D = dVarM2955f.m30042C();
                } else {
                    cVarM30043D = null;
                }
            } else if (dVarM2955f.m30048I()) {
                cVarM30043D = dVarM2955f.m30043D();
            } else {
                cVarM30043D = null;
            }
            Method methodM2816C = cVarM30043D != null ? aVar.mo2639b().mo2627S().m2816C(cVar2.m2953d().getString(cVarM30043D.m30016y()), cVar2.m2953d().getString(cVarM30043D.m30015x())) : null;
            if (methodM2816C != null) {
                if (!Modifier.isStatic(methodM2816C.getModifiers())) {
                    cVar = aVar.mo2631X() ? new AbstractC0815i.h.a(methodM2816C, m2680f(aVar)) : new AbstractC0815i.h.e(methodM2816C);
                } else if (m2678d(aVar)) {
                    cVar = aVar.mo2631X() ? new AbstractC0815i.h.b(methodM2816C) : new AbstractC0815i.h.f(methodM2816C);
                } else {
                    cVar = aVar.mo2631X() ? new AbstractC0815i.h.c(methodM2816C, false, m2680f(aVar)) : new AbstractC0815i.h.g(methodM2816C);
                }
                aVar2 = cVar;
            } else if (AbstractC8500k.m36757e(aVar.mo2639b().mo2664Z()) && Intrinsics.m34617b(aVar.mo2639b().mo2664Z().getVisibility(), AbstractC1423t.f4622d)) {
                Class clsM3272t = AbstractC0821o.m3272t(aVar.mo2639b().mo2664Z().mo230b());
                if (clsM3272t == null || (methodM3265m = AbstractC0821o.m3265m(clsM3272t, aVar.mo2639b().mo2664Z())) == null) {
                    throw new C0687Y0("Underlying property of inline class " + aVar.mo2639b() + " should have a field");
                }
                aVar2 = aVar.mo2631X() ? new AbstractC0817k.a(methodM3265m, m2680f(aVar)) : new AbstractC0817k.b(methodM3265m);
            } else {
                Field fieldM2662i0 = aVar.mo2639b().m2662i0();
                if (fieldM2662i0 == null) {
                    throw new C0687Y0("No accessors or field is found for property " + aVar.mo2639b());
                }
                aVar2 = m2677c(aVar, z10, fieldM2662i0);
            }
        } else if (abstractC0731pM2850f instanceof AbstractC0731p.a) {
            aVar2 = m2677c(aVar, z10, ((AbstractC0731p.a) abstractC0731pM2850f).m2948b());
        } else {
            if (!(abstractC0731pM2850f instanceof AbstractC0731p.b)) {
                if (!(abstractC0731pM2850f instanceof AbstractC0731p.d)) {
                    throw new C8206k();
                }
                if (z10) {
                    eVarM2958c = ((AbstractC0731p.d) abstractC0731pM2850f).m2957b();
                } else {
                    eVarM2958c = ((AbstractC0731p.d) abstractC0731pM2850f).m2958c();
                    if (eVarM2958c == null) {
                        throw new C0687Y0("No setter found for property " + aVar.mo2639b());
                    }
                }
                Method methodM2816C2 = aVar.mo2639b().mo2627S().m2816C(eVarM2958c.m2940c(), eVarM2958c.m2939b());
                if (methodM2816C2 != null) {
                    Modifier.isStatic(methodM2816C2.getModifiers());
                    return aVar.mo2631X() ? new AbstractC0815i.h.a(methodM2816C2, m2680f(aVar)) : new AbstractC0815i.h.e(methodM2816C2);
                }
                throw new C0687Y0("No accessor found for property " + aVar.mo2639b());
            }
            if (z10) {
                methodM2950c = ((AbstractC0731p.b) abstractC0731pM2850f).m2949b();
            } else {
                AbstractC0731p.b bVar = (AbstractC0731p.b) abstractC0731pM2850f;
                methodM2950c = bVar.m2950c();
                if (methodM2950c == null) {
                    throw new C0687Y0("No source found for setter of Java method property: " + bVar.m2949b());
                }
            }
            aVar2 = aVar.mo2631X() ? new AbstractC0815i.h.a(methodM2950c, m2680f(aVar)) : new AbstractC0815i.h.e(methodM2950c);
        }
        return AbstractC0821o.m3262j(aVar2, aVar.mo2664Z(), false, 2, null);
    }

    /* JADX INFO: renamed from: c */
    private static final AbstractC0815i m2677c(AbstractC0660K0.a aVar, boolean z10, Field field) {
        if (m2681g(aVar.mo2639b().mo2664Z()) || !Modifier.isStatic(field.getModifiers())) {
            if (z10) {
                return aVar.mo2631X() ? new AbstractC0815i.f.a(field, m2680f(aVar)) : new AbstractC0815i.f.c(field);
            }
            return aVar.mo2631X() ? new AbstractC0815i.g.a(field, m2679e(aVar), m2680f(aVar)) : new AbstractC0815i.g.c(field, m2679e(aVar));
        }
        if (!m2678d(aVar)) {
            return z10 ? new AbstractC0815i.f.e(field) : new AbstractC0815i.g.e(field, m2679e(aVar));
        }
        if (z10) {
            return aVar.mo2631X() ? new AbstractC0815i.f.b(field) : new AbstractC0815i.f.d(field);
        }
        return aVar.mo2631X() ? new AbstractC0815i.g.b(field, m2679e(aVar)) : new AbstractC0815i.g.d(field, m2679e(aVar));
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m2678d(AbstractC0660K0.a aVar) {
        return aVar.mo2639b().mo2664Z().getAnnotations().mo188C0(AbstractC0719j1.m2899j());
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m2679e(AbstractC0660K0.a aVar) {
        return !AbstractC0354J0.m1351l(aVar.mo2639b().mo2664Z().getType());
    }

    /* JADX INFO: renamed from: f */
    public static final Object m2680f(AbstractC0660K0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return aVar.mo2639b().m2659e0();
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m2681g(InterfaceC1384Z interfaceC1384Z) {
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1384Z.mo230b();
        Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
        if (!AbstractC8498i.m36750x(interfaceC1409mMo230b)) {
            return false;
        }
        InterfaceC1409m interfaceC1409mMo230b2 = interfaceC1409mMo230b.mo230b();
        if (AbstractC8498i.m36716C(interfaceC1409mMo230b2) || AbstractC8498i.m36746t(interfaceC1409mMo230b2)) {
            return (interfaceC1384Z instanceof C0056N) && C7802h.m33919f(((C0056N) interfaceC1384Z).mo161D());
        }
        return true;
    }
}
