package p537r9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8892a implements Comparable {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC8892a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iCompareTo = mo9956b().compareTo(other.mo9956b());
        if (iCompareTo == 0 && !mo38026c() && other.mo38026c()) {
            return 1;
        }
        return iCompareTo;
    }

    /* JADX INFO: renamed from: b */
    public abstract EnumC8893b mo9956b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo38026c();
}
