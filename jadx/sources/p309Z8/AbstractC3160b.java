package p309Z8;

import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.Intrinsics;
import p034C9.EnumC0352I0;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: Z8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3160b {
    /* JADX INFO: renamed from: a */
    public static final C3159a m12306a(EnumC0352I0 enumC0352I0, boolean z10, boolean z11, InterfaceC1410m0 interfaceC1410m0) {
        Intrinsics.checkNotNullParameter(enumC0352I0, "<this>");
        return new C3159a(enumC0352I0, null, z11, z10, interfaceC1410m0 != null ? AbstractC7953V.m34363d(interfaceC1410m0) : null, null, 34, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C3159a m12307b(EnumC0352I0 enumC0352I0, boolean z10, boolean z11, InterfaceC1410m0 interfaceC1410m0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            interfaceC1410m0 = null;
        }
        return m12306a(enumC0352I0, z10, z11, interfaceC1410m0);
    }
}
