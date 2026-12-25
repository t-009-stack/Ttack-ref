package i4;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final cc.a f4779a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4780b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4781c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4782d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4783f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f4784g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f4785h;

    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public p(cc.a aVar, long j7, int i10, int i11) {
        boolean z3;
        e3.c cVar;
        int i12;
        int g5;
        int i13;
        this.f4779a = aVar;
        this.f4780b = i10;
        if (u4.a.j(j7) != 0 || u4.a.i(j7) != 0) {
            o4.a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) aVar.e;
        int size = arrayList2.size();
        float f10 = 0.0f;
        int i14 = 0;
        int i15 = 0;
        while (i14 < size) {
            s sVar = (s) arrayList2.get(i14);
            q4.c cVar2 = sVar.f4798a;
            int h6 = u4.a.h(j7);
            if (u4.a.c(j7)) {
                i12 = i14;
                g5 = u4.a.g(j7) - ((int) Math.ceil(f10));
                if (g5 < 0) {
                    g5 = 0;
                }
            } else {
                i12 = i14;
                g5 = u4.a.g(j7);
            }
            a aVar2 = new a(cVar2, this.f4780b - i15, i11, u4.b.b(h6, g5, 5));
            float b10 = aVar2.b() + f10;
            j4.j jVar = aVar2.f4686d;
            int i16 = i15 + jVar.f5474g;
            arrayList.add(new r(aVar2, sVar.f4799b, sVar.f4800c, i15, i16, f10, b10));
            if (!jVar.f5472d) {
                if (i16 == this.f4780b) {
                    i13 = i12;
                    if (i13 != z.c.v((ArrayList) this.f4779a.e)) {
                    }
                } else {
                    i13 = i12;
                }
                i14 = i13 + 1;
                i15 = i16;
                f10 = b10;
            }
            z3 = true;
            i15 = i16;
            f10 = b10;
            break;
        }
        z3 = false;
        this.e = f10;
        this.f4783f = i15;
        this.f4781c = z3;
        this.f4785h = arrayList;
        this.f4782d = u4.a.h(j7);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i17 = 0; i17 < size2; i17++) {
            r rVar = (r) arrayList.get(i17);
            ?? r72 = rVar.f4791a.f4687f;
            ArrayList arrayList4 = new ArrayList(r72.size());
            int size3 = r72.size();
            for (int i18 = 0; i18 < size3; i18++) {
                e3.c cVar3 = (e3.c) r72.get(i18);
                if (cVar3 != null) {
                    cVar = rVar.a(cVar3);
                } else {
                    cVar = null;
                }
                arrayList4.add(cVar);
            }
            d8.t.W(arrayList4, arrayList3);
        }
        if (arrayList3.size() < ((List) this.f4779a.f1401b).size()) {
            int size4 = ((List) this.f4779a.f1401b).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i19 = 0; i19 < size4; i19++) {
                arrayList5.add(null);
            }
            arrayList3 = d8.o.v0(arrayList3, arrayList5);
        }
        this.f4784g = arrayList3;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, s8.s] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, s8.r] */
    public final void a(long j7, float[] fArr) {
        k(o0.f(j7));
        l(o0.e(j7));
        ?? obj = new Object();
        obj.P = 0;
        f0.g(this.f4785h, j7, new d1.r(j7, fArr, (s8.s) obj, (s8.r) new Object()));
    }

    public final float b(int i10) {
        m(i10);
        ArrayList arrayList = this.f4785h;
        r rVar = (r) arrayList.get(f0.e(arrayList, i10));
        a aVar = rVar.f4791a;
        return aVar.f4686d.e(i10 - rVar.f4794d) + rVar.f4795f;
    }

    public final int c(int i10, boolean z3) {
        int f10;
        m(i10);
        ArrayList arrayList = this.f4785h;
        r rVar = (r) arrayList.get(f0.e(arrayList, i10));
        a aVar = rVar.f4791a;
        int i11 = i10 - rVar.f4794d;
        j4.j jVar = aVar.f4686d;
        if (z3) {
            Layout layout = jVar.f5473f;
            ThreadLocal threadLocal = j4.k.f5485a;
            if (layout.getEllipsisCount(i11) > 0 && jVar.f5470b == TextUtils.TruncateAt.END) {
                f10 = layout.getEllipsisStart(i11) + layout.getLineStart(i11);
            } else {
                cc.a c10 = jVar.c();
                Layout layout2 = (Layout) c10.f1400a;
                f10 = c10.x(layout2.getLineEnd(i11), layout2.getLineStart(i11));
            }
        } else {
            f10 = jVar.f(i11);
        }
        return f10 + rVar.f4792b;
    }

    public final int d(int i10) {
        int d10;
        int length = ((g) this.f4779a.f1400a).Q.length();
        ArrayList arrayList = this.f4785h;
        if (i10 >= length) {
            d10 = z.c.v(arrayList);
        } else if (i10 < 0) {
            d10 = 0;
        } else {
            d10 = f0.d(arrayList, i10);
        }
        r rVar = (r) arrayList.get(d10);
        a aVar = rVar.f4791a;
        return aVar.f4686d.f5473f.getLineForOffset(rVar.d(i10)) + rVar.f4794d;
    }

    public final int e(float f10) {
        ArrayList arrayList = this.f4785h;
        r rVar = (r) arrayList.get(f0.f(arrayList, f10));
        int i10 = rVar.f4793c - rVar.f4792b;
        int i11 = rVar.f4794d;
        if (i10 == 0) {
            return i11;
        }
        a aVar = rVar.f4791a;
        float f11 = f10 - rVar.f4795f;
        j4.j jVar = aVar.f4686d;
        return jVar.f5473f.getLineForVertical(((int) f11) - jVar.f5475h) + i11;
    }

    public final float f(int i10) {
        m(i10);
        ArrayList arrayList = this.f4785h;
        r rVar = (r) arrayList.get(f0.e(arrayList, i10));
        a aVar = rVar.f4791a;
        return aVar.f4686d.g(i10 - rVar.f4794d) + rVar.f4795f;
    }

    public final int g(long j7) {
        int i10 = (int) (j7 & 4294967295L);
        float intBitsToFloat = Float.intBitsToFloat(i10);
        ArrayList arrayList = this.f4785h;
        r rVar = (r) arrayList.get(f0.f(arrayList, intBitsToFloat));
        int i11 = rVar.f4793c;
        int i12 = rVar.f4792b;
        if (i11 - i12 == 0) {
            return i12;
        }
        a aVar = rVar.f4791a;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat(i10) - rVar.f4795f;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
        j4.j jVar = aVar.f4686d;
        int lineForVertical = jVar.f5473f.getLineForVertical(((int) Float.intBitsToFloat((int) (4294967295L & floatToRawIntBits))) - jVar.f5475h);
        return jVar.f5473f.getOffsetForHorizontal(lineForVertical, (jVar.b(lineForVertical) * (-1)) + Float.intBitsToFloat((int) (floatToRawIntBits >> 32))) + i12;
    }

    public final long h(e3.c cVar, int i10, b1.z zVar) {
        long j7;
        long j9;
        float f10 = cVar.f3043b;
        ArrayList arrayList = this.f4785h;
        int f11 = f0.f(arrayList, f10);
        float f12 = ((r) arrayList.get(f11)).f4796g;
        float f13 = cVar.f3045d;
        if (f12 < f13 && f11 != z.c.v(arrayList)) {
            int f14 = f0.f(arrayList, f13);
            long j10 = o0.f4776b;
            while (true) {
                j7 = o0.f4776b;
                if (!o0.b(j10, j7) || f11 > f14) {
                    break;
                }
                r rVar = (r) arrayList.get(f11);
                j10 = rVar.b(rVar.f4791a.c(rVar.c(cVar), i10, zVar), true);
                f11++;
            }
            if (o0.b(j10, j7)) {
                return j7;
            }
            while (true) {
                j9 = o0.f4776b;
                if (!o0.b(j7, j9) || f11 > f14) {
                    break;
                }
                r rVar2 = (r) arrayList.get(f14);
                j7 = rVar2.b(rVar2.f4791a.c(rVar2.c(cVar), i10, zVar), true);
                f14--;
            }
            if (o0.b(j7, j9)) {
                return j10;
            }
            return f0.b((int) (j10 >> 32), (int) (4294967295L & j7));
        }
        r rVar3 = (r) arrayList.get(f11);
        return rVar3.b(rVar3.f4791a.c(rVar3.c(cVar), i10, zVar), true);
    }

    public final void i(f3.r rVar, long j7, f3.n0 n0Var, t4.l lVar, h3.f fVar) {
        rVar.m();
        ArrayList arrayList = this.f4785h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            r rVar2 = (r) arrayList.get(i10);
            rVar2.f4791a.f(rVar, j7, n0Var, lVar, fVar);
            rVar.i(0.0f, rVar2.f4791a.b());
        }
        rVar.j();
    }

    public final void j(f3.r rVar, f3.p pVar, float f10, f3.n0 n0Var, t4.l lVar, h3.f fVar) {
        rVar.m();
        ArrayList arrayList = this.f4785h;
        if (arrayList.size() <= 1) {
            q4.i.b(this, rVar, pVar, f10, n0Var, lVar, fVar);
        } else if (pVar instanceof f3.q0) {
            q4.i.b(this, rVar, pVar, f10, n0Var, lVar, fVar);
        } else if (pVar instanceof f3.m0) {
            int size = arrayList.size();
            float f11 = 0.0f;
            float f12 = 0.0f;
            for (int i10 = 0; i10 < size; i10++) {
                r rVar2 = (r) arrayList.get(i10);
                f12 += rVar2.f4791a.b();
                f11 = Math.max(f11, rVar2.f4791a.d());
            }
            Shader b10 = ((f3.m0) pVar).b((Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L));
            Matrix matrix = new Matrix();
            b10.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                a aVar = ((r) arrayList.get(i11)).f4791a;
                aVar.g(rVar, new f3.q(b10), f10, n0Var, lVar, fVar);
                rVar.i(0.0f, aVar.b());
                matrix.setTranslate(0.0f, -aVar.b());
                b10.setLocalMatrix(matrix);
            }
        } else {
            throw new RuntimeException();
        }
        rVar.j();
    }

    public final void k(int i10) {
        boolean z3 = false;
        cc.a aVar = this.f4779a;
        if (i10 >= 0 && i10 < ((g) aVar.f1400a).Q.length()) {
            z3 = true;
        }
        if (!z3) {
            StringBuilder l10 = e2.a.l(i10, "offset(", ") is out of bounds [0, ");
            l10.append(((g) aVar.f1400a).Q.length());
            l10.append(')');
            o4.a.a(l10.toString());
        }
    }

    public final void l(int i10) {
        boolean z3 = false;
        cc.a aVar = this.f4779a;
        if (i10 >= 0 && i10 <= ((g) aVar.f1400a).Q.length()) {
            z3 = true;
        }
        if (!z3) {
            StringBuilder l10 = e2.a.l(i10, "offset(", ") is out of bounds [0, ");
            l10.append(((g) aVar.f1400a).Q.length());
            l10.append(']');
            o4.a.a(l10.toString());
        }
    }

    public final void m(int i10) {
        boolean z3 = false;
        int i11 = this.f4783f;
        if (i10 >= 0 && i10 < i11) {
            z3 = true;
        }
        if (!z3) {
            o4.a.a("lineIndex(" + i10 + ") is out of bounds [0, " + i11 + ')');
        }
    }
}
