package p261V8;

import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p105I8.C0995o;
import p285X8.C2873k;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4014b;
import p336b9.InterfaceC4017e;
import p336b9.InterfaceC4025m;
import p462l8.AbstractC8213r;
import p525q9.AbstractC8814g;

/* JADX INFO: renamed from: V8.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2736n extends C2725c {

    /* JADX INFO: renamed from: h */
    static final /* synthetic */ InterfaceC8071k[] f9757h = {C8010F.m34605h(new C8042x(C2736n.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g */
    private final InterfaceC0200i f9758g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2736n(InterfaceC4013a annotation, C2873k c10) {
        super(c10, annotation, C0995o.a.f3152H);
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c10, "c");
        this.f9758g = c10.m11230e().mo767d(new C2735m(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Map m10640h(C2736n c2736n) {
        AbstractC8814g abstractC8814gM10627d;
        InterfaceC4014b interfaceC4014bM10614c = c2736n.m10614c();
        if (interfaceC4014bM10614c instanceof InterfaceC4017e) {
            abstractC8814gM10627d = C2728f.f9745a.m10627d(((InterfaceC4017e) c2736n.m10614c()).mo8295e());
        } else {
            abstractC8814gM10627d = interfaceC4014bM10614c instanceof InterfaceC4025m ? C2728f.f9745a.m10627d(CollectionsKt.m34519e(c2736n.m10614c())) : null;
        }
        Map mapF = abstractC8814gM10627d != null ? AbstractC7944L.m34330f(AbstractC8213r.m35247a(C2726d.f9739a.m10621d(), abstractC8814gM10627d)) : null;
        return mapF == null ? AbstractC7944L.m34333i() : mapF;
    }

    @Override // p261V8.C2725c, p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: a */
    public Map mo5824a() {
        return (Map) AbstractC0204m.m808a(this.f9758g, this, f9757h[0]);
    }
}
