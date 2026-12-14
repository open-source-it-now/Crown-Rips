package p303Z2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import java.io.OutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p039D2.C0433b;
import p039D2.C0434c;
import p110J1.AbstractC1026a;
import p135L2.C1306f;
import p135L2.C1307g;
import p207R2.C2141k;

/* JADX INFO: renamed from: Z2.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3124g implements InterfaceC3120c {

    /* JADX INFO: renamed from: d */
    public static final a f11154d = new a(null);

    /* JADX INFO: renamed from: a */
    private final boolean f11155a;

    /* JADX INFO: renamed from: b */
    private final int f11156b;

    /* JADX INFO: renamed from: c */
    private final String f11157c = "SimpleImageTranscoder";

    /* JADX INFO: renamed from: Z2.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Bitmap.CompressFormat m12183b(C0434c c0434c) {
            if (c0434c == null) {
                return Bitmap.CompressFormat.JPEG;
            }
            if (c0434c == C0433b.f1495b) {
                return Bitmap.CompressFormat.JPEG;
            }
            if (c0434c == C0433b.f1496c) {
                return Bitmap.CompressFormat.PNG;
            }
            return C0433b.m1680a(c0434c) ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
        }

        private a() {
        }
    }

    public C3124g(boolean z10, int i10) {
        this.f11155a = z10;
        this.f11156b = i10;
    }

    /* JADX INFO: renamed from: e */
    private final int m12181e(C2141k c2141k, C1307g c1307g, C1306f c1306f) {
        if (this.f11155a) {
            return C3118a.m12156b(c1307g, c1306f, c2141k, this.f11156b);
        }
        return 1;
    }

    @Override // p303Z2.InterfaceC3120c
    /* JADX INFO: renamed from: a */
    public String mo12162a() {
        return this.f11157c;
    }

    @Override // p303Z2.InterfaceC3120c
    /* JADX INFO: renamed from: b */
    public boolean mo12163b(C0434c imageFormat) {
        Intrinsics.checkNotNullParameter(imageFormat, "imageFormat");
        return imageFormat == C0433b.f1505l || imageFormat == C0433b.f1495b;
    }

    @Override // p303Z2.InterfaceC3120c
    /* JADX INFO: renamed from: c */
    public boolean mo12164c(C2141k encodedImage, C1307g c1307g, C1306f c1306f) {
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        if (c1307g == null) {
            c1307g = C1307g.f4330c.m4907a();
        }
        return this.f11155a && C3118a.m12156b(c1307g, c1306f, encodedImage, this.f11156b) > 1;
    }

    @Override // p303Z2.InterfaceC3120c
    /* JADX INFO: renamed from: d */
    public C3119b mo12165d(C2141k encodedImage, OutputStream outputStream, C1307g c1307g, C1306f c1306f, C0434c c0434c, Integer num, ColorSpace colorSpace) throws Throwable {
        Bitmap bitmapCreateBitmap;
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        Integer num2 = num == null ? 85 : num;
        C1307g c1307gM4907a = c1307g == null ? C1307g.f4330c.m4907a() : c1307g;
        int iM12181e = m12181e(encodedImage, c1307gM4907a, c1306f);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = iM12181e;
        if (colorSpace != null) {
            options.inPreferredColorSpace = colorSpace;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(encodedImage.m8193B(), null, options);
            if (bitmapDecodeStream == null) {
                AbstractC1026a.m3959j("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                return new C3119b(2);
            }
            Matrix matrixM12172g = C3122e.m12172g(encodedImage, c1307gM4907a);
            if (matrixM12172g != null) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrixM12172g, false);
                } catch (OutOfMemoryError e10) {
                    e = e10;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    AbstractC1026a.m3960k("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    C3119b c3119b = new C3119b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return c3119b;
                } catch (Throwable th) {
                    th = th;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    throw th;
                }
            } else {
                bitmapCreateBitmap = bitmapDecodeStream;
            }
            try {
                try {
                    bitmapCreateBitmap.compress(f11154d.m12183b(c0434c), num2.intValue(), outputStream);
                    C3119b c3119b2 = new C3119b(iM12181e > 1 ? 0 : 1);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return c3119b2;
                } catch (OutOfMemoryError e11) {
                    e = e11;
                    AbstractC1026a.m3960k("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    C3119b c3119b3 = new C3119b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return c3119b3;
                }
            } catch (Throwable th2) {
                th = th2;
                bitmapCreateBitmap.recycle();
                bitmapDecodeStream.recycle();
                throw th;
            }
        } catch (OutOfMemoryError e12) {
            AbstractC1026a.m3960k("SimpleImageTranscoder", "Out-Of-Memory during transcode", e12);
            return new C3119b(2);
        }
    }
}
