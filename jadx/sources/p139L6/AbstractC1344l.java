package p139L6;

import android.net.Uri;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import java.io.File;
import java.net.URI;
import java.net.URLConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p175O6.C1817d;
import p175O6.C1818e;
import p175O6.InterfaceC1820g;

/* JADX INFO: renamed from: L6.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1344l {
    /* JADX INFO: renamed from: a */
    public static final long m4961a(int i10, long j10, long j11) {
        if (i10 == 206 && j10 >= 0) {
            return j11 + j10;
        }
        if (i10 == 206) {
            return -1L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: b */
    public static final String m4962b(URI uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String strU0 = StringsKt.m34873U0(path, '/', null, 2, null);
        if (StringsKt.m34894f0(strU0)) {
            String lastPathSegment = Uri.parse(uri.toString()).getLastPathSegment();
            strU0 = lastPathSegment != null ? lastPathSegment : "";
        }
        return StringsKt.m34894f0(strU0) ? "download" : strU0;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1820g m4963c(FileSystemPath to, URI url) throws C1323E {
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!(to instanceof FileSystemDirectory)) {
            if (to instanceof FileSystemFile) {
                return to.m26785v1();
            }
            throw new C1323E("Invalid destination type");
        }
        String strM4962b = m4962b(url);
        Object objM26785v1 = to.m26785v1();
        if (!(objM26785v1 instanceof C1818e)) {
            if (objM26785v1 instanceof C1817d) {
                return new C1817d(Uri.fromFile(new File((File) objM26785v1, strM4962b)));
            }
            throw new C1323E("Invalid destination directory type");
        }
        C1818e c1818e = (C1818e) objM26785v1;
        C1818e c1818eM7056b = c1818e.m7056b(strM4962b);
        if (c1818eM7056b != null) {
            return c1818eM7056b;
        }
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(strM4962b);
        if (strGuessContentTypeFromName == null) {
            strGuessContentTypeFromName = "application/octet-stream";
        }
        InterfaceC1820g interfaceC1820gMo7044L = c1818e.mo7044L(strGuessContentTypeFromName, strM4962b);
        if (interfaceC1820gMo7044L != null) {
            return interfaceC1820gMo7044L;
        }
        throw new C1323E("Unable to create destination file");
    }
}
