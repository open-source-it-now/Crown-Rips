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
@Metadata(m34230d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R6\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0010\u0010\u0004\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0011\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0004\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010 \u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010\u0012\u0012\u0004\b#\u0010\u0004\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R*\u0010$\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010\u0012\u0012\u0004\b'\u0010\u0004\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R6\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010\u000b\u0012\u0004\b+\u0010\u0004\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000f¨\u0006-"}, m34231d2 = {"Lexpo/modules/filesystem/UploadTaskOptions;", "Lk7/e;", "Lh8/l;", "<init>", "()V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "setHeaders", "(Ljava/util/Map;)V", "getHeaders$annotations", "httpMethod", "Ljava/lang/String;", "getHttpMethod", "()Ljava/lang/String;", "setHttpMethod", "(Ljava/lang/String;)V", "getHttpMethod$annotations", "Lexpo/modules/filesystem/UploadType;", "uploadType", "Lexpo/modules/filesystem/UploadType;", "getUploadType", "()Lexpo/modules/filesystem/UploadType;", "setUploadType", "(Lexpo/modules/filesystem/UploadType;)V", "getUploadType$annotations", "fieldName", "getFieldName", "setFieldName", "getFieldName$annotations", "mimeType", "getMimeType", "setMimeType", "getMimeType$annotations", "parameters", "getParameters", "setParameters", "getParameters$annotations", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class UploadTaskOptions implements InterfaceC7910e, InterfaceC6754l {
    public String fieldName;
    public Map<String, String> headers;
    public String mimeType;
    public Map<String, String> parameters;
    public String httpMethod = "POST";
    public UploadType uploadType = UploadType.BINARY_CONTENT;

    /* JADX INFO: renamed from: expo.modules.filesystem.UploadTaskOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6258a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6258a f23839a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23840b;

        static {
            C6258a c6258a = new C6258a();
            f23839a = c6258a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            C6750h[] c6750hArr2 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
            InterfaceC6758p.a aVar = C6763u.f26773l;
            C6755m c6755m = new C6755m("headers", enumC6764v, c6750hArr2, C6763u.m29613i(Map.class, true, CollectionsKt.m34530p(aVar, aVar), null), 0, c6258a, true, true, false);
            C6755m c6755m2 = new C6755m("httpMethod", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, aVar, 1, c6258a, true, true, false);
            C6755m c6755m3 = new C6755m("uploadType", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29612h(UploadType.class, false, null), 2, c6258a, true, true, false);
            C6750h[] c6750hArr3 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
            InterfaceC6758p.a aVar2 = C6763u.f26774m;
            f23840b = new C6753k(UploadTaskOptions.class, c6750hArr, new C6755m[]{c6755m, c6755m2, c6755m3, new C6755m("fieldName", enumC6764v, c6750hArr3, aVar2, 3, c6258a, true, true, false), new C6755m("mimeType", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, aVar2, 4, c6258a, true, true, false), new C6755m("parameters", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29613i(Map.class, true, CollectionsKt.m34530p(aVar, aVar), null), 5, c6258a, true, true, false)}, C6751i.f26739c, null);
        }

        private C6258a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                return ((UploadTaskOptions) obj).getHeaders();
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                return ((UploadTaskOptions) obj).getHttpMethod();
            }
            if (i10 == 2) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                return ((UploadTaskOptions) obj).getUploadType();
            }
            if (i10 == 3) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                return ((UploadTaskOptions) obj).getFieldName();
            }
            if (i10 == 4) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                return ((UploadTaskOptions) obj).getMimeType();
            }
            if (i10 != 5) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
            return ((UploadTaskOptions) obj).getParameters();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                ((UploadTaskOptions) obj).setHeaders((Map) obj2);
                return;
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.String");
                ((UploadTaskOptions) obj).setHttpMethod((String) obj2);
                return;
            }
            if (i10 == 2) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type expo.modules.filesystem.UploadType");
                ((UploadTaskOptions) obj).setUploadType((UploadType) obj2);
            } else if (i10 == 3) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                ((UploadTaskOptions) obj).setFieldName((String) obj2);
            } else if (i10 == 4) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                ((UploadTaskOptions) obj).setMimeType((String) obj2);
            } else {
                if (i10 != 5) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.UploadTaskOptions");
                ((UploadTaskOptions) obj).setParameters((Map) obj2);
            }
        }
    }

    public final String getFieldName() {
        return this.fieldName;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getHttpMethod() {
        return this.httpMethod;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6258a.f23840b;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    public final UploadType getUploadType() {
        return this.uploadType;
    }

    public final void setFieldName(String str) {
        this.fieldName = str;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public final void setHttpMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.httpMethod = str;
    }

    public final void setMimeType(String str) {
        this.mimeType = str;
    }

    public final void setParameters(Map<String, String> map) {
        this.parameters = map;
    }

    public final void setUploadType(UploadType uploadType) {
        Intrinsics.checkNotNullParameter(uploadType, "<set-?>");
        this.uploadType = uploadType;
    }

    @InterfaceC7906a
    public static /* synthetic */ void getFieldName$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getHeaders$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getHttpMethod$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getMimeType$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getParameters$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getUploadType$annotations() {
    }
}
