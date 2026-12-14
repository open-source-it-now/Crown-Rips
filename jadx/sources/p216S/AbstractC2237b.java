package p216S;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: S.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2237b {

    /* JADX INFO: renamed from: S.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo8619a(Object obj, Rect rect);
    }

    /* JADX INFO: renamed from: S.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        Object mo8621a(Object obj, int i10);

        /* JADX INFO: renamed from: b */
        int mo8622b(Object obj);
    }

    /* JADX INFO: renamed from: S.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements Comparator {

        /* JADX INFO: renamed from: a */
        private final Rect f7545a = new Rect();

        /* JADX INFO: renamed from: b */
        private final Rect f7546b = new Rect();

        /* JADX INFO: renamed from: c */
        private final boolean f7547c;

        /* JADX INFO: renamed from: d */
        private final a f7548d;

        c(boolean z10, a aVar) {
            this.f7547c = z10;
            this.f7548d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            Rect rect = this.f7545a;
            Rect rect2 = this.f7546b;
            this.f7548d.mo8619a(obj, rect);
            this.f7548d.mo8619a(obj2, rect2);
            int i10 = rect.top;
            int i11 = rect2.top;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.left;
            int i13 = rect2.left;
            if (i12 < i13) {
                return this.f7547c ? 1 : -1;
            }
            if (i12 > i13) {
                return this.f7547c ? -1 : 1;
            }
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            if (i14 < i15) {
                return -1;
            }
            if (i14 > i15) {
                return 1;
            }
            int i16 = rect.right;
            int i17 = rect2.right;
            if (i16 < i17) {
                return this.f7547c ? 1 : -1;
            }
            if (i16 > i17) {
                return this.f7547c ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m8625a(int i10, Rect rect, Rect rect2, Rect rect3) {
        boolean zM8626b = m8626b(i10, rect, rect2);
        if (m8626b(i10, rect, rect3) || !zM8626b) {
            return false;
        }
        return !m8634j(i10, rect, rect3) || i10 == 17 || i10 == 66 || m8635k(i10, rect, rect2) < m8637m(i10, rect, rect3);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m8626b(int i10, Rect rect, Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX INFO: renamed from: c */
    public static Object m8627c(Object obj, b bVar, a aVar, Object obj2, Rect rect, int i10) {
        Rect rect2 = new Rect(rect);
        if (i10 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i10 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i10 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int iMo8622b = bVar.mo8622b(obj);
        Rect rect3 = new Rect();
        Object obj3 = null;
        for (int i11 = 0; i11 < iMo8622b; i11++) {
            Object objMo8621a = bVar.mo8621a(obj, i11);
            if (objMo8621a != obj2) {
                aVar.mo8619a(objMo8621a, rect3);
                if (m8632h(i10, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    obj3 = objMo8621a;
                }
            }
        }
        return obj3;
    }

    /* JADX INFO: renamed from: d */
    public static Object m8628d(Object obj, b bVar, a aVar, Object obj2, int i10, boolean z10, boolean z11) {
        int iMo8622b = bVar.mo8622b(obj);
        ArrayList arrayList = new ArrayList(iMo8622b);
        for (int i11 = 0; i11 < iMo8622b; i11++) {
            arrayList.add(bVar.mo8621a(obj, i11));
        }
        Collections.sort(arrayList, new c(z10, aVar));
        if (i10 == 1) {
            return m8630f(obj2, arrayList, z11);
        }
        if (i10 == 2) {
            return m8629e(obj2, arrayList, z11);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    /* JADX INFO: renamed from: e */
    private static Object m8629e(Object obj, ArrayList arrayList, boolean z10) {
        int size = arrayList.size();
        int iLastIndexOf = (obj == null ? -1 : arrayList.lastIndexOf(obj)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z10 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    /* JADX INFO: renamed from: f */
    private static Object m8630f(Object obj, ArrayList arrayList, boolean z10) {
        int size = arrayList.size();
        int iIndexOf = (obj == null ? size : arrayList.indexOf(obj)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z10 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    /* JADX INFO: renamed from: g */
    private static int m8631g(int i10, int i11) {
        return (i10 * 13 * i10) + (i11 * i11);
    }

    /* JADX INFO: renamed from: h */
    private static boolean m8632h(int i10, Rect rect, Rect rect2, Rect rect3) {
        if (!m8633i(rect, rect2, i10)) {
            return false;
        }
        if (m8633i(rect, rect3, i10) && !m8625a(i10, rect, rect2, rect3)) {
            return !m8625a(i10, rect, rect3, rect2) && m8631g(m8635k(i10, rect, rect2), m8639o(i10, rect, rect2)) < m8631g(m8635k(i10, rect, rect3), m8639o(i10, rect, rect3));
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m8633i(Rect rect, Rect rect2, int i10) {
        if (i10 == 17) {
            int i11 = rect.right;
            int i12 = rect2.right;
            return (i11 > i12 || rect.left >= i12) && rect.left > rect2.left;
        }
        if (i10 == 33) {
            int i13 = rect.bottom;
            int i14 = rect2.bottom;
            return (i13 > i14 || rect.top >= i14) && rect.top > rect2.top;
        }
        if (i10 == 66) {
            int i15 = rect.left;
            int i16 = rect2.left;
            return (i15 < i16 || rect.right <= i16) && rect.right < rect2.right;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        return (i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m8634j(int i10, Rect rect, Rect rect2) {
        if (i10 == 17) {
            return rect.left >= rect2.right;
        }
        if (i10 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i10 == 66) {
            return rect.right <= rect2.left;
        }
        if (i10 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* JADX INFO: renamed from: k */
    private static int m8635k(int i10, Rect rect, Rect rect2) {
        return Math.max(0, m8636l(i10, rect, rect2));
    }

    /* JADX INFO: renamed from: l */
    private static int m8636l(int i10, Rect rect, Rect rect2) {
        int i11;
        int i12;
        if (i10 == 17) {
            i11 = rect.left;
            i12 = rect2.right;
        } else if (i10 == 33) {
            i11 = rect.top;
            i12 = rect2.bottom;
        } else if (i10 == 66) {
            i11 = rect2.left;
            i12 = rect.right;
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i11 = rect2.top;
            i12 = rect.bottom;
        }
        return i11 - i12;
    }

    /* JADX INFO: renamed from: m */
    private static int m8637m(int i10, Rect rect, Rect rect2) {
        return Math.max(1, m8638n(i10, rect, rect2));
    }

    /* JADX INFO: renamed from: n */
    private static int m8638n(int i10, Rect rect, Rect rect2) {
        int i11;
        int i12;
        if (i10 == 17) {
            i11 = rect.left;
            i12 = rect2.left;
        } else if (i10 == 33) {
            i11 = rect.top;
            i12 = rect2.top;
        } else if (i10 == 66) {
            i11 = rect2.right;
            i12 = rect.right;
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i11 = rect2.bottom;
            i12 = rect.bottom;
        }
        return i11 - i12;
    }

    /* JADX INFO: renamed from: o */
    private static int m8639o(int i10, Rect rect, Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
