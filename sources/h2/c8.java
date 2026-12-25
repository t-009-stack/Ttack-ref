package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c8 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4110a;

    static {
        f2.g.b(16, 8);
        f4110a = 200;
    }

    public static g8 a(k2.r rVar) {
        int P = ((u4.c) rVar.k(y3.e1.f9699h)).P(f8.f4137a);
        boolean e = rVar.e(P);
        Object Q = rVar.Q();
        if (e || Q == k2.m.f5607a) {
            Q = new g8(P);
            rVar.m0(Q);
        }
        return (g8) Q;
    }
}
