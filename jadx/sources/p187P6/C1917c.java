package p187P6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import expo.modules.font.RenderToImageOptions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p259V6.InterfaceC2691s;
import p357d7.C6029j;
import p370e7.C6174f;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p573u8.AbstractC9148c;
import p592w3.C9294a;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: P6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m34231d2 = {"LP6/c;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "n", "()Landroid/content/Context;", "context", "expo-font_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class C1917c extends AbstractC6740c {

    /* JADX INFO: renamed from: P6.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f6835a = new a();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: P6.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f6836a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(RenderToImageOptions.class);
        }
    }

    /* JADX INFO: renamed from: P6.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function2 {
        public c() {
        }

        /* JADX INFO: renamed from: a */
        public final void m7415a(Object[] objArr, InterfaceC2691s promise) {
            float f10;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Object obj = objArr[0];
            RenderToImageOptions renderToImageOptions = (RenderToImageOptions) objArr[1];
            String str = (String) obj;
            Typeface typefaceM39807f = C9294a.f34888c.m39814c().m39807f(renderToImageOptions.getFontFamily(), 0, C1917c.this.m7412n().getAssets());
            float f11 = C1917c.this.m7412n().getResources().getDisplayMetrics().density;
            float size = renderToImageOptions.getSize() * f11;
            Float lineHeight = renderToImageOptions.getLineHeight();
            Float fValueOf = lineHeight != null ? Float.valueOf(lineHeight.floatValue() * f11) : null;
            Paint paint = new Paint();
            paint.setTypeface(typefaceM39807f);
            paint.setColor(renderToImageOptions.getColor());
            paint.setTextSize(size);
            paint.setAntiAlias(true);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(paint.measureText(str)), (int) (fValueOf != null ? fValueOf.floatValue() : (float) Math.ceil(fontMetrics.descent - fontMetrics.ascent)), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue();
                float f12 = fontMetrics.descent;
                float f13 = fontMetrics.ascent;
                f10 = ((fFloatValue - (f12 - f13)) / 2.0f) - f13;
            } else {
                f10 = -fontMetrics.ascent;
            }
            canvas.drawText(str, 0.0f, f10, paint);
            File file = new File(C1917c.this.m7412n().getCacheDir(), UUID.randomUUID() + ".png");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    AbstractC9148c.m39313a(fileOutputStream, null);
                    promise.mo10392h(AbstractC7944L.m34336l(AbstractC8213r.m35247a("uri", Uri.fromFile(file).toString()), AbstractC8213r.m35247a("width", Float.valueOf(bitmapCreateBitmap.getWidth() / f11)), AbstractC8213r.m35247a("height", Float.valueOf(bitmapCreateBitmap.getHeight() / f11)), AbstractC8213r.m35247a("scale", Float.valueOf(f11))));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e10) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                promise.mo10391g(new C1918d(absolutePath, e10));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m7415a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final Context m7412n() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        Object objM35233b2;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoFontUtils");
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            Object obj = null;
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), a.f6835a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
            }
            C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(RenderToImageOptions.class), Boolean.FALSE));
            if (c8770b2 == null) {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(RenderToImageOptions.class, false, RenderToImageOptions.C6274a.f23874b)), b.f6836a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (!C8208m.m35237f(objM35233b2)) {
                    obj = objM35233b2;
                }
                C8884d c8884dM38013c2 = (C8884d) obj;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(RenderToImageOptions.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m);
            }
            c6741d.m29950k().put("renderToImageAsync", new C6174f("renderToImageAsync", new C8770b[]{c8770b, c8770b2}, new c()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th3) {
            AbstractC9476a.m40300d();
            throw th3;
        }
    }
}
