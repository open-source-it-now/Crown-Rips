package p261V8;

import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p105I8.C0995o;
import p285X8.C2873k;
import p336b9.InterfaceC4013a;
import p462l8.AbstractC8213r;
import p525q9.AbstractC8814g;

/* JADX INFO: renamed from: V8.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2734l extends C2725c {

    /* JADX INFO: renamed from: h */
    static final /* synthetic */ InterfaceC8071k[] f9754h = {C8010F.m34605h(new C8042x(C2734l.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g */
    private final InterfaceC0200i f9755g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2734l(InterfaceC4013a annotation, C2873k c10) {
        super(c10, annotation, C0995o.a.f3160L);
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c10, "c");
        this.f9755g = c10.m11230e().mo767d(new C2733k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Map m10638h(C2734l c2734l) {
        AbstractC8814g abstractC8814gM10625b = C2728f.f9745a.m10625b(c2734l.m10614c());
        Map mapF = abstractC8814gM10625b != null ? AbstractC7944L.m34330f(AbstractC8213r.m35247a(C2726d.f9739a.m10620c(), abstractC8814gM10625b)) : null;
        return mapF == null ? AbstractC7944L.m34333i() : mapF;
    }

    @Override // p261V8.C2725c, p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: a */
    public Map mo5824a() {
        return (Map) AbstractC0204m.m808a(this.f9755g, this, f9754h[0]);
    }
}
