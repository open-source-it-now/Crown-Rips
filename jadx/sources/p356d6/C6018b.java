package p356d6;

import android.content.Context;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import p383f6.AbstractC6483d;

/* JADX INFO: renamed from: d6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6018b {

    /* JADX INFO: renamed from: d6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22886a;

        static {
            int[] iArr = new int[d.values().length];
            f22886a = iArr;
            try {
                iArr[d.CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22886a[d.INTERNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: d6.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class b {

        /* JADX INFO: renamed from: a */
        private Context f22887a;

        /* JADX INFO: renamed from: b */
        private String f22888b;

        /* JADX INFO: renamed from: c */
        private d f22889c;

        /* synthetic */ b(C6018b c6018b, Context context, a aVar) {
            this(context);
        }

        /* JADX INFO: renamed from: a */
        public b m25593a(d dVar) {
            this.f22889c = dVar;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m25594b(String str) {
            this.f22888b = C6018b.this.m25589e(str);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public boolean m25595c() {
            d dVar = this.f22889c;
            if (dVar == null) {
                AbstractC6483d.m27584c("Parent dir wasn't set when attempting to delete", new Object[0]);
                return false;
            }
            if (this.f22888b == null) {
                AbstractC6483d.m27584c("Missing a file name to delete", new Object[0]);
                return false;
            }
            int i10 = a.f22886a[dVar.ordinal()];
            if (i10 == 1) {
                File file = new File(this.f22887a.getCacheDir(), this.f22888b);
                return !file.exists() || file.delete();
            }
            if (i10 != 2) {
                return false;
            }
            return this.f22887a.deleteFile(this.f22888b);
        }

        private b(Context context) {
            this.f22887a = context;
        }
    }

    /* JADX INFO: renamed from: d6.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class c {

        /* JADX INFO: renamed from: a */
        private Context f22891a;

        /* JADX INFO: renamed from: b */
        private String f22892b;

        /* JADX INFO: renamed from: c */
        private FileInputStream f22893c;

        /* synthetic */ c(C6018b c6018b, Context context, a aVar) {
            this(context);
        }

        /* JADX INFO: renamed from: a */
        public String m25596a() {
            if (this.f22893c == null) {
                return null;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f22893c));
            try {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb2.toString();
                            try {
                                bufferedReader.close();
                                return string;
                            } catch (IOException e10) {
                                AbstractC6483d.m27584c(e10.getMessage(), new Object[0]);
                                return string;
                            }
                        }
                        sb2.append(line);
                        sb2.append("\n");
                        try {
                            bufferedReader.close();
                        } catch (IOException e11) {
                            AbstractC6483d.m27584c(e11.getMessage(), new Object[0]);
                        }
                        throw th;
                    }
                } catch (IOException e12) {
                    AbstractC6483d.m27584c(e12.getMessage(), new Object[0]);
                    try {
                        bufferedReader.close();
                    } catch (IOException e13) {
                        AbstractC6483d.m27584c(e13.getMessage(), new Object[0]);
                    }
                    return null;
                }
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        public c m25597b(d dVar) {
            if (this.f22892b == null) {
                AbstractC6483d.m27584c("Missing file name to read from", new Object[0]);
                return this;
            }
            int i10 = a.f22886a[dVar.ordinal()];
            if (i10 == 1) {
                File file = new File(this.f22891a.getCacheDir(), this.f22892b);
                if (!file.exists()) {
                    AbstractC6483d.m27584c("The cache directory has no %s file", this.f22892b);
                    return this;
                }
                try {
                    this.f22893c = new FileInputStream(file);
                    return this;
                } catch (FileNotFoundException e10) {
                    AbstractC6483d.m27584c(e10.getMessage(), new Object[0]);
                }
            } else if (i10 == 2) {
                try {
                    this.f22893c = this.f22891a.openFileInput(this.f22892b);
                    return this;
                } catch (FileNotFoundException e11) {
                    AbstractC6483d.m27584c(e11.getMessage(), new Object[0]);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public c m25598c(String str) {
            this.f22892b = C6018b.this.m25589e(str);
            return this;
        }

        private c(Context context) {
            this.f22891a = context;
        }
    }

    /* JADX INFO: renamed from: d6.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        CACHE,
        INTERNAL
    }

    /* JADX INFO: renamed from: d6.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class e {

        /* JADX INFO: renamed from: a */
        private Context f22898a;

        /* JADX INFO: renamed from: b */
        private String f22899b;

        /* JADX INFO: renamed from: c */
        private boolean f22900c;

        /* JADX INFO: renamed from: d */
        private Object f22901d;

        /* JADX INFO: renamed from: e */
        private FileOutputStream f22902e;

        /* synthetic */ e(C6018b c6018b, Context context, Object obj, a aVar) {
            this(context, obj);
        }

        /* JADX INFO: renamed from: a */
        public e m25600a(d dVar) {
            if (this.f22899b == null) {
                AbstractC6483d.m27584c("Missing a file name to write to", new Object[0]);
                return this;
            }
            int i10 = a.f22886a[dVar.ordinal()];
            if (i10 == 1) {
                File file = new File(this.f22898a.getCacheDir(), this.f22899b);
                if (!C6018b.this.m25588c(file)) {
                    AbstractC6483d.m27584c("File name %s couldn't be created for write operation", this.f22899b);
                    return this;
                }
                try {
                    this.f22902e = new FileOutputStream(file, this.f22900c);
                    return this;
                } catch (FileNotFoundException e10) {
                    AbstractC6483d.m27584c(e10.getMessage(), new Object[0]);
                }
            } else if (i10 == 2) {
                try {
                    this.f22902e = this.f22898a.openFileOutput(this.f22899b, this.f22900c ? 32768 : 0);
                    return this;
                } catch (FileNotFoundException e11) {
                    AbstractC6483d.m27584c(e11.getMessage(), new Object[0]);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public boolean m25601b() {
            if (this.f22902e == null) {
                return false;
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(this.f22902e));
            try {
                try {
                    bufferedWriter.write(this.f22901d.toString());
                    bufferedWriter.flush();
                    try {
                        bufferedWriter.close();
                        return true;
                    } catch (IOException e10) {
                        AbstractC6483d.m27584c(e10.getMessage(), new Object[0]);
                        return true;
                    }
                } catch (IOException e11) {
                    AbstractC6483d.m27584c(e11.getMessage(), new Object[0]);
                    try {
                        bufferedWriter.close();
                    } catch (IOException e12) {
                        AbstractC6483d.m27584c(e12.getMessage(), new Object[0]);
                    }
                    return false;
                }
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (IOException e13) {
                    AbstractC6483d.m27584c(e13.getMessage(), new Object[0]);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: c */
        public e m25602c(String str) {
            return m25603d(str, false);
        }

        /* JADX INFO: renamed from: d */
        public e m25603d(String str, boolean z10) {
            this.f22899b = C6018b.this.m25589e(str);
            this.f22900c = z10;
            return this;
        }

        private e(Context context, Object obj) {
            this.f22898a = context;
            this.f22901d = obj;
            this.f22900c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m25588c(File file) {
        if (file.exists()) {
            return true;
        }
        if (!file.getParentFile().exists() && !file.mkdirs()) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e10) {
            AbstractC6483d.m27584c("Failed to create file %s due to: %s", file.getAbsolutePath(), e10.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public String m25589e(String str) {
        return String.format("com_optimove_sdk_%s", str);
    }

    /* JADX INFO: renamed from: d */
    public b m25590d(Context context) {
        return new b(this, context, null);
    }

    /* JADX INFO: renamed from: f */
    public c m25591f(Context context) {
        return new c(this, context, null);
    }

    /* JADX INFO: renamed from: g */
    public e m25592g(Context context, Object obj) {
        return new e(this, context, obj, null);
    }
}
