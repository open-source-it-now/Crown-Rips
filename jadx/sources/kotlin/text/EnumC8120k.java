package kotlin.text;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: kotlin.text.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8120k {
    IGNORE_CASE(2, 0, 2, null),
    MULTILINE(8, 0, 2, null),
    LITERAL(16, 0, 2, null),
    UNIX_LINES(1, 0, 2, null),
    COMMENTS(4, 0, 2, null),
    DOT_MATCHES_ALL(32, 0, 2, null),
    CANON_EQ(128, 0, 2, null);


    /* JADX INFO: renamed from: q */
    private static final /* synthetic */ EnumEntries f30939q = AbstractC8800a.m37687a(m34990a());

    /* JADX INFO: renamed from: a */
    private final int f30940a;

    /* JADX INFO: renamed from: b */
    private final int f30941b;

    EnumC8120k(int i10, int i11) {
        this.f30940a = i10;
        this.f30941b = i11;
    }

    /* JADX INFO: renamed from: b */
    public int m34991b() {
        return this.f30940a;
    }

    /* synthetic */ EnumC8120k(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i12 & 2) != 0 ? i10 : i11);
    }
}
