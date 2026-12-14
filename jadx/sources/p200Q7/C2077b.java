package p200Q7;

import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2077b {

    /* JADX INFO: renamed from: a */
    private String f7187a;

    /* JADX INFO: renamed from: b */
    private String f7188b;

    /* JADX INFO: renamed from: c */
    private Date f7189c;

    /* JADX INFO: renamed from: d */
    private String f7190d;

    /* JADX INFO: renamed from: e */
    private long f7191e;

    public C2077b(String key, String value, Date lastUpdated, String scopeKey) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(lastUpdated, "lastUpdated");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        this.f7187a = key;
        this.f7188b = value;
        this.f7189c = lastUpdated;
        this.f7190d = scopeKey;
    }

    /* JADX INFO: renamed from: a */
    public final long m8033a() {
        return this.f7191e;
    }

    /* JADX INFO: renamed from: b */
    public final String m8034b() {
        return this.f7187a;
    }

    /* JADX INFO: renamed from: c */
    public final Date m8035c() {
        return this.f7189c;
    }

    /* JADX INFO: renamed from: d */
    public final String m8036d() {
        return this.f7190d;
    }

    /* JADX INFO: renamed from: e */
    public final String m8037e() {
        return this.f7188b;
    }

    /* JADX INFO: renamed from: f */
    public final void m8038f(long j10) {
        this.f7191e = j10;
    }
}
