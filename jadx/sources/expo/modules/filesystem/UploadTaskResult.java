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
@Metadata(m34230d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\n\u0012\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R4\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0004\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, m34231d2 = {"Lexpo/modules/filesystem/UploadTaskResult;", "Lk7/e;", "Lh8/l;", "<init>", "()V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "", "body", "Ljava/lang/String;", "getBody", "()Ljava/lang/String;", "setBody", "(Ljava/lang/String;)V", "getBody$annotations", "", "status", "I", "getStatus", "()I", "setStatus", "(I)V", "getStatus$annotations", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "setHeaders", "(Ljava/util/Map;)V", "getHeaders$annotations", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class UploadTaskResult implements InterfaceC7910e, InterfaceC6754l {
    public String body = "";
    public Map<String, String> headers = AbstractC7944L.m34333i();
    public int status;

    /* JADX INFO: renamed from: expo.modules.filesystem.UploadTaskResult$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6259a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6259a f23841a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23842b;

        static {
            C6259a c6259a = new C6259a();
            f23841a = c6259a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            C6750h[] c6750hArr2 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
            InterfaceC6758p.a aVar = C6763u.f26773l;
            f23842b = new C6753k(UploadTaskResult.class, c6750hArr, new C6755m[]{new C6755m("body", enumC6764v, c6750hArr2, aVar, 0, c6259a, true, true, false), new C6755m("status", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26763b, 1, c6259a, true, true, false), new C6755m("headers", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29613i(Map.class, false, CollectionsKt.m34530p(aVar, aVar), null), 2, c6259a, true, true, false)}, C6751i.f26739c, null);
        }

        private C6259a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskResult");
                return ((UploadTaskResult) obj).getBody();
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskResult");
                return Integer.valueOf(((UploadTaskResult) obj).getStatus());
            }
            if (i10 != 2) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskResult");
            return ((UploadTaskResult) obj).getHeaders();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskResult");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.String");
                ((UploadTaskResult) obj).setBody((String) obj2);
            } else if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskResult");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Int");
                ((UploadTaskResult) obj).setStatus(((Integer) obj2).intValue());
            } else {
                if (i10 != 2) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskResult");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                ((UploadTaskResult) obj).setHeaders((Map) obj2);
            }
        }
    }

    public final String getBody() {
        return this.body;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6259a.f23842b;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setBody(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.body = str;
    }

    public final void setHeaders(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.headers = map;
    }

    public final void setStatus(int i10) {
        this.status = i10;
    }

    @InterfaceC7906a
    public static /* synthetic */ void getBody$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getHeaders$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getStatus$annotations() {
    }
}
