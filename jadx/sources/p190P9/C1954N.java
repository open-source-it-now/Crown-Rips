package p190P9;

import kotlin.coroutines.AbstractC7987a;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P9.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1954N extends AbstractC7987a {

    /* JADX INFO: renamed from: c */
    public static final a f6931c = new a(null);

    /* JADX INFO: renamed from: b */
    private final String f6932b;

    /* JADX INFO: renamed from: P9.N$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements CoroutineContext.InterfaceC7986b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1954N(String str) {
        super(f6931c);
        this.f6932b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1954N) && Intrinsics.m34617b(this.f6932b, ((C1954N) obj).f6932b);
    }

    public int hashCode() {
        return this.f6932b.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.f6932b + ')';
    }
}
