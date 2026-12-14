package com.facebook.imagepipeline.nativecode;

import android.graphics.ColorSpace;
import java.io.InputStream;
import java.io.OutputStream;
import p039D2.C0433b;
import p039D2.C0434c;
import p098I1.AbstractC0915b;
import p098I1.AbstractC0924k;
import p135L2.C1306f;
import p135L2.C1307g;
import p207R2.C2141k;
import p303Z2.C3118a;
import p303Z2.C3119b;
import p303Z2.C3122e;
import p303Z2.InterfaceC3120c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class NativeJpegTranscoder implements InterfaceC3120c {

    /* JADX INFO: renamed from: a */
    private boolean f17681a;

    /* JADX INFO: renamed from: b */
    private int f17682b;

    /* JADX INFO: renamed from: c */
    private boolean f17683c;

    public NativeJpegTranscoder(boolean z10, int i10, boolean z11, boolean z12) {
        this.f17681a = z10;
        this.f17682b = i10;
        this.f17683c = z11;
        if (z12) {
            AbstractC4378d.m19460a();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m19455e(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12) {
        AbstractC4378d.m19460a();
        AbstractC0924k.m3497b(Boolean.valueOf(i11 >= 1));
        AbstractC0924k.m3497b(Boolean.valueOf(i11 <= 16));
        AbstractC0924k.m3497b(Boolean.valueOf(i12 >= 0));
        AbstractC0924k.m3497b(Boolean.valueOf(i12 <= 100));
        AbstractC0924k.m3497b(Boolean.valueOf(C3122e.m12175j(i10)));
        AbstractC0924k.m3498c((i11 == 8 && i10 == 0) ? false : true, "no transformation requested");
        nativeTranscodeJpeg((InputStream) AbstractC0924k.m3502g(inputStream), (OutputStream) AbstractC0924k.m3502g(outputStream), i10, i11, i12);
    }

    /* JADX INFO: renamed from: f */
    public static void m19456f(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12) {
        AbstractC4378d.m19460a();
        AbstractC0924k.m3497b(Boolean.valueOf(i11 >= 1));
        AbstractC0924k.m3497b(Boolean.valueOf(i11 <= 16));
        AbstractC0924k.m3497b(Boolean.valueOf(i12 >= 0));
        AbstractC0924k.m3497b(Boolean.valueOf(i12 <= 100));
        AbstractC0924k.m3497b(Boolean.valueOf(C3122e.m12174i(i10)));
        AbstractC0924k.m3498c((i11 == 8 && i10 == 1) ? false : true, "no transformation requested");
        nativeTranscodeJpegWithExifOrientation((InputStream) AbstractC0924k.m3502g(inputStream), (OutputStream) AbstractC0924k.m3502g(outputStream), i10, i11, i12);
    }

    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12);

    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12);

    @Override // p303Z2.InterfaceC3120c
    /* JADX INFO: renamed from: a */
    public String mo12162a() {
        return "NativeJpegTranscoder";
    }

    @Override // p303Z2.InterfaceC3120c
    /* JADX INFO: renamed from: b */
    public boolean mo12163b(C0434c c0434c) {
        return c0434c == C0433b.f1495b;
    }

    @Override // p303Z2.InterfaceC3120c
    /* JADX INFO: renamed from: c */
    public boolean mo12164c(C2141k c2141k, C1307g c1307g, C1306f c1306f) {
        if (c1307g == null) {
            c1307g = C1307g.m4901c();
        }
        return C3122e.m12171f(c1307g, c1306f, c2141k, this.f17681a) < 8;
    }

    @Override // p303Z2.InterfaceC3120c
    /* JADX INFO: renamed from: d */
    public C3119b mo12165d(C2141k c2141k, OutputStream outputStream, C1307g c1307g, C1306f c1306f, C0434c c0434c, Integer num, ColorSpace colorSpace) {
        if (num == null) {
            num = 85;
        }
        if (c1307g == null) {
            c1307g = C1307g.m4901c();
        }
        int iM12156b = C3118a.m12156b(c1307g, c1306f, c2141k, this.f17682b);
        try {
            int iM12171f = C3122e.m12171f(c1307g, c1306f, c2141k, this.f17681a);
            int iM12166a = C3122e.m12166a(iM12156b);
            if (this.f17683c) {
                iM12171f = iM12166a;
            }
            InputStream inputStreamM8193B = c2141k.m8193B();
            if (C3122e.f11148b.contains(Integer.valueOf(c2141k.m8196F1()))) {
                m19456f((InputStream) AbstractC0924k.m3503h(inputStreamM8193B, "Cannot transcode from null input stream!"), outputStream, C3122e.m12169d(c1307g, c2141k), iM12171f, num.intValue());
            } else {
                m19455e((InputStream) AbstractC0924k.m3503h(inputStreamM8193B, "Cannot transcode from null input stream!"), outputStream, C3122e.m12170e(c1307g, c2141k), iM12171f, num.intValue());
            }
            AbstractC0915b.m3481b(inputStreamM8193B);
            return new C3119b(iM12156b != 1 ? 0 : 1);
        } catch (Throwable th) {
            AbstractC0915b.m3481b(null);
            throw th;
        }
    }
}
