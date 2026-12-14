package p158N1;

import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p098I1.AbstractC0929p;

/* JADX INFO: renamed from: N1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1696a {

    /* JADX INFO: renamed from: h */
    private static C1696a f5567h;

    /* JADX INFO: renamed from: i */
    private static final long f5568i = TimeUnit.MINUTES.toMillis(2);

    /* JADX INFO: renamed from: b */
    private volatile File f5570b;

    /* JADX INFO: renamed from: d */
    private volatile File f5572d;

    /* JADX INFO: renamed from: e */
    private long f5573e;

    /* JADX INFO: renamed from: a */
    private volatile StatFs f5569a = null;

    /* JADX INFO: renamed from: c */
    private volatile StatFs f5571c = null;

    /* JADX INFO: renamed from: g */
    private volatile boolean f5575g = false;

    /* JADX INFO: renamed from: f */
    private final Lock f5574f = new ReentrantLock();

    /* JADX INFO: renamed from: N1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        INTERNAL,
        EXTERNAL
    }

    protected C1696a() {
    }

    /* JADX INFO: renamed from: a */
    protected static StatFs m6548a(String str) {
        return new StatFs(str);
    }

    /* JADX INFO: renamed from: b */
    private void m6549b() {
        if (this.f5575g) {
            return;
        }
        this.f5574f.lock();
        try {
            if (!this.f5575g) {
                this.f5570b = Environment.getDataDirectory();
                this.f5572d = Environment.getExternalStorageDirectory();
                m6552g();
                this.f5575g = true;
            }
        } finally {
            this.f5574f.unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    public static synchronized C1696a m6550d() {
        try {
            if (f5567h == null) {
                f5567h = new C1696a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5567h;
    }

    /* JADX INFO: renamed from: e */
    private void m6551e() {
        if (this.f5574f.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - this.f5573e > f5568i) {
                    m6552g();
                }
            } finally {
                this.f5574f.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m6552g() {
        this.f5569a = m6553h(this.f5569a, this.f5570b);
        this.f5571c = m6553h(this.f5571c, this.f5572d);
        this.f5573e = SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: h */
    private StatFs m6553h(StatFs statFs, File file) {
        if (file != null && file.exists()) {
            try {
                if (statFs == null) {
                    return m6548a(file.getAbsolutePath());
                }
                statFs.restat(file.getAbsolutePath());
                return statFs;
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                throw AbstractC0929p.m3514a(th);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public long m6554c(a aVar) {
        m6549b();
        m6551e();
        StatFs statFs = aVar == a.INTERNAL ? this.f5569a : this.f5571c;
        if (statFs != null) {
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: f */
    public boolean m6555f(a aVar, long j10) {
        m6549b();
        long jM6554c = m6554c(aVar);
        return jM6554c <= 0 || jM6554c < j10;
    }
}
