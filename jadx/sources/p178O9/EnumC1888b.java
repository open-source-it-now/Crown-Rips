package p178O9;

import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: O9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1888b {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);


    /* JADX INFO: renamed from: p */
    private static final /* synthetic */ EnumEntries f6779p = AbstractC8800a.m37687a(m7352a());

    /* JADX INFO: renamed from: a */
    private final TimeUnit f6780a;

    EnumC1888b(TimeUnit timeUnit) {
        this.f6780a = timeUnit;
    }

    /* JADX INFO: renamed from: b */
    public final TimeUnit m7353b() {
        return this.f6780a;
    }
}
