package androidx.work;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.work.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3926e {

    /* JADX INFO: renamed from: b */
    private static final String f16075b = AbstractC3953m.m17986f("Data");

    /* JADX INFO: renamed from: c */
    public static final C3926e f16076c = new a().m17845a();

    /* JADX INFO: renamed from: a */
    Map f16077a;

    /* JADX INFO: renamed from: androidx.work.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private Map f16078a = new HashMap();

        /* JADX INFO: renamed from: a */
        public C3926e m17845a() throws Throwable {
            C3926e c3926e = new C3926e(this.f16078a);
            C3926e.m17840l(c3926e);
            return c3926e;
        }

        /* JADX INFO: renamed from: b */
        public a m17846b(String str, Object obj) {
            if (obj == null) {
                this.f16078a.put(str, null);
                return this;
            }
            Class<?> cls = obj.getClass();
            if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                this.f16078a.put(str, obj);
                return this;
            }
            if (cls == boolean[].class) {
                this.f16078a.put(str, C3926e.m17833a((boolean[]) obj));
                return this;
            }
            if (cls == byte[].class) {
                this.f16078a.put(str, C3926e.m17834b((byte[]) obj));
                return this;
            }
            if (cls == int[].class) {
                this.f16078a.put(str, C3926e.m17837e((int[]) obj));
                return this;
            }
            if (cls == long[].class) {
                this.f16078a.put(str, C3926e.m17838f((long[]) obj));
                return this;
            }
            if (cls == float[].class) {
                this.f16078a.put(str, C3926e.m17836d((float[]) obj));
                return this;
            }
            if (cls != double[].class) {
                throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
            }
            this.f16078a.put(str, C3926e.m17835c((double[]) obj));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m17847c(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                m17846b((String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m17848d(String str, long j10) {
            this.f16078a.put(str, Long.valueOf(j10));
            return this;
        }
    }

    public C3926e(C3926e c3926e) {
        this.f16077a = new HashMap(c3926e.f16077a);
    }

    /* JADX INFO: renamed from: a */
    public static Boolean[] m17833a(boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i10 = 0; i10 < zArr.length; i10++) {
            boolArr[i10] = Boolean.valueOf(zArr[i10]);
        }
        return boolArr;
    }

    /* JADX INFO: renamed from: b */
    public static Byte[] m17834b(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = Byte.valueOf(bArr[i10]);
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static Double[] m17835c(double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i10 = 0; i10 < dArr.length; i10++) {
            dArr2[i10] = Double.valueOf(dArr[i10]);
        }
        return dArr2;
    }

    /* JADX INFO: renamed from: d */
    public static Float[] m17836d(float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            fArr2[i10] = Float.valueOf(fArr[i10]);
        }
        return fArr2;
    }

    /* JADX INFO: renamed from: e */
    public static Integer[] m17837e(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            numArr[i10] = Integer.valueOf(iArr[i10]);
        }
        return numArr;
    }

    /* JADX INFO: renamed from: f */
    public static Long[] m17838f(long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i10 = 0; i10 < jArr.length; i10++) {
            lArr[i10] = Long.valueOf(jArr[i10]);
        }
        return lArr;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static C3926e m17839g(byte[] bArr) throws Throwable {
        Throwable th;
        ObjectInputStream objectInputStream;
        Throwable e10;
        if (bArr.length > 10240) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        HashMap map = new HashMap();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ObjectInputStream objectInputStream2 = null;
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    for (int i10 = objectInputStream.readInt(); i10 > 0; i10--) {
                        map.put(objectInputStream.readUTF(), objectInputStream.readObject());
                    }
                } catch (IOException | ClassNotFoundException e11) {
                    e10 = e11;
                    Log.e(f16075b, "Error in Data#fromByteArray: ", e10);
                    if (objectInputStream != null) {
                    }
                    byteArrayInputStream.close();
                    return new C3926e(map);
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        objectInputStream2.close();
                    } catch (IOException e12) {
                        Log.e(f16075b, "Error in Data#fromByteArray: ", e12);
                    }
                }
                try {
                    byteArrayInputStream.close();
                    throw th;
                } catch (IOException e13) {
                    Log.e(f16075b, "Error in Data#fromByteArray: ", e13);
                    throw th;
                }
            }
        } catch (IOException | ClassNotFoundException e14) {
            objectInputStream = null;
            e10 = e14;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                objectInputStream2.close();
            }
            byteArrayInputStream.close();
            throw th;
        }
        try {
            objectInputStream.close();
        } catch (IOException e15) {
            Log.e(f16075b, "Error in Data#fromByteArray: ", e15);
        }
        try {
            byteArrayInputStream.close();
        } catch (IOException e16) {
            Log.e(f16075b, "Error in Data#fromByteArray: ", e16);
        }
        return new C3926e(map);
    }

    /* JADX INFO: renamed from: l */
    public static byte[] m17840l(C3926e c3926e) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeInt(c3926e.m17844k());
                    for (Map.Entry entry : c3926e.f16077a.entrySet()) {
                        objectOutputStream2.writeUTF((String) entry.getKey());
                        objectOutputStream2.writeObject(entry.getValue());
                    }
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e10) {
                        Log.e(f16075b, "Error in Data#toByteArray: ", e10);
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e11) {
                        Log.e(f16075b, "Error in Data#toByteArray: ", e11);
                    }
                    if (byteArrayOutputStream.size() <= 10240) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                } catch (IOException e12) {
                    e = e12;
                    objectOutputStream = objectOutputStream2;
                    Log.e(f16075b, "Error in Data#toByteArray: ", e);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e13) {
                            Log.e(f16075b, "Error in Data#toByteArray: ", e13);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e14) {
                        Log.e(f16075b, "Error in Data#toByteArray: ", e14);
                    }
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e15) {
                            Log.e(f16075b, "Error in Data#toByteArray: ", e15);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e16) {
                        Log.e(f16075b, "Error in Data#toByteArray: ", e16);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e17) {
            e = e17;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3926e.class != obj.getClass()) {
            return false;
        }
        C3926e c3926e = (C3926e) obj;
        Set<String> setKeySet = this.f16077a.keySet();
        if (!setKeySet.equals(c3926e.f16077a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f16077a.get(str);
            Object obj3 = c3926e.f16077a.get(str);
            if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public Map m17841h() {
        return Collections.unmodifiableMap(this.f16077a);
    }

    public int hashCode() {
        return this.f16077a.hashCode() * 31;
    }

    /* JADX INFO: renamed from: i */
    public long m17842i(String str, long j10) {
        Object obj = this.f16077a.get(str);
        return obj instanceof Long ? ((Long) obj).longValue() : j10;
    }

    /* JADX INFO: renamed from: j */
    public String m17843j(String str) {
        Object obj = this.f16077a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public int m17844k() {
        return this.f16077a.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Data {");
        if (!this.f16077a.isEmpty()) {
            for (String str : this.f16077a.keySet()) {
                sb2.append(str);
                sb2.append(" : ");
                Object obj = this.f16077a.get(str);
                if (obj instanceof Object[]) {
                    sb2.append(Arrays.toString((Object[]) obj));
                } else {
                    sb2.append(obj);
                }
                sb2.append(", ");
            }
        }
        sb2.append("}");
        return sb2.toString();
    }

    public C3926e(Map map) {
        this.f16077a = new HashMap(map);
    }
}
