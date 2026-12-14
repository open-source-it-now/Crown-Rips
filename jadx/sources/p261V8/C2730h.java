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
import p525q9.C8831x;

/* JADX INFO: renamed from: V8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2730h extends C2725c {

    /* JADX INFO: renamed from: h */
    static final /* synthetic */ InterfaceC8071k[] f9749h = {C8010F.m34605h(new C8042x(C2730h.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g */
    private final InterfaceC0200i f9750g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2730h(InterfaceC4013a interfaceC4013a, C2873k c10) {
        super(c10, interfaceC4013a, C0995o.a.f3234y);
        Intrinsics.checkNotNullParameter(c10, "c");
        this.f9750g = c10.m11230e().mo767d(C2729g.f9748a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Map m10629h() {
        return AbstractC7944L.m34330f(AbstractC8213r.m35247a(C2726d.f9739a.m10619b(), new C8831x("Deprecated in Java")));
    }

    @Override // p261V8.C2725c, p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: a */
    public Map mo5824a() {
        return (Map) AbstractC0204m.m808a(this.f9750g, this, f9749h[0]);
    }
}
