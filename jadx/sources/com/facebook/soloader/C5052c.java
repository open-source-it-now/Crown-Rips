package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.os.StrictMode;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.soloader.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5052c extends AbstractC5048G implements InterfaceC5072w {

    /* JADX INFO: renamed from: f */
    private final ArrayList f20135f;

    /* JADX INFO: renamed from: g */
    protected boolean f20136g;

    /* JADX INFO: renamed from: com.facebook.soloader.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected class a extends AbstractC5048G.e {
        protected a() {
        }

        @Override // com.facebook.soloader.AbstractC5048G.e
        /* JADX INFO: renamed from: g */
        public AbstractC5048G.c[] mo22102g() {
            ArrayList arrayList = new ArrayList();
            Iterator it = C5052c.this.f20135f.iterator();
            while (it.hasNext()) {
                AbstractC5048G.e eVarMo22097q = ((C5062m) it.next()).mo22097q();
                try {
                    arrayList.addAll(Arrays.asList(eVarMo22097q.mo22102g()));
                    eVarMo22097q.close();
                } catch (Throwable th) {
                    if (eVarMo22097q != null) {
                        try {
                            eVarMo22097q.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            return (AbstractC5048G.c[]) arrayList.toArray(new AbstractC5048G.c[arrayList.size()]);
        }

        @Override // com.facebook.soloader.AbstractC5048G.e
        /* JADX INFO: renamed from: h */
        public void mo22103h(File file) throws IOException {
            Iterator it = C5052c.this.f20135f.iterator();
            while (it.hasNext()) {
                C5062m.b bVar = (C5062m.b) ((C5062m) it.next()).mo22097q();
                try {
                    bVar.mo22103h(file);
                    bVar.close();
                } catch (Throwable th) {
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }
    }

    public C5052c(Context context, String str, boolean z10) {
        super(context, str, z10);
        ArrayList arrayList = new ArrayList();
        this.f20135f = arrayList;
        this.f20136g = false;
        arrayList.add(new C5062m(context, str, new File(context.getApplicationInfo().sourceDir), "^lib/([^/]+)/([^/]+\\.so)$"));
        m22152w(context, str);
    }

    /* JADX INFO: renamed from: w */
    private void m22152w(Context context, String str) {
        if (context.getApplicationInfo().splitSourceDirs == null) {
            return;
        }
        try {
            for (String str2 : context.getApplicationInfo().splitSourceDirs) {
                C5062m c5062m = new C5062m(context, str, new File(str2), "^lib/([^/]+)/([^/]+\\.so)$");
                if (c5062m.m22175v()) {
                    AbstractC5065p.m22187g("BackupSoSource", "adding backup source from split: " + c5062m.toString());
                    this.f20135f.add(c5062m);
                }
            }
        } catch (IOException e10) {
            AbstractC5065p.m22188h("BackupSoSource", "failed to read split apks", e10);
        }
    }

    @Override // com.facebook.soloader.InterfaceC5072w
    /* JADX INFO: renamed from: b */
    public AbstractC5046E mo22150b(Context context) {
        C5052c c5052c = new C5052c(context, this.f20144a.getName());
        try {
            c5052c.mo22084e(0);
            return c5052c;
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // com.facebook.soloader.C5055f, com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: c */
    public String mo22082c() {
        return "BackupSoSource";
    }

    @Override // com.facebook.soloader.C5055f, com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: d */
    public int mo22083d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        if (this.f20136g) {
            return super.mo22083d(str, i10, threadPolicy);
        }
        return 0;
    }

    @Override // com.facebook.soloader.AbstractC5048G, com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: e */
    public void mo22084e(int i10) throws IOException {
        if ((i10 & 8) != 0) {
            return;
        }
        super.mo22084e(i10);
        this.f20136g = true;
    }

    @Override // com.facebook.soloader.AbstractC5048G
    /* JADX INFO: renamed from: n */
    protected byte[] mo22095n() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeByte((byte) 3);
            parcelObtain.writeInt(SysUtil.m22140g(this.f20107d));
            parcelObtain.writeInt(this.f20135f.size());
            Iterator it = this.f20135f.iterator();
            while (it.hasNext()) {
                parcelObtain.writeByteArray(((C5062m) it.next()).mo22095n());
            }
            String str = this.f20107d.getApplicationInfo().sourceDir;
            if (str == null) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            File canonicalFile = new File(str).getCanonicalFile();
            if (!canonicalFile.exists()) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            parcelObtain.writeByte((byte) 2);
            parcelObtain.writeString(canonicalFile.getPath());
            parcelObtain.writeLong(canonicalFile.lastModified());
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.facebook.soloader.AbstractC5048G
    /* JADX INFO: renamed from: o */
    public AbstractC5048G.c[] mo22096o() {
        AbstractC5048G.e eVarMo22097q = ((C5062m) this.f20135f.get(0)).mo22097q();
        try {
            AbstractC5048G.c[] cVarArrMo22102g = eVarMo22097q.mo22102g();
            eVarMo22097q.close();
            return cVarArrMo22102g;
        } catch (Throwable th) {
            if (eVarMo22097q != null) {
                try {
                    eVarMo22097q.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.AbstractC5048G
    /* JADX INFO: renamed from: q */
    protected AbstractC5048G.e mo22097q() {
        return new a();
    }

    @Override // com.facebook.soloader.C5055f, com.facebook.soloader.AbstractC5046E
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.f20144a.getCanonicalPath());
        } catch (IOException unused) {
            name = this.f20144a.getName();
        }
        return mo22082c() + "[root = " + name + " flags = " + this.f20145b + " apks = " + this.f20135f.toString() + "]";
    }

    /* JADX INFO: renamed from: x */
    public boolean m22153x(String str, int i10) throws IOException {
        boolean z10;
        AbstractC5048G.e eVarMo22097q = mo22097q();
        try {
            AbstractC5048G.c[] cVarArrMo22102g = eVarMo22097q.mo22102g();
            int length = cVarArrMo22102g.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    z10 = false;
                    break;
                }
                if (cVarArrMo22102g[i11].f20114a.equals(str)) {
                    AbstractC5065p.m22182b("SoLoader", "Found " + str + " in " + mo22082c());
                    z10 = true;
                    break;
                }
                i11++;
            }
            eVarMo22097q.close();
            if (!z10) {
                return false;
            }
            AbstractC5065p.m22182b("SoLoader", "Preparing " + mo22082c());
            mo22084e(i10);
            return true;
        } catch (Throwable th) {
            if (eVarMo22097q != null) {
                try {
                    eVarMo22097q.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public C5052c(Context context, String str) {
        this(context, str, true);
    }
}
