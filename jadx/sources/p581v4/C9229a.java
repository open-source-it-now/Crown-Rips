package p581v4;

import com.facebook.soloader.AbstractC5065p;
import java.io.File;

/* JADX INFO: renamed from: v4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9229a {

    /* JADX INFO: renamed from: a */
    private final String[] f34730a;

    /* JADX INFO: renamed from: b */
    private int f34731b;

    public C9229a(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException();
        }
        this.f34730a = new String[i10];
        this.f34731b = 0;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m39641a(String str) {
        for (String str2 : this.f34730a) {
            if (str.equals(str2)) {
                return false;
            }
        }
        StringBuilder sb2 = new StringBuilder("Recording new base apk path: ");
        sb2.append(str);
        sb2.append("\n");
        m39642b(sb2);
        AbstractC5065p.m22187g("SoLoader", sb2.toString());
        String[] strArr = this.f34730a;
        int i10 = this.f34731b;
        strArr[i10 % strArr.length] = str;
        this.f34731b = i10 + 1;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m39642b(StringBuilder sb2) {
        try {
            sb2.append("Previously recorded ");
            sb2.append(this.f34731b);
            sb2.append(" base apk paths.");
            if (this.f34731b > 0) {
                sb2.append(" Most recent ones:");
            }
            int i10 = 0;
            while (true) {
                String[] strArr = this.f34730a;
                if (i10 < strArr.length) {
                    int i11 = (this.f34731b - i10) - 1;
                    if (i11 >= 0) {
                        String str = strArr[i11 % strArr.length];
                        sb2.append("\n");
                        sb2.append(str);
                        sb2.append(" (");
                        sb2.append(new File(str).exists() ? "exists" : "does not exist");
                        sb2.append(")");
                    }
                    i10++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized int m39643c() {
        return this.f34731b;
    }
}
