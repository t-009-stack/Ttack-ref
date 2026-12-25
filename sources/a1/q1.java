package a1;

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class q1 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f72a = ViewConfiguration.getScrollFriction();

    public static final b1.w a(k2.r rVar) {
        u4.c cVar = (u4.c) rVar.k(y3.e1.f9699h);
        boolean d10 = rVar.d(cVar.b());
        Object Q = rVar.Q();
        if (d10 || Q == k2.m.f5607a) {
            Q = new b1.w(new p1(cVar));
            rVar.m0(Q);
        }
        return (b1.w) Q;
    }
}
