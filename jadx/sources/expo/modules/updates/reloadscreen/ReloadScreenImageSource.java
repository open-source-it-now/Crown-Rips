package expo.modules.updates.reloadscreen;

import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6750h;
import p409h8.C6752j;
import p409h8.C6753k;
import p409h8.C6755m;
import p409h8.C6763u;
import p409h8.EnumC6764v;
import p409h8.InterfaceC6754l;
import p409h8.InterfaceC6756n;
import p409h8.InterfaceC6758p;
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p523q7.InterfaceC8757O;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001,B7\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J@\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u000fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010%\u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\u0011R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010%\u0012\u0004\b)\u0010$\u001a\u0004\b(\u0010\u0011R\"\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010%\u0012\u0004\b+\u0010$\u001a\u0004\b*\u0010\u0011¨\u0006-"}, m34231d2 = {"Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;", "Lk7/e;", "Lh8/l;", "Landroid/net/Uri;", ImagesContract.URL, "", "width", "height", "scale", "<init>", "(Landroid/net/Uri;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "component1", "()Landroid/net/Uri;", "component2", "()Ljava/lang/Double;", "component3", "component4", "copy", "(Landroid/net/Uri;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", "getUrl", "getUrl$annotations", "()V", "Ljava/lang/Double;", "getWidth", "getWidth$annotations", "getHeight", "getHeight$annotations", "getScale", "getScale$annotations", "a", "expo-updates_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final /* data */ class ReloadScreenImageSource implements InterfaceC7910e, InterfaceC6754l {
    public Double height;
    public Double scale;
    public Uri url;
    public Double width;

    /* JADX INFO: renamed from: expo.modules.updates.reloadscreen.ReloadScreenImageSource$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6375a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6375a f24223a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f24224b;

        static {
            C6375a c6375a = new C6375a();
            f24223a = c6375a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            C6755m c6755m = new C6755m(ImagesContract.URL, enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29612h(Uri.class, true, null), 0, c6375a, false, true, false);
            C6750h[] c6750hArr2 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
            InterfaceC6758p.a aVar = C6763u.f26772k;
            f24224b = new C6753k(ReloadScreenImageSource.class, c6750hArr, new C6755m[]{c6755m, new C6755m("width", enumC6764v, c6750hArr2, aVar, 1, c6375a, false, true, false), new C6755m("height", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, aVar, 2, c6375a, false, true, false), new C6755m("scale", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, aVar, 3, c6375a, false, true, false)}, new C6752j[]{new C6752j("component1", enumC6764v), new C6752j("component2", enumC6764v), new C6752j("component3", enumC6764v), new C6752j("component4", enumC6764v), new C6752j("copy", enumC6764v), new C6752j("toString", enumC6764v), new C6752j("hashCode", enumC6764v), new C6752j("equals", enumC6764v)}, null);
        }

        private C6375a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource");
                return ((ReloadScreenImageSource) obj).getUrl();
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource");
                return ((ReloadScreenImageSource) obj).getWidth();
            }
            if (i10 == 2) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource");
                return ((ReloadScreenImageSource) obj).getHeight();
            }
            if (i10 != 3) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource");
            return ((ReloadScreenImageSource) obj).getScale();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource");
                ((ReloadScreenImageSource) obj).url = (Uri) obj2;
                return;
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource");
                ((ReloadScreenImageSource) obj).width = (Double) obj2;
            } else if (i10 == 2) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource");
                ((ReloadScreenImageSource) obj).height = (Double) obj2;
            } else {
                if (i10 != 3) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource");
                ((ReloadScreenImageSource) obj).scale = (Double) obj2;
            }
        }
    }

    public ReloadScreenImageSource() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ReloadScreenImageSource copy$default(ReloadScreenImageSource reloadScreenImageSource, Uri uri, Double d10, Double d11, Double d12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uri = reloadScreenImageSource.url;
        }
        if ((i10 & 2) != 0) {
            d10 = reloadScreenImageSource.width;
        }
        if ((i10 & 4) != 0) {
            d11 = reloadScreenImageSource.height;
        }
        if ((i10 & 8) != 0) {
            d12 = reloadScreenImageSource.scale;
        }
        return reloadScreenImageSource.copy(uri, d10, d11, d12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Uri getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getScale() {
        return this.scale;
    }

    public final ReloadScreenImageSource copy(Uri url, Double width, Double height, Double scale) {
        return new ReloadScreenImageSource(url, width, height, scale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReloadScreenImageSource)) {
            return false;
        }
        ReloadScreenImageSource reloadScreenImageSource = (ReloadScreenImageSource) other;
        return Intrinsics.m34617b(this.url, reloadScreenImageSource.url) && Intrinsics.m34617b(this.width, reloadScreenImageSource.width) && Intrinsics.m34617b(this.height, reloadScreenImageSource.height) && Intrinsics.m34617b(this.scale, reloadScreenImageSource.scale);
    }

    public final Double getHeight() {
        return this.height;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6375a.f24224b;
    }

    public final Double getScale() {
        return this.scale;
    }

    public final Uri getUrl() {
        return this.url;
    }

    public final Double getWidth() {
        return this.width;
    }

    public int hashCode() {
        Uri uri = this.url;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        Double d10 = this.width;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.height;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.scale;
        return iHashCode3 + (d12 != null ? d12.hashCode() : 0);
    }

    public String toString() {
        return "ReloadScreenImageSource(url=" + this.url + ", width=" + this.width + ", height=" + this.height + ", scale=" + this.scale + ")";
    }

    public ReloadScreenImageSource(Uri uri, Double d10, Double d11, Double d12) {
        this.url = uri;
        this.width = d10;
        this.height = d11;
        this.scale = d12;
    }

    public /* synthetic */ ReloadScreenImageSource(Uri uri, Double d10, Double d11, Double d12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : uri, (i10 & 2) != 0 ? null : d10, (i10 & 4) != 0 ? null : d11, (i10 & 8) != 0 ? null : d12);
    }

    @InterfaceC7906a
    public static /* synthetic */ void getHeight$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getScale$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getUrl$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getWidth$annotations() {
    }
}
