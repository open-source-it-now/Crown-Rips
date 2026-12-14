package p123K2;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p002A1.InterfaceC0002a;
import p014B1.InterfaceC0123d;
import p014B1.InterfaceC0129j;
import p026C1.InterfaceC0281k;
import p110J1.AbstractC1026a;
import p134L1.C1300l;
import p134L1.InterfaceC1296h;
import p134L1.InterfaceC1297i;
import p146M1.AbstractC1460a;
import p193Q0.C2056f;
import p207R2.C2141k;
import p219S2.C2302a;
import p291Y2.C2918b;

/* JADX INFO: renamed from: K2.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1194j {

    /* JADX INFO: renamed from: h */
    public static final a f3850h = new a(null);

    /* JADX INFO: renamed from: i */
    private static final Class f3851i = C1194j.class;

    /* JADX INFO: renamed from: a */
    private final InterfaceC0281k f3852a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1297i f3853b;

    /* JADX INFO: renamed from: c */
    private final C1300l f3854c;

    /* JADX INFO: renamed from: d */
    private final Executor f3855d;

    /* JADX INFO: renamed from: e */
    private final Executor f3856e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1204t f3857f;

    /* JADX INFO: renamed from: g */
    private final C1183C f3858g;

    /* JADX INFO: renamed from: K2.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1194j(InterfaceC0281k fileCache, InterfaceC1297i pooledByteBufferFactory, C1300l pooledByteStreams, Executor readExecutor, Executor writeExecutor, InterfaceC1204t imageCacheStatsTracker) {
        Intrinsics.checkNotNullParameter(fileCache, "fileCache");
        Intrinsics.checkNotNullParameter(pooledByteBufferFactory, "pooledByteBufferFactory");
        Intrinsics.checkNotNullParameter(pooledByteStreams, "pooledByteStreams");
        Intrinsics.checkNotNullParameter(readExecutor, "readExecutor");
        Intrinsics.checkNotNullParameter(writeExecutor, "writeExecutor");
        Intrinsics.checkNotNullParameter(imageCacheStatsTracker, "imageCacheStatsTracker");
        this.f3852a = fileCache;
        this.f3853b = pooledByteBufferFactory;
        this.f3854c = pooledByteStreams;
        this.f3855d = readExecutor;
        this.f3856e = writeExecutor;
        this.f3857f = imageCacheStatsTracker;
        C1183C c1183cM4426d = C1183C.m4426d();
        Intrinsics.checkNotNullExpressionValue(c1183cM4426d, "getInstance(...)");
        this.f3858g = c1183cM4426d;
    }

    /* JADX INFO: renamed from: g */
    private final boolean m4444g(InterfaceC0123d interfaceC0123d) {
        C2141k c2141kM4430c = this.f3858g.m4430c(interfaceC0123d);
        if (c2141kM4430c != null) {
            c2141kM4430c.close();
            AbstractC1026a.m3971v(f3851i, "Found image for %s in staging area", interfaceC0123d.mo516c());
            this.f3857f.mo4414c(interfaceC0123d);
            return true;
        }
        AbstractC1026a.m3971v(f3851i, "Did not find image for %s in staging area", interfaceC0123d.mo516c());
        this.f3857f.mo4419h(interfaceC0123d);
        try {
            return this.f3852a.mo1076f(interfaceC0123d);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Void m4445i(Object obj, C1194j this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object objM9017e = C2302a.m9017e(obj, null);
        try {
            this$0.f3858g.m4428a();
            this$0.f3852a.mo1071a();
            C2302a.m9018f(objM9017e);
            return null;
        } catch (Throwable th) {
            try {
                C2302a.m9015c(obj, th);
                throw th;
            } catch (Throwable th2) {
                C2302a.m9018f(objM9017e);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private final C2056f m4446l(InterfaceC0123d interfaceC0123d, C2141k c2141k) {
        AbstractC1026a.m3971v(f3851i, "Found image for %s in staging area", interfaceC0123d.mo516c());
        this.f3857f.mo4414c(interfaceC0123d);
        C2056f c2056fM7903h = C2056f.m7903h(c2141k);
        Intrinsics.checkNotNullExpressionValue(c2056fM7903h, "forResult(...)");
        return c2056fM7903h;
    }

    /* JADX INFO: renamed from: n */
    private final C2056f m4447n(final InterfaceC0123d interfaceC0123d, final AtomicBoolean atomicBoolean) {
        try {
            final Object objM9016d = C2302a.m9016d("BufferedDiskCache_getAsync");
            return C2056f.m7899b(new Callable() { // from class: K2.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C1194j.m4448o(objM9016d, atomicBoolean, this, interfaceC0123d);
                }
            }, this.f3855d);
        } catch (Exception e10) {
            AbstractC1026a.m3943E(f3851i, e10, "Failed to schedule disk-cache read for %s", interfaceC0123d.mo516c());
            return C2056f.m7902g(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final C2141k m4448o(Object obj, AtomicBoolean isCancelled, C1194j this$0, InterfaceC0123d key) {
        Intrinsics.checkNotNullParameter(isCancelled, "$isCancelled");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Object objM9017e = C2302a.m9017e(obj, null);
        try {
            if (isCancelled.get()) {
                throw new CancellationException();
            }
            C2141k c2141kM4430c = this$0.f3858g.m4430c(key);
            if (c2141kM4430c != null) {
                AbstractC1026a.m3971v(f3851i, "Found image for %s in staging area", key.mo516c());
                this$0.f3857f.mo4414c(key);
            } else {
                AbstractC1026a.m3971v(f3851i, "Did not find image for %s in staging area", key.mo516c());
                this$0.f3857f.mo4419h(key);
                try {
                    InterfaceC1296h interfaceC1296hM4450r = this$0.m4450r(key);
                    if (interfaceC1296hM4450r == null) {
                        C2302a.m9018f(objM9017e);
                        return null;
                    }
                    AbstractC1460a abstractC1460aM5382C0 = AbstractC1460a.m5382C0(interfaceC1296hM4450r);
                    Intrinsics.checkNotNullExpressionValue(abstractC1460aM5382C0, "of(...)");
                    try {
                        C2141k c2141k = new C2141k(abstractC1460aM5382C0);
                        AbstractC1460a.m5390v(abstractC1460aM5382C0);
                        c2141kM4430c = c2141k;
                    } catch (Throwable th) {
                        AbstractC1460a.m5390v(abstractC1460aM5382C0);
                        throw th;
                    }
                } catch (Exception unused) {
                    C2302a.m9018f(objM9017e);
                    return null;
                }
            }
            if (!Thread.interrupted()) {
                C2302a.m9018f(objM9017e);
                return c2141kM4430c;
            }
            AbstractC1026a.m3970u(f3851i, "Host thread was interrupted, decreasing reference count");
            c2141kM4430c.close();
            throw new InterruptedException();
        } catch (Throwable th2) {
            try {
                C2302a.m9015c(obj, th2);
                throw th2;
            } catch (Throwable th3) {
                C2302a.m9018f(objM9017e);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m4449q(Object obj, C1194j this$0, InterfaceC0123d key, C2141k c2141k) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Object objM9017e = C2302a.m9017e(obj, null);
        try {
            this$0.m4452u(key, c2141k);
            C1183C c1183c = this$0.f3858g;
            Intrinsics.m34619d(c2141k);
            c1183c.m4433h(key, c2141k);
            C2141k.m8189h(c2141k);
            C2302a.m9018f(objM9017e);
        } catch (Throwable th) {
            try {
                C2302a.m9015c(obj, th);
                throw th;
            } catch (Throwable th2) {
                C1183C c1183c2 = this$0.f3858g;
                Intrinsics.m34619d(c2141k);
                c1183c2.m4433h(key, c2141k);
                C2141k.m8189h(c2141k);
                C2302a.m9018f(objM9017e);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private final InterfaceC1296h m4450r(InterfaceC0123d interfaceC0123d) throws IOException {
        try {
            Class cls = f3851i;
            AbstractC1026a.m3971v(cls, "Disk cache read for %s", interfaceC0123d.mo516c());
            InterfaceC0002a interfaceC0002aMo1077g = this.f3852a.mo1077g(interfaceC0123d);
            if (interfaceC0002aMo1077g == null) {
                AbstractC1026a.m3971v(cls, "Disk cache miss for %s", interfaceC0123d.mo516c());
                this.f3857f.mo4418g(interfaceC0123d);
                return null;
            }
            AbstractC1026a.m3971v(cls, "Found entry in disk cache for %s", interfaceC0123d.mo516c());
            this.f3857f.mo4416e(interfaceC0123d);
            InputStream inputStreamMo2a = interfaceC0002aMo1077g.mo2a();
            try {
                InterfaceC1296h interfaceC1296hMo4862d = this.f3853b.mo4862d(inputStreamMo2a, (int) interfaceC0002aMo1077g.size());
                inputStreamMo2a.close();
                AbstractC1026a.m3971v(cls, "Successful read from disk cache for %s", interfaceC0123d.mo516c());
                return interfaceC1296hMo4862d;
            } catch (Throwable th) {
                inputStreamMo2a.close();
                throw th;
            }
        } catch (IOException e10) {
            AbstractC1026a.m3943E(f3851i, e10, "Exception reading from cache for %s", interfaceC0123d.mo516c());
            this.f3857f.mo4413b(interfaceC0123d);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Void m4451t(Object obj, C1194j this$0, InterfaceC0123d key) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Object objM9017e = C2302a.m9017e(obj, null);
        try {
            this$0.f3858g.m4432g(key);
            this$0.f3852a.mo1075e(key);
            C2302a.m9018f(objM9017e);
            return null;
        } catch (Throwable th) {
            try {
                C2302a.m9015c(obj, th);
                throw th;
            } catch (Throwable th2) {
                C2302a.m9018f(objM9017e);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m4452u(InterfaceC0123d interfaceC0123d, final C2141k c2141k) {
        Class cls = f3851i;
        AbstractC1026a.m3971v(cls, "About to write to disk-cache for key %s", interfaceC0123d.mo516c());
        try {
            this.f3852a.mo1074d(interfaceC0123d, new InterfaceC0129j() { // from class: K2.i
                @Override // p014B1.InterfaceC0129j
                /* JADX INFO: renamed from: a */
                public final void mo523a(OutputStream outputStream) {
                    C1194j.m4453v(c2141k, this, outputStream);
                }
            });
            this.f3857f.mo4421j(interfaceC0123d);
            AbstractC1026a.m3971v(cls, "Successful disk-cache write for key %s", interfaceC0123d.mo516c());
        } catch (IOException e10) {
            AbstractC1026a.m3943E(f3851i, e10, "Failed to write to disk-cache for key %s", interfaceC0123d.mo516c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final void m4453v(C2141k c2141k, C1194j this$0, OutputStream os) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.m34619d(c2141k);
        InputStream inputStreamM8193B = c2141k.m8193B();
        if (inputStreamM8193B == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this$0.f3854c.m4865a(inputStreamM8193B, os);
    }

    /* JADX INFO: renamed from: f */
    public final void m4454f(InterfaceC0123d key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f3852a.mo1073c(key);
    }

    /* JADX INFO: renamed from: h */
    public final C2056f m4455h() {
        this.f3858g.m4428a();
        final Object objM9016d = C2302a.m9016d("BufferedDiskCache_clearAll");
        try {
            return C2056f.m7899b(new Callable() { // from class: K2.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C1194j.m4445i(objM9016d, this);
                }
            }, this.f3856e);
        } catch (Exception e10) {
            AbstractC1026a.m3943E(f3851i, e10, "Failed to schedule disk-cache clear", new Object[0]);
            return C2056f.m7902g(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m4456j(InterfaceC0123d key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f3858g.m4429b(key) || this.f3852a.mo1072b(key);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4457k(InterfaceC0123d key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (m4456j(key)) {
            return true;
        }
        return m4444g(key);
    }

    /* JADX INFO: renamed from: m */
    public final C2056f m4458m(InterfaceC0123d key, AtomicBoolean isCancelled) {
        C2056f c2056fM4447n;
        C2056f c2056fM4446l;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        if (!C2918b.m11442d()) {
            C2141k c2141kM4430c = this.f3858g.m4430c(key);
            return (c2141kM4430c == null || (c2056fM4446l = m4446l(key, c2141kM4430c)) == null) ? m4447n(key, isCancelled) : c2056fM4446l;
        }
        C2918b.m11439a("BufferedDiskCache#get");
        try {
            C2141k c2141kM4430c2 = this.f3858g.m4430c(key);
            if (c2141kM4430c2 == null || (c2056fM4447n = m4446l(key, c2141kM4430c2)) == null) {
                c2056fM4447n = m4447n(key, isCancelled);
            }
            return c2056fM4447n;
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m4459p(final InterfaceC0123d key, C2141k encodedImage) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        if (!C2918b.m11442d()) {
            if (!C2141k.m8191q1(encodedImage)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f3858g.m4431f(key, encodedImage);
            final C2141k c2141kM8188g = C2141k.m8188g(encodedImage);
            try {
                final Object objM9016d = C2302a.m9016d("BufferedDiskCache_putAsync");
                this.f3856e.execute(new Runnable() { // from class: K2.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1194j.m4449q(objM9016d, this, key, c2141kM8188g);
                    }
                });
                return;
            } catch (Exception e10) {
                AbstractC1026a.m3943E(f3851i, e10, "Failed to schedule disk-cache write for %s", key.mo516c());
                this.f3858g.m4433h(key, encodedImage);
                C2141k.m8189h(c2141kM8188g);
                return;
            }
        }
        C2918b.m11439a("BufferedDiskCache#put");
        try {
            if (!C2141k.m8191q1(encodedImage)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f3858g.m4431f(key, encodedImage);
            final C2141k c2141kM8188g2 = C2141k.m8188g(encodedImage);
            try {
                final Object objM9016d2 = C2302a.m9016d("BufferedDiskCache_putAsync");
                this.f3856e.execute(new Runnable() { // from class: K2.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1194j.m4449q(objM9016d2, this, key, c2141kM8188g2);
                    }
                });
            } catch (Exception e11) {
                AbstractC1026a.m3943E(f3851i, e11, "Failed to schedule disk-cache write for %s", key.mo516c());
                this.f3858g.m4433h(key, encodedImage);
                C2141k.m8189h(c2141kM8188g2);
            }
            Unit unit = Unit.f30640a;
            C2918b.m11440b();
        } catch (Throwable th) {
            C2918b.m11440b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public final C2056f m4460s(final InterfaceC0123d key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f3858g.m4432g(key);
        try {
            final Object objM9016d = C2302a.m9016d("BufferedDiskCache_remove");
            return C2056f.m7899b(new Callable() { // from class: K2.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C1194j.m4451t(objM9016d, this, key);
                }
            }, this.f3856e);
        } catch (Exception e10) {
            AbstractC1026a.m3943E(f3851i, e10, "Failed to schedule disk-cache remove for %s", key.mo516c());
            return C2056f.m7902g(e10);
        }
    }
}
