package p458l4;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8162b {

    /* JADX INFO: renamed from: a */
    public static final C8162b f31061a = new C8162b();

    private C8162b() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m35171a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
