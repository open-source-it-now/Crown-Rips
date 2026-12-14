package expo.modules.filesystem;

import android.net.Uri;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.text.StringsKt;
import p139L6.AbstractC1347o;
import p139L6.C1321C;
import p139L6.C1356x;
import p175O6.InterfaceC1820g;
import p462l8.AbstractC8213r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b#\u0010$R\u0011\u0010'\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010+\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, m34231d2 = {"Lexpo/modules/filesystem/FileSystemDirectory;", "Lexpo/modules/filesystem/FileSystemPath;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "", "fileName", "", "d2", "(Ljava/lang/String;)V", "e2", "()V", "P1", "Lexpo/modules/filesystem/DirectoryInfo;", "a2", "()Lexpo/modules/filesystem/DirectoryInfo;", "Lexpo/modules/filesystem/CreateOptions;", "options", "V1", "(Lexpo/modules/filesystem/CreateOptions;)V", "mimeType", "Lexpo/modules/filesystem/FileSystemFile;", "X1", "(Ljava/lang/String;Ljava/lang/String;)Lexpo/modules/filesystem/FileSystemFile;", "W1", "(Ljava/lang/String;)Lexpo/modules/filesystem/FileSystemDirectory;", "", "", "", "b2", "()Ljava/util/List;", "U1", "()Ljava/lang/String;", "", "c2", "(Lexpo/modules/filesystem/CreateOptions;)Z", "Y1", "()Z", "exists", "", "Z1", "()J", "size", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class FileSystemDirectory extends FileSystemPath {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemDirectory(Uri uri) {
        super(uri);
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S1 */
    public static final boolean m26710S1(InterfaceC1820g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T1 */
    public static final long m26711T1(InterfaceC1820g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length();
    }

    /* JADX INFO: renamed from: d2 */
    private final void m26712d2(String fileName) throws IOException, C1321C {
        AbstractC1347o.m5148f(fileName);
        if (AbstractC1347o.m5145c(getUri()) || AbstractC1347o.m5144b(getUri())) {
            return;
        }
        File canonicalFile = m26774H1().getCanonicalFile();
        File parentFile = new File(canonicalFile, fileName).getCanonicalFile().getParentFile();
        if (!Intrinsics.m34617b(parentFile != null ? parentFile.getCanonicalPath() : null, canonicalFile.getCanonicalPath())) {
            throw new C1321C("child path escapes parent directory");
        }
    }

    @Override // expo.modules.filesystem.FileSystemPath
    /* JADX INFO: renamed from: P1 */
    public void mo26713P1() throws C1356x {
        if (m26785v1().exists() && !m26785v1().isDirectory()) {
            throw new C1356x();
        }
    }

    /* JADX INFO: renamed from: U1 */
    public final String m26714U1() {
        String string = m26785v1().mo7048P().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt.m35021v(string, "/", false, 2, null)) {
            return string;
        }
        return string + "/";
    }

    /* JADX INFO: renamed from: V1 */
    public final void m26715V1(CreateOptions options) throws C1356x, C1321C {
        Intrinsics.checkNotNullParameter(options, "options");
        if (AbstractC1347o.m5145c(getUri())) {
            throw new C1321C("Directory.create function does not work with SAF content:// uris, use `Directory.createDirectory` instead");
        }
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.WRITE);
        if (m26722c2(options)) {
            m26779N1(options);
            if (options.getOverwrite() && m26785v1().exists()) {
                m26785v1().delete();
            }
            if (!(options.getIntermediates() ? m26774H1().mkdirs() : m26774H1().mkdir())) {
                throw new C1321C("directory already exists or could not be created");
            }
        }
    }

    /* JADX INFO: renamed from: W1 */
    public final FileSystemDirectory m26716W1(String fileName) throws C1356x, IOException, C1321C {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.WRITE);
        m26712d2(fileName);
        InterfaceC1820g interfaceC1820gMo7039G = m26785v1().mo7039G(fileName);
        if (interfaceC1820gMo7039G != null) {
            return new FileSystemDirectory(interfaceC1820gMo7039G.mo7048P());
        }
        throw new C1321C("directory could not be created");
    }

    /* JADX INFO: renamed from: X1 */
    public final FileSystemFile m26717X1(String mimeType, String fileName) throws C1356x, IOException, C1321C {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.WRITE);
        m26712d2(fileName);
        InterfaceC1820g interfaceC1820gM26785v1 = m26785v1();
        if (mimeType == null) {
            mimeType = "text/plain";
        }
        InterfaceC1820g interfaceC1820gMo7044L = interfaceC1820gM26785v1.mo7044L(mimeType, fileName);
        if (interfaceC1820gMo7044L != null) {
            return new FileSystemFile(interfaceC1820gMo7044L.mo7048P());
        }
        throw new C1321C("file could not be created");
    }

    /* JADX INFO: renamed from: Y1 */
    public final boolean m26718Y1() {
        if (m26781f1(FilePermissionService.EnumC6290a.READ)) {
            return m26785v1().isDirectory();
        }
        return false;
    }

    /* JADX INFO: renamed from: Z1 */
    public final long m26719Z1() throws C1356x {
        m26780O1(FilePermissionService.EnumC6290a.READ);
        mo26713P1();
        return AbstractC8092j.m34800N(AbstractC8092j.m34795I(AbstractC8092j.m34809x(m26785v1().mo7046N(), new Function1() { // from class: L6.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FileSystemDirectory.m26710S1((InterfaceC1820g) obj));
            }
        }), new Function1() { // from class: L6.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(FileSystemDirectory.m26711T1((InterfaceC1820g) obj));
            }
        }));
    }

    /* JADX INFO: renamed from: a2 */
    public final DirectoryInfo m26720a2() throws C1356x {
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.READ);
        if (!m26785v1().exists()) {
            return new DirectoryInfo(false, AbstractC1347o.m5147e(m26785v1().mo7048P().toString()), null, null, null, null, null, 124, null);
        }
        String strM5147e = AbstractC1347o.m5147e(m26785v1().mo7048P().toString());
        List listMo7042J = m26785v1().mo7042J();
        ArrayList arrayList = new ArrayList();
        Iterator it = listMo7042J.iterator();
        while (it.hasNext()) {
            String fileName = ((InterfaceC1820g) it.next()).getFileName();
            if (fileName != null) {
                arrayList.add(fileName);
            }
        }
        return new DirectoryInfo(true, strM5147e, arrayList, null, Long.valueOf(m26719Z1()), m26775I1(), m26784q1(), 8, null);
    }

    /* JADX INFO: renamed from: b2 */
    public final List m26721b2() throws C1356x {
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.READ);
        List<InterfaceC1820g> listMo7042J = m26785v1().mo7042J();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo7042J, 10));
        for (InterfaceC1820g interfaceC1820g : listMo7042J) {
            String string = interfaceC1820g.mo7048P().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            boolean zIsDirectory = interfaceC1820g.isDirectory();
            Pair pairM35247a = AbstractC8213r.m35247a("isDirectory", Boolean.valueOf(zIsDirectory));
            if (zIsDirectory && !StringsKt.m35021v(string, "/", false, 2, null)) {
                string = string + "/";
            }
            arrayList.add(AbstractC7944L.m34336l(pairM35247a, AbstractC8213r.m35247a("uri", string)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c2 */
    public final boolean m26722c2(CreateOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return (m26785v1().exists() && options.getIdempotent()) ? false : true;
    }

    /* JADX INFO: renamed from: e2 */
    public final void m26723e2() {
    }
}
