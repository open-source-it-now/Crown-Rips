package p321a8;

import expo.modules.updates.C6360d;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p200Q7.C2079d;
import p260V7.AbstractC2720w;

/* JADX INFO: renamed from: a8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3233d implements InterfaceC3232c {

    /* JADX INFO: renamed from: a */
    private final C6360d f11506a;

    public C3233d(C6360d config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f11506a = config;
    }

    @Override // p321a8.InterfaceC3232c
    /* JADX INFO: renamed from: a */
    public boolean mo12552a(C2079d c2079d, C2079d c2079d2, JSONObject jSONObject) {
        if (c2079d == null) {
            return false;
        }
        C3236g c3236g = C3236g.f11507a;
        if (!c3236g.m12555a(c2079d, jSONObject)) {
            return false;
        }
        if (c2079d2 == null || !c3236g.m12555a(c2079d2, jSONObject)) {
            return true;
        }
        if (c2079d.m8055o() != null && !Intrinsics.m34617b(c2079d.m8055o(), this.f11506a.m27164t())) {
            return false;
        }
        if (c2079d.m8050j() != null && !Intrinsics.m34617b(c2079d.m8050j(), this.f11506a.m27160p())) {
            return false;
        }
        if (c2079d2.m8055o() != null && !Intrinsics.m34617b(c2079d2.m8055o(), this.f11506a.m27164t())) {
            return true;
        }
        if (c2079d2.m8050j() == null || Intrinsics.m34617b(c2079d2.m8050j(), this.f11506a.m27160p())) {
            return c2079d.m8042b().after(c2079d2.m8042b());
        }
        return true;
    }

    @Override // p321a8.InterfaceC3232c
    /* JADX INFO: renamed from: b */
    public boolean mo12553b(AbstractC2720w.c directive, C2079d embeddedUpdate, C2079d c2079d, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        Intrinsics.checkNotNullParameter(embeddedUpdate, "embeddedUpdate");
        C3236g c3236g = C3236g.f11507a;
        if (!c3236g.m12555a(embeddedUpdate, jSONObject)) {
            return false;
        }
        if (c2079d != null && c3236g.m12555a(c2079d, jSONObject)) {
            return directive.m10597b().after(c2079d.m8042b());
        }
        return true;
    }
}
