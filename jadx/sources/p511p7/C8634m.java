package p511p7;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8216u;

/* JADX INFO: renamed from: p7.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8634m implements InterfaceC8631j, InterfaceC8626e, InterfaceC8630i {

    /* JADX INFO: renamed from: a */
    private final JavaScriptTypedArray f32470a;

    public C8634m(JavaScriptTypedArray rawArray) {
        Intrinsics.checkNotNullParameter(rawArray, "rawArray");
        this.f32470a = rawArray;
    }

    @Override // p511p7.InterfaceC8630i
    /* JADX INFO: renamed from: a */
    public JavaScriptTypedArray mo37167a() {
        return this.f32470a;
    }

    @Override // p511p7.InterfaceC8631j
    /* JADX INFO: renamed from: d */
    public int mo26898d() {
        return this.f32470a.mo26898d();
    }

    @Override // p511p7.InterfaceC8631j
    /* JADX INFO: renamed from: e */
    public int mo26899e() {
        return this.f32470a.mo26899e();
    }

    /* JADX INFO: renamed from: f */
    public int m37185f(int i10) {
        if (i10 < 0 || i10 >= mo26899e()) {
            throw new IndexOutOfBoundsException();
        }
        return C8216u.m35255b(m37186g(i10 * 4));
    }

    /* JADX INFO: renamed from: g */
    public int m37186g(int i10) {
        return this.f32470a.read4Byte(i10);
    }

    @Override // p511p7.InterfaceC8626e
    public /* bridge */ /* synthetic */ Object get(int i10) {
        return C8216u.m35254a(m37185f(i10));
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return InterfaceC8626e.a.m37176a(this);
    }

    @Override // p511p7.InterfaceC8631j
    public ByteBuffer toDirectBuffer() {
        return this.f32470a.toDirectBuffer();
    }

    @Override // p511p7.InterfaceC8631j
    public void write(byte[] buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f32470a.write(buffer, i10, i11);
    }
}
