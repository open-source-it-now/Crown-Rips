package p285X8;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1397g;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p249U8.C2524E;
import p336b9.InterfaceC4038z;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: X8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2865c {
    /* JADX INFO: renamed from: c */
    private static final C2873k m11180c(C2873k c2873k, InterfaceC1409m interfaceC1409m, InterfaceC4038z interfaceC4038z, int i10, Lazy lazy) {
        return new C2873k(c2873k.m11226a(), interfaceC4038z != null ? new C2875m(c2873k, interfaceC1409m, interfaceC4038z, i10) : c2873k.m11231f(), lazy);
    }

    /* JADX INFO: renamed from: d */
    public static final C2873k m11181d(C2873k c2873k, InterfaceC2878p typeParameterResolver) {
        Intrinsics.checkNotNullParameter(c2873k, "<this>");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        return new C2873k(c2873k.m11226a(), typeParameterResolver, c2873k.m11228c());
    }

    /* JADX INFO: renamed from: e */
    public static final C2873k m11182e(C2873k c2873k, InterfaceC1397g containingDeclaration, InterfaceC4038z interfaceC4038z, int i10) {
        Intrinsics.checkNotNullParameter(c2873k, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        return m11180c(c2873k, containingDeclaration, interfaceC4038z, i10, AbstractC8202g.m35229b(EnumC8205j.NONE, new C2863a(c2873k, containingDeclaration)));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ C2873k m11183f(C2873k c2873k, InterfaceC1397g interfaceC1397g, InterfaceC4038z interfaceC4038z, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC4038z = null;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m11182e(c2873k, interfaceC1397g, interfaceC4038z, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final C2524E m11184g(C2873k c2873k, InterfaceC1397g interfaceC1397g) {
        return m11187j(c2873k, interfaceC1397g.getAnnotations());
    }

    /* JADX INFO: renamed from: h */
    public static final C2873k m11185h(C2873k c2873k, InterfaceC1409m containingDeclaration, InterfaceC4038z typeParameterOwner, int i10) {
        Intrinsics.checkNotNullParameter(c2873k, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        return m11180c(c2873k, containingDeclaration, typeParameterOwner, i10, c2873k.m11228c());
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ C2873k m11186i(C2873k c2873k, InterfaceC1409m interfaceC1409m, InterfaceC4038z interfaceC4038z, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m11185h(c2873k, interfaceC1409m, interfaceC4038z, i10);
    }

    /* JADX INFO: renamed from: j */
    public static final C2524E m11187j(C2873k c2873k, InterfaceC1548h additionalAnnotations) {
        Intrinsics.checkNotNullParameter(c2873k, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return c2873k.m11226a().m11191a().m9914d(c2873k.m11227b(), additionalAnnotations);
    }

    /* JADX INFO: renamed from: k */
    public static final C2873k m11188k(C2873k c2873k, InterfaceC1548h additionalAnnotations) {
        Intrinsics.checkNotNullParameter(c2873k, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? c2873k : new C2873k(c2873k.m11226a(), c2873k.m11231f(), AbstractC8202g.m35229b(EnumC8205j.NONE, new C2864b(c2873k, additionalAnnotations)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final C2524E m11189l(C2873k c2873k, InterfaceC1548h interfaceC1548h) {
        return m11187j(c2873k, interfaceC1548h);
    }

    /* JADX INFO: renamed from: m */
    public static final C2873k m11190m(C2873k c2873k, C2866d components) {
        Intrinsics.checkNotNullParameter(c2873k, "<this>");
        Intrinsics.checkNotNullParameter(components, "components");
        return new C2873k(components, c2873k.m11231f(), c2873k.m11228c());
    }
}
