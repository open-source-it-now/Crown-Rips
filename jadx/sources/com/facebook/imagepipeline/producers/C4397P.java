package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import p098I1.AbstractC0924k;
import p098I1.C0920g;
import p111J2.C1034f;
import p146M1.AbstractC1460a;
import p194Q1.AbstractC2064f;
import p207R2.C2145o;
import p207R2.InterfaceC2136f;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4397P implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final Executor f17786a;

    /* JADX INFO: renamed from: b */
    private final ContentResolver f17787b;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.P$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC4426j0 {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ InterfaceC4414d0 f17788f;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ InterfaceC4410b0 f17789i;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C2807b f17790n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC4433n interfaceC4433n, InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, String str, InterfaceC4414d0 interfaceC4414d1, InterfaceC4410b0 interfaceC4410b1, C2807b c2807b) {
            super(interfaceC4433n, interfaceC4414d0, interfaceC4410b0, str);
            this.f17788f = interfaceC4414d1;
            this.f17789i = interfaceC4410b1;
            this.f17790n = c2807b;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4426j0, p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: e */
        protected void mo3101e(Exception exc) {
            super.mo3101e(exc);
            this.f17788f.mo9221c(this.f17789i, "VideoThumbnailProducer", false);
            this.f17789i.mo19656o(ImagesContract.LOCAL, "video");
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
        public AbstractC1460a mo3099c() throws Throwable {
            String strM19554i;
            try {
                strM19554i = C4397P.this.m19554i(this.f17790n);
            } catch (IllegalArgumentException unused) {
                strM19554i = null;
            }
            Bitmap bitmapCreateVideoThumbnail = strM19554i != null ? ThumbnailUtils.createVideoThumbnail(strM19554i, C4397P.m19552g(this.f17790n)) : null;
            if (bitmapCreateVideoThumbnail == null) {
                bitmapCreateVideoThumbnail = C4397P.m19553h(C4397P.this.f17787b, this.f17790n.m10936v());
            }
            if (bitmapCreateVideoThumbnail == null) {
                return null;
            }
            InterfaceC2136f interfaceC2136fM8180U0 = InterfaceC2136f.m8180U0(bitmapCreateVideoThumbnail, C1034f.m4002b(), C2145o.f7309d, 0);
            this.f17789i.mo8164F("image_format", "thumbnail");
            interfaceC2136fM8180U0.mo8167p(this.f17789i.getExtras());
            return AbstractC1460a.m5382C0(interfaceC2136fM8180U0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4426j0, p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo3102f(AbstractC1460a abstractC1460a) {
            super.mo3102f(abstractC1460a);
            this.f17788f.mo9221c(this.f17789i, "VideoThumbnailProducer", abstractC1460a != null);
            this.f17789i.mo19656o(ImagesContract.LOCAL, "video");
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.P$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC4417f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4426j0 f17792a;

        b(AbstractC4426j0 abstractC4426j0) {
            this.f17792a = abstractC4426j0;
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
        /* JADX INFO: renamed from: a */
        public void mo3534a() {
            this.f17792a.m3097a();
        }
    }

    public C4397P(Executor executor, ContentResolver contentResolver) {
        this.f17786a = executor;
        this.f17787b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static int m19552g(C2807b c2807b) {
        return (c2807b.m10928n() > 96 || c2807b.m10927m() > 96) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static Bitmap m19553h(ContentResolver contentResolver, Uri uri) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
            AbstractC0924k.m3502g(parcelFileDescriptorOpenFileDescriptor);
            mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(-1L);
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
                return frameAtTime;
            } catch (FileNotFoundException unused2) {
                if (mediaMetadataRetriever != null) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                if (mediaMetadataRetriever2 != null) {
                    try {
                        mediaMetadataRetriever2.release();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused5) {
            mediaMetadataRetriever = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public String m19554i(C2807b c2807b) {
        return AbstractC2064f.m7936e(this.f17787b, c2807b.m10936v());
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
        C2807b c2807bMo19653h = interfaceC4410b0.mo19653h();
        interfaceC4410b0.mo19656o(ImagesContract.LOCAL, "video");
        a aVar = new a(interfaceC4433n, interfaceC4414d0Mo19658x0, interfaceC4410b0, "VideoThumbnailProducer", interfaceC4414d0Mo19658x0, interfaceC4410b0, c2807bMo19653h);
        interfaceC4410b0.mo19654i(new b(aVar));
        this.f17786a.execute(aVar);
    }
}
