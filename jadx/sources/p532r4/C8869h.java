package p532r4;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.C4322M;
import com.facebook.C5106z;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;
import p366e3.C6125V;
import p545s4.AbstractC8962e;
import p545s4.AbstractC8965h;
import p545s4.C8961d;
import p545s4.C8964g;
import p545s4.C8966i;
import p545s4.C8967j;
import p545s4.C8968k;
import p545s4.C8969l;
import p545s4.C8970m;
import p545s4.C8971n;

/* JADX INFO: renamed from: r4.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8869h {

    /* JADX INFO: renamed from: a */
    public static final C8869h f33200a = new C8869h();

    /* JADX INFO: renamed from: b */
    private static final c f33201b = new d();

    /* JADX INFO: renamed from: c */
    private static final c f33202c = new c();

    /* JADX INFO: renamed from: d */
    private static final c f33203d = new a();

    /* JADX INFO: renamed from: e */
    private static final c f33204e = new b();

    /* JADX INFO: renamed from: r4.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends c {
        @Override // p532r4.C8869h.c
        /* JADX INFO: renamed from: b */
        public void mo37931b(C8964g linkContent) {
            Intrinsics.checkNotNullParameter(linkContent, "linkContent");
            if (!C6124U.m26091e0(linkContent.m38382h())) {
                throw new C5106z("Cannot share link content with quote using the share api");
            }
        }

        @Override // p532r4.C8869h.c
        /* JADX INFO: renamed from: d */
        public void mo37932d(C8966i mediaContent) {
            Intrinsics.checkNotNullParameter(mediaContent, "mediaContent");
            throw new C5106z("Cannot share ShareMediaContent using the share api");
        }

        @Override // p532r4.C8869h.c
        /* JADX INFO: renamed from: e */
        public void mo37933e(C8967j photo) {
            Intrinsics.checkNotNullParameter(photo, "photo");
            C8869h.f33200a.m37926v(photo, this);
        }

        @Override // p532r4.C8869h.c
        /* JADX INFO: renamed from: i */
        public void mo37934i(C8971n videoContent) {
            Intrinsics.checkNotNullParameter(videoContent, "videoContent");
            if (!C6124U.m26091e0(videoContent.m38358d())) {
                throw new C5106z("Cannot share video content with place IDs using the share api");
            }
            if (!C6124U.m26093f0(videoContent.m38357c())) {
                throw new C5106z("Cannot share video content with people IDs using the share api");
            }
            if (!C6124U.m26091e0(videoContent.m38359e())) {
                throw new C5106z("Cannot share video content with referrer URL using the share api");
            }
        }
    }

    /* JADX INFO: renamed from: r4.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends c {
        @Override // p532r4.C8869h.c
        /* JADX INFO: renamed from: g */
        public void mo37935g(C8969l c8969l) {
            C8869h.f33200a.m37929y(c8969l, this);
        }
    }

    /* JADX INFO: renamed from: r4.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {
        /* JADX INFO: renamed from: a */
        public void m37936a(C8961d cameraEffectContent) {
            Intrinsics.checkNotNullParameter(cameraEffectContent, "cameraEffectContent");
            C8869h.f33200a.m37916l(cameraEffectContent);
        }

        /* JADX INFO: renamed from: b */
        public void mo37931b(C8964g linkContent) {
            Intrinsics.checkNotNullParameter(linkContent, "linkContent");
            C8869h.f33200a.m37921q(linkContent, this);
        }

        /* JADX INFO: renamed from: c */
        public void m37937c(AbstractC8965h medium) {
            Intrinsics.checkNotNullParameter(medium, "medium");
            C8869h.m37923s(medium, this);
        }

        /* JADX INFO: renamed from: d */
        public void mo37932d(C8966i mediaContent) {
            Intrinsics.checkNotNullParameter(mediaContent, "mediaContent");
            C8869h.f33200a.m37922r(mediaContent, this);
        }

        /* JADX INFO: renamed from: e */
        public void mo37933e(C8967j photo) {
            Intrinsics.checkNotNullParameter(photo, "photo");
            C8869h.f33200a.m37927w(photo, this);
        }

        /* JADX INFO: renamed from: f */
        public void m37938f(C8968k photoContent) {
            Intrinsics.checkNotNullParameter(photoContent, "photoContent");
            C8869h.f33200a.m37925u(photoContent, this);
        }

        /* JADX INFO: renamed from: g */
        public void mo37935g(C8969l c8969l) {
            C8869h.f33200a.m37929y(c8969l, this);
        }

        /* JADX INFO: renamed from: h */
        public void m37939h(C8970m c8970m) {
            C8869h.f33200a.m37930z(c8970m, this);
        }

        /* JADX INFO: renamed from: i */
        public void mo37934i(C8971n videoContent) {
            Intrinsics.checkNotNullParameter(videoContent, "videoContent");
            C8869h.f33200a.m37904A(videoContent, this);
        }
    }

    /* JADX INFO: renamed from: r4.h$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d extends c {
        @Override // p532r4.C8869h.c
        /* JADX INFO: renamed from: d */
        public void mo37932d(C8966i mediaContent) {
            Intrinsics.checkNotNullParameter(mediaContent, "mediaContent");
            throw new C5106z("Cannot share ShareMediaContent via web sharing dialogs");
        }

        @Override // p532r4.C8869h.c
        /* JADX INFO: renamed from: e */
        public void mo37933e(C8967j photo) {
            Intrinsics.checkNotNullParameter(photo, "photo");
            C8869h.f33200a.m37928x(photo, this);
        }

        @Override // p532r4.C8869h.c
        /* JADX INFO: renamed from: i */
        public void mo37934i(C8971n videoContent) {
            Intrinsics.checkNotNullParameter(videoContent, "videoContent");
            throw new C5106z("Cannot share ShareVideoContent via web sharing dialogs");
        }
    }

    private C8869h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final void m37904A(C8971n c8971n, c cVar) {
        cVar.m37939h(c8971n.m38444k());
        C8967j c8967jM38443j = c8971n.m38443j();
        if (c8967jM38443j != null) {
            cVar.mo37933e(c8967jM38443j);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m37915k(AbstractC8962e abstractC8962e, c cVar) {
        if (abstractC8962e == null) {
            throw new C5106z("Must provide non-null content to share");
        }
        if (abstractC8962e instanceof C8964g) {
            cVar.mo37931b((C8964g) abstractC8962e);
            return;
        }
        if (abstractC8962e instanceof C8968k) {
            cVar.m37938f((C8968k) abstractC8962e);
            return;
        }
        if (abstractC8962e instanceof C8971n) {
            cVar.mo37934i((C8971n) abstractC8962e);
            return;
        }
        if (abstractC8962e instanceof C8966i) {
            cVar.mo37932d((C8966i) abstractC8962e);
        } else if (abstractC8962e instanceof C8961d) {
            cVar.m37936a((C8961d) abstractC8962e);
        } else if (abstractC8962e instanceof C8969l) {
            cVar.mo37935g((C8969l) abstractC8962e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m37916l(C8961d c8961d) {
        if (C6124U.m26091e0(c8961d.m38350i())) {
            throw new C5106z("Must specify a non-empty effectId");
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m37917m(AbstractC8962e abstractC8962e) {
        f33200a.m37915k(abstractC8962e, f33202c);
    }

    /* JADX INFO: renamed from: n */
    public static final void m37918n(AbstractC8962e abstractC8962e) {
        f33200a.m37915k(abstractC8962e, f33202c);
    }

    /* JADX INFO: renamed from: o */
    public static final void m37919o(AbstractC8962e abstractC8962e) {
        f33200a.m37915k(abstractC8962e, f33204e);
    }

    /* JADX INFO: renamed from: p */
    public static final void m37920p(AbstractC8962e abstractC8962e) {
        f33200a.m37915k(abstractC8962e, f33201b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m37921q(C8964g c8964g, c cVar) {
        Uri uriM38355a = c8964g.m38355a();
        if (uriM38355a != null && !C6124U.m26095g0(uriM38355a)) {
            throw new C5106z("Content Url must be an http:// or https:// url");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m37922r(C8966i c8966i, c cVar) {
        List listM38395h = c8966i.m38395h();
        if (listM38395h == null || listM38395h.isEmpty()) {
            throw new C5106z("Must specify at least one medium in ShareMediaContent.");
        }
        if (listM38395h.size() <= 6) {
            Iterator it = listM38395h.iterator();
            while (it.hasNext()) {
                cVar.m37937c((AbstractC8965h) it.next());
            }
        } else {
            C8014J c8014j = C8014J.f30729a;
            String str = String.format(Locale.ROOT, "Cannot add more than %d media.", Arrays.copyOf(new Object[]{6}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
            throw new C5106z(str);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m37923s(AbstractC8965h medium, c validator) {
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(validator, "validator");
        if (medium instanceof C8967j) {
            validator.mo37933e((C8967j) medium);
        } else {
            if (medium instanceof C8970m) {
                validator.m37939h((C8970m) medium);
                return;
            }
            C8014J c8014j = C8014J.f30729a;
            String str = String.format(Locale.ROOT, "Invalid media type: %s", Arrays.copyOf(new Object[]{medium.getClass().getSimpleName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
            throw new C5106z(str);
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m37924t(C8967j c8967j) {
        if (c8967j == null) {
            throw new C5106z("Cannot share a null SharePhoto");
        }
        Bitmap bitmapM38398c = c8967j.m38398c();
        Uri uriM38400e = c8967j.m38400e();
        if (bitmapM38398c == null && uriM38400e == null) {
            throw new C5106z("SharePhoto does not have a Bitmap or ImageUrl specified");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final void m37925u(C8968k c8968k, c cVar) {
        List listM38417h = c8968k.m38417h();
        if (listM38417h == null || listM38417h.isEmpty()) {
            throw new C5106z("Must specify at least one Photo in SharePhotoContent.");
        }
        if (listM38417h.size() <= 6) {
            Iterator it = listM38417h.iterator();
            while (it.hasNext()) {
                cVar.mo37933e((C8967j) it.next());
            }
        } else {
            C8014J c8014j = C8014J.f30729a;
            String str = String.format(Locale.ROOT, "Cannot add more than %d photos.", Arrays.copyOf(new Object[]{6}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
            throw new C5106z(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final void m37926v(C8967j c8967j, c cVar) {
        m37924t(c8967j);
        Bitmap bitmapM38398c = c8967j.m38398c();
        Uri uriM38400e = c8967j.m38400e();
        if (bitmapM38398c == null && C6124U.m26095g0(uriM38400e)) {
            throw new C5106z("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m37927w(C8967j c8967j, c cVar) {
        m37926v(c8967j, cVar);
        if (c8967j.m38398c() == null && C6124U.m26095g0(c8967j.m38400e())) {
            return;
        }
        C6125V.m26140d(C4322M.m19014m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m37928x(C8967j c8967j, c cVar) {
        m37924t(c8967j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final void m37929y(C8969l c8969l, c cVar) {
        if (c8969l == null || (c8969l.m38428i() == null && c8969l.m38430k() == null)) {
            throw new C5106z("Must pass the Facebook app a background asset, a sticker asset, or both");
        }
        if (c8969l.m38428i() != null) {
            cVar.m37937c(c8969l.m38428i());
        }
        if (c8969l.m38430k() != null) {
            cVar.mo37933e(c8969l.m38430k());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m37930z(C8970m c8970m, c cVar) {
        if (c8970m == null) {
            throw new C5106z("Cannot share a null ShareVideo");
        }
        Uri uriM38433c = c8970m.m38433c();
        if (uriM38433c == null) {
            throw new C5106z("ShareVideo does not have a LocalUrl specified");
        }
        if (!C6124U.m26081Z(uriM38433c) && !C6124U.m26087c0(uriM38433c)) {
            throw new C5106z("ShareVideo must reference a video that is on the device");
        }
    }
}
