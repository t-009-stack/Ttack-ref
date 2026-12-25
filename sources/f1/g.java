package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final p1.f f3362a;

    /* renamed from: b, reason: collision with root package name */
    public final d9.k f3363b;

    public g(p1.f fVar, d9.k kVar) {
        this.f3362a = fVar;
        this.f3363b = kVar;
    }

    public final String toString() {
        d9.k kVar = this.f3363b;
        if (kVar.T.C(d9.w.Q) == null) {
            StringBuilder sb2 = new StringBuilder("Request@");
            int hashCode = hashCode();
            z.c.d(16);
            String num = Integer.toString(hashCode, 16);
            s8.j.e("toString(...)", num);
            sb2.append(num);
            sb2.append("(currentBounds()=");
            sb2.append(this.f3362a.a());
            sb2.append(", continuation=");
            sb2.append(kVar);
            sb2.append(')');
            return sb2.toString();
        }
        throw new ClassCastException();
    }
}
