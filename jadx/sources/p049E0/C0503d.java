package p049E0;

import android.app.Activity;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p061F0.InterfaceC0586g;
import p061F0.InterfaceC0590k;
import p156N.C1669x0;

/* JADX INFO: renamed from: E0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0503d implements InterfaceC0502c {

    /* JADX INFO: renamed from: b */
    private final InterfaceC0586g f1640b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f1641c;

    public C0503d(InterfaceC0586g densityCompatHelper) {
        Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
        this.f1640b = densityCompatHelper;
        this.f1641c = CollectionsKt.m34522h(Integer.valueOf(C1669x0.o.m6461g()), Integer.valueOf(C1669x0.o.m6460f()), Integer.valueOf(C1669x0.o.m6455a()), Integer.valueOf(C1669x0.o.m6457c()), Integer.valueOf(C1669x0.o.m6463i()), Integer.valueOf(C1669x0.o.m6459e()), Integer.valueOf(C1669x0.o.m6464j()), Integer.valueOf(C1669x0.o.m6456b()));
    }

    @Override // p049E0.InterfaceC0502c
    /* JADX INFO: renamed from: a */
    public C0500a mo2030a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return InterfaceC0590k.f2017a.m2369a().mo2368a(activity, this.f1640b);
    }

    public /* synthetic */ C0503d(InterfaceC0586g interfaceC0586g, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? InterfaceC0586g.f2012a.m2363a() : interfaceC0586g);
    }
}
