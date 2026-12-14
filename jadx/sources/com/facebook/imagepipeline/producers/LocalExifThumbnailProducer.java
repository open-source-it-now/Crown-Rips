package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import p039D2.C0433b;
import p098I1.AbstractC0924k;
import p098I1.C0920g;
import p110J1.AbstractC1026a;
import p134L1.C1298j;
import p134L1.InterfaceC1296h;
import p134L1.InterfaceC1297i;
import p135L2.C1306f;
import p146M1.AbstractC1460a;
import p194Q1.AbstractC2064f;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class LocalExifThumbnailProducer implements InterfaceC4442r0 {

    /* JADX INFO: renamed from: a */
    private final Executor f17766a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1297i f17767b;

    /* JADX INFO: renamed from: c */
    private final ContentResolver f17768c;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class Api24Utils {
        /* JADX INFO: renamed from: a */
        ExifInterface m19533a(FileDescriptor fileDescriptor) {
            return new ExifInterface(fileDescriptor);
        }

        private Api24Utils() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.LocalExifThumbnailProducer$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4392a extends AbstractC4426j0 {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C2807b f17770f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4392a(InterfaceC4433n interfaceC4433n, InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, String str, C2807b c2807b) {
            super(interfaceC4433n, interfaceC4414d0, interfaceC4410b0, str);
            this.f17770f = c2807b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo3098b(C2141k c2141k) {
            C2141k.m8189h(c2141k);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4426j0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map mo19534i(C2141k c2141k) {
            return C0920g.m3486of("createdThumbnail", Boolean.toString(c2141k != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public C2141k mo3099c() {
            ExifInterface exifInterfaceM19532g = LocalExifThumbnailProducer.this.m19532g(this.f17770f.m10936v());
            if (exifInterfaceM19532g == null || !exifInterfaceM19532g.hasThumbnail()) {
                return null;
            }
            return LocalExifThumbnailProducer.this.m19529e(LocalExifThumbnailProducer.this.f17767b.mo4860b((byte[]) AbstractC0924k.m3502g(exifInterfaceM19532g.getThumbnail())), exifInterfaceM19532g);
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.LocalExifThumbnailProducer$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4393b extends AbstractC4417f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4426j0 f17772a;

        C4393b(AbstractC4426j0 abstractC4426j0) {
            this.f17772a = abstractC4426j0;
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
        /* JADX INFO: renamed from: a */
        public void mo3534a() {
            this.f17772a.m3097a();
        }
    }

    public LocalExifThumbnailProducer(Executor executor, InterfaceC1297i interfaceC1297i, ContentResolver contentResolver) {
        this.f17766a = executor;
        this.f17767b = interfaceC1297i;
        this.f17768c = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public C2141k m19529e(InterfaceC1296h interfaceC1296h, ExifInterface exifInterface) {
        Pair<Integer, Integer> pairDecodeDimensions = BitmapUtil.decodeDimensions(new C1298j(interfaceC1296h));
        int iM19530h = m19530h(exifInterface);
        int iIntValue = pairDecodeDimensions != null ? ((Integer) pairDecodeDimensions.first).intValue() : -1;
        int iIntValue2 = pairDecodeDimensions != null ? ((Integer) pairDecodeDimensions.second).intValue() : -1;
        AbstractC1460a abstractC1460aM5382C0 = AbstractC1460a.m5382C0(interfaceC1296h);
        try {
            C2141k c2141k = new C2141k(abstractC1460aM5382C0);
            AbstractC1460a.m5390v(abstractC1460aM5382C0);
            c2141k.m8200N1(C0433b.f1495b);
            c2141k.m8201O1(iM19530h);
            c2141k.m8204R1(iIntValue);
            c2141k.m8199M1(iIntValue2);
            return c2141k;
        } catch (Throwable th) {
            AbstractC1460a.m5390v(abstractC1460aM5382C0);
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    private int m19530h(ExifInterface exifInterface) {
        return JfifUtil.getAutoRotateAngleFromOrientation(Integer.parseInt((String) AbstractC0924k.m3502g(exifInterface.getAttribute("Orientation"))));
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
        C2807b c2807bMo19653h = interfaceC4410b0.mo19653h();
        interfaceC4410b0.mo19656o(ImagesContract.LOCAL, "exif");
        C4392a c4392a = new C4392a(interfaceC4433n, interfaceC4414d0Mo19658x0, interfaceC4410b0, "LocalExifThumbnailProducer", c2807bMo19653h);
        interfaceC4410b0.mo19654i(new C4393b(c4392a));
        this.f17766a.execute(c4392a);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4442r0
    /* JADX INFO: renamed from: b */
    public boolean mo19522b(C1306f c1306f) {
        return C4444s0.m19765b(UserVerificationMethods.USER_VERIFY_NONE, UserVerificationMethods.USER_VERIFY_NONE, c1306f);
    }

    /* JADX INFO: renamed from: f */
    boolean m19531f(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.canRead();
    }

    /* JADX INFO: renamed from: g */
    ExifInterface m19532g(Uri uri) {
        String strM7936e = AbstractC2064f.m7936e(this.f17768c, uri);
        if (strM7936e == null) {
            return null;
        }
        try {
            if (m19531f(strM7936e)) {
                return new ExifInterface(strM7936e);
            }
            AssetFileDescriptor assetFileDescriptorM7932a = AbstractC2064f.m7932a(this.f17768c, uri);
            if (assetFileDescriptorM7932a != null) {
                ExifInterface exifInterfaceM19533a = new Api24Utils().m19533a(assetFileDescriptorM7932a.getFileDescriptor());
                assetFileDescriptorM7932a.close();
                return exifInterfaceM19533a;
            }
            return null;
        } catch (IOException unused) {
        } catch (StackOverflowError unused2) {
            AbstractC1026a.m3955f(LocalExifThumbnailProducer.class, "StackOverflowError in ExifInterface constructor");
        }
    }
}
