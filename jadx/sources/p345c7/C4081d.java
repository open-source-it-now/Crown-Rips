package p345c7;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4081d extends AbstractC4080c {

    /* JADX INFO: renamed from: b */
    private final Function2 f16773b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4081d(EnumC4082e eventName, Function2 body) {
        super(eventName, null);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f16773b = body;
    }

    /* JADX INFO: renamed from: a */
    public final void m18471a(Object obj, Object obj2) {
        this.f16773b.invoke(obj, obj2);
    }
}
