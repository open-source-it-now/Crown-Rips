package io.sentry.cache;

import io.sentry.C6974L3;
import io.sentry.C7012T2;
import io.sentry.C7580q2;
import io.sentry.C7725w3;
import io.sentry.EnumC7414e3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7419f0;
import io.sentry.clientreport.EnumC7390f;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7694p;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: io.sentry.cache.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7363c {

    /* JADX INFO: renamed from: e */
    protected static final Charset f28971e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    protected C7725w3 f28972a;

    /* JADX INFO: renamed from: b */
    protected final C7694p f28973b = new C7694p(new C7694p.a() { // from class: io.sentry.cache.a
        @Override // io.sentry.util.C7694p.a
        /* JADX INFO: renamed from: a */
        public final Object mo30661a() {
            return this.f28970a.f28972a.getSerializer();
        }
    });

    /* JADX INFO: renamed from: c */
    protected final File f28974c;

    /* JADX INFO: renamed from: d */
    private final int f28975d;

    AbstractC7363c(C7725w3 c7725w3, String str, int i10) {
        AbstractC7706w.m33458c(str, "Directory is required.");
        this.f28972a = (C7725w3) AbstractC7706w.m33458c(c7725w3, "SentryOptions is required.");
        this.f28974c = new File(str);
        this.f28975d = i10;
    }

    /* JADX INFO: renamed from: d */
    private C7580q2 m31914d(C7580q2 c7580q2, C7012T2 c7012t2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = c7580q2.m32969c().iterator();
        while (it.hasNext()) {
            arrayList.add((C7012T2) it.next());
        }
        arrayList.add(c7012t2);
        return new C7580q2(c7580q2.m32968b(), arrayList);
    }

    /* JADX INFO: renamed from: e */
    private C6974L3 m31915e(C7580q2 c7580q2) {
        for (C7012T2 c7012t2 : c7580q2.m32969c()) {
            if (m31916g(c7012t2)) {
                return m31921n(c7012t2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private boolean m31916g(C7012T2 c7012t2) {
        if (c7012t2 == null) {
            return false;
        }
        return c7012t2.m30727O().m30737b().equals(EnumC7414e3.Session);
    }

    /* JADX INFO: renamed from: i */
    private boolean m31917i(C7580q2 c7580q2) {
        return c7580q2.m32969c().iterator().hasNext();
    }

    /* JADX INFO: renamed from: k */
    private boolean m31918k(C6974L3 c6974l3) {
        return c6974l3.m30584l().equals(C6974L3.b.Ok) && c6974l3.m30582j() != null;
    }

    /* JADX INFO: renamed from: l */
    private void m31919l(File file, File[] fileArr) {
        Boolean boolM30580g;
        C7012T2 c7012t2M30696K;
        C6974L3 c6974l3M31921n;
        C7580q2 c7580q2M31920m = m31920m(file);
        if (c7580q2M31920m == null || !m31917i(c7580q2M31920m)) {
            return;
        }
        this.f28972a.getClientReportRecorder().mo32023b(EnumC7390f.CACHE_OVERFLOW, c7580q2M31920m);
        C6974L3 c6974l3M31915e = m31915e(c7580q2M31920m);
        if (c6974l3M31915e == null || !m31918k(c6974l3M31915e) || (boolM30580g = c6974l3M31915e.m30580g()) == null || !boolM30580g.booleanValue()) {
            return;
        }
        for (File file2 : fileArr) {
            C7580q2 c7580q2M31920m2 = m31920m(file2);
            if (c7580q2M31920m2 != null && m31917i(c7580q2M31920m2)) {
                Iterator it = c7580q2M31920m2.m32969c().iterator();
                while (true) {
                    c7012t2M30696K = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    C7012T2 c7012t2 = (C7012T2) it.next();
                    if (m31916g(c7012t2) && (c6974l3M31921n = m31921n(c7012t2)) != null && m31918k(c6974l3M31921n)) {
                        Boolean boolM30580g2 = c6974l3M31921n.m30580g();
                        if (boolM30580g2 != null && boolM30580g2.booleanValue()) {
                            this.f28972a.getLogger().mo30530c(EnumC7422f3.ERROR, "Session %s has 2 times the init flag.", c6974l3M31915e.m30582j());
                            return;
                        }
                        if (c6974l3M31915e.m30582j() != null && c6974l3M31915e.m30582j().equals(c6974l3M31921n.m30582j())) {
                            c6974l3M31921n.m30586n();
                            try {
                                c7012t2M30696K = C7012T2.m30696K((InterfaceC7419f0) this.f28973b.m33419a(), c6974l3M31921n);
                                it.remove();
                                break;
                            } catch (IOException e10) {
                                this.f28972a.getLogger().mo30528a(EnumC7422f3.ERROR, e10, "Failed to create new envelope item for the session %s", c6974l3M31915e.m30582j());
                                break;
                            }
                        }
                    }
                }
                if (c7012t2M30696K != null) {
                    C7580q2 c7580q2M31914d = m31914d(c7580q2M31920m2, c7012t2M30696K);
                    long jLastModified = file2.lastModified();
                    if (!file2.delete()) {
                        this.f28972a.getLogger().mo30530c(EnumC7422f3.WARNING, "File can't be deleted: %s", file2.getAbsolutePath());
                    }
                    m31922r(c7580q2M31914d, file2, jLastModified);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private C7580q2 m31920m(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                C7580q2 c7580q2Mo30266d = ((InterfaceC7419f0) this.f28973b.m33419a()).mo30266d(bufferedInputStream);
                bufferedInputStream.close();
                return c7580q2Mo30266d;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to deserialize the envelope.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    private C6974L3 m31921n(C7012T2 c7012t2) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(c7012t2.m30725M()), f28971e));
            try {
                C6974L3 c6974l3 = (C6974L3) ((InterfaceC7419f0) this.f28973b.m33419a()).mo30265c(bufferedReader, C6974L3.class);
                bufferedReader.close();
                return c6974l3;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to deserialize the session.", th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    private void m31922r(C7580q2 c7580q2, File file, long j10) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ((InterfaceC7419f0) this.f28973b.m33419a()).mo30264b(c7580q2, fileOutputStream);
                file.setLastModified(j10);
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to serialize the new envelope to the disk.", th3);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m31923s(File[] fileArr) {
        if (fileArr.length > 1) {
            Arrays.sort(fileArr, new Comparator() { // from class: io.sentry.cache.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    protected boolean m31924f() {
        if (this.f28974c.isDirectory() && this.f28974c.canWrite() && this.f28974c.canRead()) {
            return true;
        }
        this.f28972a.getLogger().mo30530c(EnumC7422f3.ERROR, "The directory for caching files is inaccessible.: %s", this.f28974c.getAbsolutePath());
        return false;
    }

    /* JADX INFO: renamed from: q */
    protected void m31925q(File[] fileArr) {
        int length = fileArr.length;
        if (length >= this.f28975d) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.WARNING, "Cache folder if full (respecting maxSize). Rotating files", new Object[0]);
            int i10 = (length - this.f28975d) + 1;
            m31923s(fileArr);
            File[] fileArr2 = (File[]) Arrays.copyOfRange(fileArr, i10, length);
            for (int i11 = 0; i11 < i10; i11++) {
                File file = fileArr[i11];
                m31919l(file, fileArr2);
                if (!file.delete()) {
                    this.f28972a.getLogger().mo30530c(EnumC7422f3.WARNING, "File can't be deleted: %s", file.getAbsolutePath());
                }
            }
        }
    }
}
