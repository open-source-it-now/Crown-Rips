package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.CancellationSignal;
import android.util.Size;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import p098I1.C0920g;
import p111J2.C1034f;
import p122K1.C1179a;
import p146M1.AbstractC1460a;
import p194Q1.AbstractC2064f;
import p207R2.C2145o;
import p207R2.InterfaceC2136f;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4396O implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final Executor f17777a;

    /* JADX INFO: renamed from: b */
    private final ContentResolver f17778b;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.O$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC4426j0 {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ InterfaceC4414d0 f17779f;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ InterfaceC4410b0 f17780i;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C2807b f17781n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ CancellationSignal f17782o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC4433n interfaceC4433n, InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, String str, InterfaceC4414d0 interfaceC4414d1, InterfaceC4410b0 interfaceC4410b1, C2807b c2807b, CancellationSignal cancellationSignal) {
            super(interfaceC4433n, interfaceC4414d0, interfaceC4410b0, str);
            this.f17779f = interfaceC4414d1;
            this.f17780i = interfaceC4410b1;
            this.f17781n = c2807b;
            this.f17782o = cancellationSignal;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4426j0, p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: d */
        protected void mo3100d() {
            super.mo3100d();
            this.f17782o.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4426j0, p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: e */
        protected void mo3101e(Exception exc) {
            super.mo3101e(exc);
            this.f17779f.mo9221c(this.f17780i, "LocalThumbnailBitmapSdk29Producer", false);
            this.f17780i.mo19656o(ImagesContract.LOCAL, "thumbnail_bitmap");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo3098b(AbstractC1460a abstractC1460a) {
            AbstractC1460a.m5390v(abstractC1460a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4426j0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map mo19534i(AbstractC1460a abstractC1460a) {
            return C0920g.m3486of("createdThumbnail", String.valueOf(abstractC1460a != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public AbstractC1460a mo3099c() throws IOException {
            String strM19543e;
            Bitmap bitmapLoadThumbnail;
            Size size = new Size(this.f17781n.m10928n(), this.f17781n.m10927m());
            try {
                strM19543e = C4396O.this.m19543e(this.f17781n);
            } catch (IllegalArgumentException unused) {
                strM19543e = null;
            }
            if (strM19543e != null) {
                bitmapLoadThumbnail = C1179a.m4409c(C1179a.m4408b(strM19543e)) ? ThumbnailUtils.createVideoThumbnail(new File(strM19543e), size, this.f17782o) : ThumbnailUtils.createImageThumbnail(new File(strM19543e), size, this.f17782o);
            } else {
                bitmapLoadThumbnail = null;
            }
            if (bitmapLoadThumbnail == null) {
                bitmapLoadThumbnail = C4396O.this.f17778b.loadThumbnail(this.f17781n.m10936v(), size, this.f17782o);
            }
            if (bitmapLoadThumbnail == null) {
                return null;
            }
            InterfaceC2136f interfaceC2136fM8180U0 = InterfaceC2136f.m8180U0(bitmapLoadThumbnail, C1034f.m4002b(), C2145o.f7309d, 0);
            this.f17780i.mo8164F("image_format", "thumbnail");
            interfaceC2136fM8180U0.mo8167p(this.f17780i.getExtras());
            return AbstractC1460a.m5382C0(interfaceC2136fM8180U0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4426j0, p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo3102f(AbstractC1460a abstractC1460a) {
            super.mo3102f(abstractC1460a);
            this.f17779f.mo9221c(this.f17780i, "LocalThumbnailBitmapSdk29Producer", abstractC1460a != null);
            this.f17780i.mo19656o(ImagesContract.LOCAL, "thumbnail_bitmap");
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.O$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC4417f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4426j0 f17784a;

        b(AbstractC4426j0 abstractC4426j0) {
            this.f17784a = abstractC4426j0;
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
        /* JADX INFO: renamed from: a */
        public void mo3534a() {
            this.f17784a.m3097a();
        }
    }

    public C4396O(Executor executor, ContentResolver contentResolver) {
        this.f17777a = executor;
        this.f17778b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public String m19543e(C2807b c2807b) {
        return AbstractC2064f.m7936e(this.f17778b, c2807b.m10936v());
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
        C2807b c2807bMo19653h = interfaceC4410b0.mo19653h();
        interfaceC4410b0.mo19656o(ImagesContract.LOCAL, "thumbnail_bitmap");
        a aVar = new a(interfaceC4433n, interfaceC4414d0Mo19658x0, interfaceC4410b0, "LocalThumbnailBitmapSdk29Producer", interfaceC4414d0Mo19658x0, interfaceC4410b0, c2807bMo19653h, new CancellationSignal());
        interfaceC4410b0.mo19654i(new b(aVar));
        this.f17777a.execute(aVar);
    }
}
