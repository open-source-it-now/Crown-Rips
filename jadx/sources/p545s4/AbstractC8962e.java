package p545s4;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8962e implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final Uri f33644a;

    /* JADX INFO: renamed from: b */
    private final List f33645b;

    /* JADX INFO: renamed from: c */
    private final String f33646c;

    /* JADX INFO: renamed from: d */
    private final String f33647d;

    /* JADX INFO: renamed from: e */
    private final String f33648e;

    /* JADX INFO: renamed from: f */
    private final C8963f f33649f;

    /* JADX INFO: renamed from: s4.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        private Uri f33650a;

        /* JADX INFO: renamed from: b */
        private List f33651b;

        /* JADX INFO: renamed from: c */
        private String f33652c;

        /* JADX INFO: renamed from: d */
        private String f33653d;

        /* JADX INFO: renamed from: e */
        private String f33654e;

        /* JADX INFO: renamed from: f */
        private C8963f f33655f;

        /* JADX INFO: renamed from: a */
        public final Uri m38361a() {
            return this.f33650a;
        }

        /* JADX INFO: renamed from: b */
        public final C8963f m38362b() {
            return this.f33655f;
        }

        /* JADX INFO: renamed from: c */
        public final String m38363c() {
            return this.f33653d;
        }

        /* JADX INFO: renamed from: d */
        public final List m38364d() {
            return this.f33651b;
        }

        /* JADX INFO: renamed from: e */
        public final String m38365e() {
            return this.f33652c;
        }

        /* JADX INFO: renamed from: f */
        public final String m38366f() {
            return this.f33654e;
        }

        /* JADX INFO: renamed from: g */
        public a m38367g(AbstractC8962e abstractC8962e) {
            if (abstractC8962e != null) {
                return m38368h(abstractC8962e.m38355a()).m38370j(abstractC8962e.m38357c()).m38371k(abstractC8962e.m38358d()).m38369i(abstractC8962e.m38356b()).m38372l(abstractC8962e.m38359e()).m38373m(abstractC8962e.m38360f());
            }
            Intrinsics.m34620e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final a m38368h(Uri uri) {
            this.f33650a = uri;
            Intrinsics.m34620e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        /* JADX INFO: renamed from: i */
        public final a m38369i(String str) {
            this.f33653d = str;
            Intrinsics.m34620e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        /* JADX INFO: renamed from: j */
        public final a m38370j(List list) {
            this.f33651b = list == null ? null : Collections.unmodifiableList(list);
            Intrinsics.m34620e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        /* JADX INFO: renamed from: k */
        public final a m38371k(String str) {
            this.f33652c = str;
            Intrinsics.m34620e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final a m38372l(String str) {
            this.f33654e = str;
            Intrinsics.m34620e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        /* JADX INFO: renamed from: m */
        public final a m38373m(C8963f c8963f) {
            this.f33655f = c8963f;
            Intrinsics.m34620e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }
    }

    protected AbstractC8962e(a builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f33644a = builder.m38361a();
        this.f33645b = builder.m38364d();
        this.f33646c = builder.m38365e();
        this.f33647d = builder.m38363c();
        this.f33648e = builder.m38366f();
        this.f33649f = builder.m38362b();
    }

    /* JADX INFO: renamed from: g */
    private final List m38354g(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final Uri m38355a() {
        return this.f33644a;
    }

    /* JADX INFO: renamed from: b */
    public final String m38356b() {
        return this.f33647d;
    }

    /* JADX INFO: renamed from: c */
    public final List m38357c() {
        return this.f33645b;
    }

    /* JADX INFO: renamed from: d */
    public final String m38358d() {
        return this.f33646c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final String m38359e() {
        return this.f33648e;
    }

    /* JADX INFO: renamed from: f */
    public final C8963f m38360f() {
        return this.f33649f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeParcelable(this.f33644a, 0);
        out.writeStringList(this.f33645b);
        out.writeString(this.f33646c);
        out.writeString(this.f33647d);
        out.writeString(this.f33648e);
        out.writeParcelable(this.f33649f, 0);
    }

    protected AbstractC8962e(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33644a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f33645b = m38354g(parcel);
        this.f33646c = parcel.readString();
        this.f33647d = parcel.readString();
        this.f33648e = parcel.readString();
        this.f33649f = new C8963f.a().m38378d(parcel).m38375a();
    }
}
