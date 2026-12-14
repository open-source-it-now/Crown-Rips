package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import com.google.android.gms.common.api.Api;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.soloader.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5048G extends C5055f implements InterfaceC5051b {

    /* JADX INFO: renamed from: d */
    protected final Context f20107d;

    /* JADX INFO: renamed from: e */
    private String[] f20108e;

    /* JADX INFO: renamed from: com.facebook.soloader.G$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements FilenameFilter {
        a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return (str.equals("dso_state") || str.equals("dso_lock") || str.equals("dso_deps")) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.facebook.soloader.G$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f20110a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ File f20111b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C5063n f20112c;

        b(boolean z10, File file, C5063n c5063n) {
            this.f20110a = z10;
            this.f20111b = file;
            this.f20112c = c5063n;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC5065p.m22186f("fb-UnpackingSoSource", "starting syncer worker");
            try {
                try {
                    if (this.f20110a) {
                        SysUtil.m22139f(AbstractC5048G.this.f20144a);
                    }
                    AbstractC5048G.m22091u(this.f20111b, (byte) 1, this.f20110a);
                } finally {
                    AbstractC5065p.m22186f("fb-UnpackingSoSource", "releasing dso store lock for " + AbstractC5048G.this.f20144a + " (from syncer thread)");
                    this.f20112c.close();
                }
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.soloader.G$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final String f20114a;

        /* JADX INFO: renamed from: b */
        public final String f20115b;

        public c(String str, String str2) {
            this.f20114a = str;
            this.f20115b = str2;
        }
    }

    /* JADX INFO: renamed from: com.facebook.soloader.G$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static final class d implements Closeable {

        /* JADX INFO: renamed from: a */
        private final c f20116a;

        /* JADX INFO: renamed from: b */
        private final InputStream f20117b;

        public d(c cVar, InputStream inputStream) {
            this.f20116a = cVar;
            this.f20117b = inputStream;
        }

        public int available() {
            return this.f20117b.available();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f20117b.close();
        }

        /* JADX INFO: renamed from: g */
        public c m22100g() {
            return this.f20116a;
        }
    }

    protected AbstractC5048G(Context context, String str, boolean z10) {
        super(m22088p(context, str), z10 ? 1 : 0);
        this.f20107d = context;
    }

    /* JADX INFO: renamed from: j */
    private void m22086j() throws IOException {
        File[] fileArrListFiles = this.f20144a.listFiles(new a());
        if (fileArrListFiles == null) {
            throw new IOException("unable to list directory " + this.f20144a);
        }
        for (File file : fileArrListFiles) {
            AbstractC5065p.m22186f("fb-UnpackingSoSource", "Deleting " + file);
            SysUtil.m22136c(file);
        }
    }

    /* JADX INFO: renamed from: m */
    private static boolean m22087m(int i10) {
        return (i10 & 2) != 0;
    }

    /* JADX INFO: renamed from: p */
    public static File m22088p(Context context, String str) {
        return new File(context.getApplicationInfo().dataDir + "/" + str);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    /* JADX INFO: renamed from: r */
    private boolean m22089r(C5063n c5063n, int i10) throws IOException {
        byte b10;
        File file = new File(this.f20144a, "dso_state");
        byte[] bArrMo22095n = mo22095n();
        if (m22087m(i10) || m22093k(bArrMo22095n)) {
            b10 = 0;
        } else {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                if (randomAccessFile.length() == 1) {
                    try {
                        b10 = randomAccessFile.readByte();
                        if (b10 == 1) {
                            AbstractC5065p.m22186f("fb-UnpackingSoSource", "dso store " + this.f20144a + " regeneration not needed: state file clean");
                        } else {
                            b10 = 0;
                        }
                    } catch (IOException e10) {
                        AbstractC5065p.m22186f("fb-UnpackingSoSource", "dso store " + this.f20144a + " regeneration interrupted: " + e10.getMessage());
                    }
                } else {
                    b10 = 0;
                }
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (b10 == 1) {
            return false;
        }
        boolean z10 = (i10 & 4) == 0;
        AbstractC5065p.m22186f("fb-UnpackingSoSource", "so store dirty: regenerating");
        m22091u(file, (byte) 0, z10);
        m22086j();
        e eVarMo22097q = mo22097q();
        try {
            eVarMo22097q.mo22103h(this.f20144a);
            eVarMo22097q.close();
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(this.f20144a, "dso_deps"), "rw");
            try {
                randomAccessFile2.write(bArrMo22095n);
                randomAccessFile2.setLength(randomAccessFile2.getFilePointer());
                randomAccessFile2.close();
                b bVar = new b(z10, file, c5063n);
                if (m22090s(i10)) {
                    new Thread(bVar, "SoSync:" + this.f20144a.getName()).start();
                } else {
                    bVar.run();
                }
                return true;
            } catch (Throwable th3) {
                try {
                    randomAccessFile2.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (eVarMo22097q != null) {
                try {
                    eVarMo22097q.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }

    /* JADX INFO: renamed from: s */
    private static boolean m22090s(int i10) {
        return (i10 & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static void m22091u(File file, byte b10, boolean z10) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b10);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (z10) {
                    randomAccessFile.getFD().sync();
                }
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (SyncFailedException e10) {
            AbstractC5065p.m22188h("fb-UnpackingSoSource", "state file sync failed", e10);
        }
    }

    @Override // com.facebook.soloader.InterfaceC5051b
    /* JADX INFO: renamed from: a */
    public void mo22092a() throws Throwable {
        try {
            C5063n c5063nM22142i = SysUtil.m22142i(this.f20144a, new File(this.f20144a, "dso_lock"));
            if (c5063nM22142i != null) {
                c5063nM22142i.close();
            }
        } catch (Exception e10) {
            AbstractC5065p.m22183c("fb-UnpackingSoSource", "Encountered exception during wait for unpacking trying to acquire file lock for " + getClass().getName() + " (" + this.f20144a + "): ", e10);
        }
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: e */
    public void mo22084e(int i10) throws IOException {
        SysUtil.m22146m(this.f20144a);
        if (!this.f20144a.canWrite() && !this.f20144a.setWritable(true)) {
            throw new IOException("error adding " + this.f20144a.getCanonicalPath() + " write permission");
        }
        C5063n c5063n = null;
        try {
            try {
                C5063n c5063nM22142i = SysUtil.m22142i(this.f20144a, new File(this.f20144a, "dso_lock"));
                try {
                    AbstractC5065p.m22186f("fb-UnpackingSoSource", "locked dso store " + this.f20144a);
                    if (!this.f20144a.canWrite() && !this.f20144a.setWritable(true)) {
                        throw new IOException("error adding " + this.f20144a.getCanonicalPath() + " write permission");
                    }
                    if (!m22089r(c5063nM22142i, i10)) {
                        AbstractC5065p.m22184d("fb-UnpackingSoSource", "dso store is up-to-date: " + this.f20144a);
                        c5063n = c5063nM22142i;
                    }
                    if (c5063n != null) {
                        AbstractC5065p.m22186f("fb-UnpackingSoSource", "releasing dso store lock for " + this.f20144a);
                        c5063n.close();
                    } else {
                        AbstractC5065p.m22186f("fb-UnpackingSoSource", "not releasing dso store lock for " + this.f20144a + " (syncer thread started)");
                    }
                    if (!this.f20144a.canWrite() || this.f20144a.setWritable(false)) {
                        return;
                    }
                    throw new IOException("error removing " + this.f20144a.getCanonicalPath() + " write permission");
                } catch (Throwable th) {
                    th = th;
                    c5063n = c5063nM22142i;
                    if (c5063n != null) {
                        AbstractC5065p.m22186f("fb-UnpackingSoSource", "releasing dso store lock for " + this.f20144a);
                        c5063n.close();
                    } else {
                        AbstractC5065p.m22186f("fb-UnpackingSoSource", "not releasing dso store lock for " + this.f20144a + " (syncer thread started)");
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (!this.f20144a.canWrite() || this.f20144a.setWritable(false)) {
                    throw th2;
                }
                throw new IOException("error removing " + this.f20144a.getCanonicalPath() + " write permission");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: k */
    protected boolean m22093k(byte[] bArr) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.f20144a, "dso_deps"), "rw");
            try {
                if (randomAccessFile.length() != 0) {
                    int length = (int) randomAccessFile.length();
                    byte[] bArr2 = new byte[length];
                    if (randomAccessFile.read(bArr2) == length) {
                        boolean zM22094l = m22094l(bArr2, bArr);
                        randomAccessFile.close();
                        return zM22094l;
                    }
                    AbstractC5065p.m22186f("fb-UnpackingSoSource", "short read of so store deps file: marking unclean");
                }
                randomAccessFile.close();
                return true;
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            AbstractC5065p.m22188h("fb-UnpackingSoSource", "failed to compare whether deps changed", e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: l */
    protected boolean m22094l(byte[] bArr, byte[] bArr2) {
        return !Arrays.equals(bArr, bArr2);
    }

    /* JADX INFO: renamed from: n */
    protected byte[] mo22095n() {
        Parcel parcelObtain = Parcel.obtain();
        e eVarMo22097q = mo22097q();
        try {
            c[] cVarArrMo22102g = eVarMo22097q.mo22102g();
            parcelObtain.writeInt(cVarArrMo22102g.length);
            for (c cVar : cVarArrMo22102g) {
                parcelObtain.writeString(cVar.f20114a);
                parcelObtain.writeString(cVar.f20115b);
            }
            eVarMo22097q.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            if (eVarMo22097q != null) {
                try {
                    eVarMo22097q.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    public c[] mo22096o() {
        e eVarMo22097q = mo22097q();
        try {
            c[] cVarArrMo22102g = eVarMo22097q.mo22102g();
            eVarMo22097q.close();
            return cVarArrMo22102g;
        } catch (Throwable th) {
            if (eVarMo22097q != null) {
                try {
                    eVarMo22097q.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    protected abstract e mo22097q();

    /* JADX INFO: renamed from: t */
    public void m22098t(String[] strArr) {
        this.f20108e = strArr;
    }

    protected AbstractC5048G(Context context, String str) {
        this(context, str, true);
    }

    /* JADX INFO: renamed from: com.facebook.soloader.G$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static abstract class e implements Closeable {
        protected e() {
        }

        /* JADX INFO: renamed from: c */
        public void m22101c(d dVar, byte[] bArr, File file) {
            AbstractC5065p.m22184d("fb-UnpackingSoSource", "extracting DSO " + dVar.m22100g().f20114a);
            File file2 = new File(file, dVar.m22100g().f20114a);
            try {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        int iAvailable = dVar.available();
                        if (iAvailable > 1) {
                            SysUtil.m22137d(randomAccessFile.getFD(), iAvailable);
                        }
                        SysUtil.m22134a(randomAccessFile, dVar.f20117b, Api.BaseClientBuilder.API_PRIORITY_OTHER, bArr);
                        randomAccessFile.setLength(randomAccessFile.getFilePointer());
                        if (!file2.setExecutable(true, false)) {
                            throw new IOException("cannot make file executable: " + file2);
                        }
                        randomAccessFile.close();
                        if (!file2.exists() || file2.setWritable(false)) {
                            return;
                        }
                        AbstractC5065p.m22182b("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
                    } catch (Throwable th) {
                        try {
                            randomAccessFile.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException e10) {
                    AbstractC5065p.m22182b("fb-UnpackingSoSource", "error extracting dso  " + file2 + " due to: " + e10);
                    SysUtil.m22136c(file2);
                    throw e10;
                }
            } catch (Throwable th3) {
                if (file2.exists() && !file2.setWritable(false)) {
                    AbstractC5065p.m22182b("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
                }
                throw th3;
            }
        }

        /* JADX INFO: renamed from: g */
        public abstract c[] mo22102g();

        /* JADX INFO: renamed from: h */
        public abstract void mo22103h(File file);

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
