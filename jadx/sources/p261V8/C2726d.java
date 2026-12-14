package p261V8;

import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p105I8.C0995o;
import p153M8.InterfaceC1543c;
import p249U8.AbstractC2528I;
import p285X8.C2873k;
import p297Y8.C3040j;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4016d;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: V8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2726d {

    /* JADX INFO: renamed from: a */
    public static final C2726d f9739a = new C2726d();

    /* JADX INFO: renamed from: b */
    private static final C7922f f9740b;

    /* JADX INFO: renamed from: c */
    private static final C7922f f9741c;

    /* JADX INFO: renamed from: d */
    private static final C7922f f9742d;

    /* JADX INFO: renamed from: e */
    private static final Map f9743e;

    static {
        C7922f c7922fM34180f = C7922f.m34180f("message");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        f9740b = c7922fM34180f;
        C7922f c7922fM34180f2 = C7922f.m34180f("allowedTargets");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f2, "identifier(...)");
        f9741c = c7922fM34180f2;
        C7922f c7922fM34180f3 = C7922f.m34180f("value");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f3, "identifier(...)");
        f9742d = c7922fM34180f3;
        f9743e = AbstractC7944L.m34336l(AbstractC8213r.m35247a(C0995o.a.f3152H, AbstractC2528I.f8995d), AbstractC8213r.m35247a(C0995o.a.f3160L, AbstractC2528I.f8997f), AbstractC8213r.m35247a(C0995o.a.f3168P, AbstractC2528I.f9000i));
    }

    private C2726d() {
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ InterfaceC1543c m10617f(C2726d c2726d, InterfaceC4013a interfaceC4013a, C2873k c2873k, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return c2726d.m10622e(interfaceC4013a, c2873k, z10);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1543c m10618a(C7919c kotlinName, InterfaceC4016d annotationOwner, C2873k c10) {
        InterfaceC4013a interfaceC4013aMo8235c;
        Intrinsics.checkNotNullParameter(kotlinName, "kotlinName");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        Intrinsics.checkNotNullParameter(c10, "c");
        if (Intrinsics.m34617b(kotlinName, C0995o.a.f3234y)) {
            C7919c DEPRECATED_ANNOTATION = AbstractC2528I.f8999h;
            Intrinsics.checkNotNullExpressionValue(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            InterfaceC4013a interfaceC4013aMo8235c2 = annotationOwner.mo8235c(DEPRECATED_ANNOTATION);
            if (interfaceC4013aMo8235c2 != null || annotationOwner.mo8237n()) {
                return new C2730h(interfaceC4013aMo8235c2, c10);
            }
        }
        C7919c c7919c = (C7919c) f9743e.get(kotlinName);
        if (c7919c == null || (interfaceC4013aMo8235c = annotationOwner.mo8235c(c7919c)) == null) {
            return null;
        }
        return m10617f(f9739a, interfaceC4013aMo8235c, c10, false, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public final C7922f m10619b() {
        return f9740b;
    }

    /* JADX INFO: renamed from: c */
    public final C7922f m10620c() {
        return f9742d;
    }

    /* JADX INFO: renamed from: d */
    public final C7922f m10621d() {
        return f9741c;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC1543c m10622e(InterfaceC4013a annotation, C2873k c10, boolean z10) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c10, "c");
        C7918b c7918bMo8288g = annotation.mo8288g();
        C7918b.a aVar = C7918b.f30495d;
        C7919c TARGET_ANNOTATION = AbstractC2528I.f8995d;
        Intrinsics.checkNotNullExpressionValue(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (Intrinsics.m34617b(c7918bMo8288g, aVar.m34146c(TARGET_ANNOTATION))) {
            return new C2736n(annotation, c10);
        }
        C7919c RETENTION_ANNOTATION = AbstractC2528I.f8997f;
        Intrinsics.checkNotNullExpressionValue(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (Intrinsics.m34617b(c7918bMo8288g, aVar.m34146c(RETENTION_ANNOTATION))) {
            return new C2734l(annotation, c10);
        }
        C7919c DOCUMENTED_ANNOTATION = AbstractC2528I.f9000i;
        Intrinsics.checkNotNullExpressionValue(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (Intrinsics.m34617b(c7918bMo8288g, aVar.m34146c(DOCUMENTED_ANNOTATION))) {
            return new C2725c(c10, annotation, C0995o.a.f3168P);
        }
        C7919c DEPRECATED_ANNOTATION = AbstractC2528I.f8999h;
        Intrinsics.checkNotNullExpressionValue(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (Intrinsics.m34617b(c7918bMo8288g, aVar.m34146c(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new C3040j(c10, annotation, z10);
    }
}
