package com.facebook.soloader;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.facebook.soloader.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5060k extends AbstractC5048G {

    /* JADX INFO: renamed from: com.facebook.soloader.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends AbstractC5048G.e {

        /* JADX INFO: renamed from: a */
        private final b[] f20156a;

        /* JADX WARN: Code duplicated, block: B:6:0x004c  */
        a(AbstractC5048G abstractC5048G) throws IOException {
            File file;
            File file2;
            File file3 = new File("/data/local/tmp/exopackage/" + C5060k.this.f20107d.getPackageName() + "/native-libs/");
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            String[] strArrM22143j = SysUtil.m22143j();
            int length = strArrM22143j.length;
            int i10 = 0;
            int i11 = 0;
            while (i11 < length) {
                String str = strArrM22143j[i11];
                File file4 = new File(file3, str);
                if (file4.isDirectory()) {
                    linkedHashSet.add(str);
                    File file5 = new File(file4, "metadata.txt");
                    if (file5.isFile()) {
                        FileReader fileReader = new FileReader(file5);
                        try {
                            BufferedReader bufferedReader = new BufferedReader(fileReader);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        file = file3;
                                        bufferedReader.close();
                                        fileReader.close();
                                        break;
                                    }
                                    if (line.length() != 0) {
                                        int iIndexOf = line.indexOf(32);
                                        if (iIndexOf == -1) {
                                            throw new RuntimeException("illegal line in exopackage metadata: [" + line + "]");
                                        }
                                        String str2 = line.substring(i10, iIndexOf) + ".so";
                                        int size = arrayList.size();
                                        while (true) {
                                            if (i10 >= size) {
                                                file2 = file3;
                                                String strSubstring = line.substring(iIndexOf + 1);
                                                arrayList.add(new b(str2, strSubstring.substring(strSubstring.indexOf(45), strSubstring.indexOf(".so")), new File(file4, strSubstring)));
                                                break;
                                            } else {
                                                file2 = file3;
                                                if (((b) arrayList.get(i10)).f20114a.equals(str2)) {
                                                    break;
                                                }
                                                i10++;
                                                file3 = file2;
                                            }
                                        }
                                        file3 = file2;
                                        i10 = 0;
                                    }
                                } catch (Throwable th) {
                                    try {
                                        bufferedReader.close();
                                        throw th;
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                        throw th;
                                    }
                                }
                                try {
                                    fileReader.close();
                                    throw th;
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                    throw th;
                                }
                            }
                        } catch (Throwable th4) {
                            fileReader.close();
                            throw th4;
                        }
                    }
                    file = file3;
                } else {
                    file = file3;
                }
                i11++;
                file3 = file;
                i10 = 0;
            }
            abstractC5048G.m22098t((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
            this.f20156a = (b[]) arrayList.toArray(new b[arrayList.size()]);
        }

        @Override // com.facebook.soloader.AbstractC5048G.e
        /* JADX INFO: renamed from: g */
        public AbstractC5048G.c[] mo22102g() {
            return this.f20156a;
        }

        @Override // com.facebook.soloader.AbstractC5048G.e
        /* JADX INFO: renamed from: h */
        public void mo22103h(File file) throws IOException {
            byte[] bArr = new byte[32768];
            for (b bVar : this.f20156a) {
                FileInputStream fileInputStream = new FileInputStream(bVar.f20158c);
                try {
                    AbstractC5048G.d dVar = new AbstractC5048G.d(bVar, fileInputStream);
                    fileInputStream = null;
                    try {
                        m22101c(dVar, bArr, file);
                        dVar.close();
                    } catch (Throwable th) {
                        try {
                            dVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.soloader.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends AbstractC5048G.c {

        /* JADX INFO: renamed from: c */
        final File f20158c;

        b(String str, String str2, File file) {
            super(str, str2);
            this.f20158c = file;
        }
    }

    public C5060k(Context context, String str) {
        super(context, str);
    }

    @Override // com.facebook.soloader.C5055f, com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: c */
    public String mo22082c() {
        return "ExoSoSource";
    }

    @Override // com.facebook.soloader.AbstractC5048G
    /* JADX INFO: renamed from: q */
    protected AbstractC5048G.e mo22097q() {
        return new a(this);
    }
}
