package p330b3;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import p195Q2.InterfaceC2065a;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2137g;

/* JADX INFO: renamed from: b3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3983a implements InterfaceC2065a {
    @Override // p195Q2.InterfaceC2065a
    /* JADX INFO: renamed from: a */
    public Drawable mo7948a(InterfaceC2135e image) {
        Intrinsics.checkNotNullParameter(image, "image");
        InterfaceC2137g interfaceC2137g = image instanceof InterfaceC2137g ? (InterfaceC2137g) image : null;
        if (interfaceC2137g != null) {
            return interfaceC2137g.mo8183y0();
        }
        return null;
    }

    @Override // p195Q2.InterfaceC2065a
    /* JADX INFO: renamed from: b */
    public boolean mo7949b(InterfaceC2135e image) {
        Intrinsics.checkNotNullParameter(image, "image");
        return image instanceof InterfaceC2137g;
    }
}
