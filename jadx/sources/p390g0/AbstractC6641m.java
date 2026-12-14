package p390g0;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g0.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6641m extends RuntimeException {

    /* JADX INFO: renamed from: a */
    private final Fragment f25903a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6641m(Fragment fragment, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f25903a = fragment;
    }

    /* JADX INFO: renamed from: a */
    public final Fragment m29044a() {
        return this.f25903a;
    }
}
