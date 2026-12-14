package p183P2;

import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.http2.Http2;
import p098I1.AbstractC0915b;
import p098I1.AbstractC0924k;
import p098I1.AbstractC0929p;
import p134L1.C1295g;
import p134L1.InterfaceC1289a;
import p194Q1.AbstractC2062d;
import p207R2.C2141k;

/* JADX INFO: renamed from: P2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1905f {

    /* JADX INFO: renamed from: g */
    private boolean f6812g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC1289a f6813h;

    /* JADX INFO: renamed from: c */
    private int f6808c = 0;

    /* JADX INFO: renamed from: b */
    private int f6807b = 0;

    /* JADX INFO: renamed from: d */
    private int f6809d = 0;

    /* JADX INFO: renamed from: f */
    private int f6811f = 0;

    /* JADX INFO: renamed from: e */
    private int f6810e = 0;

    /* JADX INFO: renamed from: a */
    private int f6806a = 0;

    public C1905f(InterfaceC1289a interfaceC1289a) {
        this.f6813h = (InterfaceC1289a) AbstractC0924k.m3502g(interfaceC1289a);
    }

    /* JADX INFO: renamed from: a */
    private boolean m7375a(InputStream inputStream) throws Throwable {
        int i10;
        int i11 = this.f6810e;
        while (this.f6806a != 6 && (i10 = inputStream.read()) != -1) {
            try {
                int i12 = this.f6808c;
                this.f6808c = i12 + 1;
                if (this.f6812g) {
                    this.f6806a = 6;
                    this.f6812g = false;
                    return false;
                }
                int i13 = this.f6806a;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 != 3) {
                                if (i13 == 4) {
                                    this.f6806a = 5;
                                } else if (i13 != 5) {
                                    AbstractC0924k.m3504i(false);
                                } else {
                                    int i14 = ((this.f6807b << 8) + i10) - 2;
                                    AbstractC2062d.m7928a(inputStream, i14);
                                    this.f6808c += i14;
                                    this.f6806a = 2;
                                }
                            } else if (i10 == 255) {
                                this.f6806a = 3;
                            } else if (i10 == 0) {
                                this.f6806a = 2;
                            } else if (i10 == 217) {
                                this.f6812g = true;
                                m7377f(i12 - 1);
                                this.f6806a = 2;
                            } else {
                                if (i10 == 218) {
                                    m7377f(i12 - 1);
                                }
                                if (m7376b(i10)) {
                                    this.f6806a = 4;
                                } else {
                                    this.f6806a = 2;
                                }
                            }
                        } else if (i10 == 255) {
                            this.f6806a = 3;
                        }
                    } else if (i10 == 216) {
                        this.f6806a = 2;
                    } else {
                        this.f6806a = 6;
                    }
                } else if (i10 == 255) {
                    this.f6806a = 1;
                } else {
                    this.f6806a = 6;
                }
                this.f6807b = i10;
            } catch (IOException e10) {
                AbstractC0929p.m3514a(e10);
            }
        }
        return (this.f6806a == 6 || this.f6810e == i11) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m7376b(int i10) {
        if (i10 == 1) {
            return false;
        }
        return ((i10 >= 208 && i10 <= 215) || i10 == 217 || i10 == 216) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    private void m7377f(int i10) {
        int i11 = this.f6809d;
        if (i11 > 0) {
            this.f6811f = i10;
        }
        this.f6809d = i11 + 1;
        this.f6810e = i11;
    }

    /* JADX INFO: renamed from: c */
    public int m7378c() {
        return this.f6811f;
    }

    /* JADX INFO: renamed from: d */
    public int m7379d() {
        return this.f6810e;
    }

    /* JADX INFO: renamed from: e */
    public boolean m7380e() {
        return this.f6812g;
    }

    /* JADX INFO: renamed from: g */
    public boolean m7381g(C2141k c2141k) {
        if (this.f6806a == 6 || c2141k.m8217x0() <= this.f6808c) {
            return false;
        }
        C1295g c1295g = new C1295g(c2141k.m8195F(), (byte[]) this.f6813h.get(Http2.INITIAL_MAX_FRAME_SIZE), this.f6813h);
        try {
            AbstractC2062d.m7928a(c1295g, this.f6808c);
            return m7375a(c1295g);
        } catch (IOException e10) {
            AbstractC0929p.m3514a(e10);
            return false;
        } finally {
            AbstractC0915b.m3481b(c1295g);
        }
    }
}
