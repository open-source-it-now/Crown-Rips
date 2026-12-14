package p127K6;

import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: K6.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1242q {
    INITIALIZED(0),
    STARTED(1),
    RESPONSE_RECEIVED(2),
    BODY_COMPLETED(3),
    BODY_STREAMING_STARTED(4),
    BODY_STREAMING_CANCELED(5),
    ERROR_RECEIVED(6);


    /* JADX INFO: renamed from: p */
    private static final /* synthetic */ EnumEntries f4090p = AbstractC8800a.m37687a(m4662a());

    /* JADX INFO: renamed from: a */
    private final int f4091a;

    EnumC1242q(int i10) {
        this.f4091a = i10;
    }

    /* JADX INFO: renamed from: b */
    public final int m4663b() {
        return this.f4091a;
    }
}
