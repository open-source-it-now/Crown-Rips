package p321a8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p200Q7.C2079d;
import p260V7.AbstractC2720w;

/* JADX INFO: renamed from: a8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3237h {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3230a f11509a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3232c f11510b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3234e f11511c;

    public C3237h(InterfaceC3230a launcherSelectionPolicy, InterfaceC3232c loaderSelectionPolicy, InterfaceC3234e reaperSelectionPolicy) {
        Intrinsics.checkNotNullParameter(launcherSelectionPolicy, "launcherSelectionPolicy");
        Intrinsics.checkNotNullParameter(loaderSelectionPolicy, "loaderSelectionPolicy");
        Intrinsics.checkNotNullParameter(reaperSelectionPolicy, "reaperSelectionPolicy");
        this.f11509a = launcherSelectionPolicy;
        this.f11510b = loaderSelectionPolicy;
        this.f11511c = reaperSelectionPolicy;
    }

    /* JADX INFO: renamed from: a */
    public final C2079d m12556a(List updates, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        return this.f11509a.mo12551a(updates, jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public final List m12557b(List updates, C2079d launchedUpdate, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        Intrinsics.checkNotNullParameter(launchedUpdate, "launchedUpdate");
        return this.f11511c.mo12554a(updates, launchedUpdate, jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12558c(C2079d c2079d, C2079d c2079d2, JSONObject jSONObject) {
        return this.f11510b.mo12552a(c2079d, c2079d2, jSONObject);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12559d(AbstractC2720w.c directive, C2079d embeddedUpdate, C2079d c2079d, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        Intrinsics.checkNotNullParameter(embeddedUpdate, "embeddedUpdate");
        return this.f11510b.mo12553b(directive, embeddedUpdate, c2079d, jSONObject);
    }
}
