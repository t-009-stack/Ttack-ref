package o1;

import f1.n1;
import java.util.List;
import v3.c1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f6977a;

    /* renamed from: b, reason: collision with root package name */
    public final List f6978b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6979c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6980d;
    public final y2.i e;

    /* renamed from: f, reason: collision with root package name */
    public final u4.m f6981f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6982g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6983h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f6984i;

    /* renamed from: j, reason: collision with root package name */
    public int f6985j;

    /* renamed from: k, reason: collision with root package name */
    public int f6986k;

    public f(int i10, int i11, List list, long j7, Object obj, y2.i iVar, u4.m mVar) {
        int i12;
        n1 n1Var = n1.P;
        this.f6977a = i10;
        this.f6978b = list;
        this.f6979c = j7;
        this.f6980d = obj;
        this.e = iVar;
        this.f6981f = mVar;
        n1 n1Var2 = n1.P;
        this.f6982g = false;
        int size = list.size();
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            c1 c1Var = (c1) list.get(i14);
            if (!this.f6982g) {
                i12 = c1Var.Q;
            } else {
                i12 = c1Var.P;
            }
            i13 = Math.max(i13, i12);
        }
        this.f6983h = i13;
        this.f6984i = new int[this.f6978b.size() * 2];
        this.f6986k = Integer.MIN_VALUE;
    }

    public final void a(int i10) {
        this.f6985j += i10;
        int[] iArr = this.f6984i;
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolean z3 = this.f6982g;
            if ((z3 && i11 % 2 == 1) || (!z3 && i11 % 2 == 0)) {
                iArr[i11] = iArr[i11] + i10;
            }
        }
    }

    public final void b(int i10, int i11, int i12) {
        int i13;
        int i14;
        this.f6985j = i10;
        boolean z3 = this.f6982g;
        if (z3) {
            i13 = i12;
        } else {
            i13 = i11;
        }
        this.f6986k = i13;
        List list = this.f6978b;
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            c1 c1Var = (c1) list.get(i15);
            int i16 = i15 * 2;
            int[] iArr = this.f6984i;
            if (z3) {
                float f10 = (i11 - c1Var.P) / 2.0f;
                float f11 = 0.0f;
                if (this.f6981f != u4.m.P) {
                    f11 = 0.0f * (-1);
                }
                iArr[i16] = Math.round((1 + f11) * f10);
                iArr[i16 + 1] = i10;
                i14 = c1Var.Q;
            } else {
                iArr[i16] = i10;
                int i17 = i16 + 1;
                y2.i iVar = this.e;
                if (iVar != null) {
                    iArr[i17] = iVar.a(c1Var.Q, i12);
                    i14 = c1Var.P;
                } else {
                    i1.b.b("null verticalAlignment");
                    throw new RuntimeException();
                }
            }
            i10 += i14;
        }
    }
}
