package p339c1;

/* JADX INFO: renamed from: c1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4059c {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");


    /* JADX INFO: renamed from: a */
    public final String f16699a;

    EnumC4059c(String str) {
        this.f16699a = str;
    }

    /* JADX INFO: renamed from: b */
    public String m18359b() {
        return ".temp" + this.f16699a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f16699a;
    }
}
