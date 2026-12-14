package p061F0;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0580a {

    /* JADX INFO: renamed from: a */
    public static final C0580a f2005a = new C0580a();

    private C0580a() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2352a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity.isInMultiWindowMode();
    }
}
