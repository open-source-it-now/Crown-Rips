package p139L6;

import expo.modules.filesystem.UploadTaskOptions;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okio.AbstractC8560s;
import okio.InterfaceC8550i;
import p175O6.InterfaceC1820g;
import p462l8.AbstractC8202g;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: L6.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1351s {

    /* JADX INFO: renamed from: L6.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends RequestBody {

        /* JADX INFO: renamed from: a */
        private final Lazy f4550a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC1820g f4551b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f4552c;

        a(final InterfaceC1820g interfaceC1820g, String str) {
            this.f4551b = interfaceC1820g;
            this.f4552c = str;
            this.f4550a = AbstractC8202g.m35228a(new Function0() { // from class: L6.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(AbstractC1351s.a.m5154c(interfaceC1820g));
                }
            });
        }

        /* JADX INFO: renamed from: b */
        private final long m5153b() {
            return ((Number) this.f4550a.getValue()).longValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final long m5154c(InterfaceC1820g interfaceC1820g) {
            return interfaceC1820g.length();
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return m5153b();
        }

        @Override // okhttp3.RequestBody
        /* JADX INFO: renamed from: contentType */
        public MediaType getContentType() {
            String str = this.f4552c;
            if (str != null) {
                return MediaType.INSTANCE.parse(str);
            }
            return null;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(InterfaceC8550i sink) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            InputStream inputStreamMo7035C = this.f4551b.mo7035C();
            try {
                sink.mo36961P0(AbstractC8560s.m37046j(inputStreamMo7035C));
                AbstractC9148c.m39313a(inputStreamMo7035C, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(inputStreamMo7035C, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final RequestBody m5150b(InterfaceC1820g interfaceC1820g, String str) {
        return new a(interfaceC1820g, str);
    }

    /* JADX INFO: renamed from: c */
    public static final RequestBody m5151c(InterfaceC1820g file, UploadTaskOptions options) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(options, "options");
        MultipartBody.Builder type = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM);
        Map<String, String> parameters = options.getParameters();
        if (parameters != null) {
            for (Map.Entry<String, String> entry : parameters.entrySet()) {
                type.addFormDataPart(entry.getKey(), entry.getValue());
            }
        }
        String fileName = file.getFileName();
        if (fileName == null) {
            fileName = "upload";
        }
        String mimeType = options.getMimeType();
        if (mimeType == null && (mimeType = file.getType()) == null && (mimeType = URLConnection.guessContentTypeFromName(fileName)) == null) {
            mimeType = "application/octet-stream";
        }
        String fieldName = options.getFieldName();
        if (fieldName == null) {
            fieldName = fileName;
        }
        type.addFormDataPart(fieldName, fileName, m5150b(file, mimeType));
        return type.build();
    }
}
