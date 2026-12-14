package p467m2;

import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p014B1.InterfaceC0123d;

/* JADX INFO: renamed from: m2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8254a implements InterfaceC0123d {

    /* JADX INFO: renamed from: c */
    public static final a f31260c = new a(null);

    /* JADX INFO: renamed from: a */
    private final boolean f31261a;

    /* JADX INFO: renamed from: b */
    private final String f31262b;

    /* JADX INFO: renamed from: m2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8254a(int i10, boolean z10) {
        this.f31261a = z10;
        this.f31262b = "anim://" + i10;
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: a */
    public boolean mo514a(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.m35015K(string, this.f31262b, false, 2, null);
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: b */
    public boolean mo515b() {
        return false;
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: c */
    public String mo516c() {
        return this.f31262b;
    }

    @Override // p014B1.InterfaceC0123d
    public boolean equals(Object obj) {
        if (!this.f31261a) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.m34617b(C8254a.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.m34617b(this.f31262b, ((C8254a) obj).f31262b);
    }

    @Override // p014B1.InterfaceC0123d
    public int hashCode() {
        return !this.f31261a ? super.hashCode() : this.f31262b.hashCode();
    }
}
