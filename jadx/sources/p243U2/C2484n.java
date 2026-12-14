package p243U2;

import android.graphics.Bitmap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p098I1.AbstractC0926m;

/* JADX INFO: renamed from: U2.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2484n implements InterfaceC2474d {

    /* JADX INFO: renamed from: a */
    private final Set f8722a;

    public C2484n() {
        Set setM3508b = AbstractC0926m.m3508b();
        Intrinsics.checkNotNullExpressionValue(setM3508b, "newIdentityHashSet(...)");
        this.f8722a = setM3508b;
    }

    @Override // p134L1.InterfaceC1294f
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Bitmap get(int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(((double) i10) / 2.0d), Bitmap.Config.RGB_565);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        this.f8722a.add(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // p134L1.InterfaceC1294f, p146M1.InterfaceC1467h
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo4003a(Bitmap value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f8722a.remove(value);
        value.recycle();
    }
}
