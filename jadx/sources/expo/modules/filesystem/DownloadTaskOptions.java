package expo.modules.filesystem;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6750h;
import p409h8.C6751i;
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
@Metadata(m34230d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R6\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0010\u0010\u0004\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m34231d2 = {"Lexpo/modules/filesystem/DownloadTaskOptions;", "Lk7/e;", "Lh8/l;", "<init>", "()V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "setHeaders", "(Ljava/util/Map;)V", "getHeaders$annotations", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class DownloadTaskOptions implements InterfaceC7910e, InterfaceC6754l {
    public Map<String, String> headers;

    /* JADX INFO: renamed from: expo.modules.filesystem.DownloadTaskOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6233a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6233a f23745a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23746b;

        static {
            C6233a c6233a = new C6233a();
            f23745a = c6233a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            C6750h[] c6750hArr2 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
            InterfaceC6758p.a aVar = C6763u.f26773l;
            f23746b = new C6753k(DownloadTaskOptions.class, c6750hArr, new C6755m[]{new C6755m("headers", enumC6764v, c6750hArr2, C6763u.m29613i(Map.class, true, CollectionsKt.m34530p(aVar, aVar), null), 0, c6233a, true, true, false)}, C6751i.f26739c, null);
        }

        private C6233a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 != 0) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.DownloadTaskOptions");
            return ((DownloadTaskOptions) obj).getHeaders();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 != 0) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.DownloadTaskOptions");
            ((DownloadTaskOptions) obj).setHeaders((Map) obj2);
        }
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6233a.f23746b;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    @InterfaceC7906a
    public static /* synthetic */ void getHeaders$annotations() {
    }
}
