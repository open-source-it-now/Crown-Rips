package p061F0;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import p037D0.C0430a;
import p049E0.C0500a;

/* JADX INFO: renamed from: F0.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0591l implements InterfaceC0590k {

    /* JADX INFO: renamed from: b */
    public static final C0591l f2019b = new C0591l();

    private C0591l() {
    }

    @Override // p061F0.InterfaceC0590k
    /* JADX INFO: renamed from: a */
    public C0500a mo2368a(Activity activity, InterfaceC0586g densityCompatHelper) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
        return new C0500a(new C0430a(InterfaceC0581b.f2006a.m2354a().mo2353a(activity)), densityCompatHelper.mo2362a(activity));
    }
}
