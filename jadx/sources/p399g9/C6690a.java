package p399g9;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import p410h9.AbstractC6766a;

/* JADX INFO: renamed from: g9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6690a extends AbstractC6766a {

    /* JADX INFO: renamed from: g */
    public static final a f26180g = new a(null);

    /* JADX INFO: renamed from: h */
    public static final C6690a f26181h = new C6690a(1, 0, 7);

    /* JADX INFO: renamed from: i */
    public static final C6690a f26182i = new C6690a(new int[0]);

    /* JADX INFO: renamed from: g9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6690a m29443a(InputStream stream) {
            Intrinsics.checkNotNullParameter(stream, "stream");
            DataInputStream dataInputStream = new DataInputStream(stream);
            IntRange intRange = new IntRange(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(intRange, 10));
            Iterator it = intRange.iterator();
            while (it.hasNext()) {
                ((AbstractC7941I) it).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrS0 = CollectionsKt.m34261S0(arrayList);
            return new C6690a(Arrays.copyOf(iArrS0, iArrS0.length));
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6690a(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        Intrinsics.checkNotNullParameter(numbers, "numbers");
    }

    /* JADX INFO: renamed from: h */
    public boolean m29442h() {
        return m29622f(f26181h);
    }
}
