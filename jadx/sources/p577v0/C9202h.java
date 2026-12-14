package p577v0;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: v0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9202h extends C9201g implements InterfaceC9097k {

    /* JADX INFO: renamed from: b */
    private final SQLiteStatement f34559b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9202h(SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f34559b = delegate;
    }

    @Override // p565u0.InterfaceC9097k
    /* JADX INFO: renamed from: B1 */
    public long mo37274B1() {
        return this.f34559b.executeInsert();
    }

    @Override // p565u0.InterfaceC9097k
    /* JADX INFO: renamed from: R */
    public int mo37276R() {
        return this.f34559b.executeUpdateDelete();
    }
}
