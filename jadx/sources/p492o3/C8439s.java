package p492o3;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.C4322M;
import com.facebook.EnumC4458l;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6117M;

/* JADX INFO: renamed from: o3.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8439s extends AbstractC8409J {

    /* JADX INFO: renamed from: e */
    private final String f32047e;

    /* JADX INFO: renamed from: f */
    private final EnumC4458l f32048f;

    /* JADX INFO: renamed from: i */
    public static final b f32046i = new b(null);
    public static final Parcelable.Creator<C8439s> CREATOR = new a();

    /* JADX INFO: renamed from: o3.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8439s createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8439s(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8439s[] newArray(int i10) {
            return new C8439s[i10];
        }
    }

    /* JADX INFO: renamed from: o3.s$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8439s(C8442v loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f32047e = "instagram_login";
        this.f32048f = EnumC4458l.INSTAGRAM_APPLICATION_WEB;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: f */
    public String mo36348f() {
        return this.f32047e;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: o */
    public int mo36357o(C8442v.e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C8442v.c cVar = C8442v.f32065s;
        String strM36538a = cVar.m36538a();
        Context contextM36521j = m36346d().m36521j();
        if (contextM36521j == null) {
            contextM36521j = C4322M.m19014m();
        }
        String strM36548b = request.m36548b();
        Set setM36563q = request.m36563q();
        boolean zM36569w = request.m36569w();
        boolean zM36566t = request.m36566t();
        EnumC8425e enumC8425eM36554h = request.m36554h();
        if (enumC8425eM36554h == null) {
            enumC8425eM36554h = EnumC8425e.NONE;
        }
        Intent intentM25990k = C6117M.m25990k(contextM36521j, strM36548b, setM36563q, strM36538a, zM36569w, zM36566t, enumC8425eM36554h, m36345c(request.m36549c()), request.m36550d(), request.m36561o(), request.m36565s(), request.m36567u(), request.m36546F());
        m36343a("e2e", strM36538a);
        return m36373A(intentM25990k, cVar.m36539b()) ? 1 : 0;
    }

    @Override // p492o3.AbstractC8409J
    /* JADX INFO: renamed from: t */
    public EnumC4458l mo36376t() {
        return this.f32048f;
    }

    @Override // p492o3.AbstractC8405F, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8439s(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f32047e = "instagram_login";
        this.f32048f = EnumC4458l.INSTAGRAM_APPLICATION_WEB;
    }
}
