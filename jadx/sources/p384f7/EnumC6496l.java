package p384f7;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: f7.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6496l {
    Int8Array(0, 1, null),
    Int16Array(0, 1, null),
    Int32Array(0, 1, null),
    Uint8Array(0, 1, null),
    Uint8ClampedArray(0, 1, null),
    Uint16Array(0, 1, null),
    Uint32Array(0, 1, null),
    Float32Array(0, 1, null),
    Float64Array(0, 1, null),
    BigInt64Array(0, 1, null),
    BigUint64Array(0, 1, null);


    /* JADX INFO: renamed from: t */
    private static final /* synthetic */ EnumEntries f25103t = AbstractC8800a.m37687a(m27608a());

    /* JADX INFO: renamed from: a */
    private final int f25104a;

    EnumC6496l(int i10) {
        this.f25104a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m27609b() {
        return f25103t;
    }

    /* JADX INFO: renamed from: c */
    public final int m27610c() {
        return this.f25104a;
    }

    /* synthetic */ EnumC6496l(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC6493i.m27603b() : i10);
    }
}
