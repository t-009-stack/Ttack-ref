package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 implements r8.c {
    public static final c0 P = new Object();

    @Override // r8.c
    public final Object g(Object obj) {
        if (s8.j.b(obj, Boolean.FALSE)) {
            return new f3.s(f3.s.f3586g);
        }
        s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
        return new f3.s(f3.y.c(((Integer) obj).intValue()));
    }
}
