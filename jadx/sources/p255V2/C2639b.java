package p255V2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.imageutils.BitmapUtil;
import kotlin.jvm.internal.Intrinsics;
import p144M.InterfaceC1453d;
import p243U2.InterfaceC2474d;

/* JADX INFO: renamed from: V2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2639b extends AbstractC2638a {

    /* JADX INFO: renamed from: h */
    private final C2642e f9357h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2639b(InterfaceC2474d bitmapPool, InterfaceC1453d decodeBuffers, C2642e platformDecoderOptions) {
        super(bitmapPool, decodeBuffers, platformDecoderOptions);
        Intrinsics.checkNotNullParameter(bitmapPool, "bitmapPool");
        Intrinsics.checkNotNullParameter(decodeBuffers, "decodeBuffers");
        Intrinsics.checkNotNullParameter(platformDecoderOptions, "platformDecoderOptions");
        this.f9357h = platformDecoderOptions;
    }

    @Override // p255V2.AbstractC2638a
    /* JADX INFO: renamed from: d */
    public int mo10220d(int i10, int i11, BitmapFactory.Options options) {
        Intrinsics.checkNotNullParameter(options, "options");
        Bitmap.Config config = options.outConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return BitmapUtil.getSizeInByteForBitmap(i10, i11, config);
    }
}
