package p319a6;

import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: a6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3224a {

    /* JADX INFO: renamed from: a */
    private long f11473a;

    /* JADX INFO: renamed from: b */
    private String f11474b;

    public AbstractC3224a() {
        this.f11473a = System.currentTimeMillis();
        this.f11474b = UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo12516a();

    /* JADX INFO: renamed from: b */
    public abstract Map mo12517b();

    /* JADX INFO: renamed from: c */
    public String m12518c() {
        return this.f11474b;
    }

    /* JADX INFO: renamed from: d */
    public long m12519d() {
        return this.f11473a;
    }

    public AbstractC3224a(long j10, String str) {
        this.f11473a = j10;
        this.f11474b = str == null ? UUID.randomUUID().toString() : str;
    }
}
