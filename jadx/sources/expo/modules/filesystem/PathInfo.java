package expo.modules.filesystem;

import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6750h;
import p409h8.C6752j;
import p409h8.C6753k;
import p409h8.C6755m;
import p409h8.C6763u;
import p409h8.EnumC6764v;
import p409h8.InterfaceC6754l;
import p409h8.InterfaceC6756n;
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p523q7.InterfaceC8757O;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010\u001b\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR*\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010!\u0012\u0004\b$\u0010 \u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\"\u0010#¨\u0006&"}, m34231d2 = {"Lexpo/modules/filesystem/PathInfo;", "Lk7/e;", "Lh8/l;", "", "exists", "isDirectory", "<init>", "(ZLjava/lang/Boolean;)V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "component1", "()Z", "component2", "()Ljava/lang/Boolean;", "copy", "(ZLjava/lang/Boolean;)Lexpo/modules/filesystem/PathInfo;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getExists", "setExists", "(Z)V", "getExists$annotations", "()V", "Ljava/lang/Boolean;", "setDirectory", "(Ljava/lang/Boolean;)V", "isDirectory$annotations", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final /* data */ class PathInfo implements InterfaceC7910e, InterfaceC6754l {
    public boolean exists;
    public Boolean isDirectory;

    /* JADX INFO: renamed from: expo.modules.filesystem.PathInfo$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6255a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6255a f23833a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23834b;

        static {
            C6255a c6255a = new C6255a();
            f23833a = c6255a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            f23834b = new C6753k(PathInfo.class, c6750hArr, new C6755m[]{new C6755m("exists", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26775n, 0, c6255a, true, true, false), new C6755m("isDirectory", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26776o, 1, c6255a, true, true, false)}, new C6752j[]{new C6752j("component1", enumC6764v), new C6752j("component2", enumC6764v), new C6752j("copy", enumC6764v), new C6752j("toString", enumC6764v), new C6752j("hashCode", enumC6764v), new C6752j("equals", enumC6764v)}, null);
        }

        private C6255a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.PathInfo");
                return Boolean.valueOf(((PathInfo) obj).getExists());
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.PathInfo");
            return ((PathInfo) obj).isDirectory();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.PathInfo");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                ((PathInfo) obj).setExists(((Boolean) obj2).booleanValue());
            } else {
                if (i10 != 1) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.PathInfo");
                ((PathInfo) obj).setDirectory((Boolean) obj2);
            }
        }
    }

    public PathInfo(boolean z10, Boolean bool) {
        this.exists = z10;
        this.isDirectory = bool;
    }

    public static /* synthetic */ PathInfo copy$default(PathInfo pathInfo, boolean z10, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = pathInfo.exists;
        }
        if ((i10 & 2) != 0) {
            bool = pathInfo.isDirectory;
        }
        return pathInfo.copy(z10, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getExists() {
        return this.exists;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsDirectory() {
        return this.isDirectory;
    }

    public final PathInfo copy(boolean exists, Boolean isDirectory) {
        return new PathInfo(exists, isDirectory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PathInfo)) {
            return false;
        }
        PathInfo pathInfo = (PathInfo) other;
        return this.exists == pathInfo.exists && Intrinsics.m34617b(this.isDirectory, pathInfo.isDirectory);
    }

    public final boolean getExists() {
        return this.exists;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6255a.f23834b;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.exists) * 31;
        Boolean bool = this.isDirectory;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final Boolean isDirectory() {
        return this.isDirectory;
    }

    public final void setDirectory(Boolean bool) {
        this.isDirectory = bool;
    }

    public final void setExists(boolean z10) {
        this.exists = z10;
    }

    public String toString() {
        return "PathInfo(exists=" + this.exists + ", isDirectory=" + this.isDirectory + ")";
    }

    @InterfaceC7906a
    public static /* synthetic */ void getExists$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void isDirectory$annotations() {
    }
}
