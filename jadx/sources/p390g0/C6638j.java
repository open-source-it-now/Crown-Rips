package p390g0;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g0.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6638j extends AbstractC6640l {

    /* JADX INFO: renamed from: b */
    private final Fragment f25900b;

    /* JADX INFO: renamed from: c */
    private final int f25901c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6638j(Fragment fragment, Fragment targetFragment, int i10) {
        super(fragment, "Attempting to set target fragment " + targetFragment + " with request code " + i10 + " for fragment " + fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(targetFragment, "targetFragment");
        this.f25900b = targetFragment;
        this.f25901c = i10;
    }
}
