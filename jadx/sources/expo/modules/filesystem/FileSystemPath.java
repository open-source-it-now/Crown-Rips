package expo.modules.filesystem;

import android.content.Context;
import android.net.Uri;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p139L6.AbstractC1347o;
import p139L6.C1321C;
import p139L6.C1322D;
import p139L6.C1353u;
import p151M6.C1530d;
import p175O6.C1814a;
import p175O6.C1815b;
import p175O6.C1817d;
import p175O6.C1818e;
import p175O6.InterfaceC1820g;
import p190P9.AbstractC1948K;
import p190P9.AbstractC2003i;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p259V6.C2676d;
import p357d7.C6029j;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010 \u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0005R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0011\u0010.\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u00102\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00106\u001a\u0004\u0018\u0001038F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0013\u00108\u001a\u0004\u0018\u0001038F¢\u0006\u0006\u001a\u0004\b7\u00105¨\u00069"}, m34231d2 = {"Lexpo/modules/filesystem/FileSystemPath;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "", "path", "Lexpo/modules/kotlin/services/FilePermissionService$a;", "permission", "", "g1", "(Ljava/lang/String;Lexpo/modules/kotlin/services/FilePermissionService$a;)Z", "newName", "M1", "(Ljava/lang/String;)Landroid/net/Uri;", "", "m1", "()V", "P1", "O1", "(Lexpo/modules/kotlin/services/FilePermissionService$a;)V", "f1", "(Lexpo/modules/kotlin/services/FilePermissionService$a;)Z", "Lexpo/modules/filesystem/CreateOptions;", "options", "N1", "(Lexpo/modules/filesystem/CreateOptions;)V", "to", "Lexpo/modules/filesystem/RelocationOptions;", "k1", "(Lexpo/modules/filesystem/FileSystemPath;Lexpo/modules/filesystem/RelocationOptions;Lo8/c;)Ljava/lang/Object;", "K1", "L1", "(Ljava/lang/String;)V", "c", "Landroid/net/Uri;", "J1", "()Landroid/net/Uri;", "setUri", "LO6/g;", "d", "LO6/g;", "fileAdapter", "v1", "()LO6/g;", "file", "Ljava/io/File;", "H1", "()Ljava/io/File;", "javaFile", "", "I1", "()Ljava/lang/Long;", "modificationTime", "q1", "creationTime", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public abstract class FileSystemPath extends SharedObject {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Uri uri;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private InterfaceC1820g fileAdapter;

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemPath$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6239a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f23783a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ FileSystemPath f23785c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RelocationOptions f23786d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6239a(FileSystemPath fileSystemPath, RelocationOptions relocationOptions, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f23785c = fileSystemPath;
            this.f23786d = relocationOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return FileSystemPath.this.new C6239a(this.f23785c, this.f23786d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C6239a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f23783a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC1820g interfaceC1820gM26785v1 = FileSystemPath.this.m26785v1();
                C1530d c1530dM5143a = AbstractC1347o.m5143a(this.f23785c, this.f23786d.getOverwrite());
                this.f23783a = 1;
                if (interfaceC1820gM26785v1.mo7036D(c1530dM5143a, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemPath$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6240b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        /* synthetic */ Object f23787a;

        /* JADX INFO: renamed from: c */
        int f23789c;

        C6240b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f23787a = obj;
            this.f23789c |= Integer.MIN_VALUE;
            return FileSystemPath.this.m26777K1(null, null, this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemPath$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6241c extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f23790a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ FileSystemPath f23792c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RelocationOptions f23793d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6241c(FileSystemPath fileSystemPath, RelocationOptions relocationOptions, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f23792c = fileSystemPath;
            this.f23793d = relocationOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return FileSystemPath.this.new C6241c(this.f23792c, this.f23793d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C6241c) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f23790a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            InterfaceC1820g interfaceC1820gM26785v1 = FileSystemPath.this.m26785v1();
            C1530d c1530dM5143a = AbstractC1347o.m5143a(this.f23792c, this.f23793d.getOverwrite());
            this.f23790a = 1;
            Object objMo7040H = interfaceC1820gM26785v1.mo7040H(c1530dM5143a, this);
            return objMo7040H == objE ? objE : objMo7040H;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemPath(Uri uri) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
    }

    /* JADX INFO: renamed from: M1 */
    private final Uri m26772M1(String newName) {
        String string = this.uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strSubstring = string.substring(0, StringsKt.m34898i0(StringsKt.m34893e1(string, '/'), '/', 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string2 = Uri.parse(strSubstring).buildUpon().appendPath(newName).build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (this instanceof FileSystemDirectory) {
            string2 = string2 + "/";
        }
        Uri uri = Uri.parse(string2);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX INFO: renamed from: g1 */
    private final boolean m26773g1(String path, FilePermissionService.EnumC6290a permission) throws C6029j {
        EnumSet enumSetNoneOf;
        FilePermissionService filePermissionServiceM10371s;
        Context contextM10378z;
        C2676d c2676dM26948o = m26948o();
        if (c2676dM26948o == null || (filePermissionServiceM10371s = c2676dM26948o.m10371s()) == null) {
            enumSetNoneOf = EnumSet.noneOf(FilePermissionService.EnumC6290a.class);
        } else {
            C2676d c2676dM26948o2 = m26948o();
            if (c2676dM26948o2 == null || (contextM10378z = c2676dM26948o2.m10378z()) == null) {
                throw new C6029j();
            }
            enumSetNoneOf = filePermissionServiceM10371s.m26931d(contextM10378z, path);
            if (enumSetNoneOf == null) {
                enumSetNoneOf = EnumSet.noneOf(FilePermissionService.EnumC6290a.class);
            }
        }
        return enumSetNoneOf.contains(permission);
    }

    /* JADX INFO: renamed from: H1 */
    public final File m26774H1() throws Exception {
        if (!AbstractC1347o.m5145c(this.uri)) {
            Object objM26785v1 = m26785v1();
            Intrinsics.m34620e(objM26785v1, "null cannot be cast to non-null type java.io.File");
            return (File) objM26785v1;
        }
        throw new Exception("This method cannot be used with content URIs: " + this.uri);
    }

    /* JADX INFO: renamed from: I1 */
    public final Long m26775I1() {
        mo26713P1();
        return m26785v1().mo7047O();
    }

    /* JADX INFO: renamed from: J1, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: K1 */
    public final Object m26777K1(FileSystemPath fileSystemPath, RelocationOptions relocationOptions, InterfaceC8486c interfaceC8486c) {
        C6240b c6240b;
        if (interfaceC8486c instanceof C6240b) {
            c6240b = (C6240b) interfaceC8486c;
            int i10 = c6240b.f23789c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6240b.f23789c = i10 - Integer.MIN_VALUE;
            } else {
                c6240b = new C6240b(interfaceC8486c);
            }
        } else {
            c6240b = new C6240b(interfaceC8486c);
        }
        Object objM7749g = c6240b.f23787a;
        Object objE = AbstractC8638b.m37196e();
        int i11 = c6240b.f23789c;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objM7749g);
            mo26713P1();
            fileSystemPath.mo26713P1();
            FilePermissionService.EnumC6290a enumC6290a = FilePermissionService.EnumC6290a.WRITE;
            m26780O1(enumC6290a);
            fileSystemPath.m26780O1(enumC6290a);
            AbstractC1948K abstractC1948KM7739b = C1995f0.m7739b();
            C6241c c6241c = new C6241c(fileSystemPath, relocationOptions, null);
            c6240b.f23789c = 1;
            objM7749g = AbstractC2003i.m7749g(abstractC1948KM7739b, c6241c, c6240b);
            if (objM7749g == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(objM7749g);
        }
        this.uri = (Uri) objM7749g;
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: L1 */
    public final void m26778L1(String newName) throws IOException, C1321C {
        Intrinsics.checkNotNullParameter(newName, "newName");
        mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.WRITE);
        AbstractC1347o.m5148f(newName);
        File parentFile = m26774H1().getParentFile();
        if (parentFile == null) {
            throw new C1321C("parent directory does not exist");
        }
        String canonicalPath = parentFile.getCanonicalPath();
        File file = new File(parentFile, newName);
        File parentFile2 = file.getCanonicalFile().getParentFile();
        if (!Intrinsics.m34617b(parentFile2 != null ? parentFile2.getCanonicalPath() : null, canonicalPath)) {
            throw new C1321C("child path escapes parent directory");
        }
        Path path = m26774H1().toPath();
        Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
        Path path2 = file.toPath();
        Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
        Intrinsics.checkNotNullExpressionValue(Files.move(path, path2, (CopyOption[]) Arrays.copyOf(new CopyOption[0], 0)), "move(...)");
        this.uri = m26772M1(newName);
    }

    /* JADX INFO: renamed from: N1 */
    public final void m26779N1(CreateOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        if (!options.getOverwrite() && m26785v1().exists()) {
            throw new C1321C("it already exists");
        }
    }

    /* JADX INFO: renamed from: O1 */
    public final void m26780O1(FilePermissionService.EnumC6290a permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (!m26781f1(permission)) {
            throw new C1353u(permission);
        }
    }

    /* JADX INFO: renamed from: P1 */
    public abstract void mo26713P1();

    /* JADX INFO: renamed from: f1 */
    public final boolean m26781f1(FilePermissionService.EnumC6290a permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (AbstractC1347o.m5145c(this.uri) || AbstractC1347o.m5144b(this.uri)) {
            return true;
        }
        String path = m26774H1().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return m26773g1(path, permission);
    }

    /* JADX INFO: renamed from: k1 */
    public final Object m26782k1(FileSystemPath fileSystemPath, RelocationOptions relocationOptions, InterfaceC8486c interfaceC8486c) {
        mo26713P1();
        fileSystemPath.mo26713P1();
        m26780O1(FilePermissionService.EnumC6290a.READ);
        fileSystemPath.m26780O1(FilePermissionService.EnumC6290a.WRITE);
        Object objM7749g = AbstractC2003i.m7749g(C1995f0.m7739b(), new C6239a(fileSystemPath, relocationOptions, null), interfaceC8486c);
        return objM7749g == AbstractC8638b.m37196e() ? objM7749g : Unit.f30640a;
    }

    /* JADX INFO: renamed from: m1 */
    public final void m26783m1() throws C1322D {
        m26780O1(FilePermissionService.EnumC6290a.WRITE);
        if (!m26785v1().exists()) {
            throw new C1322D("uri '" + m26785v1().mo7048P() + "' does not exist");
        }
        if (m26785v1().isDirectory()) {
            if (m26785v1().mo7045M()) {
                return;
            }
            throw new C1322D("failed to delete '" + m26785v1().mo7048P() + "'");
        }
        if (m26785v1().delete()) {
            return;
        }
        throw new C1322D("failed to delete '" + m26785v1().mo7048P() + "'");
    }

    /* JADX INFO: renamed from: q1 */
    public final Long m26784q1() {
        return m26785v1().getCreationTime();
    }

    /* JADX INFO: renamed from: v1 */
    public final InterfaceC1820g m26785v1() {
        Context contextM10378z;
        InterfaceC1820g c1814a;
        InterfaceC1820g interfaceC1820g = this.fileAdapter;
        if (Intrinsics.m34617b(interfaceC1820g != null ? interfaceC1820g.mo7048P() : null, this.uri)) {
            return interfaceC1820g;
        }
        C2676d c2676dM26948o = m26948o();
        if (c2676dM26948o == null || (contextM10378z = c2676dM26948o.m10378z()) == null) {
            throw new C6029j();
        }
        if (AbstractC1347o.m5146d(this.uri, contextM10378z)) {
            c1814a = new C1818e(contextM10378z, this.uri);
        } else if (AbstractC1347o.m5145c(this.uri)) {
            c1814a = new C1815b(contextM10378z, this.uri);
        } else {
            c1814a = AbstractC1347o.m5144b(this.uri) ? new C1814a(contextM10378z, this.uri) : new C1817d(this.uri);
        }
        this.fileAdapter = c1814a;
        return c1814a;
    }
}
