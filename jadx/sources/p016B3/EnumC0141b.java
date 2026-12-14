package p016B3;

import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: B3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0141b {
    CONSOLE("console"),
    MEMORY("heap-profiler"),
    NETWORK("network"),
    PERFORMANCE("timeline"),
    REACT_COMPONENTS("react-devtools-components"),
    REACT_PROFILER("react-devtools-profiler"),
    SOURCES("sources"),
    WELCOME("rn-welcome");


    /* JADX INFO: renamed from: q */
    private static final /* synthetic */ EnumEntries f534q = AbstractC8800a.m37687a(m572a());

    /* JADX INFO: renamed from: a */
    private final String f535a;

    EnumC0141b(String str) {
        this.f535a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f535a;
    }
}
