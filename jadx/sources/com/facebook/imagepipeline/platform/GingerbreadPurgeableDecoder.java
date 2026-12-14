package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.MemoryFile;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import p098I1.AbstractC0914a;
import p098I1.AbstractC0915b;
import p098I1.AbstractC0924k;
import p098I1.AbstractC0929p;
import p134L1.C1298j;
import p134L1.InterfaceC1296h;
import p146M1.AbstractC1460a;
import p170O1.C1780a;
import p206R1.AbstractC2130c;
import p206R1.InterfaceC2129b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class GingerbreadPurgeableDecoder extends DalvikPurgeableDecoder {

    /* JADX INFO: renamed from: d */
    private static Method f17691d;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2129b f17692c = AbstractC2130c.m8161i();

    /* JADX INFO: renamed from: h */
    private static MemoryFile m19462h(AbstractC1460a abstractC1460a, int i10, byte[] bArr) throws Throwable {
        OutputStream outputStream;
        C1780a c1780a;
        C1298j c1298j = null;
        OutputStream outputStream2 = null;
        MemoryFile memoryFile = new MemoryFile(null, (bArr == null ? 0 : bArr.length) + i10);
        memoryFile.allowPurging(false);
        try {
            C1298j c1298j2 = new C1298j((InterfaceC1296h) abstractC1460a.m5392B());
            try {
                c1780a = new C1780a(c1298j2, i10);
                try {
                    outputStream2 = memoryFile.getOutputStream();
                    AbstractC0914a.m3478a(c1780a, outputStream2);
                    if (bArr != null) {
                        memoryFile.writeBytes(bArr, 0, i10, bArr.length);
                    }
                    AbstractC1460a.m5390v(abstractC1460a);
                    AbstractC0915b.m3481b(c1298j2);
                    AbstractC0915b.m3481b(c1780a);
                    AbstractC0915b.m3480a(outputStream2, true);
                    return memoryFile;
                } catch (Throwable th) {
                    th = th;
                    outputStream = outputStream2;
                    c1298j = c1298j2;
                    AbstractC1460a.m5390v(abstractC1460a);
                    AbstractC0915b.m3481b(c1298j);
                    AbstractC0915b.m3481b(c1780a);
                    AbstractC0915b.m3480a(outputStream, true);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
                c1780a = null;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            c1780a = null;
        }
    }

    /* JADX INFO: renamed from: i */
    private Bitmap m19463i(AbstractC1460a abstractC1460a, int i10, byte[] bArr, BitmapFactory.Options options) throws Throwable {
        MemoryFile memoryFile = null;
        try {
            try {
                MemoryFile memoryFileM19462h = m19462h(abstractC1460a, i10, bArr);
                try {
                    FileDescriptor fileDescriptorM19465k = m19465k(memoryFileM19462h);
                    InterfaceC2129b interfaceC2129b = this.f17692c;
                    if (interfaceC2129b == null) {
                        throw new IllegalStateException("WebpBitmapFactory is null");
                    }
                    Bitmap bitmap = (Bitmap) AbstractC0924k.m3503h(interfaceC2129b.mo8152b(fileDescriptorM19465k, null, options), "BitmapFactory returned null");
                    if (memoryFileM19462h != null) {
                        memoryFileM19462h.close();
                    }
                    return bitmap;
                } catch (IOException e10) {
                    e = e10;
                    memoryFile = memoryFileM19462h;
                    throw AbstractC0929p.m3514a(e);
                } catch (Throwable th) {
                    th = th;
                    memoryFile = memoryFileM19462h;
                    if (memoryFile != null) {
                        memoryFile.close();
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: j */
    private synchronized Method m19464j() {
        if (f17691d == null) {
            try {
                f17691d = MemoryFile.class.getDeclaredMethod("getFileDescriptor", null);
            } catch (Exception e10) {
                throw AbstractC0929p.m3514a(e10);
            }
        }
        return f17691d;
    }

    /* JADX INFO: renamed from: k */
    private FileDescriptor m19465k(MemoryFile memoryFile) {
        try {
            return (FileDescriptor) AbstractC0924k.m3502g(m19464j().invoke(memoryFile, null));
        } catch (Exception e10) {
            throw AbstractC0929p.m3514a(e10);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    /* JADX INFO: renamed from: c */
    protected Bitmap mo19450c(AbstractC1460a abstractC1460a, BitmapFactory.Options options) {
        return m19463i(abstractC1460a, ((InterfaceC1296h) abstractC1460a.m5392B()).size(), null, options);
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    /* JADX INFO: renamed from: d */
    protected Bitmap mo19451d(AbstractC1460a abstractC1460a, int i10, BitmapFactory.Options options) {
        return m19463i(abstractC1460a, i10, DalvikPurgeableDecoder.m19448e(abstractC1460a, i10) ? null : DalvikPurgeableDecoder.f17679b, options);
    }
}
