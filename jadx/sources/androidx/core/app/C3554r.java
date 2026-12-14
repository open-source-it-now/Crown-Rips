package androidx.core.app;

import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.core.app.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3554r {

    /* JADX INFO: renamed from: a */
    private final boolean f13989a;

    /* JADX INFO: renamed from: b */
    private Configuration f13990b;

    public C3554r(boolean z10) {
        this.f13989a = z10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14611a() {
        return this.f13989a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3554r(boolean z10, Configuration newConfig) {
        this(z10);
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.f13990b = newConfig;
    }
}
