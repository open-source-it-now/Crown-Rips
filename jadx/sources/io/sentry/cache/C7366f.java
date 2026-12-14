package io.sentry.cache;

import io.sentry.AbstractC6964J3;
import io.sentry.AbstractC7487l;
import io.sentry.C6950H;
import io.sentry.C6974L3;
import io.sentry.C7012T2;
import io.sentry.C7516n2;
import io.sentry.C7580q2;
import io.sentry.C7725w3;
import io.sentry.EnumC7414e3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7419f0;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.hints.InterfaceC7440a;
import io.sentry.hints.InterfaceC7449j;
import io.sentry.hints.InterfaceC7452m;
import io.sentry.hints.InterfaceC7454o;
import io.sentry.transport.C7654r;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.cache.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7366f extends AbstractC7363c implements InterfaceC7367g {

    /* JADX INFO: renamed from: f */
    private final CountDownLatch f28977f;

    /* JADX INFO: renamed from: i */
    private final Map f28978i;

    /* JADX INFO: renamed from: n */
    protected final C7678a f28979n;

    /* JADX INFO: renamed from: o */
    protected final C7678a f28980o;

    public C7366f(C7725w3 c7725w3, String str, int i10) {
        super(c7725w3, str, i10);
        this.f28978i = new WeakHashMap();
        this.f28979n = new C7678a();
        this.f28980o = new C7678a();
        this.f28977f = new CountDownLatch(1);
    }

    /* JADX INFO: renamed from: A */
    public static File m31930A(String str) {
        return new File(str, "previous_session.json");
    }

    /* JADX INFO: renamed from: D */
    private boolean m31931D(C7580q2 c7580q2, C6950H c6950h) {
        AbstractC7706w.m33458c(c7580q2, "Envelope is required.");
        m31925q(m31938u());
        File fileM31940y = m31940y(this.f28974c.getAbsolutePath());
        File fileM31930A = m31930A(this.f28974c.getAbsolutePath());
        if (AbstractC7689l.m33397f(c6950h, InterfaceC7452m.class) && !fileM31940y.delete()) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.WARNING, "Current envelope doesn't exist.", new Object[0]);
        }
        if (AbstractC7689l.m33397f(c6950h, InterfaceC7440a.class) || AbstractC7689l.m33397f(c6950h, InterfaceC7449j.class)) {
            m31932E(c6950h);
        }
        if (AbstractC7689l.m33397f(c6950h, InterfaceC7454o.class)) {
            m31942C(fileM31940y, fileM31930A);
            m31933G(fileM31940y, c7580q2);
            boolean zExists = new File(this.f28972a.getCacheDirPath(), ".sentry-native/last_crash").exists();
            if (!zExists) {
                File file = new File(this.f28972a.getCacheDirPath(), "last_crash");
                if (file.exists()) {
                    this.f28972a.getLogger().mo30530c(EnumC7422f3.INFO, "Crash marker file exists, crashedLastRun will return true.", new Object[0]);
                    if (!file.delete()) {
                        this.f28972a.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to delete the crash marker file. %s.", file.getAbsolutePath());
                    }
                    zExists = true;
                }
            }
            C7516n2.m32479a().m32482d(zExists);
            m31945x();
        }
        File fileM31941z = m31941z(c7580q2);
        if (fileM31941z.exists()) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.WARNING, "Not adding Envelope to offline storage because it already exists: %s", fileM31941z.getAbsolutePath());
            return true;
        }
        this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Adding Envelope to offline storage: %s", fileM31941z.getAbsolutePath());
        boolean zM31935J = m31935J(fileM31941z, c7580q2);
        if (AbstractC7689l.m33397f(c6950h, UncaughtExceptionHandlerIntegration.C7019a.class)) {
            m31934I();
        }
        return zM31935J;
    }

    /* JADX INFO: renamed from: E */
    private void m31932E(C6950H c6950h) {
        Date dateM32408e;
        Object objM33396e = AbstractC7689l.m33396e(c6950h);
        File fileM31930A = m31930A(this.f28974c.getAbsolutePath());
        if (!fileM31930A.exists()) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "No previous session file to end.", new Object[0]);
            return;
        }
        ILogger logger = this.f28972a.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.WARNING;
        logger.mo30530c(enumC7422f3, "Previous session is not ended, we'd need to end it.", new Object[0]);
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileM31930A), AbstractC7363c.f28971e));
            try {
                C6974L3 c6974l3 = (C6974L3) ((InterfaceC7419f0) this.f28973b.m33419a()).mo30265c(bufferedReader, C6974L3.class);
                if (c6974l3 != null) {
                    Date date = null;
                    if (objM33396e instanceof InterfaceC7440a) {
                        InterfaceC7440a interfaceC7440a = (InterfaceC7440a) objM33396e;
                        Long lMo30894a = interfaceC7440a.mo30894a();
                        if (lMo30894a != null) {
                            dateM32408e = AbstractC7487l.m32408e(lMo30894a.longValue());
                            Date dateM30583k = c6974l3.m30583k();
                            if (dateM30583k == null || dateM32408e.before(dateM30583k)) {
                                this.f28972a.getLogger().mo30530c(enumC7422f3, "Abnormal exit happened before previous session start, not ending the session.", new Object[0]);
                            }
                        } else {
                            dateM32408e = null;
                        }
                        c6974l3.m30589q(C6974L3.b.Abnormal, null, true, interfaceC7440a.mo30896g());
                        date = dateM32408e;
                        c6974l3.m30577d(date);
                        m31936K(fileM31930A, c6974l3);
                    } else if (objM33396e instanceof InterfaceC7449j) {
                        Date dateM32408e2 = AbstractC7487l.m32408e(((InterfaceC7449j) objM33396e).mo31036a().longValue());
                        Date dateM30583k2 = c6974l3.m30583k();
                        if (dateM30583k2 == null || dateM32408e2.before(dateM30583k2)) {
                            this.f28972a.getLogger().mo30530c(enumC7422f3, "Native crash exit happened before previous session start, not ending the session.", new Object[0]);
                        } else {
                            c6974l3.m30589q(C6974L3.b.Crashed, null, true, null);
                            date = dateM32408e2;
                            c6974l3.m30577d(date);
                            m31936K(fileM31930A, c6974l3);
                        }
                    } else {
                        c6974l3.m30577d(date);
                        m31936K(fileM31930A, c6974l3);
                    }
                }
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error processing previous session.", th3);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m31933G(File file, C7580q2 c7580q2) {
        Iterable iterableM32969c = c7580q2.m32969c();
        if (!iterableM32969c.iterator().hasNext()) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.INFO, "Current envelope %s is empty", file.getAbsolutePath());
            return;
        }
        C7012T2 c7012t2 = (C7012T2) iterableM32969c.iterator().next();
        if (!EnumC7414e3.Session.equals(c7012t2.m30727O().m30737b())) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.INFO, "Current envelope has a different envelope type %s", c7012t2.m30727O().m30737b());
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(c7012t2.m30725M()), AbstractC7363c.f28971e));
            try {
                C6974L3 c6974l3 = (C6974L3) ((InterfaceC7419f0) this.f28973b.m33419a()).mo30265c(bufferedReader, C6974L3.class);
                if (c6974l3 == null) {
                    this.f28972a.getLogger().mo30530c(EnumC7422f3.ERROR, "Item of type %s returned null by the parser.", c7012t2.m30727O().m30737b());
                } else {
                    m31936K(file, c6974l3);
                }
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, "Item failed to process.", th3);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m31934I() {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(this.f28972a.getCacheDirPath(), "last_crash"));
            try {
                fileOutputStream.write(AbstractC7487l.m32411h(AbstractC7487l.m32407d()).getBytes(AbstractC7363c.f28971e));
                fileOutputStream.flush();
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
            this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error writing the crash marker file to the disk", th3);
        }
    }

    /* JADX INFO: renamed from: J */
    private boolean m31935J(File file, C7580q2 c7580q2) {
        if (file.exists()) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Overwriting envelope to offline storage: %s", file.getAbsolutePath());
            if (!file.delete()) {
                this.f28972a.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ((InterfaceC7419f0) this.f28973b.m33419a()).mo30264b(c7580q2, fileOutputStream);
                fileOutputStream.close();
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
            this.f28972a.getLogger().mo30528a(EnumC7422f3.ERROR, th3, "Error writing Envelope %s to offline storage", file.getAbsolutePath());
            return false;
        }
    }

    /* JADX INFO: renamed from: K */
    private void m31936K(File file, C6974L3 c6974l3) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, AbstractC7363c.f28971e));
                try {
                    this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Overwriting session to offline storage: %s", c6974l3.m30582j());
                    ((InterfaceC7419f0) this.f28973b.m33419a()).mo30263a(c6974l3, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            this.f28972a.getLogger().mo30528a(EnumC7422f3.ERROR, th5, "Error writing Session to offline storage: %s", c6974l3.m30582j());
        }
    }

    /* JADX INFO: renamed from: u */
    private File[] m31938u() {
        File[] fileArrListFiles;
        return (!m31924f() || (fileArrListFiles = this.f28974c.listFiles(new FilenameFilter() { // from class: io.sentry.cache.e
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.endsWith(".envelope");
            }
        })) == null) ? new File[0] : fileArrListFiles;
    }

    /* JADX INFO: renamed from: w */
    public static InterfaceC7367g m31939w(C7725w3 c7725w3) {
        String cacheDirPath = c7725w3.getCacheDirPath();
        int maxCacheItems = c7725w3.getMaxCacheItems();
        if (cacheDirPath != null) {
            return new C7366f(c7725w3, cacheDirPath, maxCacheItems);
        }
        c7725w3.getLogger().mo30530c(EnumC7422f3.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", new Object[0]);
        return C7654r.m33305a();
    }

    /* JADX INFO: renamed from: y */
    public static File m31940y(String str) {
        return new File(str, "session.json");
    }

    /* JADX INFO: renamed from: z */
    private File m31941z(C7580q2 c7580q2) {
        String str;
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28979n.m33360a();
        try {
            if (this.f28978i.containsKey(c7580q2)) {
                str = (String) this.f28978i.get(c7580q2);
            } else {
                String str2 = AbstractC6964J3.m30539a() + ".envelope";
                this.f28978i.put(c7580q2, str2);
                str = str2;
            }
            File file = new File(this.f28974c.getAbsolutePath(), str);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return file;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m31942C(File file, File file2) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28980o.m33360a();
        try {
            if (!file.exists()) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            if (file2.exists()) {
                this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Previous session file already exists, deleting it.", new Object[0]);
                if (!file2.delete()) {
                    this.f28972a.getLogger().mo30530c(EnumC7422f3.WARNING, "Unable to delete previous session file: %s", file2);
                }
            }
            this.f28972a.getLogger().mo30530c(EnumC7422f3.INFO, "Moving current session to previous session.", new Object[0]);
            try {
                if (!file.renameTo(file2)) {
                    this.f28972a.getLogger().mo30530c(EnumC7422f3.WARNING, "Unable to move current session to previous session.", new Object[0]);
                }
            } catch (Throwable th) {
                this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error moving current session to previous session.", th);
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th2) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // io.sentry.cache.InterfaceC7367g
    /* JADX INFO: renamed from: F */
    public void mo31943F(C7580q2 c7580q2) {
        AbstractC7706w.m33458c(c7580q2, "Envelope is required.");
        File fileM31941z = m31941z(c7580q2);
        if (fileM31941z.delete()) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Discarding envelope from cache: %s", fileM31941z.getAbsolutePath());
        } else {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Envelope was not cached or could not be deleted: %s", fileM31941z.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m31944H() {
        try {
            return this.f28977f.await(this.f28972a.getSessionFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Timed out waiting for previous session to flush.", new Object[0]);
            return false;
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        File[] fileArrM31938u = m31938u();
        ArrayList arrayList = new ArrayList(fileArrM31938u.length);
        for (File file : fileArrM31938u) {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    arrayList.add(((InterfaceC7419f0) this.f28973b.m33419a()).mo30266d(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused) {
                this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", file.getAbsolutePath());
            } catch (IOException e10) {
                this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, String.format("Error while reading cached envelope from file %s", file.getAbsolutePath()), e10);
            }
        }
        return arrayList.iterator();
    }

    /* JADX INFO: renamed from: x */
    public void m31945x() {
        this.f28977f.countDown();
    }

    /* JADX INFO: renamed from: x0 */
    public boolean mo31127x0(C7580q2 c7580q2, C6950H c6950h) {
        return m31931D(c7580q2, c6950h);
    }
}
