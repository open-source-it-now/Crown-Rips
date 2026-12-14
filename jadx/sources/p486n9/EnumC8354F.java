package p486n9;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: n9.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8354F {
    PLAIN { // from class: n9.F.b
        @Override // p486n9.EnumC8354F
        /* JADX INFO: renamed from: b */
        public String mo35933b(String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return string;
        }
    },
    HTML { // from class: n9.F.a
        @Override // p486n9.EnumC8354F
        /* JADX INFO: renamed from: b */
        public String mo35933b(String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return StringsKt.m35009E(StringsKt.m35009E(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };


    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ EnumEntries f31621d = AbstractC8800a.m37687a(m35932a());

    /* synthetic */ EnumC8354F(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo35933b(String str);
}
