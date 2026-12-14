package io.sentry;

import io.sentry.hints.InterfaceC7448i;
import io.sentry.hints.InterfaceC7451l;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7706w;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: io.sentry.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6920B extends AbstractC7630t implements InterfaceC6995Q {

    /* JADX INFO: renamed from: e */
    private final InterfaceC7046a0 f27489e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC7419f0 f27490f;

    /* JADX INFO: renamed from: g */
    private final ILogger f27491g;

    public C6920B(InterfaceC7046a0 interfaceC7046a0, InterfaceC7419f0 interfaceC7419f0, ILogger iLogger, long j10, int i10) {
        super(interfaceC7046a0, iLogger, j10, i10);
        this.f27489e = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required.");
        this.f27490f = (InterfaceC7419f0) AbstractC7706w.m33458c(interfaceC7419f0, "Serializer is required.");
        this.f27491g = (ILogger) AbstractC7706w.m33458c(iLogger, "Logger is required.");
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m30244f(C6920B c6920b, InterfaceC7448i interfaceC7448i) {
        c6920b.getClass();
        if (interfaceC7448i.mo31484e()) {
            return;
        }
        c6920b.f27491g.mo30530c(EnumC7422f3.WARNING, "Timed out waiting for envelope submission.", new Object[0]);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m30245g(C6920B c6920b, File file, InterfaceC7451l interfaceC7451l) {
        c6920b.getClass();
        if (interfaceC7451l.mo31481a()) {
            c6920b.f27491g.mo30530c(EnumC7422f3.INFO, "File not deleted since retry was marked. %s.", file.getAbsolutePath());
        } else {
            c6920b.m30247i(file, "after trying to capture it");
            c6920b.f27491g.mo30530c(EnumC7422f3.DEBUG, "Deleted file %s.", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m30246h(C6920B c6920b, Throwable th, File file, InterfaceC7451l interfaceC7451l) {
        c6920b.getClass();
        interfaceC7451l.mo31483c(false);
        c6920b.f27491g.mo30528a(EnumC7422f3.INFO, th, "File '%s' won't retry.", file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: i */
    private void m30247i(File file, String str) {
        try {
            if (file.delete()) {
                return;
            }
            this.f27491g.mo30530c(EnumC7422f3.ERROR, "Failed to delete '%s' %s", file.getAbsolutePath(), str);
        } catch (Throwable th) {
            this.f27491g.mo30528a(EnumC7422f3.ERROR, th, "Failed to delete '%s' %s", file.getAbsolutePath(), str);
        }
    }

    @Override // io.sentry.InterfaceC6995Q
    /* JADX INFO: renamed from: a */
    public void mo30248a(String str, C6950H c6950h) {
        AbstractC7706w.m33458c(str, "Path is required.");
        mo30251e(new File(str), c6950h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.sentry.AbstractC7630t
    /* JADX INFO: renamed from: c */
    public boolean mo30249c(String str) {
        return str.endsWith(".envelope");
    }

    @Override // io.sentry.AbstractC7630t
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ void mo30250d(File file) {
        super.mo30250d(file);
    }

    @Override // io.sentry.AbstractC7630t
    /* JADX INFO: renamed from: e */
    protected void mo30251e(final File file, C6950H c6950h) {
        ILogger iLogger;
        AbstractC7689l.a aVar;
        if (!file.isFile()) {
            this.f27491g.mo30530c(EnumC7422f3.DEBUG, "'%s' is not a file.", file.getAbsolutePath());
            return;
        }
        if (!mo30249c(file.getName())) {
            this.f27491g.mo30530c(EnumC7422f3.DEBUG, "File '%s' doesn't match extension expected.", file.getAbsolutePath());
            return;
        }
        try {
            if (!file.getParentFile().canWrite()) {
                this.f27491g.mo30530c(EnumC7422f3.WARNING, "File '%s' cannot be deleted so it will not be processed.", file.getAbsolutePath());
                return;
            }
            try {
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        C7580q2 c7580q2Mo30266d = this.f27490f.mo30266d(bufferedInputStream);
                        if (c7580q2Mo30266d == null) {
                            this.f27491g.mo30530c(EnumC7422f3.ERROR, "Failed to deserialize cached envelope %s", file.getAbsolutePath());
                        } else {
                            this.f27489e.mo30556g(c7580q2Mo30266d, c6950h);
                        }
                        AbstractC7689l.m33401j(c6950h, InterfaceC7448i.class, this.f27491g, new AbstractC7689l.a() { // from class: io.sentry.y
                            @Override // io.sentry.util.AbstractC7689l.a
                            public final void accept(Object obj) {
                                C6920B.m30244f(this.f29999a, (InterfaceC7448i) obj);
                            }
                        });
                        bufferedInputStream.close();
                        AbstractC7689l.m33401j(c6950h, InterfaceC7451l.class, this.f27491g, new AbstractC7689l.a() { // from class: io.sentry.z
                            @Override // io.sentry.util.AbstractC7689l.a
                            public final void accept(Object obj) {
                                C6920B.m30245g(this.f30026a, file, (InterfaceC7451l) obj);
                            }
                        });
                    } catch (Throwable th) {
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e10) {
                    this.f27491g.mo30528a(EnumC7422f3.ERROR, e10, "File '%s' cannot be found.", file.getAbsolutePath());
                    iLogger = this.f27491g;
                    aVar = new AbstractC7689l.a() { // from class: io.sentry.z
                        @Override // io.sentry.util.AbstractC7689l.a
                        public final void accept(Object obj) {
                            C6920B.m30245g(this.f30026a, file, (InterfaceC7451l) obj);
                        }
                    };
                    AbstractC7689l.m33401j(c6950h, InterfaceC7451l.class, iLogger, aVar);
                }
            } catch (IOException e11) {
                this.f27491g.mo30528a(EnumC7422f3.ERROR, e11, "I/O on file '%s' failed.", file.getAbsolutePath());
                iLogger = this.f27491g;
                aVar = new AbstractC7689l.a() { // from class: io.sentry.z
                    @Override // io.sentry.util.AbstractC7689l.a
                    public final void accept(Object obj) {
                        C6920B.m30245g(this.f30026a, file, (InterfaceC7451l) obj);
                    }
                };
                AbstractC7689l.m33401j(c6950h, InterfaceC7451l.class, iLogger, aVar);
            } catch (Throwable th3) {
                this.f27491g.mo30528a(EnumC7422f3.ERROR, th3, "Failed to capture cached envelope %s", file.getAbsolutePath());
                AbstractC7689l.m33401j(c6950h, InterfaceC7451l.class, this.f27491g, new AbstractC7689l.a() { // from class: io.sentry.A
                    @Override // io.sentry.util.AbstractC7689l.a
                    public final void accept(Object obj) {
                        C6920B.m30246h(this.f27477a, th3, file, (InterfaceC7451l) obj);
                    }
                });
                iLogger = this.f27491g;
                aVar = new AbstractC7689l.a() { // from class: io.sentry.z
                    @Override // io.sentry.util.AbstractC7689l.a
                    public final void accept(Object obj) {
                        C6920B.m30245g(this.f30026a, file, (InterfaceC7451l) obj);
                    }
                };
                AbstractC7689l.m33401j(c6950h, InterfaceC7451l.class, iLogger, aVar);
            }
        } catch (Throwable th4) {
            AbstractC7689l.m33401j(c6950h, InterfaceC7451l.class, this.f27491g, new AbstractC7689l.a() { // from class: io.sentry.z
                @Override // io.sentry.util.AbstractC7689l.a
                public final void accept(Object obj) {
                    C6920B.m30245g(this.f30026a, file, (InterfaceC7451l) obj);
                }
            });
            throw th4;
        }
    }
}
