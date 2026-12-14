package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p181P0.InterfaceC1894a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a */
    private UUID f16015a;

    /* JADX INFO: renamed from: b */
    private C3926e f16016b;

    /* JADX INFO: renamed from: c */
    private Set f16017c;

    /* JADX INFO: renamed from: d */
    private C3921a f16018d;

    /* JADX INFO: renamed from: e */
    private int f16019e;

    /* JADX INFO: renamed from: f */
    private Executor f16020f;

    /* JADX INFO: renamed from: g */
    private InterfaceC1894a f16021g;

    /* JADX INFO: renamed from: h */
    private AbstractC3966z f16022h;

    /* JADX INFO: renamed from: i */
    private InterfaceC3959s f16023i;

    /* JADX INFO: renamed from: j */
    private InterfaceC3930i f16024j;

    /* JADX INFO: renamed from: androidx.work.WorkerParameters$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3921a {

        /* JADX INFO: renamed from: a */
        public List f16025a;

        /* JADX INFO: renamed from: b */
        public List f16026b;

        /* JADX INFO: renamed from: c */
        public Network f16027c;

        public C3921a() {
            List list = Collections.EMPTY_LIST;
            this.f16025a = list;
            this.f16026b = list;
        }
    }

    public WorkerParameters(UUID uuid, C3926e c3926e, Collection collection, C3921a c3921a, int i10, Executor executor, InterfaceC1894a interfaceC1894a, AbstractC3966z abstractC3966z, InterfaceC3959s interfaceC3959s, InterfaceC3930i interfaceC3930i) {
        this.f16015a = uuid;
        this.f16016b = c3926e;
        this.f16017c = new HashSet(collection);
        this.f16018d = c3921a;
        this.f16019e = i10;
        this.f16020f = executor;
        this.f16021g = interfaceC1894a;
        this.f16022h = abstractC3966z;
        this.f16023i = interfaceC3959s;
        this.f16024j = interfaceC3930i;
    }

    /* JADX INFO: renamed from: a */
    public Executor m17783a() {
        return this.f16020f;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC3930i m17784b() {
        return this.f16024j;
    }

    /* JADX INFO: renamed from: c */
    public UUID m17785c() {
        return this.f16015a;
    }

    /* JADX INFO: renamed from: d */
    public C3926e m17786d() {
        return this.f16016b;
    }

    /* JADX INFO: renamed from: e */
    public Network m17787e() {
        return this.f16018d.f16027c;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC3959s m17788f() {
        return this.f16023i;
    }

    /* JADX INFO: renamed from: g */
    public int m17789g() {
        return this.f16019e;
    }

    /* JADX INFO: renamed from: h */
    public Set m17790h() {
        return this.f16017c;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC1894a m17791i() {
        return this.f16021g;
    }

    /* JADX INFO: renamed from: j */
    public List m17792j() {
        return this.f16018d.f16025a;
    }

    /* JADX INFO: renamed from: k */
    public List m17793k() {
        return this.f16018d.f16026b;
    }

    /* JADX INFO: renamed from: l */
    public AbstractC3966z m17794l() {
        return this.f16022h;
    }
}
