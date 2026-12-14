package p473m8;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8285h implements Externalizable {

    /* JADX INFO: renamed from: c */
    public static final a f31359c = new a(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    private Collection f31360a;

    /* JADX INFO: renamed from: b */
    private final int f31361b;

    /* JADX INFO: renamed from: m8.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8285h(Collection collection, int i10) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        this.f31360a = collection;
        this.f31361b = i10;
    }

    private final Object readResolve() {
        return this.f31360a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput input) throws IOException {
        Collection collectionA;
        Intrinsics.checkNotNullParameter(input, "input");
        byte b10 = input.readByte();
        int i10 = b10 & 1;
        if ((b10 & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b10) + '.');
        }
        int i11 = input.readInt();
        if (i11 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i11 + '.');
        }
        int i12 = 0;
        if (i10 == 0) {
            List listD = CollectionsKt.m34518d(i11);
            while (i12 < i11) {
                listD.add(input.readObject());
                i12++;
            }
            collectionA = CollectionsKt.m34515a(listD);
        } else {
            if (i10 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i10 + '.');
            }
            Set setC = AbstractC7953V.m34362c(i11);
            while (i12 < i11) {
                setC.add(input.readObject());
                i12++;
            }
            collectionA = AbstractC7953V.m34360a(setC);
        }
        this.f31360a = collectionA;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput output) throws IOException {
        Intrinsics.checkNotNullParameter(output, "output");
        output.writeByte(this.f31361b);
        output.writeInt(this.f31360a.size());
        Iterator it = this.f31360a.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }

    public C8285h() {
        this(CollectionsKt.m34527m(), 0);
    }
}
