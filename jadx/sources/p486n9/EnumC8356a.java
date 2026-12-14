package p486n9;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: n9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8356a {
    NO_ARGUMENTS(false, false, 3, null),
    UNLESS_EMPTY(true, false, 2, null),
    ALWAYS_PARENTHESIZED(true, true);


    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ EnumEntries f31626i = AbstractC8800a.m37687a(m35940a());

    /* JADX INFO: renamed from: a */
    private final boolean f31627a;

    /* JADX INFO: renamed from: b */
    private final boolean f31628b;

    EnumC8356a(boolean z10, boolean z11) {
        this.f31627a = z10;
        this.f31628b = z11;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m35941b() {
        return this.f31627a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m35942c() {
        return this.f31628b;
    }

    /* synthetic */ EnumC8356a(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }
}
