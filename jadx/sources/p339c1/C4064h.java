package p339c1;

import android.content.Context;
import android.util.Pair;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import p217S0.AbstractC2287u;
import p217S0.C2258U;
import p217S0.C2277k;
import p378f1.AbstractC6407e;

/* JADX INFO: renamed from: c1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4064h {

    /* JADX INFO: renamed from: a */
    private final C4063g f16701a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4062f f16702b;

    /* JADX INFO: renamed from: c1.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f16703a;

        static {
            int[] iArr = new int[EnumC4059c.values().length];
            f16703a = iArr;
            try {
                iArr[EnumC4059c.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16703a[EnumC4059c.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C4064h(C4063g c4063g, InterfaceC4062f interfaceC4062f) {
        this.f16701a = c4063g;
        this.f16702b = interfaceC4062f;
    }

    /* JADX INFO: renamed from: a */
    private C2277k m18367a(Context context, String str, String str2) {
        C4063g c4063g;
        Pair pairM18364a;
        C2258U c2258uM8917F;
        if (str2 == null || (c4063g = this.f16701a) == null || (pairM18364a = c4063g.m18364a(str)) == null) {
            return null;
        }
        EnumC4059c enumC4059c = (EnumC4059c) pairM18364a.first;
        InputStream inputStream = (InputStream) pairM18364a.second;
        int i10 = a.f16703a[enumC4059c.ordinal()];
        if (i10 == 1) {
            c2258uM8917F = AbstractC2287u.m8917F(context, new ZipInputStream(inputStream), str2);
        } else if (i10 != 2) {
            c2258uM8917F = AbstractC2287u.m8943r(inputStream, str2);
        } else {
            try {
                c2258uM8917F = AbstractC2287u.m8943r(new GZIPInputStream(inputStream), str2);
            } catch (IOException e10) {
                c2258uM8917F = new C2258U((Throwable) e10);
            }
        }
        if (c2258uM8917F.m8818b() != null) {
            return (C2277k) c2258uM8917F.m8818b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private C2258U m18368b(Context context, String str, String str2) {
        C2258U c2258u;
        AbstractC6407e.m27304a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC4060d interfaceC4060dMo18357a = this.f16702b.mo18357a(str);
                if (interfaceC4060dMo18357a.isSuccessful()) {
                    c2258u = m18370e(context, str, interfaceC4060dMo18357a.mo18356L0(), interfaceC4060dMo18357a.mo18354A0(), str2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Completed fetch from network. Success: ");
                    sb2.append(c2258u.m8818b() != null);
                    AbstractC6407e.m27304a(sb2.toString());
                } else {
                    c2258u = new C2258U((Throwable) new IllegalArgumentException(interfaceC4060dMo18357a.mo18355E0()));
                }
                try {
                    interfaceC4060dMo18357a.close();
                    return c2258u;
                } catch (IOException e10) {
                    AbstractC6407e.m27307d("LottieFetchResult close failed ", e10);
                    return c2258u;
                }
            } catch (Exception e11) {
                C2258U c2258u2 = new C2258U((Throwable) e11);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e12) {
                        AbstractC6407e.m27307d("LottieFetchResult close failed ", e12);
                    }
                }
                return c2258u2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                closeable.close();
                throw th;
            } catch (IOException e13) {
                AbstractC6407e.m27307d("LottieFetchResult close failed ", e13);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private C2258U m18369d(String str, InputStream inputStream, String str2) {
        C4063g c4063g;
        return (str2 == null || (c4063g = this.f16701a) == null) ? AbstractC2287u.m8943r(new GZIPInputStream(inputStream), null) : AbstractC2287u.m8943r(new GZIPInputStream(new FileInputStream(c4063g.m18366g(str, inputStream, EnumC4059c.GZIP))), str);
    }

    /* JADX INFO: renamed from: e */
    private C2258U m18370e(Context context, String str, InputStream inputStream, String str2, String str3) {
        C2258U c2258uM18372g;
        EnumC4059c enumC4059c;
        C4063g c4063g;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            AbstractC6407e.m27304a("Handling zip response.");
            EnumC4059c enumC4059c2 = EnumC4059c.ZIP;
            c2258uM18372g = m18372g(context, str, inputStream, str3);
            enumC4059c = enumC4059c2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            AbstractC6407e.m27304a("Handling gzip response.");
            enumC4059c = EnumC4059c.GZIP;
            c2258uM18372g = m18369d(str, inputStream, str3);
        } else {
            AbstractC6407e.m27304a("Received json response.");
            enumC4059c = EnumC4059c.JSON;
            c2258uM18372g = m18371f(str, inputStream, str3);
        }
        if (str3 != null && c2258uM18372g.m8818b() != null && (c4063g = this.f16701a) != null) {
            c4063g.m18365f(str, enumC4059c);
        }
        return c2258uM18372g;
    }

    /* JADX INFO: renamed from: f */
    private C2258U m18371f(String str, InputStream inputStream, String str2) {
        C4063g c4063g;
        return (str2 == null || (c4063g = this.f16701a) == null) ? AbstractC2287u.m8943r(inputStream, null) : AbstractC2287u.m8943r(new FileInputStream(c4063g.m18366g(str, inputStream, EnumC4059c.JSON).getAbsolutePath()), str);
    }

    /* JADX INFO: renamed from: g */
    private C2258U m18372g(Context context, String str, InputStream inputStream, String str2) {
        C4063g c4063g;
        return (str2 == null || (c4063g = this.f16701a) == null) ? AbstractC2287u.m8917F(context, new ZipInputStream(inputStream), null) : AbstractC2287u.m8917F(context, new ZipInputStream(new FileInputStream(c4063g.m18366g(str, inputStream, EnumC4059c.ZIP))), str);
    }

    /* JADX INFO: renamed from: c */
    public C2258U m18373c(Context context, String str, String str2) {
        C2277k c2277kM18367a = m18367a(context, str, str2);
        if (c2277kM18367a != null) {
            return new C2258U(c2277kM18367a);
        }
        AbstractC6407e.m27304a("Animation for " + str + " not found in cache. Fetching from network.");
        return m18368b(context, str, str2);
    }
}
