package p545s4;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8967j extends AbstractC8965h {

    /* JADX INFO: renamed from: b */
    private final Bitmap f33671b;

    /* JADX INFO: renamed from: c */
    private final Uri f33672c;

    /* JADX INFO: renamed from: d */
    private final boolean f33673d;

    /* JADX INFO: renamed from: e */
    private final String f33674e;

    /* JADX INFO: renamed from: f */
    private final AbstractC8965h.b f33675f;

    /* JADX INFO: renamed from: i */
    public static final c f33670i = new c(null);
    public static final Parcelable.Creator<C8967j> CREATOR = new b();

    /* JADX INFO: renamed from: s4.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8965h.a {

        /* JADX INFO: renamed from: g */
        public static final C9641a f33676g = new C9641a(null);

        /* JADX INFO: renamed from: c */
        private Bitmap f33677c;

        /* JADX INFO: renamed from: d */
        private Uri f33678d;

        /* JADX INFO: renamed from: e */
        private boolean f33679e;

        /* JADX INFO: renamed from: f */
        private String f33680f;

        /* JADX INFO: renamed from: s4.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9641a {
            public /* synthetic */ C9641a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final List m38413a(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                List listM38393a = AbstractC8965h.a.f33663b.m38393a(parcel);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM38393a) {
                    if (obj instanceof C8967j) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            /* JADX INFO: renamed from: b */
            public final void m38414b(Parcel out, int i10, List photos) {
                Intrinsics.checkNotNullParameter(out, "out");
                Intrinsics.checkNotNullParameter(photos, "photos");
                out.writeParcelableArray((C8967j[]) photos.toArray(new C8967j[0]), i10);
            }

            private C9641a() {
            }
        }

        /* JADX INFO: renamed from: d */
        public C8967j m38402d() {
            return new C8967j(this, null);
        }

        /* JADX INFO: renamed from: e */
        public final Bitmap m38403e() {
            return this.f33677c;
        }

        /* JADX INFO: renamed from: f */
        public final String m38404f() {
            return this.f33680f;
        }

        /* JADX INFO: renamed from: g */
        public final Uri m38405g() {
            return this.f33678d;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m38406h() {
            return this.f33679e;
        }

        /* JADX INFO: renamed from: i */
        public a m38407i(C8967j c8967j) {
            return c8967j == null ? this : ((a) super.m38391b(c8967j)).m38409k(c8967j.m38398c()).m38411m(c8967j.m38400e()).m38412n(c8967j.m38401f()).m38410l(c8967j.m38399d());
        }

        /* JADX INFO: renamed from: j */
        public final a m38408j(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return m38407i((C8967j) parcel.readParcelable(C8967j.class.getClassLoader()));
        }

        /* JADX INFO: renamed from: k */
        public final a m38409k(Bitmap bitmap) {
            this.f33677c = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final a m38410l(String str) {
            this.f33680f = str;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public final a m38411m(Uri uri) {
            this.f33678d = uri;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public final a m38412n(boolean z10) {
            this.f33679e = z10;
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8967j createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8967j(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8967j[] newArray(int i10) {
            return new C8967j[i10];
        }
    }

    /* JADX INFO: renamed from: s4.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ C8967j(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // p545s4.AbstractC8965h
    /* JADX INFO: renamed from: b */
    public AbstractC8965h.b mo38389b() {
        return this.f33675f;
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m38398c() {
        return this.f33671b;
    }

    /* JADX INFO: renamed from: d */
    public final String m38399d() {
        return this.f33674e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final Uri m38400e() {
        return this.f33672c;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m38401f() {
        return this.f33673d;
    }

    @Override // p545s4.AbstractC8965h, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f33671b, 0);
        out.writeParcelable(this.f33672c, 0);
        out.writeByte(this.f33673d ? (byte) 1 : (byte) 0);
        out.writeString(this.f33674e);
    }

    private C8967j(a aVar) {
        super(aVar);
        this.f33675f = AbstractC8965h.b.PHOTO;
        this.f33671b = aVar.m38403e();
        this.f33672c = aVar.m38405g();
        this.f33673d = aVar.m38406h();
        this.f33674e = aVar.m38404f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8967j(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33675f = AbstractC8965h.b.PHOTO;
        this.f33671b = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.f33672c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f33673d = parcel.readByte() != 0;
        this.f33674e = parcel.readString();
    }
}
