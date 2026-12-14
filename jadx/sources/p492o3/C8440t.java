package p492o3;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractActivityC3701j;
import com.facebook.C4322M;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6117M;
import p366e3.C6137g;

/* JADX INFO: renamed from: o3.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8440t extends AbstractC8409J {

    /* JADX INFO: renamed from: e */
    private final String f32050e;

    /* JADX INFO: renamed from: f */
    public static final b f32049f = new b(null);
    public static final Parcelable.Creator<C8440t> CREATOR = new a();

    /* JADX INFO: renamed from: o3.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8440t createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8440t(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8440t[] newArray(int i10) {
            return new C8440t[i10];
        }
    }

    /* JADX INFO: renamed from: o3.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8440t(C8442v loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f32050e = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: f */
    public String mo36348f() {
        return this.f32050e;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: n */
    public boolean mo36356n() {
        return true;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: o */
    public int mo36357o(C8442v.e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        boolean z10 = C4322M.f17259t && C6137g.m26254a() != null && request.m36559m().m36499b();
        String strM36538a = C8442v.f32065s.m36538a();
        AbstractActivityC3701j abstractActivityC3701jM36521j = m36346d().m36521j();
        String strM36548b = request.m36548b();
        Set setM36563q = request.m36563q();
        boolean zM36569w = request.m36569w();
        boolean zM36566t = request.m36566t();
        EnumC8425e enumC8425eM36554h = request.m36554h();
        if (enumC8425eM36554h == null) {
            enumC8425eM36554h = EnumC8425e.NONE;
        }
        EnumC8425e enumC8425e = enumC8425eM36554h;
        String strM36345c = m36345c(request.m36549c());
        String strM36550d = request.m36550d();
        String strM36561o = request.m36561o();
        boolean zM36565s = request.m36565s();
        boolean zM36567u = request.m36567u();
        boolean zM36546F = request.m36546F();
        String strM36562p = request.m36562p();
        String strM36551e = request.m36551e();
        EnumC8421a enumC8421aM36552f = request.m36552f();
        List listM25996q = C6117M.m25996q(abstractActivityC3701jM36521j, strM36548b, setM36563q, strM36538a, zM36569w, zM36566t, enumC8425e, strM36345c, strM36550d, z10, strM36561o, zM36565s, zM36567u, zM36546F, strM36562p, strM36551e, enumC8421aM36552f != null ? enumC8421aM36552f.name() : null, request.m36564r(), request.m36558l(), request.m36557k(), request.m36547a());
        m36343a("e2e", strM36538a);
        Iterator it = listM25996q.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10++;
            if (m36373A((Intent) it.next(), C8442v.f32065s.m36539b())) {
                return i10;
            }
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8440t(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f32050e = "katana_proxy_auth";
    }
}
