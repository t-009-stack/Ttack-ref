package s1;

import b1.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class o1 {

    /* renamed from: a, reason: collision with root package name */
    public static final j2 f8385a = new j2(n4.o.f6856a, 0, 0);

    public static final n4.b0 a(n4.d0 d0Var, i4.g gVar) {
        n4.b0 b10 = d0Var.b(gVar);
        int length = gVar.Q.length();
        i4.g gVar2 = b10.f6822a;
        n4.p pVar = b10.f6823b;
        int length2 = gVar2.Q.length();
        int min = Math.min(length, 100);
        for (int i10 = 0; i10 < min; i10++) {
            b(pVar.y(i10), length2, i10);
        }
        b(pVar.y(length), length2, length);
        int min2 = Math.min(length2, 100);
        for (int i11 = 0; i11 < min2; i11++) {
            c(pVar.v(i11), length, i11);
        }
        c(pVar.v(length2), length, length2);
        return new n4.b0(gVar2, new j2(pVar, gVar.Q.length(), gVar2.Q.length()));
    }

    public static final void b(int i10, int i11, int i12) {
        boolean z3 = false;
        if (i10 >= 0 && i10 <= i11) {
            z3 = true;
        }
        if (!z3) {
            i1.b.c("OffsetMapping.originalToTransformed returned invalid mapping: " + i12 + " -> " + i10 + " is not in range of transformed text [0, " + i11 + ']');
        }
    }

    public static final void c(int i10, int i11, int i12) {
        boolean z3 = false;
        if (i10 >= 0 && i10 <= i11) {
            z3 = true;
        }
        if (!z3) {
            i1.b.c("OffsetMapping.transformedToOriginal returned invalid mapping: " + i12 + " -> " + i10 + " is not in range of original text [0, " + i11 + ']');
        }
    }
}
