package p545s4;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8959b implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final Bundle f33610a;

    /* JADX INFO: renamed from: b */
    public static final c f33609b = new c(null);
    public static final Parcelable.Creator<C8959b> CREATOR = new b();

    /* JADX INFO: renamed from: s4.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Bundle f33611a = new Bundle();

        /* JADX INFO: renamed from: a */
        public C8959b m38312a() {
            return new C8959b(this, null);
        }

        /* JADX INFO: renamed from: b */
        public final Bundle m38313b() {
            return this.f33611a;
        }

        /* JADX INFO: renamed from: c */
        public final a m38314c(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return m38315d((C8959b) parcel.readParcelable(C8959b.class.getClassLoader()));
        }

        /* JADX INFO: renamed from: d */
        public a m38315d(C8959b c8959b) {
            if (c8959b != null) {
                this.f33611a.putAll(c8959b.f33610a);
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8959b createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C8959b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8959b[] newArray(int i10) {
            return new C8959b[i10];
        }
    }

    /* JADX INFO: renamed from: s4.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ C8959b(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m38309b(String str) {
        Bundle bundle = this.f33610a;
        Object obj = bundle != null ? bundle.get(str) : null;
        if (obj instanceof Bitmap) {
            return (Bitmap) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Uri m38310c(String str) {
        Bundle bundle = this.f33610a;
        Object obj = bundle != null ? bundle.get(str) : null;
        if (obj instanceof Uri) {
            return (Uri) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Set m38311d() {
        Bundle bundle = this.f33610a;
        Set<String> setKeySet = bundle != null ? bundle.keySet() : null;
        return setKeySet == null ? AbstractC7953V.m34364e() : setKeySet;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeBundle(this.f33610a);
    }

    private C8959b(a aVar) {
        this.f33610a = aVar.m38313b();
    }

    public C8959b(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33610a = parcel.readBundle(C8959b.class.getClassLoader());
    }
}
