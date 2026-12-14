package p383f6;

import android.util.Log;

/* JADX INFO: renamed from: f6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6481b implements InterfaceC6482c {

    /* JADX INFO: renamed from: f6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f25021a;

        static {
            int[] iArr = new int[EnumC6480a.values().length];
            f25021a = iArr;
            try {
                iArr[EnumC6480a.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25021a[EnumC6480a.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25021a[EnumC6480a.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25021a[EnumC6480a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25021a[EnumC6480a.FATAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // p383f6.InterfaceC6482c
    /* JADX INFO: renamed from: a */
    public boolean mo27580a() {
        return true;
    }

    @Override // p383f6.InterfaceC6482c
    /* JADX INFO: renamed from: b */
    public void mo27581b(EnumC6480a enumC6480a, String str, String str2, String str3) {
        String str4 = String.format("OptimoveSDK-%s/%s", str, str2);
        int i10 = a.f25021a[enumC6480a.ordinal()];
        if (i10 == 1) {
            Log.d(str4, str3);
            return;
        }
        if (i10 == 2) {
            Log.i(str4, str3);
            return;
        }
        if (i10 == 3) {
            Log.w(str4, str3);
        } else if (i10 == 4) {
            Log.e(str4, str3);
        } else {
            if (i10 != 5) {
                return;
            }
            Log.wtf(str4, str3);
        }
    }
}
