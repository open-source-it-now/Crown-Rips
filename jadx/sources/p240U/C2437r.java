package p240U;

import com.google.android.gms.common.api.Api;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2437r extends AbstractC2412D {

    /* JADX INFO: renamed from: b */
    private final Throwable f8524b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2437r(Throwable finalException) {
        super(Api.BaseClientBuilder.API_PRIORITY_OTHER, null);
        Intrinsics.checkNotNullParameter(finalException, "finalException");
        this.f8524b = finalException;
    }

    /* JADX INFO: renamed from: b */
    public final Throwable m9461b() {
        return this.f8524b;
    }
}
