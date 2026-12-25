package o1;

import f1.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f6972a = 56;

    /* renamed from: b, reason: collision with root package name */
    public static final c0 f6973b;

    /* renamed from: c, reason: collision with root package name */
    public static final r f6974c;

    /* JADX WARN: Type inference failed for: r11v0, types: [u4.c, java.lang.Object, o1.c0] */
    /* JADX WARN: Type inference failed for: r9v0, types: [v3.o0, java.lang.Object] */
    static {
        ?? obj = new Object();
        f6973b = obj;
        n1 n1Var = n1.P;
        f6974c = new r(0, 0, 0, 0, 0, 0, g1.l.f3785c, new Object(), d9.z.a(h8.i.P), obj, u4.b.b(0, 0, 15));
    }

    public static final long a(r rVar, int i10) {
        long g5;
        int i11 = rVar.f7014c;
        long j7 = i10 * (rVar.f7013b + i11);
        int i12 = -rVar.f7016f;
        long j9 = ((j7 + i12) + rVar.f7015d) - i11;
        if (rVar.e == n1.Q) {
            g5 = rVar.g() >> 32;
        } else {
            g5 = rVar.g() & 4294967295L;
        }
        int i13 = (int) g5;
        long l10 = j9 - (i13 - f2.e.l(rVar.f7024n.a(i13, rVar.f7013b, i12, r1), 0, i13));
        if (l10 < 0) {
            return 0L;
        }
        return l10;
    }
}
