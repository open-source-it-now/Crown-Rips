package p506p2;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import p146M1.AbstractC1460a;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: p2.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8588l {

    /* JADX INFO: renamed from: a */
    private final AbstractC1460a f32412a;

    /* JADX INFO: renamed from: b */
    private final a f32413b;

    /* JADX INFO: renamed from: p2.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        SUCCESS,
        NEAREST,
        MISSING;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f32418e = AbstractC8800a.m37687a(m37130a());
    }

    public C8588l(AbstractC1460a abstractC1460a, a type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f32412a = abstractC1460a;
        this.f32413b = type;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1460a m37128a() {
        return this.f32412a;
    }

    /* JADX INFO: renamed from: b */
    public final a m37129b() {
        return this.f32413b;
    }
}
