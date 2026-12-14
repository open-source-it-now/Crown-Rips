package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3611d0 {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3614f f14157a;

        a(AbstractC3614f abstractC3614f) {
            this.f14157a = abstractC3614f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3611d0.b
        /* JADX INFO: renamed from: a */
        public byte mo15078a(int i10) {
            return this.f14157a.mo15091b(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3611d0.b
        public int size() {
            return this.f14157a.size();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface b {
        /* JADX INFO: renamed from: a */
        byte mo15078a(int i10);

        int size();
    }

    /* JADX INFO: renamed from: a */
    static String m15075a(AbstractC3614f abstractC3614f) {
        return m15076b(new a(abstractC3614f));
    }

    /* JADX INFO: renamed from: b */
    static String m15076b(b bVar) {
        StringBuilder sb2 = new StringBuilder(bVar.size());
        for (int i10 = 0; i10 < bVar.size(); i10++) {
            byte bMo15078a = bVar.mo15078a(i10);
            if (bMo15078a == 34) {
                sb2.append("\\\"");
            } else if (bMo15078a == 39) {
                sb2.append("\\'");
            } else if (bMo15078a != 92) {
                switch (bMo15078a) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bMo15078a < 32 || bMo15078a > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo15078a >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo15078a >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo15078a & 7) + 48));
                        } else {
                            sb2.append((char) bMo15078a);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    static String m15077c(String str) {
        return m15075a(AbstractC3614f.m15086i(str));
    }
}
