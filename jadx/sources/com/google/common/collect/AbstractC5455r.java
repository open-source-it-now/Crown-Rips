package com.google.common.collect;

import com.google.android.gms.common.api.Api;
import java.util.HashMap;
import java.util.Map;
import p546s5.InterfaceC8976e;

/* JADX INFO: renamed from: com.google.common.collect.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5455r {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.collect.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class a implements InterfaceC8976e {

        /* JADX INFO: renamed from: a */
        public static final a f21678a = new C9585a("KEY", 0);

        /* JADX INFO: renamed from: b */
        public static final a f21679b = new b("VALUE", 1);

        /* JADX INFO: renamed from: c */
        private static final /* synthetic */ a[] f21680c = m24027a();

        /* JADX INFO: renamed from: com.google.common.collect.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        final enum C9585a extends a {
            C9585a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p546s5.InterfaceC8976e
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.r$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        final enum b extends a {
            b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p546s5.InterfaceC8976e
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getValue();
            }
        }

        private a(String str, int i10) {
            super(str, i10);
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ a[] m24027a() {
            return new a[]{f21678a, f21679b};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f21680c.clone();
        }

        /* synthetic */ a(String str, int i10, AbstractC5454q abstractC5454q) {
            this(str, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    static int m24022a(int i10) {
        if (i10 >= 3) {
            return i10 < 1073741824 ? (int) ((i10 / 0.75f) + 1.0f) : Api.BaseClientBuilder.API_PRIORITY_OTHER;
        }
        AbstractC5440c.m23904b(i10, "expectedSize");
        return i10 + 1;
    }

    /* JADX INFO: renamed from: b */
    static boolean m24023b(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static HashMap m24024c(Map map) {
        return new HashMap(map);
    }

    /* JADX INFO: renamed from: d */
    static String m24025d(Map map) {
        StringBuilder sbM23906a = AbstractC5441d.m23906a(map.size());
        sbM23906a.append('{');
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z10) {
                sbM23906a.append(", ");
            }
            sbM23906a.append(entry.getKey());
            sbM23906a.append('=');
            sbM23906a.append(entry.getValue());
            z10 = false;
        }
        sbM23906a.append('}');
        return sbM23906a.toString();
    }

    /* JADX INFO: renamed from: e */
    static InterfaceC8976e m24026e() {
        return a.f21679b;
    }
}
