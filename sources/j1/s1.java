package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s1 extends y2.q implements x3.p1 {

    /* renamed from: d0, reason: collision with root package name */
    public v3.a f5052d0;

    @Override // x3.p1
    public final Object s0(u4.c cVar, Object obj) {
        m1 m1Var;
        if (obj instanceof m1) {
            m1Var = (m1) obj;
        } else {
            m1Var = null;
        }
        if (m1Var == null) {
            m1Var = new m1();
        }
        m1Var.f5034c = new z(new a(this.f5052d0));
        return m1Var;
    }
}
