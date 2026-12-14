package p492o3;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import p366e3.AbstractServiceConnectionC6118N;

/* JADX INFO: renamed from: o3.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8436p extends AbstractServiceConnectionC6118N {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8436p(Context context, C8442v.e request) {
        super(context, 65536, 65537, 20121101, request.m36548b(), String.valueOf(request.m36564r()), request.m36562p());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // p366e3.AbstractServiceConnectionC6118N
    /* JADX INFO: renamed from: d */
    protected void mo26025d(Bundle data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
