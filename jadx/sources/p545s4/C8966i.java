package p545s4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8966i extends AbstractC8962e {

    /* JADX INFO: renamed from: i */
    private final List f33669i;

    /* JADX INFO: renamed from: n */
    public static final b f33668n = new b(null);
    public static final Parcelable.Creator<C8966i> CREATOR = new a();

    /* JADX INFO: renamed from: s4.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8966i createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8966i(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8966i[] newArray(int i10) {
            return new C8966i[i10];
        }
    }

    /* JADX INFO: renamed from: s4.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8966i(Parcel source) {
        List listM;
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Parcelable[] parcelableArray = source.readParcelableArray(AbstractC8965h.class.getClassLoader());
        if (parcelableArray != null) {
            listM = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                AbstractC8965h abstractC8965h = (AbstractC8965h) parcelable;
                if (abstractC8965h != null) {
                    listM.add(abstractC8965h);
                }
            }
        } else {
            listM = CollectionsKt.m34527m();
        }
        this.f33669i = listM;
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final List m38395h() {
        return this.f33669i;
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelableArray((Parcelable[]) this.f33669i.toArray(new AbstractC8965h[0]), i10);
    }
}
