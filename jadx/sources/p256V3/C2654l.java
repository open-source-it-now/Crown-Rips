package p256V3;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.List;
import java.util.ListIterator;
import java.util.zip.GZIPOutputStream;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.AbstractC8544c;
import okio.C8552k;
import okio.InterfaceC8538F;
import okio.InterfaceC8550i;
import p110J1.AbstractC1026a;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: V3.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2654l {

    /* JADX INFO: renamed from: a */
    public static final C2654l f9381a = new C2654l();

    /* JADX INFO: renamed from: V3.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends RequestBody {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MediaType f9382a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InputStream f9383b;

        a(MediaType mediaType, InputStream inputStream) {
            this.f9382a = mediaType;
            this.f9383b = inputStream;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            try {
                return this.f9383b.available();
            } catch (IOException unused) {
                return 0L;
            }
        }

        @Override // okhttp3.RequestBody
        /* JADX INFO: renamed from: contentType */
        public MediaType getContentType() {
            return this.f9382a;
        }

        @Override // okhttp3.RequestBody
        public boolean isOneShot() {
            return true;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(InterfaceC8550i sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            InterfaceC8538F interfaceC8538FM36919e = null;
            try {
                interfaceC8538FM36919e = AbstractC8544c.m36920a().m36919e(this.f9383b);
                sink.mo36961P0(interfaceC8538FM36919e);
            } finally {
                if (interfaceC8538FM36919e != null) {
                    C2654l.f9381a.m10268b(interfaceC8538FM36919e);
                }
            }
        }
    }

    private C2654l() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m10268b(InterfaceC8538F interfaceC8538F) {
        try {
            interfaceC8538F.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static final RequestBody m10269c(MediaType mediaType, InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        return new a(mediaType, inputStream);
    }

    /* JADX INFO: renamed from: d */
    public static final RequestBody m10270d(MediaType mediaType, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            byte[] bytes = body.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            RequestBody.Companion companion = RequestBody.INSTANCE;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return RequestBody.Companion.create$default(companion, mediaType, byteArray, 0, 0, 12, (Object) null);
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C2650h m10271e(RequestBody requestBody, InterfaceC2649g listener) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C2650h(requestBody, listener);
    }

    /* JADX INFO: renamed from: f */
    private final InputStream m10272f(Context context, Uri uri) throws IOException {
        File fileCreateTempFile = File.createTempFile("RequestBodyUtil", "temp", context.getApplicationContext().getCacheDir());
        fileCreateTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpenStream);
                try {
                    fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                    AbstractC9148c.m39313a(readableByteChannelNewChannel, null);
                    AbstractC9148c.m39313a(inputStreamOpenStream, null);
                    AbstractC9148c.m39313a(fileOutputStream, null);
                    return fileInputStream;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(readableByteChannelNewChannel, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC9148c.m39313a(inputStreamOpenStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                AbstractC9148c.m39313a(fileOutputStream, th5);
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final RequestBody m10273g(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        int iHashCode = method.hashCode();
        if (iHashCode == 79599 ? method.equals("PUT") : iHashCode == 2461856 ? method.equals("POST") : iHashCode == 75900968 && method.equals("PATCH")) {
            return RequestBody.INSTANCE.create((MediaType) null, C8552k.f32289e);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final InputStream m10274h(Context context, String fileContentUriStr) {
        List listM;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileContentUriStr, "fileContentUriStr");
        try {
            Uri uri = Uri.parse(fileContentUriStr);
            String scheme = uri.getScheme();
            if (scheme != null && StringsKt.m35015K(scheme, "http", false, 2, null)) {
                C2654l c2654l = f9381a;
                Intrinsics.m34619d(uri);
                return c2654l.m10272f(context, uri);
            }
            if (!StringsKt.m35015K(fileContentUriStr, "data:", false, 2, null)) {
                return context.getContentResolver().openInputStream(uri);
            }
            List listM34837g = new Regex(",").m34837g(fileContentUriStr, 0);
            if (listM34837g.isEmpty()) {
                listM = CollectionsKt.m34527m();
            } else {
                ListIterator listIterator = listM34837g.listIterator(listM34837g.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listM = CollectionsKt.m34255M0(listM34837g, listIterator.nextIndex() + 1);
                    }
                }
                listM = CollectionsKt.m34527m();
            }
            return new ByteArrayInputStream(Base64.decode(((String[]) listM.toArray(new String[0]))[1], 0));
        } catch (Exception e10) {
            AbstractC1026a.m3960k("ReactNative", "Could not retrieve file for contentUri " + fileContentUriStr, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m10275i(String str) {
        return StringsKt.m35022w("gzip", str, true);
    }
}
