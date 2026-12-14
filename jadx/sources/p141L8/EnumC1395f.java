package p141L8;

import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: L8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1395f {
    CLASS("class"),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");


    /* JADX INFO: renamed from: o */
    private static final /* synthetic */ EnumEntries f4603o = AbstractC8800a.m37687a(m5210a());

    /* JADX INFO: renamed from: a */
    private final String f4604a;

    EnumC1395f(String str) {
        this.f4604a = str;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5211b() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
