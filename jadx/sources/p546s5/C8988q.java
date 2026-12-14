package p546s5;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: s5.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8988q {

    /* JADX INFO: renamed from: a */
    private final AbstractC8993v f33742a;

    /* JADX INFO: renamed from: b */
    private boolean f33743b;

    /* JADX INFO: renamed from: c */
    private long f33744c;

    /* JADX INFO: renamed from: d */
    private long f33745d;

    /* JADX INFO: renamed from: s5.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33746a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f33746a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33746a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33746a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33746a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33746a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33746a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33746a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    C8988q(AbstractC8993v abstractC8993v) {
        this.f33742a = (AbstractC8993v) AbstractC8985n.m38505k(abstractC8993v, "ticker");
    }

    /* JADX INFO: renamed from: a */
    private static String m38530a(TimeUnit timeUnit) {
        switch (a.f33746a[timeUnit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "min";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: b */
    private static TimeUnit m38531b(long j10) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(j10, timeUnit2) > 0) {
            return timeUnit;
        }
        TimeUnit timeUnit3 = TimeUnit.HOURS;
        if (timeUnit3.convert(j10, timeUnit2) > 0) {
            return timeUnit3;
        }
        TimeUnit timeUnit4 = TimeUnit.MINUTES;
        if (timeUnit4.convert(j10, timeUnit2) > 0) {
            return timeUnit4;
        }
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        if (timeUnit5.convert(j10, timeUnit2) > 0) {
            return timeUnit5;
        }
        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
        if (timeUnit6.convert(j10, timeUnit2) > 0) {
            return timeUnit6;
        }
        TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
        return timeUnit7.convert(j10, timeUnit2) > 0 ? timeUnit7 : timeUnit2;
    }

    /* JADX INFO: renamed from: c */
    public static C8988q m38532c(AbstractC8993v abstractC8993v) {
        return new C8988q(abstractC8993v).m38534e();
    }

    /* JADX INFO: renamed from: d */
    private long m38533d() {
        return this.f33743b ? (this.f33742a.read() - this.f33745d) + this.f33744c : this.f33744c;
    }

    /* JADX INFO: renamed from: e */
    public C8988q m38534e() {
        AbstractC8985n.m38511q(!this.f33743b, "This stopwatch is already running.");
        this.f33743b = true;
        this.f33745d = this.f33742a.read();
        return this;
    }

    public String toString() {
        long jM38533d = m38533d();
        TimeUnit timeUnitM38531b = m38531b(jM38533d);
        String strM38490b = AbstractC8984m.m38490b(jM38533d / TimeUnit.NANOSECONDS.convert(1L, timeUnitM38531b));
        String strM38530a = m38530a(timeUnitM38531b);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM38490b).length() + 1 + String.valueOf(strM38530a).length());
        sb2.append(strM38490b);
        sb2.append(" ");
        sb2.append(strM38530a);
        return sb2.toString();
    }
}
