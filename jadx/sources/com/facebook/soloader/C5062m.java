package com.facebook.soloader;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.facebook.soloader.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5062m extends AbstractC5048G {

    /* JADX INFO: renamed from: f */
    protected final File f20159f;

    /* JADX INFO: renamed from: g */
    protected final String f20160g;

    /* JADX INFO: renamed from: com.facebook.soloader.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static final class a extends AbstractC5048G.c implements Comparable {

        /* JADX INFO: renamed from: c */
        final ZipEntry f20161c;

        /* JADX INFO: renamed from: d */
        final int f20162d;

        a(String str, ZipEntry zipEntry, int i10) {
            super(str, String.valueOf(zipEntry.getCrc()));
            this.f20161c = zipEntry;
            this.f20162d = i10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f20114a.compareTo(aVar.f20114a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f20161c.equals(aVar.f20161c) && this.f20162d == aVar.f20162d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f20162d * 31) + this.f20161c.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.facebook.soloader.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected class b extends AbstractC5048G.e {

        /* JADX INFO: renamed from: a */
        protected a[] f20163a;

        /* JADX INFO: renamed from: b */
        private final ZipFile f20164b;

        /* JADX INFO: renamed from: c */
        private final AbstractC5048G f20165c;

        b(AbstractC5048G abstractC5048G) {
            this.f20164b = new ZipFile(C5062m.this.f20159f);
            this.f20165c = abstractC5048G;
        }

        @Override // com.facebook.soloader.AbstractC5048G.e, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f20164b.close();
        }

        @Override // com.facebook.soloader.AbstractC5048G.e
        /* JADX INFO: renamed from: g */
        public final AbstractC5048G.c[] mo22102g() {
            return m22178j();
        }

        @Override // com.facebook.soloader.AbstractC5048G.e
        /* JADX INFO: renamed from: h */
        public void mo22103h(File file) throws IOException {
            byte[] bArr = new byte[32768];
            for (a aVar : m22178j()) {
                InputStream inputStream = this.f20164b.getInputStream(aVar.f20161c);
                try {
                    AbstractC5048G.d dVar = new AbstractC5048G.d(aVar, inputStream);
                    inputStream = null;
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
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: i */
        a[] m22177i() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashMap map = new HashMap();
            Pattern patternCompile = Pattern.compile(C5062m.this.f20160g);
            String[] strArrM22143j = SysUtil.m22143j();
            Enumeration<? extends ZipEntry> enumerationEntries = this.f20164b.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
                if (matcher.matches()) {
                    int iGroupCount = matcher.groupCount();
                    String strGroup = matcher.group(iGroupCount - 1);
                    String strGroup2 = matcher.group(iGroupCount);
                    int iM22138e = SysUtil.m22138e(strArrM22143j, strGroup);
                    if (iM22138e >= 0) {
                        linkedHashSet.add(strGroup);
                        a aVar = (a) map.get(strGroup2);
                        if (aVar == null || iM22138e < aVar.f20162d) {
                            map.put(strGroup2, new a(strGroup2, zipEntryNextElement, iM22138e));
                        }
                    }
                }
            }
            this.f20165c.m22098t((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
            a[] aVarArr = (a[]) map.values().toArray(new a[map.size()]);
            Arrays.sort(aVarArr);
            return aVarArr;
        }

        /* JADX INFO: renamed from: j */
        a[] m22178j() {
            a[] aVarArr = this.f20163a;
            if (aVarArr != null) {
                return aVarArr;
            }
            a[] aVarArrM22177i = m22177i();
            this.f20163a = aVarArrM22177i;
            return aVarArrM22177i;
        }
    }

    public C5062m(Context context, String str, File file, String str2) {
        super(context, str);
        this.f20159f = file;
        this.f20160g = str2;
    }

    @Override // com.facebook.soloader.C5055f, com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: c */
    public String mo22082c() {
        return "ExtractFromZipSoSource";
    }

    @Override // com.facebook.soloader.AbstractC5048G
    /* JADX INFO: renamed from: q */
    protected AbstractC5048G.e mo22097q() {
        return new b(this);
    }

    @Override // com.facebook.soloader.C5055f, com.facebook.soloader.AbstractC5046E
    public String toString() {
        try {
            return this.f20159f.getCanonicalPath();
        } catch (IOException unused) {
            return this.f20159f.getName();
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m22175v() throws IOException {
        b bVar = new b(this);
        try {
            boolean z10 = bVar.m22177i().length != 0;
            bVar.close();
            return z10;
        } catch (Throwable th) {
            try {
                bVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
