package p546s5;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: s5.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8979h {

    /* JADX INFO: renamed from: s5.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final String f33716a;

        /* JADX INFO: renamed from: b */
        private final a f33717b;

        /* JADX INFO: renamed from: c */
        private a f33718c;

        /* JADX INFO: renamed from: d */
        private boolean f33719d;

        /* JADX INFO: renamed from: e */
        private boolean f33720e;

        /* JADX INFO: renamed from: s5.h$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static class a {

            /* JADX INFO: renamed from: a */
            String f33721a;

            /* JADX INFO: renamed from: b */
            Object f33722b;

            /* JADX INFO: renamed from: c */
            a f33723c;

            private a() {
            }
        }

        /* JADX INFO: renamed from: a */
        private a m38480a() {
            a aVar = new a();
            this.f33718c.f33723c = aVar;
            this.f33718c = aVar;
            return aVar;
        }

        /* JADX INFO: renamed from: b */
        private b m38481b(Object obj) {
            m38480a().f33722b = obj;
            return this;
        }

        /* JADX INFO: renamed from: d */
        private static boolean m38482d(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof AbstractC8982k) {
                return !((AbstractC8982k) obj).mo38458c();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        /* JADX INFO: renamed from: c */
        public b m38483c(Object obj) {
            return m38481b(obj);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002c  */
        /* JADX WARN: Code duplicated, block: B:13:0x0033  */
        /* JADX WARN: Code duplicated, block: B:18:0x0059  */
        public String toString() {
            String str;
            boolean z10 = this.f33719d;
            boolean z11 = this.f33720e;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f33716a);
            sb2.append('{');
            String str2 = "";
            for (a aVar = this.f33717b.f33723c; aVar != null; aVar = aVar.f33723c) {
                Object obj = aVar.f33722b;
                if (obj == null) {
                    if (!z10) {
                        sb2.append(str2);
                        str = aVar.f33721a;
                        if (str != null) {
                            sb2.append(str);
                            sb2.append('=');
                        }
                        if (obj == null && obj.getClass().isArray()) {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        } else {
                            sb2.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z11 || !m38482d(obj)) {
                    sb2.append(str2);
                    str = aVar.f33721a;
                    if (str != null) {
                        sb2.append(str);
                        sb2.append('=');
                    }
                    if (obj == null) {
                        sb2.append(obj);
                    } else {
                        sb2.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        private b(String str) {
            a aVar = new a();
            this.f33717b = aVar;
            this.f33718c = aVar;
            this.f33719d = false;
            this.f33720e = false;
            this.f33716a = (String) AbstractC8985n.m38504j(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m38479a(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
