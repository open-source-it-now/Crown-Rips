package p104I7;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: I7.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0980r {
    /* JADX INFO: renamed from: a */
    protected static String m3676a(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Key can not be null or empty");
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if ((i10 == 0 && cCharAt != '*' && !m3680e(cCharAt)) || (!m3680e(cCharAt) && !m3679d(cCharAt) && cCharAt != '_' && cCharAt != '-' && cCharAt != '.' && cCharAt != '*')) {
                throw new IllegalArgumentException(String.format("Invalid character in key at position %d: '%c' (0x%04x)", Integer.valueOf(i10), Character.valueOf(cCharAt), Integer.valueOf(cCharAt)));
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    protected static Map m3677b(Map map) {
        Objects.requireNonNull(map, "value must not be null");
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            m3676a((String) it.next());
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    protected static boolean m3678c(char c10) {
        if (c10 < 'A' || c10 > 'Z') {
            return c10 >= 'a' && c10 <= 'z';
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    protected static boolean m3679d(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    /* JADX INFO: renamed from: e */
    protected static boolean m3680e(char c10) {
        return c10 >= 'a' && c10 <= 'z';
    }
}
