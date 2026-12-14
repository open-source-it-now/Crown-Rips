package p554t2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p442k2.InterfaceC7838d;

/* JADX INFO: renamed from: t2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9033a implements InterfaceC9034b {

    /* JADX INFO: renamed from: c */
    public static final a f33887c = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC7838d f33888a;

    /* JADX INFO: renamed from: b */
    private long f33889b;

    /* JADX INFO: renamed from: t2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C9033a(InterfaceC7838d animationInformation) {
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        this.f33888a = animationInformation;
        this.f33889b = -1L;
    }

    @Override // p554t2.InterfaceC9034b
    /* JADX INFO: renamed from: a */
    public long mo38732a(long j10) {
        long jM38735d = m38735d();
        long jMo34038j = 0;
        if (jM38735d == 0) {
            return -1L;
        }
        if (!m38736e() && j10 / jM38735d >= this.f33888a.mo34035b()) {
            return -1L;
        }
        long j11 = j10 % jM38735d;
        int iMo34034a = this.f33888a.mo34034a();
        for (int i10 = 0; i10 < iMo34034a && jMo34038j <= j11; i10++) {
            jMo34038j += (long) this.f33888a.mo34038j(i10);
        }
        return j10 + (jMo34038j - j11);
    }

    @Override // p554t2.InterfaceC9034b
    /* JADX INFO: renamed from: b */
    public int mo38733b(long j10, long j11) {
        long jM38735d = m38735d();
        if (jM38735d == 0) {
            return m38734c(0L);
        }
        if (m38736e() || j10 / jM38735d < this.f33888a.mo34035b()) {
            return m38734c(j10 % jM38735d);
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final int m38734c(long j10) {
        int i10 = 0;
        long jMo34038j = 0;
        while (true) {
            jMo34038j += (long) this.f33888a.mo34038j(i10);
            int i11 = i10 + 1;
            if (j10 < jMo34038j) {
                return i10;
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public long m38735d() {
        long j10 = this.f33889b;
        if (j10 != -1) {
            return j10;
        }
        this.f33889b = 0L;
        int iMo34034a = this.f33888a.mo34034a();
        for (int i10 = 0; i10 < iMo34034a; i10++) {
            this.f33889b += (long) this.f33888a.mo34038j(i10);
        }
        return this.f33889b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m38736e() {
        return this.f33888a.mo34035b() == 0;
    }
}
