package p000A;

import android.content.pm.PackageInfo;

/* JADX INFO: renamed from: A.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0000a {

    /* JADX INFO: renamed from: A.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static long m1a(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m0a(PackageInfo packageInfo) {
        return a.m1a(packageInfo);
    }
}
