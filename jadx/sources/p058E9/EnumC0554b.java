package p058E9;

import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: E9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC0554b {
    ERROR_CLASS("<Error class: %s>"),
    ERROR_FUNCTION("<Error function>"),
    ERROR_SCOPE("<Error scope>"),
    ERROR_MODULE("<Error module>"),
    ERROR_PROPERTY("<Error property>"),
    ERROR_TYPE("[Error type: %s]"),
    PARENT_OF_ERROR_SCOPE("<Fake parent for error lexical scope>");


    /* JADX INFO: renamed from: p */
    private static final /* synthetic */ EnumEntries f1829p = AbstractC8800a.m37687a(m2232a());

    /* JADX INFO: renamed from: a */
    private final String f1830a;

    EnumC0554b(String str) {
        this.f1830a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m2233b() {
        return this.f1830a;
    }
}
