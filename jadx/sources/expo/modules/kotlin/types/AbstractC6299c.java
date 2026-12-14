package expo.modules.kotlin.types;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p523q7.C8755M;
import p523q7.C8765X;
import p523q7.InterfaceC8764W;

/* JADX INFO: renamed from: expo.modules.kotlin.types.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6299c {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8764W m26966a(InterfaceC8764W interfaceC8764W, InterfaceC8764W otherProvider) {
        Intrinsics.checkNotNullParameter(interfaceC8764W, "<this>");
        Intrinsics.checkNotNullParameter(otherProvider, "otherProvider");
        return new C8755M(CollectionsKt.m34530p(interfaceC8764W, otherProvider));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC8764W m26967b(InterfaceC8764W interfaceC8764W) {
        InterfaceC8764W interfaceC8764WM26966a;
        return (interfaceC8764W == null || (interfaceC8764WM26966a = m26966a(interfaceC8764W, C8765X.f32817a)) == null) ? C8765X.f32817a : interfaceC8764WM26966a;
    }
}
