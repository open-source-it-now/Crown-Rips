package p545s4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8965h implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final Bundle f33662a;

    /* JADX INFO: renamed from: s4.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {

        /* JADX INFO: renamed from: b */
        public static final C9640a f33663b = new C9640a(null);

        /* JADX INFO: renamed from: a */
        private Bundle f33664a = new Bundle();

        /* JADX INFO: renamed from: s4.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9640a {
            public /* synthetic */ C9640a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final List m38393a(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                Parcelable[] parcelableArray = parcel.readParcelableArray(AbstractC8965h.class.getClassLoader());
                if (parcelableArray == null) {
                    return CollectionsKt.m34527m();
                }
                ArrayList arrayList = new ArrayList();
                for (Parcelable parcelable : parcelableArray) {
                    if (parcelable instanceof AbstractC8965h) {
                        arrayList.add(parcelable);
                    }
                }
                return arrayList;
            }

            private C9640a() {
            }
        }

        /* JADX INFO: renamed from: a */
        public final Bundle m38390a() {
            return this.f33664a;
        }

        /* JADX INFO: renamed from: b */
        public a m38391b(AbstractC8965h abstractC8965h) {
            if (abstractC8965h != null) {
                return m38392c(abstractC8965h.f33662a);
            }
            Intrinsics.m34620e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareMedia.Builder");
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m38392c(Bundle parameters) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f33664a.putAll(parameters);
            Intrinsics.m34620e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareMedia.Builder");
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        PHOTO,
        VIDEO
    }

    protected AbstractC8965h(a builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f33662a = new Bundle(builder.m38390a());
    }

    /* JADX INFO: renamed from: b */
    public abstract b mo38389b();

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeBundle(this.f33662a);
    }

    public AbstractC8965h(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Bundle bundle = parcel.readBundle(getClass().getClassLoader());
        this.f33662a = bundle == null ? new Bundle() : bundle;
    }
}
