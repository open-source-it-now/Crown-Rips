package expo.modules.filesystem;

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
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p523q7.InterfaceC8757O;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002:\u00016B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJP\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0015J\u0010\u0010 \u001a\u00020\tHÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u0013R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010)\u0012\u0004\b+\u0010(\u001a\u0004\b*\u0010\u0015R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010,\u0012\u0004\b-\u0010(\u001a\u0004\b\b\u0010\u0017R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010.\u0012\u0004\b0\u0010(\u001a\u0004\b/\u0010\u0019R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010)\u0012\u0004\b2\u0010(\u001a\u0004\b1\u0010\u0015R\"\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00103\u0012\u0004\b5\u0010(\u001a\u0004\b4\u0010\u001c¨\u00067"}, m34231d2 = {"Lexpo/modules/filesystem/WatchEventPayload;", "Lk7/e;", "Lh8/l;", "Lexpo/modules/filesystem/WatchEventType;", "type", "", "path", "", "isDirectory", "", "nativeEventFlags", "newPath", "newPathIsDirectory", "<init>", "(Lexpo/modules/filesystem/WatchEventType;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/Boolean;)V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "component1", "()Lexpo/modules/filesystem/WatchEventType;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "()I", "component5", "component6", "()Ljava/lang/Boolean;", "copy", "(Lexpo/modules/filesystem/WatchEventType;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/Boolean;)Lexpo/modules/filesystem/WatchEventPayload;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lexpo/modules/filesystem/WatchEventType;", "getType", "getType$annotations", "()V", "Ljava/lang/String;", "getPath", "getPath$annotations", "Z", "isDirectory$annotations", "I", "getNativeEventFlags", "getNativeEventFlags$annotations", "getNewPath", "getNewPath$annotations", "Ljava/lang/Boolean;", "getNewPathIsDirectory", "getNewPathIsDirectory$annotations", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final /* data */ class WatchEventPayload implements InterfaceC7910e, InterfaceC6754l {
    public boolean isDirectory;
    public int nativeEventFlags;
    public String newPath;
    public Boolean newPathIsDirectory;
    public String path;
    public WatchEventType type;

    /* JADX INFO: renamed from: expo.modules.filesystem.WatchEventPayload$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6260a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6260a f23843a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23844b;

        static {
            C6260a c6260a = new C6260a();
            f23843a = c6260a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            f23844b = new C6753k(WatchEventPayload.class, c6750hArr, new C6755m[]{new C6755m("type", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29612h(WatchEventType.class, false, null), 0, c6260a, false, true, false), new C6755m("path", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26773l, 1, c6260a, false, true, false), new C6755m("isDirectory", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26775n, 2, c6260a, false, true, false), new C6755m("nativeEventFlags", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26763b, 3, c6260a, false, true, false), new C6755m("newPath", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26774m, 4, c6260a, false, true, false), new C6755m("newPathIsDirectory", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26776o, 5, c6260a, false, true, false)}, new C6752j[]{new C6752j("component1", enumC6764v), new C6752j("component2", enumC6764v), new C6752j("component3", enumC6764v), new C6752j("component4", enumC6764v), new C6752j("component5", enumC6764v), new C6752j("component6", enumC6764v), new C6752j("copy", enumC6764v), new C6752j("toString", enumC6764v), new C6752j("hashCode", enumC6764v), new C6752j("equals", enumC6764v)}, null);
        }

        private C6260a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                return ((WatchEventPayload) obj).getType();
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                return ((WatchEventPayload) obj).getPath();
            }
            if (i10 == 2) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                return Boolean.valueOf(((WatchEventPayload) obj).isDirectory());
            }
            if (i10 == 3) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                return Integer.valueOf(((WatchEventPayload) obj).getNativeEventFlags());
            }
            if (i10 == 4) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                return ((WatchEventPayload) obj).getNewPath();
            }
            if (i10 != 5) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
            return ((WatchEventPayload) obj).getNewPathIsDirectory();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventType");
                ((WatchEventPayload) obj).type = (WatchEventType) obj2;
                return;
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.String");
                ((WatchEventPayload) obj).path = (String) obj2;
                return;
            }
            if (i10 == 2) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                ((WatchEventPayload) obj).isDirectory = ((Boolean) obj2).booleanValue();
                return;
            }
            if (i10 == 3) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Int");
                ((WatchEventPayload) obj).nativeEventFlags = ((Integer) obj2).intValue();
                return;
            }
            if (i10 == 4) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                ((WatchEventPayload) obj).newPath = (String) obj2;
            } else {
                if (i10 != 5) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.WatchEventPayload");
                ((WatchEventPayload) obj).newPathIsDirectory = (Boolean) obj2;
            }
        }
    }

    public WatchEventPayload(WatchEventType type, String path, boolean z10, int i10, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
        this.type = type;
        this.path = path;
        this.isDirectory = z10;
        this.nativeEventFlags = i10;
        this.newPath = str;
        this.newPathIsDirectory = bool;
    }

    public static /* synthetic */ WatchEventPayload copy$default(WatchEventPayload watchEventPayload, WatchEventType watchEventType, String str, boolean z10, int i10, String str2, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            watchEventType = watchEventPayload.type;
        }
        if ((i11 & 2) != 0) {
            str = watchEventPayload.path;
        }
        if ((i11 & 4) != 0) {
            z10 = watchEventPayload.isDirectory;
        }
        if ((i11 & 8) != 0) {
            i10 = watchEventPayload.nativeEventFlags;
        }
        if ((i11 & 16) != 0) {
            str2 = watchEventPayload.newPath;
        }
        if ((i11 & 32) != 0) {
            bool = watchEventPayload.newPathIsDirectory;
        }
        String str3 = str2;
        Boolean bool2 = bool;
        return watchEventPayload.copy(watchEventType, str, z10, i10, str3, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WatchEventType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDirectory() {
        return this.isDirectory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNativeEventFlags() {
        return this.nativeEventFlags;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNewPath() {
        return this.newPath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getNewPathIsDirectory() {
        return this.newPathIsDirectory;
    }

    public final WatchEventPayload copy(WatchEventType type, String path, boolean isDirectory, int nativeEventFlags, String newPath, Boolean newPathIsDirectory) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
        return new WatchEventPayload(type, path, isDirectory, nativeEventFlags, newPath, newPathIsDirectory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchEventPayload)) {
            return false;
        }
        WatchEventPayload watchEventPayload = (WatchEventPayload) other;
        return this.type == watchEventPayload.type && Intrinsics.m34617b(this.path, watchEventPayload.path) && this.isDirectory == watchEventPayload.isDirectory && this.nativeEventFlags == watchEventPayload.nativeEventFlags && Intrinsics.m34617b(this.newPath, watchEventPayload.newPath) && Intrinsics.m34617b(this.newPathIsDirectory, watchEventPayload.newPathIsDirectory);
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6260a.f23844b;
    }

    public final int getNativeEventFlags() {
        return this.nativeEventFlags;
    }

    public final String getNewPath() {
        return this.newPath;
    }

    public final Boolean getNewPathIsDirectory() {
        return this.newPathIsDirectory;
    }

    public final String getPath() {
        return this.path;
    }

    public final WatchEventType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((this.type.hashCode() * 31) + this.path.hashCode()) * 31) + Boolean.hashCode(this.isDirectory)) * 31) + Integer.hashCode(this.nativeEventFlags)) * 31;
        String str = this.newPath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.newPathIsDirectory;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public String toString() {
        return "WatchEventPayload(type=" + this.type + ", path=" + this.path + ", isDirectory=" + this.isDirectory + ", nativeEventFlags=" + this.nativeEventFlags + ", newPath=" + this.newPath + ", newPathIsDirectory=" + this.newPathIsDirectory + ")";
    }

    public /* synthetic */ WatchEventPayload(WatchEventType watchEventType, String str, boolean z10, int i10, String str2, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(watchEventType, str, z10, i10, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : bool);
    }

    @InterfaceC7906a
    public static /* synthetic */ void getNativeEventFlags$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getNewPath$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getNewPathIsDirectory$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getPath$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getType$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void isDirectory$annotations() {
    }
}
