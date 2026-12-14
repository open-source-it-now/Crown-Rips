package io.sentry;

import io.sentry.vendor.gson.internal.bind.util.AbstractC7716a;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: io.sentry.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7487l {
    /* JADX INFO: renamed from: a */
    public static long m32404a(Date date) {
        return m32412i(date.getTime());
    }

    /* JADX INFO: renamed from: b */
    public static double m32405b(Date date) {
        return m32413j(date.getTime());
    }

    /* JADX INFO: renamed from: c */
    public static BigDecimal m32406c(Double d10) {
        return BigDecimal.valueOf(d10.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: d */
    public static Date m32407d() {
        return Calendar.getInstance(AbstractC7716a.f29916a).getTime();
    }

    /* JADX INFO: renamed from: e */
    public static Date m32408e(long j10) {
        Calendar calendar = Calendar.getInstance(AbstractC7716a.f29916a);
        calendar.setTimeInMillis(j10);
        return calendar.getTime();
    }

    /* JADX INFO: renamed from: f */
    public static Date m32409f(String str) {
        try {
            return AbstractC7716a.m33518f(str, new ParsePosition(0));
        } catch (ParseException unused) {
            throw new IllegalArgumentException("timestamp is not ISO format " + str);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Date m32410g(String str) {
        try {
            return m32408e(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException("timestamp is not millis format " + str);
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m32411h(Date date) {
        return AbstractC7716a.m33514b(date, true);
    }

    /* JADX INFO: renamed from: i */
    public static long m32412i(long j10) {
        return j10 * 1000000;
    }

    /* JADX INFO: renamed from: j */
    public static double m32413j(double d10) {
        return d10 / 1000.0d;
    }

    /* JADX INFO: renamed from: k */
    public static Date m32414k(long j10) {
        return m32408e(Double.valueOf(m32415l(j10)).longValue());
    }

    /* JADX INFO: renamed from: l */
    public static double m32415l(double d10) {
        return d10 / 1000000.0d;
    }

    /* JADX INFO: renamed from: m */
    public static double m32416m(long j10) {
        return j10 / 1.0E9d;
    }

    /* JADX INFO: renamed from: n */
    public static long m32417n(long j10) {
        return j10 * 1000000000;
    }

    /* JADX INFO: renamed from: o */
    public static Date m32418o(AbstractC7523o2 abstractC7523o2) {
        if (abstractC7523o2 == null) {
            return null;
        }
        return m32419p(abstractC7523o2);
    }

    /* JADX INFO: renamed from: p */
    public static Date m32419p(AbstractC7523o2 abstractC7523o2) {
        return m32414k(abstractC7523o2.mo31898f());
    }
}
