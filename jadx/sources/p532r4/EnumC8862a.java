package p532r4;

import p366e3.InterfaceC6138h;

/* JADX INFO: renamed from: r4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8862a implements InterfaceC6138h {
    SHARE_CAMERA_EFFECT(20170417);


    /* JADX INFO: renamed from: a */
    private final int f33186a;

    EnumC8862a(int i10) {
        this.f33186a = i10;
    }

    @Override // p366e3.InterfaceC6138h
    /* JADX INFO: renamed from: a */
    public int mo26257a() {
        return this.f33186a;
    }

    @Override // p366e3.InterfaceC6138h
    /* JADX INFO: renamed from: b */
    public String mo26258b() {
        return "com.facebook.platform.action.request.CAMERA_EFFECT";
    }
}
