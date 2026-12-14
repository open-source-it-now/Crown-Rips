package p356d6;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p383f6.AbstractC6483d;

/* JADX INFO: renamed from: d6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6019c {
    /* JADX INFO: renamed from: a */
    public static String m25604a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes(StandardCharsets.ISO_8859_1), 0, str.length());
            return m25605b(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            AbstractC6483d.m27584c("SHA1", new Object[0]);
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m25605b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            int i10 = (b10 >>> 4) & 15;
            int i11 = 0;
            while (true) {
                sb2.append((char) ((i10 < 0 || i10 > 9) ? i10 + 87 : i10 + 48));
                i10 = b10 & 15;
                int i12 = i11 + 1;
                if (i11 >= 1) {
                    break;
                }
                i11 = i12;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static long m25606c() {
        return TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: d */
    public static Object m25607d(String str, String str2, Object obj) {
        try {
            return Class.forName(str.concat(".BuildConfig")).getDeclaredField(str2).get(null);
        } catch (ClassNotFoundException unused) {
            AbstractC6483d.m27583b("getBuildConfig failed due to: failed to find App BuildConfig class", new Object[0]);
            return obj;
        } catch (IllegalAccessException unused2) {
            AbstractC6483d.m27583b("getBuildConfig failed due to: failed to get value of optimove flag", new Object[0]);
            return obj;
        } catch (NoSuchFieldException unused3) {
            AbstractC6483d.m27583b("getBuildConfig failed due to: failed to find Optimove SDK flag %s in BuildConfig class", str2);
            return obj;
        } catch (Throwable th) {
            AbstractC6483d.m27584c("getBuildConfig failed due to: %s", th.getMessage());
            return obj;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m25608e(String str) {
        return str == null ? "prod" : (String) m25607d(str, "OPTIMOVE_SDK_RUNTIME_ENV", "prod");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m25609f(String str) {
        return str == null || str.trim().isEmpty();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m25610g(String str) {
        if (m25609f(str)) {
            return true;
        }
        String lowerCase = str.trim().toLowerCase();
        return lowerCase.equals("null") || lowerCase.equals("undefined") || lowerCase.equals(DevicePublicKeyStringDef.NONE) || lowerCase.contains("undefine");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m25611h() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null && looperMyLooper.equals(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: i */
    public static boolean m25612i(String str) {
        return Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", 2).matcher(str).find();
    }

    /* JADX INFO: renamed from: j */
    public static void m25613j(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }
}
