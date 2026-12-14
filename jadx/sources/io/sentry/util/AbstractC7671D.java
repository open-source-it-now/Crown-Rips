package io.sentry.util;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.util.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7671D {

    /* JADX INFO: renamed from: a */
    private static final Charset f29827a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b */
    private static final Pattern f29828b = Pattern.compile("[\\W_]+");

    /* JADX INFO: renamed from: a */
    public static String m33339a(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            try {
                return new StringBuilder(new BigInteger(1, MessageDigest.getInstance("SHA-1").digest(str.getBytes(f29827a))).toString(16)).toString();
            } catch (NoSuchAlgorithmException e10) {
                iLogger.mo30529b(EnumC7422f3.INFO, "SHA-1 isn't available to calculate the hash.", e10);
            } catch (Throwable th) {
                iLogger.mo30530c(EnumC7422f3.INFO, "string: %s could not calculate its hash", th, str);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m33340b(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        String[] strArrSplit = f29828b.split(str, -1);
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArrSplit) {
            sb2.append(m33341c(str2));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m33341c(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        String strSubstring = str.substring(0, 1);
        Locale locale = Locale.ROOT;
        sb2.append(strSubstring.toUpperCase(locale));
        sb2.append(str.substring(1).toLowerCase(locale));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m33342d(String str) {
        int i10;
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".");
        return (iLastIndexOf < 0 || str.length() <= (i10 = iLastIndexOf + 1)) ? str : str.substring(i10);
    }

    /* JADX INFO: renamed from: e */
    public static String m33343e(String str) {
        return str.equals("0000-0000") ? "00000000-0000-0000-0000-000000000000" : str;
    }

    /* JADX INFO: renamed from: f */
    public static String m33344f(String str, String str2) {
        return (str == null || str2 == null || !str.startsWith(str2) || !str.endsWith(str2)) ? str : str.substring(str2.length(), str.length() - str2.length());
    }

    /* JADX INFO: renamed from: g */
    public static String m33345g(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }
}
