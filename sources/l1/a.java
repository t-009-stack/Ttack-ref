package l1;

import f1.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f5988a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5989b;

    /* renamed from: c, reason: collision with root package name */
    public int f5990c;

    /* renamed from: d, reason: collision with root package name */
    public float f5991d;
    public Object e;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List, java.lang.Object] */
    public static int a(m1.n nVar, boolean z3) {
        if (z3) {
            return ((m1.o) d8.o.o0(nVar.f6508m)).f6515a + 1;
        }
        return ((m1.o) d8.o.h0(nVar.f6508m)).f6515a - 1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List, java.lang.Object] */
    public static int b(p pVar, boolean z3) {
        if (z3) {
            return ((q) d8.o.o0(pVar.f6047k)).f6055a + 1;
        }
        return ((q) d8.o.h0(pVar.f6047k)).f6055a - 1;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List, java.lang.Object] */
    public static int c(m1.n nVar, boolean z3) {
        int i10;
        int i11;
        if (z3) {
            m1.o oVar = (m1.o) d8.o.o0(nVar.f6508m);
            if (nVar.f6512q == n1.P) {
                i11 = oVar.f6529p;
            } else {
                i11 = oVar.f6530q;
            }
            return i11 + 1;
        }
        m1.o oVar2 = (m1.o) d8.o.h0(nVar.f6508m);
        if (nVar.f6512q == n1.P) {
            i10 = oVar2.f6529p;
        } else {
            i10 = oVar2.f6530q;
        }
        return i10 - 1;
    }
}
