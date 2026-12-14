package p573u8;

import com.google.android.gms.common.api.Api;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.collections.AbstractC7960c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p452io.FileWalkDirection;
import kotlin.sequences.Sequence;
import p462l8.C8206k;

/* JADX INFO: renamed from: u8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9153h implements Sequence {

    /* JADX INFO: renamed from: a */
    private final File f34375a;

    /* JADX INFO: renamed from: b */
    private final FileWalkDirection f34376b;

    /* JADX INFO: renamed from: c */
    private final Function1 f34377c;

    /* JADX INFO: renamed from: d */
    private final Function1 f34378d;

    /* JADX INFO: renamed from: e */
    private final Function2 f34379e;

    /* JADX INFO: renamed from: f */
    private final int f34380f;

    /* JADX INFO: renamed from: u8.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File rootDir) {
            super(rootDir);
            Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        }
    }

    /* JADX INFO: renamed from: u8.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends AbstractC7960c {

        /* JADX INFO: renamed from: c */
        private final ArrayDeque f34381c;

        /* JADX INFO: renamed from: u8.h$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private final class a extends a {

            /* JADX INFO: renamed from: b */
            private boolean f34383b;

            /* JADX INFO: renamed from: c */
            private File[] f34384c;

            /* JADX INFO: renamed from: d */
            private int f34385d;

            /* JADX INFO: renamed from: e */
            private boolean f34386e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ b f34387f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f34387f = bVar;
            }

            @Override // p573u8.C9153h.c
            /* JADX INFO: renamed from: b */
            public File mo39325b() {
                if (!this.f34386e && this.f34384c == null) {
                    Function1 function1 = C9153h.this.f34377c;
                    if (function1 != null && !((Boolean) function1.invoke(m39326a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = m39326a().listFiles();
                    this.f34384c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        Function2 function2 = C9153h.this.f34379e;
                        if (function2 != null) {
                            function2.invoke(m39326a(), new C9146a(m39326a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f34386e = true;
                    }
                }
                File[] fileArr = this.f34384c;
                if (fileArr != null) {
                    int i10 = this.f34385d;
                    Intrinsics.m34619d(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f34384c;
                        Intrinsics.m34619d(fileArr2);
                        int i11 = this.f34385d;
                        this.f34385d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f34383b) {
                    this.f34383b = true;
                    return m39326a();
                }
                Function1 function3 = C9153h.this.f34378d;
                if (function3 != null) {
                    function3.invoke(m39326a());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: u8.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private final class C9645b extends c {

            /* JADX INFO: renamed from: b */
            private boolean f34388b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ b f34389c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C9645b(b bVar, File rootFile) {
                super(rootFile);
                Intrinsics.checkNotNullParameter(rootFile, "rootFile");
                this.f34389c = bVar;
            }

            @Override // p573u8.C9153h.c
            /* JADX INFO: renamed from: b */
            public File mo39325b() {
                if (this.f34388b) {
                    return null;
                }
                this.f34388b = true;
                return m39326a();
            }
        }

        /* JADX INFO: renamed from: u8.h$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private final class c extends a {

            /* JADX INFO: renamed from: b */
            private boolean f34390b;

            /* JADX INFO: renamed from: c */
            private File[] f34391c;

            /* JADX INFO: renamed from: d */
            private int f34392d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ b f34393e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f34393e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // p573u8.C9153h.c
            /* JADX INFO: renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public File mo39325b() {
                Function2 function2;
                if (!this.f34390b) {
                    Function1 function1 = C9153h.this.f34377c;
                    if (function1 != null && !((Boolean) function1.invoke(m39326a())).booleanValue()) {
                        return null;
                    }
                    this.f34390b = true;
                    return m39326a();
                }
                File[] fileArr = this.f34391c;
                if (fileArr != null) {
                    int i10 = this.f34392d;
                    Intrinsics.m34619d(fileArr);
                    if (i10 >= fileArr.length) {
                        Function1 function3 = C9153h.this.f34378d;
                        if (function3 != null) {
                            function3.invoke(m39326a());
                        }
                        return null;
                    }
                }
                if (this.f34391c == null) {
                    File[] fileArrListFiles = m39326a().listFiles();
                    this.f34391c = fileArrListFiles;
                    if (fileArrListFiles == null && (function2 = C9153h.this.f34379e) != null) {
                        function2.invoke(m39326a(), new C9146a(m39326a(), null, "Cannot list files in a directory", 2, null));
                    }
                    File[] fileArr2 = this.f34391c;
                    if (fileArr2 != null) {
                        Intrinsics.m34619d(fileArr2);
                    }
                    Function1 function4 = C9153h.this.f34378d;
                    if (function4 != null) {
                        function4.invoke(m39326a());
                    }
                    return null;
                }
                File[] fileArr3 = this.f34391c;
                Intrinsics.m34619d(fileArr3);
                int i11 = this.f34392d;
                this.f34392d = i11 + 1;
                return fileArr3[i11];
            }
        }

        /* JADX INFO: renamed from: u8.h$b$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f34394a;

            static {
                int[] iArr = new int[FileWalkDirection.values().length];
                try {
                    iArr[FileWalkDirection.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f34394a = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f34381c = arrayDeque;
            if (C9153h.this.f34375a.isDirectory()) {
                arrayDeque.push(m39323h(C9153h.this.f34375a));
            } else if (C9153h.this.f34375a.isFile()) {
                arrayDeque.push(new C9645b(this, C9153h.this.f34375a));
            } else {
                m34380e();
            }
        }

        /* JADX INFO: renamed from: h */
        private final a m39323h(File file) {
            int i10 = d.f34394a[C9153h.this.f34376b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new C8206k();
        }

        /* JADX INFO: renamed from: i */
        private final File m39324i() {
            while (true) {
                c cVar = (c) this.f34381c.peek();
                if (cVar == null) {
                    return null;
                }
                File fileMo39325b = cVar.mo39325b();
                if (fileMo39325b == null) {
                    this.f34381c.pop();
                } else {
                    if (Intrinsics.m34617b(fileMo39325b, cVar.m39326a()) || !fileMo39325b.isDirectory() || this.f34381c.size() >= C9153h.this.f34380f) {
                        return fileMo39325b;
                    }
                    this.f34381c.push(m39323h(fileMo39325b));
                }
            }
        }

        @Override // kotlin.collections.AbstractC7960c
        /* JADX INFO: renamed from: d */
        protected void mo4222d() {
            File fileM39324i = m39324i();
            if (fileM39324i != null) {
                m34381f(fileM39324i);
            } else {
                m34380e();
            }
        }
    }

    /* JADX INFO: renamed from: u8.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class c {

        /* JADX INFO: renamed from: a */
        private final File f34395a;

        public c(File root) {
            Intrinsics.checkNotNullParameter(root, "root");
            this.f34395a = root;
        }

        /* JADX INFO: renamed from: a */
        public final File m39326a() {
            return this.f34395a;
        }

        /* JADX INFO: renamed from: b */
        public abstract File mo39325b();
    }

    private C9153h(File file, FileWalkDirection fileWalkDirection, Function1 function1, Function1 function2, Function2 function3, int i10) {
        this.f34375a = file;
        this.f34376b = fileWalkDirection;
        this.f34377c = function1;
        this.f34378d = function2;
        this.f34379e = function3;
        this.f34380f = i10;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new b();
    }

    /* synthetic */ C9153h(File file, FileWalkDirection fileWalkDirection, Function1 function1, Function1 function2, Function2 function3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i11 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection, function1, function2, function3, (i11 & 32) != 0 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9153h(File start, FileWalkDirection direction) {
        this(start, direction, null, null, null, 0, 32, null);
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(direction, "direction");
    }
}
