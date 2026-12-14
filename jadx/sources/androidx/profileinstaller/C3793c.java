package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.profileinstaller.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3793c {

    /* JADX INFO: renamed from: a */
    private final AssetManager f15030a;

    /* JADX INFO: renamed from: b */
    private final Executor f15031b;

    /* JADX INFO: renamed from: c */
    private final AbstractC3798h.c f15032c;

    /* JADX INFO: renamed from: e */
    private final File f15034e;

    /* JADX INFO: renamed from: f */
    private final String f15035f;

    /* JADX INFO: renamed from: g */
    private final String f15036g;

    /* JADX INFO: renamed from: h */
    private final String f15037h;

    /* JADX INFO: renamed from: j */
    private C3794d[] f15039j;

    /* JADX INFO: renamed from: k */
    private byte[] f15040k;

    /* JADX INFO: renamed from: i */
    private boolean f15038i = false;

    /* JADX INFO: renamed from: d */
    private final byte[] f15033d = m16400d();

    public C3793c(AssetManager assetManager, Executor executor, AbstractC3798h.c cVar, String str, String str2, String str3, File file) {
        this.f15030a = assetManager;
        this.f15031b = executor;
        this.f15032c = cVar;
        this.f15035f = str;
        this.f15036g = str2;
        this.f15037h = str3;
        this.f15034e = file;
    }

    /* JADX INFO: renamed from: b */
    private C3793c m16398b(C3794d[] c3794dArr, byte[] bArr) {
        try {
            InputStream inputStreamM16402g = m16402g(this.f15030a, this.f15037h);
            if (inputStreamM16402g == null) {
                if (inputStreamM16402g != null) {
                    inputStreamM16402g.close();
                }
                return null;
            }
            try {
                this.f15039j = AbstractC3803m.m16472q(inputStreamM16402g, AbstractC3803m.m16470o(inputStreamM16402g, AbstractC3803m.f15068b), bArr, c3794dArr);
                inputStreamM16402g.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamM16402g.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            this.f15032c.mo16383b(9, e10);
        } catch (IOException e11) {
            this.f15032c.mo16383b(7, e11);
        } catch (IllegalStateException e12) {
            this.f15039j = null;
            this.f15032c.mo16383b(8, e12);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m16399c() {
        if (!this.f15038i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m16400d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 34) {
            return null;
        }
        switch (i10) {
            case 29:
            case 30:
                return AbstractC3805o.f15080b;
            case 31:
            case 32:
            case 33:
            case 34:
                return AbstractC3805o.f15079a;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private InputStream m16401f(AssetManager assetManager) {
        try {
            return m16402g(assetManager, this.f15036g);
        } catch (FileNotFoundException e10) {
            this.f15032c.mo16383b(6, e10);
            return null;
        } catch (IOException e11) {
            this.f15032c.mo16383b(7, e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private InputStream m16402g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f15032c.mo16382a(5, null);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private C3794d[] m16403i(InputStream inputStream) {
        try {
            try {
                try {
                    C3794d[] c3794dArrM16478w = AbstractC3803m.m16478w(inputStream, AbstractC3803m.m16470o(inputStream, AbstractC3803m.f15067a), this.f15035f);
                    try {
                        inputStream.close();
                        return c3794dArrM16478w;
                    } catch (IOException e10) {
                        this.f15032c.mo16383b(7, e10);
                        return c3794dArrM16478w;
                    }
                } catch (IllegalStateException e11) {
                    this.f15032c.mo16383b(8, e11);
                    try {
                        inputStream.close();
                    } catch (IOException e12) {
                        this.f15032c.mo16383b(7, e12);
                    }
                    return null;
                }
            } catch (IOException e13) {
                this.f15032c.mo16383b(7, e13);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f15032c.mo16383b(7, e14);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private static boolean m16404j() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 34) {
            return false;
        }
        switch (i10) {
            case 31:
            case 32:
            case 33:
            case 34:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m16405k(final int i10, final Object obj) {
        this.f15031b.execute(new Runnable() { // from class: androidx.profileinstaller.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f15027a.f15032c.mo16383b(i10, obj);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public boolean m16406e() {
        if (this.f15033d == null) {
            m16405k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f15034e.exists()) {
            try {
                this.f15034e.createNewFile();
            } catch (IOException unused) {
                m16405k(4, null);
                return false;
            }
        } else if (!this.f15034e.canWrite()) {
            m16405k(4, null);
            return false;
        }
        this.f15038i = true;
        return true;
    }

    /* JADX INFO: renamed from: h */
    public C3793c m16407h() {
        C3793c c3793cM16398b;
        m16399c();
        if (this.f15033d != null) {
            InputStream inputStreamM16401f = m16401f(this.f15030a);
            if (inputStreamM16401f != null) {
                this.f15039j = m16403i(inputStreamM16401f);
            }
            C3794d[] c3794dArr = this.f15039j;
            if (c3794dArr != null && m16404j() && (c3793cM16398b = m16398b(c3794dArr, this.f15033d)) != null) {
                return c3793cM16398b;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C3793c m16408l() {
        C3794d[] c3794dArr = this.f15039j;
        byte[] bArr = this.f15033d;
        if (c3794dArr != null && bArr != null) {
            m16399c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    AbstractC3803m.m16445E(byteArrayOutputStream, bArr);
                    if (!AbstractC3803m.m16442B(byteArrayOutputStream, bArr, c3794dArr)) {
                        this.f15032c.mo16383b(5, null);
                        this.f15039j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f15040k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f15039j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                this.f15032c.mo16383b(7, e10);
            } catch (IllegalStateException e11) {
                this.f15032c.mo16383b(8, e11);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public boolean m16409m() {
        byte[] bArr = this.f15040k;
        if (bArr == null) {
            return false;
        }
        m16399c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f15034e);
                    try {
                        AbstractC3795e.m16421l(byteArrayInputStream, fileOutputStream);
                        m16405k(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        this.f15040k = null;
                        this.f15039j = null;
                        return true;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                this.f15040k = null;
                this.f15039j = null;
                throw th5;
            }
        } catch (FileNotFoundException e10) {
            m16405k(6, e10);
            this.f15040k = null;
            this.f15039j = null;
            return false;
        } catch (IOException e11) {
            m16405k(7, e11);
            this.f15040k = null;
            this.f15039j = null;
            return false;
        }
    }
}
