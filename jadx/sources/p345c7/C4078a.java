package p345c7;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4078a extends AbstractC4080c {

    /* JADX INFO: renamed from: b */
    private final Function0 f16771b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4078a(EnumC4082e eventName, Function0 body) {
        super(eventName, null);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f16771b = body;
    }

    /* JADX INFO: renamed from: a */
    public final void m18468a() {
        this.f16771b.invoke();
    }
}
