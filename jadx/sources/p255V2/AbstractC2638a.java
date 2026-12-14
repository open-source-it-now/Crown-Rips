package p255V2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;
import p111J2.C1034f;
import p134L1.C1290b;
import p144M.InterfaceC1453d;
import p146M1.AbstractC1460a;
import p146M1.InterfaceC1467h;
import p170O1.C1780a;
import p170O1.C1781b;
import p207R2.C2141k;
import p243U2.C2483m;
import p243U2.InterfaceC2474d;

/* JADX INFO: renamed from: V2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2638a implements InterfaceC2640c {

    /* JADX INFO: renamed from: f */
    private static final Class f9349f = AbstractC2638a.class;

    /* JADX INFO: renamed from: g */
    private static final byte[] f9350g = {-1, -39};

    /* JADX INFO: renamed from: a */
    private final InterfaceC2474d f9351a;

    /* JADX INFO: renamed from: b */
    private boolean f9352b;

    /* JADX INFO: renamed from: c */
    private boolean f9353c;

    /* JADX INFO: renamed from: d */
    private final PreverificationHelper f9354d = new PreverificationHelper();

    /* JADX INFO: renamed from: e */
    final InterfaceC1453d f9355e;

    public AbstractC2638a(InterfaceC2474d interfaceC2474d, InterfaceC1453d interfaceC1453d, C2642e c2642e) {
        this.f9351a = interfaceC2474d;
        if (interfaceC2474d instanceof C2483m) {
            this.f9352b = c2642e.m10225a();
            this.f9353c = c2642e.m10226b();
        }
        this.f9355e = interfaceC1453d;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5 A[Catch: all -> 0x0098, RuntimeException -> 0x009b, IllegalArgumentException -> 0x009d, TryCatch #4 {IllegalArgumentException -> 0x009d, blocks: (B:32:0x0072, B:35:0x007c, B:45:0x0094, B:64:0x00bc, B:60:0x00b5, B:61:0x00b8, B:58:0x00af), top: B:95:0x0072, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc A[Catch: all -> 0x0098, RuntimeException -> 0x009b, IllegalArgumentException -> 0x009d, TRY_LEAVE, TryCatch #4 {IllegalArgumentException -> 0x009d, blocks: (B:32:0x0072, B:35:0x007c, B:45:0x0094, B:64:0x00bc, B:60:0x00b5, B:61:0x00b8, B:58:0x00af), top: B:95:0x0072, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX INFO: renamed from: c */
    private AbstractC1460a m10216c(InputStream inputStream, BitmapFactory.Options options, Rect rect, ColorSpace colorSpace) {
        Bitmap bitmap;
        ByteBuffer byteBufferAllocate;
        Bitmap bitmapDecodeStream;
        Bitmap.Config config;
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        AbstractC0924k.m3502g(inputStream);
        int iWidth = options.outWidth;
        int iHeight = options.outHeight;
        if (rect != null) {
            iWidth = rect.width() / options.inSampleSize;
            iHeight = rect.height() / options.inSampleSize;
        }
        PreverificationHelper preverificationHelper = this.f9354d;
        boolean z10 = preverificationHelper != null && preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig);
        BitmapRegionDecoder bitmapRegionDecoder = null;
        try {
            try {
                try {
                    if (rect != null || !z10) {
                        if (rect != null && z10) {
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        }
                        if (!this.f9352b) {
                            bitmap = (Bitmap) this.f9351a.get(mo10220d(iWidth, iHeight, options));
                            if (bitmap == null) {
                                throw new NullPointerException("BitmapPool.get returned null");
                            }
                        }
                        options.inBitmap = bitmap;
                        if (colorSpace == null) {
                            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                        }
                        options.inPreferredColorSpace = colorSpace;
                        byteBufferAllocate = (ByteBuffer) this.f9355e.mo4847b();
                        if (byteBufferAllocate == null) {
                            byteBufferAllocate = ByteBuffer.allocate(C1290b.m4845e());
                        }
                        options.inTempStorage = byteBufferAllocate.array();
                        if (rect != null || bitmap == null || (config = options.inPreferredConfig) == null) {
                            bitmapDecodeStream = null;
                        } else {
                            try {
                                bitmap.reconfigure(iWidth, iHeight, config);
                                bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStream, true);
                                if (bitmapRegionDecoderNewInstance != null) {
                                    try {
                                        try {
                                            bitmapDecodeStream = bitmapRegionDecoderNewInstance.decodeRegion(rect, options);
                                        } catch (IOException unused) {
                                            AbstractC1026a.m3957h(f9349f, "Could not decode region %s, decoding full bitmap instead.", rect);
                                            if (bitmapRegionDecoderNewInstance != null) {
                                                bitmapRegionDecoderNewInstance.recycle();
                                            }
                                            bitmapDecodeStream = null;
                                            if (bitmapDecodeStream == null) {
                                                bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                                            }
                                            this.f9355e.mo4846a(byteBufferAllocate);
                                            if (bitmap != null) {
                                            }
                                            return this.f9353c ? AbstractC1460a.m5385f1(bitmapDecodeStream, a.f9356a) : AbstractC1460a.m5385f1(bitmapDecodeStream, this.f9351a);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        bitmapRegionDecoder = bitmapRegionDecoderNewInstance;
                                        if (bitmapRegionDecoder != null) {
                                            bitmapRegionDecoder.recycle();
                                        }
                                        throw th;
                                    }
                                } else {
                                    bitmapDecodeStream = null;
                                }
                                if (bitmapRegionDecoderNewInstance != null) {
                                    bitmapRegionDecoderNewInstance.recycle();
                                }
                            } catch (IOException unused2) {
                                bitmapRegionDecoderNewInstance = null;
                            } catch (Throwable th2) {
                                th = th2;
                                if (bitmapRegionDecoder != null) {
                                    bitmapRegionDecoder.recycle();
                                }
                                throw th;
                            }
                        }
                        if (bitmapDecodeStream == null) {
                            bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                        }
                        this.f9355e.mo4846a(byteBufferAllocate);
                        if (bitmap != null || bitmap == bitmapDecodeStream) {
                            if (this.f9353c) {
                            }
                        }
                        this.f9351a.mo4003a(bitmap);
                        if (bitmapDecodeStream != null) {
                            bitmapDecodeStream.recycle();
                        }
                        throw new IllegalStateException();
                    }
                    options.inMutable = false;
                    options.inTempStorage = byteBufferAllocate.array();
                    if (rect != null) {
                        bitmapDecodeStream = null;
                    } else {
                        bitmapDecodeStream = null;
                    }
                    if (bitmapDecodeStream == null) {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    }
                    this.f9355e.mo4846a(byteBufferAllocate);
                    if (bitmap != null) {
                    }
                    if (this.f9353c) {
                    }
                } catch (Throwable th3) {
                    this.f9355e.mo4846a(byteBufferAllocate);
                    throw th3;
                }
            } catch (IllegalArgumentException e10) {
                if (bitmap != null) {
                    this.f9351a.mo4003a(bitmap);
                }
                try {
                    inputStream.reset();
                    Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStream);
                    if (bitmapDecodeStream2 == null) {
                        throw e10;
                    }
                    AbstractC1460a abstractC1460aM5385f1 = AbstractC1460a.m5385f1(bitmapDecodeStream2, C1034f.m4002b());
                    this.f9355e.mo4846a(byteBufferAllocate);
                    return abstractC1460aM5385f1;
                } catch (IOException unused3) {
                    throw e10;
                }
            }
        } catch (RuntimeException e11) {
            if (bitmap != null) {
                this.f9351a.mo4003a(bitmap);
            }
            throw e11;
        }
        bitmap = null;
        options.inBitmap = bitmap;
        if (colorSpace == null) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        options.inPreferredColorSpace = colorSpace;
        byteBufferAllocate = (ByteBuffer) this.f9355e.mo4847b();
        if (byteBufferAllocate == null) {
            byteBufferAllocate = ByteBuffer.allocate(C1290b.m4845e());
        }
    }

    /* JADX INFO: renamed from: e */
    private static BitmapFactory.Options m10217e(C2141k c2141k, Bitmap.Config config, boolean z10) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = c2141k.m8205U();
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z11 = config == Bitmap.Config.HARDWARE;
        if (!z11) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        if (!z10) {
            BitmapFactory.decodeStream(c2141k.m8193B(), null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                throw new IllegalArgumentException();
            }
        }
        if (z11) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    @Override // p255V2.InterfaceC2640c
    /* JADX INFO: renamed from: a */
    public AbstractC1460a mo10218a(C2141k c2141k, Bitmap.Config config, Rect rect, int i10, ColorSpace colorSpace) {
        boolean zM8209g1 = c2141k.m8209g1(i10);
        BitmapFactory.Options optionsM10217e = m10217e(c2141k, config, this.f9352b);
        InputStream inputStreamM8193B = c2141k.m8193B();
        AbstractC0924k.m3502g(inputStreamM8193B);
        if (c2141k.m8217x0() > i10) {
            inputStreamM8193B = new C1780a(inputStreamM8193B, i10);
        }
        if (!zM8209g1) {
            inputStreamM8193B = new C1781b(inputStreamM8193B, f9350g);
        }
        boolean z10 = optionsM10217e.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            try {
                AbstractC1460a abstractC1460aM10216c = m10216c(inputStreamM8193B, optionsM10217e, rect, colorSpace);
                try {
                    inputStreamM8193B.close();
                    return abstractC1460aM10216c;
                } catch (IOException e10) {
                    e10.printStackTrace();
                    return abstractC1460aM10216c;
                }
            } catch (Throwable th) {
                try {
                    inputStreamM8193B.close();
                    throw th;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    throw th;
                }
            }
        } catch (RuntimeException e12) {
            if (!z10) {
                throw e12;
            }
            AbstractC1460a abstractC1460aMo10218a = mo10218a(c2141k, Bitmap.Config.ARGB_8888, rect, i10, colorSpace);
            try {
                inputStreamM8193B.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
            return abstractC1460aMo10218a;
        }
    }

    @Override // p255V2.InterfaceC2640c
    /* JADX INFO: renamed from: b */
    public AbstractC1460a mo10219b(C2141k c2141k, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsM10217e = m10217e(c2141k, config, this.f9352b);
        boolean z10 = optionsM10217e.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return m10216c((InputStream) AbstractC0924k.m3502g(c2141k.m8193B()), optionsM10217e, rect, colorSpace);
        } catch (RuntimeException e10) {
            if (z10) {
                return mo10219b(c2141k, Bitmap.Config.ARGB_8888, rect, colorSpace);
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo10220d(int i10, int i11, BitmapFactory.Options options);

    /* JADX INFO: renamed from: V2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements InterfaceC1467h {

        /* JADX INFO: renamed from: a */
        private static final a f9356a = new a();

        private a() {
        }

        @Override // p146M1.InterfaceC1467h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo4003a(Bitmap bitmap) {
        }
    }
}
