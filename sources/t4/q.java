package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final q f8588c = new q(f2.c.C(0), f2.c.C(0));

    /* renamed from: a, reason: collision with root package name */
    public final long f8589a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8590b;

    public q(long j7, long j9) {
        this.f8589a = j7;
        this.f8590b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (u4.o.a(this.f8589a, qVar.f8589a) && u4.o.a(this.f8590b, qVar.f8590b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        u4.p[] pVarArr = u4.o.f8680b;
        return Long.hashCode(this.f8590b) + (Long.hashCode(this.f8589a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) u4.o.e(this.f8589a)) + ", restLine=" + ((Object) u4.o.e(this.f8590b)) + ')';
    }
}
