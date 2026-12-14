package p139L6;

import android.net.Uri;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1339g implements Serializable {

    /* JADX INFO: renamed from: a */
    private final Uri f4367a;

    /* JADX INFO: renamed from: b */
    private final List f4368b;

    /* JADX INFO: renamed from: c */
    private final boolean f4369c;

    /* JADX INFO: renamed from: d */
    private final EnumC1319A f4370d;

    public C1339g(Uri uri, List mimeTypes, boolean z10, EnumC1319A pickerType) {
        Intrinsics.checkNotNullParameter(mimeTypes, "mimeTypes");
        Intrinsics.checkNotNullParameter(pickerType, "pickerType");
        this.f4367a = uri;
        this.f4368b = mimeTypes;
        this.f4369c = z10;
        this.f4370d = pickerType;
    }

    /* JADX INFO: renamed from: a */
    public final Uri m4949a() {
        return this.f4367a;
    }

    /* JADX INFO: renamed from: b */
    public final List m4950b() {
        return this.f4368b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4951c() {
        return this.f4369c;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC1319A m4952d() {
        return this.f4370d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1339g)) {
            return false;
        }
        C1339g c1339g = (C1339g) obj;
        return Intrinsics.m34617b(this.f4367a, c1339g.f4367a) && Intrinsics.m34617b(this.f4368b, c1339g.f4368b) && this.f4369c == c1339g.f4369c && this.f4370d == c1339g.f4370d;
    }

    public int hashCode() {
        Uri uri = this.f4367a;
        return ((((((uri == null ? 0 : uri.hashCode()) * 31) + this.f4368b.hashCode()) * 31) + Boolean.hashCode(this.f4369c)) * 31) + this.f4370d.hashCode();
    }

    public String toString() {
        return "FilePickerContractOptions(initialUri=" + this.f4367a + ", mimeTypes=" + this.f4368b + ", multipleFiles=" + this.f4369c + ", pickerType=" + this.f4370d + ")";
    }
}
