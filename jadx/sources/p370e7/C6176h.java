package p370e7;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p259V6.InterfaceC2691s;
import p523q7.C8770b;

/* JADX INFO: renamed from: e7.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6176h extends C6187s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6176h(String name, C8770b[] desiredArgsTypes, Function1 body) {
        super(name, desiredArgsTypes, body);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desiredArgsTypes, "desiredArgsTypes");
        Intrinsics.checkNotNullParameter(body, "body");
    }

    @Override // p370e7.C6187s, p370e7.AbstractC6173e
    /* JADX INFO: renamed from: s */
    public void mo26483s(Object[] args, InterfaceC2691s promise, C2676d appContext) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(promise, "promise");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        promise.mo10387c(((Boolean) m26495u().invoke(AbstractC6169a.m26462c(this, args, appContext, false, 4, null))).booleanValue());
    }
}
