package a1;

import b1.y1;
import b1.z1;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final z1 f102a = new z1(d.V, d.W);

    /* renamed from: b, reason: collision with root package name */
    public static final b1.y0 f103b = b1.e.o(0.0f, 400.0f, null, 5);

    /* renamed from: c, reason: collision with root package name */
    public static final b1.y0 f104c;

    /* renamed from: d, reason: collision with root package name */
    public static final b1.y0 f105d;

    static {
        b1.e.o(0.0f, 400.0f, null, 5);
        long j7 = 1;
        long j9 = (j7 & 4294967295L) | (j7 << 32);
        f104c = b1.e.o(0.0f, 400.0f, new u4.j(j9), 1);
        f105d = b1.e.o(0.0f, 400.0f, new u4.l(j9), 1);
    }

    public static e1 a(b1.b0 b0Var, int i10) {
        if ((i10 & 1) != 0) {
            b0Var = b1.e.o(0.0f, 400.0f, null, 5);
        }
        return new e1(new r1(new g1(0.0f, b0Var), (o1) null, (n0) null, (l1) null, (LinkedHashMap) null, 126));
    }

    public static f1 b(b1.b0 b0Var, int i10) {
        if ((i10 & 1) != 0) {
            b0Var = b1.e.o(0.0f, 400.0f, null, 5);
        }
        return new f1(new r1(new g1(0.0f, b0Var), (o1) null, (n0) null, (l1) null, (LinkedHashMap) null, 126));
    }

    public static e1 c(y1 y1Var, float f10) {
        return new e1(new r1((g1) null, (o1) null, (n0) null, new l1(f10, f3.r0.f3579b, y1Var), (LinkedHashMap) null, 119));
    }
}
