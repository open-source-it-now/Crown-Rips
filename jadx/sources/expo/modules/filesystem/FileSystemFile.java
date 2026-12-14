package expo.modules.filesystem;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.google.firebase.analytics.FirebaseAnalytics;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.AbstractC8112c;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p139L6.AbstractC1345m;
import p139L6.AbstractC1347o;
import p139L6.C1321C;
import p139L6.C1355w;
import p139L6.C1357y;
import p175O6.C1817d;
import p175O6.C1818e;
import p175O6.InterfaceC1820g;
import p259V6.C2676d;
import p357d7.C6026g;
import p357d7.C6029j;
import p511p7.InterfaceC8631j;
import p573u8.AbstractC9147b;
import p573u8.AbstractC9148c;
import p573u8.AbstractC9163r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00192\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u001c2\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010 J\r\u0010#\u001a\u00020\u001c¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\b\u0010\u000b\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u00101\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0017\u00104\u001a\u00020\u00138F¢\u0006\f\u0012\u0004\b3\u0010\b\u001a\u0004\b2\u0010 R\u0013\u00108\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0013\u0010:\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b9\u0010 ¨\u0006;"}, m34231d2 = {"Lexpo/modules/filesystem/FileSystemFile;", "Lexpo/modules/filesystem/FileSystemPath;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "", "e2", "()V", "P1", "Lexpo/modules/filesystem/CreateOptions;", "options", "U1", "(Lexpo/modules/filesystem/CreateOptions;)V", "Lexpo/modules/filesystem/FileMode;", "mode", "Lexpo/modules/filesystem/FileSystemFileHandle;", "c2", "(Lexpo/modules/filesystem/FileMode;)Lexpo/modules/filesystem/FileSystemFileHandle;", "", FirebaseAnalytics.Param.CONTENT, "", "append", "f2", "(Ljava/lang/String;Z)V", "Lp7/j;", "g2", "(Lp7/j;Z)V", "", "h2", "([BZ)V", "R1", "()Ljava/lang/String;", "d2", "S1", "T1", "()[B", "Q1", "()Landroid/net/Uri;", "Lexpo/modules/filesystem/InfoOptions;", "Lexpo/modules/filesystem/FileInfo;", "b2", "(Lexpo/modules/filesystem/InfoOptions;)Lexpo/modules/filesystem/FileInfo;", "Landroid/content/ContentResolver;", "W1", "()Landroid/content/ContentResolver;", "contentResolver", "X1", "()Z", "exists", "Y1", "getMd5$annotations", "md5", "", "Z1", "()Ljava/lang/Long;", "size", "a2", "type", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class FileSystemFile extends FileSystemPath {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemFile(Uri uri) {
        super(uri);
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    /* JADX INFO: renamed from: V1 */
    public static /* synthetic */ void m26747V1(FileSystemFile fileSystemFile, CreateOptions createOptions, int i10, Object obj) throws C1355w, C1321C {
        if ((i10 & 1) != 0) {
            createOptions = new CreateOptions(false, false, false, 7, null);
        }
        fileSystemFile.m26753U1(createOptions);
    }

    /* JADX INFO: renamed from: W1 */
    private final ContentResolver m26748W1() throws C6029j {
        Context contextM10378z;
        ContentResolver contentResolver;
        C2676d c2676dM26948o = m26948o();
        if (c2676dM26948o == null || (contextM10378z = c2676dM26948o.m10378z()) == null || (contentResolver = contextM10378z.getContentResolver()) == null) {
            throw new C6029j();
        }
        return contentResolver;
    }

    @Override // expo.modules.filesystem.FileSystemPath
    /* JADX INFO: renamed from: P1 */
    public void mo26713P1() throws C1355w {
        m26780O1(FilePermissionService.EnumC6290a.READ);
        if (m26785v1().exists() && m26785v1().isDirectory()) {
            throw new C1355w();
        }
    }

    /* JADX INFO: renamed from: Q1 */
    public final Uri m26749Q1() throws C1355w, C1357y {
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.READ);
        InterfaceC1820g interfaceC1820gM26785v1 = m26785v1();
        C2676d c2676dM26948o = m26948o();
        if (c2676dM26948o != null) {
            return interfaceC1820gM26785v1.mo7038F(c2676dM26948o);
        }
        throw new C1357y();
    }

    /* JADX INFO: renamed from: R1 */
    public final String m26750R1() {
        String string = m26785v1().mo7048P().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.m35021v(string, "/", false, 2, null) ? StringsKt.m35027h1(string, 1) : string;
    }

    /* JADX INFO: renamed from: S1 */
    public final String m26751S1() throws C1355w, IOException {
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.READ);
        InputStream inputStreamMo7035C = m26785v1().mo7035C();
        try {
            String strEncodeToString = Base64.encodeToString(AbstractC9147b.m39312c(inputStreamMo7035C), 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            AbstractC9148c.m39313a(inputStreamMo7035C, null);
            return strEncodeToString;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(inputStreamMo7035C, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: T1 */
    public final byte[] m26752T1() throws C1355w, IOException {
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.READ);
        InputStream inputStreamMo7035C = m26785v1().mo7035C();
        try {
            byte[] bArrM39312c = AbstractC9147b.m39312c(inputStreamMo7035C);
            AbstractC9148c.m39313a(inputStreamMo7035C, null);
            return bArrM39312c;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(inputStreamMo7035C, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: U1 */
    public final void m26753U1(CreateOptions options) throws C1355w, C1321C {
        File parentFile;
        Intrinsics.checkNotNullParameter(options, "options");
        if (AbstractC1347o.m5145c(getUri())) {
            throw new C1321C("File.create function does not work with SAF content:// uris, use `Directory.createFile` instead");
        }
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.WRITE);
        m26779N1(options);
        if (options.getOverwrite() && m26754X1()) {
            m26774H1().delete();
        }
        if (options.getIntermediates() && (parentFile = m26774H1().getParentFile()) != null) {
            parentFile.mkdirs();
        }
        if (!m26774H1().createNewFile()) {
            throw new C1321C("file already exists or could not be created");
        }
    }

    /* JADX INFO: renamed from: X1 */
    public final boolean m26754X1() {
        if (m26781f1(FilePermissionService.EnumC6290a.READ)) {
            return m26785v1().isFile();
        }
        return false;
    }

    /* JADX INFO: renamed from: Y1 */
    public final String m26755Y1() throws NoSuchAlgorithmException, IOException {
        m26780O1(FilePermissionService.EnumC6290a.READ);
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        InputStream inputStreamMo7035C = m26785v1().mo7035C();
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i10 = inputStreamMo7035C.read(bArr);
                if (i10 == -1) {
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    String strM34946v = AbstractC8112c.m34946v(bArrDigest, null, 1, null);
                    AbstractC9148c.m39313a(inputStreamMo7035C, null);
                    return strM34946v;
                }
                messageDigest.update(bArr, 0, i10);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(inputStreamMo7035C, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Z1 */
    public final Long m26756Z1() {
        if (m26785v1().exists()) {
            return Long.valueOf(m26785v1().length());
        }
        return null;
    }

    /* JADX INFO: renamed from: a2 */
    public final String m26757a2() {
        return m26785v1().getType();
    }

    /* JADX INFO: renamed from: b2 */
    public final FileInfo m26758b2(InfoOptions options) throws C1355w {
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.READ);
        if (!m26785v1().exists()) {
            return new FileInfo(false, AbstractC1347o.m5147e(m26785v1().mo7048P().toString()), null, null, null, null, 60, null);
        }
        FileInfo fileInfo = new FileInfo(true, AbstractC1347o.m5147e(m26785v1().mo7048P().toString()), null, m26756Z1(), m26775I1(), m26784q1(), 4, null);
        if (options != null && Intrinsics.m34617b(options.getMd5(), Boolean.TRUE)) {
            fileInfo.setMd5(m26755Y1());
        }
        return fileInfo;
    }

    /* JADX INFO: renamed from: c2 */
    public final FileSystemFileHandle m26759c2(FileMode mode) throws C6026g {
        Object objM26785v1 = m26785v1();
        if (mode == null) {
            mode = objM26785v1 instanceof C1818e ? FileMode.READ : FileMode.READ_WRITE;
        }
        Iterator it = AbstractC1345m.m4964a(mode).iterator();
        while (it.hasNext()) {
            m26780O1((FilePermissionService.EnumC6290a) it.next());
        }
        if (objM26785v1 instanceof C1817d) {
            return FileSystemFileHandle.INSTANCE.m26771b((File) objM26785v1, mode);
        }
        if (objM26785v1 instanceof C1818e) {
            return FileSystemFileHandle.INSTANCE.m26770a(((C1818e) objM26785v1).mo7048P(), mode, m26748W1());
        }
        throw new C6026g("File handle is not supported for " + m26785v1().mo7048P(), null, 2, null);
    }

    /* JADX INFO: renamed from: d2 */
    public final String m26760d2() throws C1355w, IOException {
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.READ);
        InputStream inputStreamMo7035C = m26785v1().mo7035C();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamMo7035C, Charsets.UTF_8), 8192);
            try {
                String strM39357h = AbstractC9163r.m39357h(bufferedReader);
                AbstractC9148c.m39313a(bufferedReader, null);
                AbstractC9148c.m39313a(inputStreamMo7035C, null);
                return strM39357h;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC9148c.m39313a(inputStreamMo7035C, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: f2 */
    public final void m26762f2(String content, boolean append) throws C1355w, IOException, C1321C {
        Intrinsics.checkNotNullParameter(content, "content");
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.WRITE);
        if (!m26754X1()) {
            m26747V1(this, null, 1, null);
        }
        OutputStream outputStreamMo7041I = m26785v1().mo7041I(append);
        try {
            byte[] bytes = content.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            outputStreamMo7041I.write(bytes);
            Unit unit = Unit.f30640a;
            AbstractC9148c.m39313a(outputStreamMo7041I, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(outputStreamMo7041I, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g2 */
    public final void m26763g2(InterfaceC8631j content, boolean append) throws C1355w, IOException, C1321C {
        Intrinsics.checkNotNullParameter(content, "content");
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.WRITE);
        if (!m26754X1()) {
            m26747V1(this, null, 1, null);
        }
        if (!AbstractC1347o.m5145c(getUri())) {
            FileOutputStream fileOutputStream = new FileOutputStream(m26774H1(), append);
            try {
                fileOutputStream.getChannel().write(content.toDirectBuffer());
                AbstractC9148c.m39313a(fileOutputStream, null);
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(fileOutputStream, th);
                    throw th2;
                }
            }
        }
        OutputStream outputStreamMo7041I = m26785v1().mo7041I(append);
        try {
            byte[] bArr = new byte[content.mo26899e()];
            content.toDirectBuffer().get(bArr);
            outputStreamMo7041I.write(bArr);
            Unit unit = Unit.f30640a;
            AbstractC9148c.m39313a(outputStreamMo7041I, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC9148c.m39313a(outputStreamMo7041I, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: h2 */
    public final void m26764h2(byte[] content, boolean append) throws C1355w, IOException, C1321C {
        Intrinsics.checkNotNullParameter(content, "content");
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.WRITE);
        if (!m26754X1()) {
            m26747V1(this, null, 1, null);
        }
        if (AbstractC1347o.m5145c(getUri())) {
            OutputStream outputStreamMo7041I = m26785v1().mo7041I(append);
            try {
                outputStreamMo7041I.write(content);
                Unit unit = Unit.f30640a;
                AbstractC9148c.m39313a(outputStreamMo7041I, null);
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(outputStreamMo7041I, th);
                    throw th2;
                }
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(m26774H1(), append);
        try {
            fileOutputStream.write(content);
            Unit unit2 = Unit.f30640a;
            AbstractC9148c.m39313a(fileOutputStream, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC9148c.m39313a(fileOutputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: e2 */
    public final void m26761e2() {
    }
}
