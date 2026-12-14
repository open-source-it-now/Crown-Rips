package p101I4;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p137L4.InterfaceC1310a;
import p632z4.EnumC9488e;

/* JADX INFO: renamed from: I4.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0940f {

    /* JADX INFO: renamed from: I4.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private InterfaceC1310a f2959a;

        /* JADX INFO: renamed from: b */
        private Map f2960b = new HashMap();

        /* JADX INFO: renamed from: a */
        public a m3558a(EnumC9488e enumC9488e, b bVar) {
            this.f2960b.put(enumC9488e, bVar);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public AbstractC0940f m3559b() {
            if (this.f2959a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f2960b.keySet().size() < EnumC9488e.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f2960b;
            this.f2960b = new HashMap();
            return AbstractC0940f.m3552d(this.f2959a, map);
        }

        /* JADX INFO: renamed from: c */
        public a m3560c(InterfaceC1310a interfaceC1310a) {
            this.f2959a = interfaceC1310a;
            return this;
        }
    }

    /* JADX INFO: renamed from: I4.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {

        /* JADX INFO: renamed from: I4.f$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static abstract class a {
            /* JADX INFO: renamed from: a */
            public abstract b mo3542a();

            /* JADX INFO: renamed from: b */
            public abstract a mo3543b(long j10);

            /* JADX INFO: renamed from: c */
            public abstract a mo3544c(Set set);

            /* JADX INFO: renamed from: d */
            public abstract a mo3545d(long j10);
        }

        /* JADX INFO: renamed from: a */
        public static a m3561a() {
            return new C0937c.b().mo3544c(Collections.EMPTY_SET);
        }

        /* JADX INFO: renamed from: b */
        abstract long mo3539b();

        /* JADX INFO: renamed from: c */
        abstract Set mo3540c();

        /* JADX INFO: renamed from: d */
        abstract long mo3541d();
    }

    /* JADX INFO: renamed from: I4.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* JADX INFO: renamed from: a */
    private long m3550a(int i10, long j10) {
        int i11 = i10 - 1;
        return (long) (Math.pow(3.0d, i11) * j10 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j10 > 1 ? j10 : 2L) * ((long) i11))));
    }

    /* JADX INFO: renamed from: b */
    public static a m3551b() {
        return new a();
    }

    /* JADX INFO: renamed from: d */
    static AbstractC0940f m3552d(InterfaceC1310a interfaceC1310a, Map map) {
        return new C0936b(interfaceC1310a, map);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC0940f m3553f(InterfaceC1310a interfaceC1310a) {
        return m3551b().m3558a(EnumC9488e.DEFAULT, b.m3561a().mo3543b(30000L).mo3545d(86400000L).mo3542a()).m3558a(EnumC9488e.HIGHEST, b.m3561a().mo3543b(1000L).mo3545d(86400000L).mo3542a()).m3558a(EnumC9488e.VERY_LOW, b.m3561a().mo3543b(86400000L).mo3545d(86400000L).mo3544c(m3554i(c.DEVICE_IDLE)).mo3542a()).m3560c(interfaceC1310a).m3559b();
    }

    /* JADX INFO: renamed from: i */
    private static Set m3554i(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    /* JADX INFO: renamed from: j */
    private void m3555j(JobInfo.Builder builder, Set set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public JobInfo.Builder m3556c(JobInfo.Builder builder, EnumC9488e enumC9488e, long j10, int i10) {
        builder.setMinimumLatency(m3557g(enumC9488e, j10, i10));
        m3555j(builder, ((b) mo3538h().get(enumC9488e)).mo3540c());
        return builder;
    }

    /* JADX INFO: renamed from: e */
    abstract InterfaceC1310a mo3537e();

    /* JADX INFO: renamed from: g */
    public long m3557g(EnumC9488e enumC9488e, long j10, int i10) {
        long jMo4911a = j10 - mo3537e().mo4911a();
        b bVar = (b) mo3538h().get(enumC9488e);
        return Math.min(Math.max(m3550a(i10, bVar.mo3539b()), jMo4911a), bVar.mo3541d());
    }

    /* JADX INFO: renamed from: h */
    abstract Map mo3538h();
}
