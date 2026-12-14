package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import com.facebook.imageutils.BitmapUtil;
import java.util.Locale;
import p098I1.AbstractC0924k;
import p098I1.AbstractC0929p;
import p134L1.InterfaceC1296h;
import p135L2.C1308h;
import p146M1.AbstractC1460a;
import p207R2.C2141k;
import p243U2.C2472b;
import p243U2.C2473c;
import p255V2.InterfaceC2640c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class DalvikPurgeableDecoder implements InterfaceC2640c {

    /* JADX INFO: renamed from: b */
    protected static final byte[] f17679b;

    /* JADX INFO: renamed from: a */
    private final C2472b f17680a = C2473c.m9547a();

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class OreoUtils {
        private OreoUtils() {
        }

        /* JADX INFO: renamed from: a */
        static void m19453a(BitmapFactory.Options options, ColorSpace colorSpace) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
    }

    static {
        AbstractC4375a.m19457a();
        f17679b = new byte[]{-1, -39};
    }

    protected DalvikPurgeableDecoder() {
    }

    /* JADX INFO: renamed from: e */
    public static boolean m19448e(AbstractC1460a abstractC1460a, int i10) {
        InterfaceC1296h interfaceC1296h = (InterfaceC1296h) abstractC1460a.m5392B();
        return i10 >= 2 && interfaceC1296h.mo4855n(i10 + (-2)) == -1 && interfaceC1296h.mo4855n(i10 - 1) == -39;
    }

    /* JADX INFO: renamed from: f */
    public static BitmapFactory.Options m19449f(int i10, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i10;
        options.inMutable = true;
        return options;
    }

    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // p255V2.InterfaceC2640c
    /* JADX INFO: renamed from: a */
    public AbstractC1460a mo10218a(C2141k c2141k, Bitmap.Config config, Rect rect, int i10, ColorSpace colorSpace) {
        BitmapFactory.Options optionsM19449f = m19449f(c2141k.m8205U(), config);
        OreoUtils.m19453a(optionsM19449f, colorSpace);
        AbstractC1460a abstractC1460aM8211j = c2141k.m8211j();
        AbstractC0924k.m3502g(abstractC1460aM8211j);
        try {
            return m19452g(mo19451d(abstractC1460aM8211j, i10, optionsM19449f));
        } finally {
            AbstractC1460a.m5390v(abstractC1460aM8211j);
        }
    }

    @Override // p255V2.InterfaceC2640c
    /* JADX INFO: renamed from: b */
    public AbstractC1460a mo10219b(C2141k c2141k, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsM19449f = m19449f(c2141k.m8205U(), config);
        OreoUtils.m19453a(optionsM19449f, colorSpace);
        AbstractC1460a abstractC1460aM8211j = c2141k.m8211j();
        AbstractC0924k.m3502g(abstractC1460aM8211j);
        try {
            return m19452g(mo19450c(abstractC1460aM8211j, optionsM19449f));
        } finally {
            AbstractC1460a.m5390v(abstractC1460aM8211j);
        }
    }

    /* JADX INFO: renamed from: c */
    protected abstract Bitmap mo19450c(AbstractC1460a abstractC1460a, BitmapFactory.Options options);

    /* JADX INFO: renamed from: d */
    protected abstract Bitmap mo19451d(AbstractC1460a abstractC1460a, int i10, BitmapFactory.Options options);

    /* JADX INFO: renamed from: g */
    public AbstractC1460a m19452g(Bitmap bitmap) {
        AbstractC0924k.m3502g(bitmap);
        try {
            nativePinBitmap(bitmap);
            if (this.f17680a.m9545g(bitmap)) {
                return AbstractC1460a.m5385f1(bitmap, this.f17680a.m9543e());
            }
            int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
            bitmap.recycle();
            throw new C1308h(String.format(Locale.US, "Attempted to pin a bitmap of size %d bytes. The current pool count is %d, the current pool size is %d bytes. The current pool max count is %d, the current pool max size is %d bytes.", Integer.valueOf(sizeInBytes), Integer.valueOf(this.f17680a.m9540b()), Long.valueOf(this.f17680a.m9544f()), Integer.valueOf(this.f17680a.m9541c()), Integer.valueOf(this.f17680a.m9542d())));
        } catch (Exception e10) {
            bitmap.recycle();
            throw AbstractC0929p.m3514a(e10);
        }
    }
}
