package androidx.core.app;

import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.core.app.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3543g {

    /* JADX INFO: renamed from: a */
    private final boolean f13886a;

    /* JADX INFO: renamed from: b */
    private Configuration f13887b;

    public C3543g(boolean z10) {
        this.f13886a = z10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14482a() {
        return this.f13886a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3543g(boolean z10, Configuration newConfig) {
        this(z10);
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.f13887b = newConfig;
    }
}
