package p153M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p130K9.AbstractC1272a;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: M8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1545e {
    ALL(null, 1, null),
    FIELD(null, 1, null),
    FILE(null, 1, null),
    PROPERTY(null, 1, null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER("set"),
    RECEIVER(null, 1, null),
    CONSTRUCTOR_PARAMETER("param"),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");


    /* JADX INFO: renamed from: s */
    private static final /* synthetic */ EnumEntries f5142s = AbstractC8800a.m37687a(m5829a());

    /* JADX INFO: renamed from: a */
    private final String f5143a;

    EnumC1545e(String str) {
        this.f5143a = str == null ? AbstractC1272a.m4786f(name()) : str;
    }

    /* JADX INFO: renamed from: b */
    public final String m5830b() {
        return this.f5143a;
    }

    /* synthetic */ EnumC1545e(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
