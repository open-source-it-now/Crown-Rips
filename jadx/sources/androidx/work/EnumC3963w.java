package androidx.work;

/* JADX INFO: renamed from: androidx.work.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3963w {
    ENQUEUED,
    RUNNING,
    SUCCEEDED,
    FAILED,
    BLOCKED,
    CANCELLED;

    /* JADX INFO: renamed from: a */
    public boolean m18000a() {
        return this == SUCCEEDED || this == FAILED || this == CANCELLED;
    }
}
