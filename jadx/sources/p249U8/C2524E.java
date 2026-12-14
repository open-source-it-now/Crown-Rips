package p249U8;

import java.util.EnumMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U8.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2524E {

    /* JADX INFO: renamed from: a */
    private final EnumMap f8980a;

    public C2524E(EnumMap defaultQualifiers) {
        Intrinsics.checkNotNullParameter(defaultQualifiers, "defaultQualifiers");
        this.f8980a = defaultQualifiers;
    }

    /* JADX INFO: renamed from: a */
    public final C2563w m9811a(EnumC2543c enumC2543c) {
        return (C2563w) this.f8980a.get(enumC2543c);
    }

    /* JADX INFO: renamed from: b */
    public final EnumMap m9812b() {
        return this.f8980a;
    }
}
