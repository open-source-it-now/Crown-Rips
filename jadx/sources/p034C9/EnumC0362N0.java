package p034C9;

import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: C9.N0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC0362N0 {
    INVARIANT("", true, true, 0),
    IN_VARIANCE("in", true, false, -1),
    OUT_VARIANCE("out", false, true, 1);


    /* JADX INFO: renamed from: o */
    private static final /* synthetic */ EnumEntries f1341o = AbstractC8800a.m37687a(m1380a());

    /* JADX INFO: renamed from: a */
    private final String f1342a;

    /* JADX INFO: renamed from: b */
    private final boolean f1343b;

    /* JADX INFO: renamed from: c */
    private final boolean f1344c;

    /* JADX INFO: renamed from: d */
    private final int f1345d;

    EnumC0362N0(String str, boolean z10, boolean z11, int i10) {
        this.f1342a = str;
        this.f1343b = z10;
        this.f1344c = z11;
        this.f1345d = i10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1381b() {
        return this.f1344c;
    }

    /* JADX INFO: renamed from: c */
    public final String m1382c() {
        return this.f1342a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f1342a;
    }
}
