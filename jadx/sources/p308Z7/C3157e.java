package p308Z7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Base64;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.google.firebase.messaging.Constants;
import expo.modules.updates.reloadscreen.ImageResizeMode;
import expo.modules.updates.reloadscreen.ReloadScreenImageSource;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p190P9.AbstractC1951L0;
import p190P9.AbstractC1958P;
import p190P9.AbstractC2007k;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Z7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3157e extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private ProgressBar f11247a;

    /* JADX INFO: renamed from: b */
    private ImageView f11248b;

    /* JADX INFO: renamed from: c */
    private C3153a f11249c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1956O f11250d;

    /* JADX INFO: renamed from: Z7.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11251a;

        static {
            int[] iArr = new int[ImageResizeMode.values().length];
            try {
                iArr[ImageResizeMode.CONTAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageResizeMode.COVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageResizeMode.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageResizeMode.STRETCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11251a = iArr;
        }
    }

    /* JADX INFO: renamed from: Z7.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f11252a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Uri f11253b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C3157e f11254c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ImageView f11255d;

        /* JADX INFO: renamed from: Z7.e$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f11256a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Bitmap f11257b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C3157e f11258c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ ImageView f11259d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Bitmap bitmap, C3157e c3157e, ImageView imageView, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f11257b = bitmap;
                this.f11258c = c3157e;
                this.f11259d = imageView;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new a(this.f11257b, this.f11258c, this.f11259d, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f11256a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                Bitmap bitmap = this.f11257b;
                if (bitmap != null) {
                    this.f11259d.setImageBitmap(bitmap);
                } else {
                    this.f11258c.m12288e();
                }
                return Unit.f30640a;
            }
        }

        /* JADX INFO: renamed from: Z7.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9549b extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f11260a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C3157e f11261b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9549b(C3157e c3157e, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f11261b = c3157e;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new C9549b(this.f11261b, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((C9549b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f11260a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                this.f11261b.m12288e();
                return Unit.f30640a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Uri uri, C3157e c3157e, ImageView imageView, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f11253b = uri;
            this.f11254c = c3157e;
            this.f11255d = imageView;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new b(this.f11253b, this.f11254c, this.f11255d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00d5, code lost:
        
            if (p190P9.AbstractC2003i.m7749g(r1, r5, r11) == r0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00e9, code lost:
        
            if (p190P9.AbstractC2003i.m7749g(r12, r1, r11) == r0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00eb, code lost:
        
            return r0;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmapDecodeByteArray;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f11252a;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    String scheme = this.f11253b.getScheme();
                    if (scheme != null) {
                        switch (scheme.hashCode()) {
                            case 3076010:
                                if (scheme.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                                    String string = this.f11253b.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    if (StringsKt.m35015K(string, "data:image/", false, 2, null)) {
                                        String strSubstring = string.substring(StringsKt.m34890d0(string, ",", 0, false, 6, null) + 1);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        byte[] bArrDecode = Base64.decode(strSubstring, 0);
                                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                                    }
                                    break;
                                }
                                bitmapDecodeByteArray = null;
                                break;
                            case 3143036:
                                if (!scheme.equals("file")) {
                                    bitmapDecodeByteArray = null;
                                } else {
                                    bitmapDecodeByteArray = BitmapFactory.decodeFile(this.f11253b.getPath());
                                }
                                break;
                            case 3213448:
                                if (!scheme.equals("http")) {
                                    bitmapDecodeByteArray = null;
                                } else {
                                    URLConnection uRLConnectionOpenConnection = new URL(this.f11253b.toString()).openConnection();
                                    Intrinsics.m34620e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                    httpURLConnection.setDoInput(true);
                                    httpURLConnection.connect();
                                    InputStream inputStream = httpURLConnection.getInputStream();
                                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                                    bitmapDecodeByteArray = BitmapFactory.decodeStream(inputStream);
                                }
                                break;
                            case 99617003:
                                if (!scheme.equals("https")) {
                                    bitmapDecodeByteArray = null;
                                } else {
                                    URLConnection uRLConnectionOpenConnection2 = new URL(this.f11253b.toString()).openConnection();
                                    Intrinsics.m34620e(uRLConnectionOpenConnection2, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection2;
                                    httpURLConnection2.setDoInput(true);
                                    httpURLConnection2.connect();
                                    InputStream inputStream2 = httpURLConnection2.getInputStream();
                                    Intrinsics.checkNotNullExpressionValue(inputStream2, "getInputStream(...)");
                                    bitmapDecodeByteArray = BitmapFactory.decodeStream(inputStream2);
                                }
                                break;
                            default:
                                bitmapDecodeByteArray = null;
                                break;
                        }
                    } else {
                        bitmapDecodeByteArray = null;
                    }
                    AbstractC1951L0 abstractC1951L0M7740c = C1995f0.m7740c();
                    a aVar = new a(bitmapDecodeByteArray, this.f11254c, this.f11255d, null);
                    this.f11252a = 1;
                } else {
                    if (i10 != 1 && i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                AbstractC1951L0 abstractC1951L0M7740c2 = C1995f0.m7740c();
                C9549b c9549b = new C9549b(this.f11254c, null);
                this.f11252a = 2;
            }
            return Unit.f30640a;
        }
    }

    public /* synthetic */ C3157e(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: b */
    private final void m12285b(C3153a c3153a) {
        ImageView.ScaleType scaleType;
        ReloadScreenImageSource reloadScreenImageSourceM12269c = c3153a.m12269c();
        if (reloadScreenImageSourceM12269c == null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        int i10 = a.f11251a[c3153a.m12271e().ordinal()];
        if (i10 == 1) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        } else if (i10 == 2) {
            scaleType = ImageView.ScaleType.CENTER_CROP;
        } else if (i10 == 3) {
            scaleType = ImageView.ScaleType.CENTER;
        } else {
            if (i10 != 4) {
                throw new C8206k();
            }
            scaleType = ImageView.ScaleType.FIT_XY;
        }
        imageView.setScaleType(scaleType);
        if (c3153a.m12270d() || reloadScreenImageSourceM12269c.getWidth() == null || reloadScreenImageSourceM12269c.getHeight() == null || reloadScreenImageSourceM12269c.getWidth().doubleValue() <= 0.0d || reloadScreenImageSourceM12269c.getHeight().doubleValue() <= 0.0d) {
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        } else {
            Double scale = reloadScreenImageSourceM12269c.getScale();
            double dDoubleValue = scale != null ? scale.doubleValue() : 1.0d;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m12287d((float) (reloadScreenImageSourceM12269c.getWidth().doubleValue() * dDoubleValue)), m12287d((float) (reloadScreenImageSourceM12269c.getHeight().doubleValue() * dDoubleValue)));
            layoutParams.gravity = 17;
            imageView.setLayoutParams(layoutParams);
        }
        this.f11248b = imageView;
        addView(imageView);
        m12289f(reloadScreenImageSourceM12269c);
    }

    /* JADX INFO: renamed from: c */
    private final void m12286c(C3158f c3158f) {
        ProgressBar progressBar = new ProgressBar(getContext());
        progressBar.setIndeterminate(true);
        int iM12287d = m12287d(c3158f.m12296e().getSize());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM12287d, iM12287d);
        layoutParams.gravity = 17;
        progressBar.setLayoutParams(layoutParams);
        Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setTint(c3158f.m12294c());
        }
        this.f11247a = progressBar;
        addView(progressBar);
    }

    /* JADX INFO: renamed from: d */
    private final int m12287d(float f10) {
        return (int) (f10 * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final void m12288e() {
        ImageView imageView = this.f11248b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        C3153a c3153a = this.f11249c;
        if (c3153a != null) {
            setBackgroundColor(c3153a.m12267a());
            m12286c(C3158f.m12292b(c3153a.m12272f(), true, 0, null, 6, null));
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m12289f(ReloadScreenImageSource reloadScreenImageSource) {
        Uri url;
        ImageView imageView = this.f11248b;
        if (imageView == null || (url = reloadScreenImageSource.getUrl()) == null) {
            return;
        }
        m12290g(url, imageView);
    }

    /* JADX INFO: renamed from: g */
    private final void m12290g(Uri uri, ImageView imageView) {
        AbstractC2007k.m7755d(this.f11250d, null, null, new b(uri, this, imageView, null), 3, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m12291h(C3153a configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f11249c = configuration;
        removeAllViews();
        if (configuration.m12269c() == null || !configuration.m12270d()) {
            setBackgroundColor(configuration.m12267a());
        } else {
            setBackgroundColor(0);
        }
        if (configuration.m12269c() != null) {
            m12285b(configuration);
        }
        if (configuration.m12272f().m12295d()) {
            m12286c(configuration.m12272f());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC1958P.m7657d(this.f11250d, null, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3157e(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11250d = AbstractC1958P.m7654a(C1995f0.m7739b());
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }
}
