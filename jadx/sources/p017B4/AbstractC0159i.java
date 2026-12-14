package p017B4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: B4.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0159i {

    /* JADX INFO: renamed from: B4.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public final a m672a(String str, int i10) {
            mo632e().put(str, String.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m673b(String str, long j10) {
            mo632e().put(str, String.valueOf(j10));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m674c(String str, String str2) {
            mo632e().put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public abstract AbstractC0159i mo631d();

        /* JADX INFO: renamed from: e */
        protected abstract Map mo632e();

        /* JADX INFO: renamed from: f */
        protected abstract a mo633f(Map map);

        /* JADX INFO: renamed from: g */
        public abstract a mo634g(Integer num);

        /* JADX INFO: renamed from: h */
        public abstract a mo635h(C0158h c0158h);

        /* JADX INFO: renamed from: i */
        public abstract a mo636i(long j10);

        /* JADX INFO: renamed from: j */
        public abstract a mo637j(String str);

        /* JADX INFO: renamed from: k */
        public abstract a mo638k(long j10);
    }

    /* JADX INFO: renamed from: a */
    public static a m666a() {
        return new C0152b.b().mo633f(new HashMap());
    }

    /* JADX INFO: renamed from: b */
    public final String m667b(String str) {
        String str2 = (String) mo625c().get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: c */
    protected abstract Map mo625c();

    /* JADX INFO: renamed from: d */
    public abstract Integer mo626d();

    /* JADX INFO: renamed from: e */
    public abstract C0158h mo627e();

    /* JADX INFO: renamed from: f */
    public abstract long mo628f();

    /* JADX INFO: renamed from: g */
    public final int m668g(String str) {
        String str2 = (String) mo625c().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: h */
    public final long m669h(String str) {
        String str2 = (String) mo625c().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    /* JADX INFO: renamed from: i */
    public final Map m670i() {
        return Collections.unmodifiableMap(mo625c());
    }

    /* JADX INFO: renamed from: j */
    public abstract String mo629j();

    /* JADX INFO: renamed from: k */
    public abstract long mo630k();

    /* JADX INFO: renamed from: l */
    public a m671l() {
        return new C0152b.b().mo637j(mo629j()).mo634g(mo626d()).mo635h(mo627e()).mo636i(mo628f()).mo638k(mo630k()).mo633f(new HashMap(mo625c()));
    }
}
