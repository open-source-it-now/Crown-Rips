package p111J2;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;
import kotlin.jvm.internal.Intrinsics;
import p146M1.AbstractC1460a;
import p147M2.C1491a;
import p243U2.InterfaceC2474d;

/* JADX INFO: renamed from: J2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1029a extends AbstractC1032d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2474d f3393a;

    /* JADX INFO: renamed from: b */
    private final C1491a f3394b;

    public C1029a(InterfaceC2474d bitmapPool, C1491a closeableReferenceFactory) {
        Intrinsics.checkNotNullParameter(bitmapPool, "bitmapPool");
        Intrinsics.checkNotNullParameter(closeableReferenceFactory, "closeableReferenceFactory");
        this.f3393a = bitmapPool;
        this.f3394b = closeableReferenceFactory;
    }

    @Override // p111J2.AbstractC1032d
    /* JADX INFO: renamed from: d */
    public AbstractC1460a mo3993d(int i10, int i11, Bitmap.Config bitmapConfig) {
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        Bitmap bitmap = (Bitmap) this.f3393a.get(BitmapUtil.getSizeInByteForBitmap(i10, i11, bitmapConfig));
        if (bitmap.getAllocationByteCount() < i10 * i11 * BitmapUtil.getPixelSizeForBitmapConfig(bitmapConfig)) {
            throw new IllegalStateException("Check failed.");
        }
        bitmap.reconfigure(i10, i11, bitmapConfig);
        AbstractC1460a abstractC1460aM5524c = this.f3394b.m5524c(bitmap, this.f3393a);
        Intrinsics.checkNotNullExpressionValue(abstractC1460aM5524c, "create(...)");
        return abstractC1460aM5524c;
    }
}
