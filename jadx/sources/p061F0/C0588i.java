package p061F0;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0588i implements InterfaceC0586g {

    /* JADX INFO: renamed from: b */
    public static final C0588i f2015b = new C0588i();

    private C0588i() {
    }

    @Override // p061F0.InterfaceC0586g
    /* JADX INFO: renamed from: a */
    public float mo2362a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDisplayMetrics().density;
    }
}
