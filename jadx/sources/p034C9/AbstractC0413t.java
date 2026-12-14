package p034C9;

import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p009A8.InterfaceC0041c;
import p118J9.C1119n;
import p153M8.InterfaceC1548h;

/* JADX INFO: renamed from: C9.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0413t {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ InterfaceC8071k[] f1430a = {C8010F.m34605h(new C8042x(AbstractC0413t.class, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;", 1))};

    /* JADX INFO: renamed from: b */
    private static final InterfaceC0041c f1431b;

    static {
        C1119n c1119nM4255d = C0410r0.f1427b.m4255d(C8010F.m34599b(C0411s.class));
        Intrinsics.m34620e(c1119nM4255d, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f1431b = c1119nM4255d;
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1548h m1566a(C0410r0 c0410r0) {
        InterfaceC1548h interfaceC1548hM1562e;
        Intrinsics.checkNotNullParameter(c0410r0, "<this>");
        C0411s c0411sM1567b = m1567b(c0410r0);
        return (c0411sM1567b == null || (interfaceC1548hM1562e = c0411sM1567b.m1562e()) == null) ? InterfaceC1548h.f5150g.m5836b() : interfaceC1548hM1562e;
    }

    /* JADX INFO: renamed from: b */
    public static final C0411s m1567b(C0410r0 c0410r0) {
        Intrinsics.checkNotNullParameter(c0410r0, "<this>");
        return (C0411s) f1431b.mo147a(c0410r0, f1430a[0]);
    }
}
