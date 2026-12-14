package p632z4;

/* JADX INFO: renamed from: z4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C9484a extends AbstractC9487d {

    /* JADX INFO: renamed from: a */
    private final Integer f35480a;

    /* JADX INFO: renamed from: b */
    private final Object f35481b;

    /* JADX INFO: renamed from: c */
    private final EnumC9488e f35482c;

    /* JADX INFO: renamed from: d */
    private final AbstractC9489f f35483d;

    C9484a(Integer num, Object obj, EnumC9488e enumC9488e, AbstractC9489f abstractC9489f) {
        this.f35480a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f35481b = obj;
        if (enumC9488e == null) {
            throw new NullPointerException("Null priority");
        }
        this.f35482c = enumC9488e;
        this.f35483d = abstractC9489f;
    }

    @Override // p632z4.AbstractC9487d
    /* JADX INFO: renamed from: a */
    public Integer mo40337a() {
        return this.f35480a;
    }

    @Override // p632z4.AbstractC9487d
    /* JADX INFO: renamed from: b */
    public Object mo40338b() {
        return this.f35481b;
    }

    @Override // p632z4.AbstractC9487d
    /* JADX INFO: renamed from: c */
    public EnumC9488e mo40339c() {
        return this.f35482c;
    }

    @Override // p632z4.AbstractC9487d
    /* JADX INFO: renamed from: d */
    public AbstractC9489f mo40340d() {
        return this.f35483d;
    }

    public boolean equals(Object obj) {
        AbstractC9489f abstractC9489f;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC9487d) {
            AbstractC9487d abstractC9487d = (AbstractC9487d) obj;
            Integer num = this.f35480a;
            if (num != null ? num.equals(abstractC9487d.mo40337a()) : abstractC9487d.mo40337a() == null) {
                if (this.f35481b.equals(abstractC9487d.mo40338b()) && this.f35482c.equals(abstractC9487d.mo40339c()) && ((abstractC9489f = this.f35483d) != null ? abstractC9489f.equals(abstractC9487d.mo40340d()) : abstractC9487d.mo40340d() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f35480a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f35481b.hashCode()) * 1000003) ^ this.f35482c.hashCode()) * 1000003;
        AbstractC9489f abstractC9489f = this.f35483d;
        return iHashCode ^ (abstractC9489f != null ? abstractC9489f.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.f35480a + ", payload=" + this.f35481b + ", priority=" + this.f35482c + ", productData=" + this.f35483d + "}";
    }
}
