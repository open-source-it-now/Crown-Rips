package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.concurrent.futures.C3510e;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.profileinstaller.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3804n {

    /* JADX INFO: renamed from: a */
    private static final C3510e f15069a = C3510e.m14244k();

    /* JADX INFO: renamed from: b */
    private static final Object f15070b = new Object();

    /* JADX INFO: renamed from: c */
    private static c f15071c = null;

    /* JADX INFO: renamed from: androidx.profileinstaller.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static PackageInfo m16485a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {

        /* JADX INFO: renamed from: a */
        final int f15072a;

        /* JADX INFO: renamed from: b */
        final int f15073b;

        /* JADX INFO: renamed from: c */
        final long f15074c;

        /* JADX INFO: renamed from: d */
        final long f15075d;

        b(int i10, int i11, long j10, long j11) {
            this.f15072a = i10;
            this.f15073b = i11;
            this.f15074c = j10;
            this.f15075d = j11;
        }

        /* JADX INFO: renamed from: a */
        static b m16486a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m16487b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f15072a);
                dataOutputStream.writeInt(this.f15073b);
                dataOutputStream.writeLong(this.f15074c);
                dataOutputStream.writeLong(this.f15075d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f15073b == bVar.f15073b && this.f15074c == bVar.f15074c && this.f15072a == bVar.f15072a && this.f15075d == bVar.f15075d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f15073b), Long.valueOf(this.f15074c), Integer.valueOf(this.f15072a), Long.valueOf(this.f15075d));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.n$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {

        /* JADX INFO: renamed from: a */
        final int f15076a;

        /* JADX INFO: renamed from: b */
        private final boolean f15077b;

        /* JADX INFO: renamed from: c */
        private final boolean f15078c;

        c(int i10, boolean z10, boolean z11) {
            this.f15076a = i10;
            this.f15078c = z11;
            this.f15077b = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m16482a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.m16485a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    private static c m16483b(int i10, boolean z10, boolean z11) {
        c cVar = new c(i10, z10, z11);
        f15071c = cVar;
        f15069a.set(cVar);
        return f15071c;
    }

    /* JADX INFO: renamed from: c */
    static c m16484c(Context context, boolean z10) {
        b bVarM16486a;
        int i10;
        c cVar;
        if (!z10 && (cVar = f15071c) != null) {
            return cVar;
        }
        synchronized (f15070b) {
            if (!z10) {
                try {
                    c cVar2 = f15071c;
                    if (cVar2 != null) {
                        return cVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i11 = 0;
            if (Build.VERSION.SDK_INT == 30) {
                return m16483b(262144, false, false);
            }
            File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
            long length = file.length();
            boolean z11 = file.exists() && length > 0;
            File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
            long length2 = file2.length();
            boolean z12 = file2.exists() && length2 > 0;
            try {
                long jM16482a = m16482a(context);
                File file3 = new File(context.getFilesDir(), "profileInstalled");
                if (file3.exists()) {
                    try {
                        bVarM16486a = b.m16486a(file3);
                    } catch (IOException unused) {
                        return m16483b(131072, z11, z12);
                    }
                } else {
                    bVarM16486a = null;
                }
                if (bVarM16486a != null && bVarM16486a.f15074c == jM16482a && (i10 = bVarM16486a.f15073b) != 2) {
                    i11 = i10;
                } else if (z11) {
                    i11 = 1;
                } else if (z12) {
                    i11 = 2;
                }
                if (z10 && z12 && i11 != 1) {
                    i11 = 2;
                }
                if (bVarM16486a != null && bVarM16486a.f15073b == 2 && i11 == 1 && length < bVarM16486a.f15075d) {
                    i11 = 3;
                }
                int i12 = i11;
                b bVar = new b(1, i12, jM16482a, length2);
                if (bVarM16486a == null || !bVarM16486a.equals(bVar)) {
                    try {
                        bVar.m16487b(file3);
                    } catch (IOException unused2) {
                        i12 = 196608;
                    }
                }
                return m16483b(i12, z11, z12);
            } catch (PackageManager.NameNotFoundException unused3) {
                return m16483b(65536, z11, z12);
            }
        }
    }
}
