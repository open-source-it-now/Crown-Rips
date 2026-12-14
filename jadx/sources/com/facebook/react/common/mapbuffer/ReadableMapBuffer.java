package com.facebook.react.common.mapbuffer;

import com.facebook.jni.HybridClassBase;
import com.facebook.react.common.mapbuffer.InterfaceC4545a;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import p124K3.C1212b;
import p462l8.C8206k;
import p462l8.C8219x;
import p623y8.InterfaceC9409a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0002B@B\u0019\b\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0011J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010\u000bJ\u0017\u0010-\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0011J\u0017\u0010.\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010'J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0011J\u0017\u00100\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010 J\u0017\u00101\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u0010*J\u0017\u00102\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u0010'J\u0017\u00103\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u000bJ\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u00020%2\b\u00107\u001a\u0004\u0018\u000106H\u0096\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020(H\u0016¢\u0006\u0004\b:\u0010;J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<H\u0096\u0002¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010G\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u00058\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\bF\u00105R\u0014\u0010I\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u00105¨\u0006K"}, m34231d2 = {"Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "Lcom/facebook/jni/HybridClassBase;", "Lcom/facebook/react/common/mapbuffer/a;", "Ljava/nio/ByteBuffer;", "buffer", "", "offsetToMapBuffer", "<init>", "(Ljava/nio/ByteBuffer;I)V", "offset", "q", "(I)Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "", "A", "()V", "intKey", "r", "(I)I", "bucketIndex", "Lcom/facebook/react/common/mapbuffer/a$b;", "y", "(I)Lcom/facebook/react/common/mapbuffer/a$b;", "key", "expected", "w", "(ILcom/facebook/react/common/mapbuffer/a$b;)I", "bufferPosition", "Ll8/x;", "H", "(I)S", "", "z", "(I)D", "C", "", "D", "(I)J", "", "x", "(I)Z", "", "G", "(I)Ljava/lang/String;", "position", "E", "s", "p", "getInt", "getDouble", "getString", "getBoolean", "t", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "Lcom/facebook/react/common/mapbuffer/a$c;", "iterator", "()Ljava/util/Iterator;", "a", "Ljava/nio/ByteBuffer;", "b", "I", "value", "c", "getCount", "count", "u", "offsetForDynamicData", "d", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class ReadableMapBuffer extends HybridClassBase implements InterfaceC4545a {

    /* JADX INFO: renamed from: e */
    private static final InterfaceC4545a.b[] f18365e = InterfaceC4545a.b.values();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ByteBuffer buffer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int offsetToMapBuffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int count;

    /* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.ReadableMapBuffer$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class C4540b implements InterfaceC4545a.c {

        /* JADX INFO: renamed from: a */
        private final int f18369a;

        public C4540b(int i10) {
            this.f18369a = i10;
        }

        /* JADX INFO: renamed from: g */
        private final void m20176g(InterfaceC4545a.b bVar) {
            InterfaceC4545a.b type = getType();
            if (bVar == type) {
                return;
            }
            throw new IllegalStateException(("Expected " + bVar + " for key: " + getKey() + " found " + type + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a.c
        /* JADX INFO: renamed from: a */
        public long mo20177a() {
            m20176g(InterfaceC4545a.b.LONG);
            return ReadableMapBuffer.this.m20150D(this.f18369a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a.c
        /* JADX INFO: renamed from: b */
        public double mo20178b() {
            m20176g(InterfaceC4545a.b.DOUBLE);
            return ReadableMapBuffer.this.m20172z(this.f18369a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a.c
        /* JADX INFO: renamed from: c */
        public String mo20179c() {
            m20176g(InterfaceC4545a.b.STRING);
            return ReadableMapBuffer.this.m20152G(this.f18369a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a.c
        /* JADX INFO: renamed from: d */
        public int mo20180d() {
            m20176g(InterfaceC4545a.b.INT);
            return ReadableMapBuffer.this.m20149C(this.f18369a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a.c
        /* JADX INFO: renamed from: e */
        public InterfaceC4545a mo20181e() {
            m20176g(InterfaceC4545a.b.MAP);
            return ReadableMapBuffer.this.m20151E(this.f18369a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a.c
        /* JADX INFO: renamed from: f */
        public boolean mo20182f() {
            m20176g(InterfaceC4545a.b.BOOL);
            return ReadableMapBuffer.this.m20170x(this.f18369a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a.c
        public int getKey() {
            return ReadableMapBuffer.this.m20153H(this.f18369a) & 65535;
        }

        @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a.c
        public InterfaceC4545a.b getType() {
            return C1212b.m4549h() ? ReadableMapBuffer.f18365e[ReadableMapBuffer.this.m20153H(this.f18369a + 2) & 65535] : InterfaceC4545a.b.values()[ReadableMapBuffer.this.m20153H(this.f18369a + 2) & 65535];
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.ReadableMapBuffer$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C4541c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18371a;

        static {
            int[] iArr = new int[InterfaceC4545a.b.values().length];
            try {
                iArr[InterfaceC4545a.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC4545a.b.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC4545a.b.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InterfaceC4545a.b.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InterfaceC4545a.b.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InterfaceC4545a.b.MAP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f18371a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.ReadableMapBuffer$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4542d implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private int f18372a;

        /* JADX INFO: renamed from: b */
        private final int f18373b;

        C4542d() {
            this.f18373b = ReadableMapBuffer.this.getCount() - 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public InterfaceC4545a.c next() {
            ReadableMapBuffer readableMapBuffer = ReadableMapBuffer.this;
            int i10 = this.f18372a;
            this.f18372a = i10 + 1;
            return readableMapBuffer.new C4540b(readableMapBuffer.m20167s(i10));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18372a <= this.f18373b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private ReadableMapBuffer(ByteBuffer byteBuffer, int i10) {
        this.buffer = byteBuffer;
        this.offsetToMapBuffer = i10;
        m20148A();
    }

    /* JADX INFO: renamed from: A */
    private final void m20148A() {
        if (this.buffer.getShort() != 254) {
            this.buffer.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.count = m20153H(this.buffer.position()) & 65535;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final int m20149C(int bufferPosition) {
        return this.buffer.getInt(bufferPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final long m20150D(int bufferPosition) {
        return this.buffer.getLong(bufferPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final ReadableMapBuffer m20151E(int position) {
        return m20165q(m20168u() + this.buffer.getInt(position) + 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final String m20152G(int bufferPosition) {
        int iM20168u = m20168u() + this.buffer.getInt(bufferPosition);
        int i10 = this.buffer.getInt(iM20168u);
        byte[] bArr = new byte[i10];
        this.buffer.position(iM20168u + 4);
        this.buffer.get(bArr, 0, i10);
        return new String(bArr, Charsets.UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final short m20153H(int bufferPosition) {
        return C8219x.m35267b(this.buffer.getShort(bufferPosition));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final CharSequence m20154I(InterfaceC4545a.c entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(entry.getKey());
        sb2.append('=');
        switch (C4541c.f18371a[entry.getType().ordinal()]) {
            case 1:
                sb2.append(entry.mo20182f());
                return sb2;
            case 2:
                sb2.append(entry.mo20180d());
                return sb2;
            case 3:
                sb2.append(entry.mo20177a());
                return sb2;
            case 4:
                sb2.append(entry.mo20178b());
                return sb2;
            case 5:
                sb2.append('\"');
                sb2.append(entry.mo20179c());
                sb2.append('\"');
                return sb2;
            case 6:
                sb2.append(entry.mo20181e().toString());
                return sb2;
            default:
                throw new C8206k();
        }
    }

    /* JADX INFO: renamed from: q */
    private final ReadableMapBuffer m20165q(int offset) {
        ByteBuffer byteBufferDuplicate = this.buffer.duplicate();
        byteBufferDuplicate.position(offset);
        Intrinsics.checkNotNullExpressionValue(byteBufferDuplicate, "apply(...)");
        return new ReadableMapBuffer(byteBufferDuplicate, offset);
    }

    /* JADX INFO: renamed from: r */
    private final int m20166r(int intKey) {
        IntRange intRangeM20188a = InterfaceC4545a.f18382l.m20188a();
        int iM34694a = intRangeM20188a.m34694a();
        if (intKey <= intRangeM20188a.m34695d() && iM34694a <= intKey) {
            short sM35267b = C8219x.m35267b((short) intKey);
            int count = getCount() - 1;
            int i10 = 0;
            while (i10 <= count) {
                int i11 = (i10 + count) >>> 1;
                int iM20153H = m20153H(m20167s(i11)) & 65535;
                int i12 = 65535 & sM35267b;
                if (Intrinsics.m34621f(iM20153H, i12) < 0) {
                    i10 = i11 + 1;
                } else {
                    if (Intrinsics.m34621f(iM20153H, i12) <= 0) {
                        return i11;
                    }
                    count = i11 - 1;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final int m20167s(int bucketIndex) {
        return this.offsetToMapBuffer + 8 + (bucketIndex * 12);
    }

    /* JADX INFO: renamed from: u */
    private final int m20168u() {
        return m20167s(getCount());
    }

    /* JADX INFO: renamed from: w */
    private final int m20169w(int key, InterfaceC4545a.b expected) {
        int iM20166r = m20166r(key);
        if (iM20166r == -1) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        InterfaceC4545a.b bVarM20171y = m20171y(iM20166r);
        if (bVarM20171y == expected) {
            return m20167s(iM20166r) + 4;
        }
        throw new IllegalStateException(("Expected " + expected + " for key: " + key + ", found " + bVarM20171y + " instead.").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final boolean m20170x(int bufferPosition) {
        return m20149C(bufferPosition) == 1;
    }

    /* JADX INFO: renamed from: y */
    private final InterfaceC4545a.b m20171y(int bucketIndex) {
        int iM20153H = m20153H(m20167s(bucketIndex) + 2) & 65535;
        return C1212b.m4549h() ? f18365e[iM20153H] : InterfaceC4545a.b.values()[iM20153H];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final double m20172z(int bufferPosition) {
        return this.buffer.getDouble(bufferPosition);
    }

    public boolean equals(Object other) {
        if (!(other instanceof ReadableMapBuffer)) {
            return false;
        }
        ByteBuffer byteBuffer = this.buffer;
        ByteBuffer byteBuffer2 = ((ReadableMapBuffer) other).buffer;
        if (byteBuffer == byteBuffer2) {
            return true;
        }
        byteBuffer.rewind();
        byteBuffer2.rewind();
        return Intrinsics.m34617b(byteBuffer, byteBuffer2);
    }

    @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a
    public boolean getBoolean(int key) {
        return m20170x(m20169w(key, InterfaceC4545a.b.BOOL));
    }

    @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a
    public int getCount() {
        return this.count;
    }

    @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a
    public double getDouble(int key) {
        return m20172z(m20169w(key, InterfaceC4545a.b.DOUBLE));
    }

    @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a
    public int getInt(int key) {
        return m20149C(m20169w(key, InterfaceC4545a.b.INT));
    }

    @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a
    public String getString(int key) {
        return m20152G(m20169w(key, InterfaceC4545a.b.STRING));
    }

    public int hashCode() {
        this.buffer.rewind();
        return this.buffer.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new C4542d();
    }

    @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a
    /* JADX INFO: renamed from: p */
    public boolean mo20174p(int key) {
        return m20166r(key) != -1;
    }

    @Override // com.facebook.react.common.mapbuffer.InterfaceC4545a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public ReadableMapBuffer mo20173f1(int key) {
        return m20151E(m20169w(key, InterfaceC4545a.b.MAP));
    }

    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder("{");
        CollectionsKt___CollectionsKt.m34294p0(this, sb2, (124 & 2) != 0 ? ", " : null, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new Function1() { // from class: y3.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadableMapBuffer.m20154I((InterfaceC4545a.c) obj);
            }
        });
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
