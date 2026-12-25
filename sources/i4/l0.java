package i4;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f4761a;

    /* renamed from: b, reason: collision with root package name */
    public final p f4762b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4763c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4764d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f4765f;

    public l0(k0 k0Var, p pVar, long j7) {
        float d10;
        this.f4761a = k0Var;
        this.f4762b = pVar;
        this.f4763c = j7;
        ArrayList arrayList = pVar.f4785h;
        float f10 = 0.0f;
        if (arrayList.isEmpty()) {
            d10 = 0.0f;
        } else {
            d10 = ((r) arrayList.get(0)).f4791a.f4686d.d(0);
        }
        this.f4764d = d10;
        if (!arrayList.isEmpty()) {
            r rVar = (r) d8.o.o0(arrayList);
            f10 = rVar.f4791a.f4686d.d(r4.f5474g - 1) + rVar.f4795f;
        }
        this.e = f10;
        this.f4765f = pVar.f4784g;
    }

    public final t4.j a(int i10) {
        int d10;
        p pVar = this.f4762b;
        ArrayList arrayList = pVar.f4785h;
        pVar.l(i10);
        if (i10 == ((g) pVar.f4779a.f1400a).Q.length()) {
            d10 = z.c.v(arrayList);
        } else {
            d10 = f0.d(arrayList, i10);
        }
        r rVar = (r) arrayList.get(d10);
        a aVar = rVar.f4791a;
        if (aVar.f4686d.f5473f.isRtlCharAt(rVar.d(i10))) {
            return t4.j.Q;
        }
        return t4.j.P;
    }

    public final e3.c b(int i10) {
        boolean z3;
        float i11;
        float i12;
        float h6;
        float h10;
        p pVar = this.f4762b;
        pVar.k(i10);
        ArrayList arrayList = pVar.f4785h;
        r rVar = (r) arrayList.get(f0.d(arrayList, i10));
        a aVar = rVar.f4791a;
        int d10 = rVar.d(i10);
        CharSequence charSequence = aVar.e;
        if (d10 < 0 || d10 >= charSequence.length()) {
            StringBuilder l10 = e2.a.l(d10, "offset(", ") is out of bounds [0,");
            l10.append(charSequence.length());
            l10.append(')');
            o4.a.a(l10.toString());
        }
        j4.j jVar = aVar.f4686d;
        Layout layout = jVar.f5473f;
        int lineForOffset = layout.getLineForOffset(d10);
        float g5 = jVar.g(lineForOffset);
        float e = jVar.e(lineForOffset);
        if (layout.getParagraphDirection(lineForOffset) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean isRtlCharAt = layout.isRtlCharAt(d10);
        if (z3 && !isRtlCharAt) {
            i11 = jVar.h(d10, false);
            i12 = jVar.h(d10 + 1, true);
        } else {
            if (z3 && isRtlCharAt) {
                h6 = jVar.i(d10, false);
                h10 = jVar.i(d10 + 1, true);
            } else if (isRtlCharAt) {
                h6 = jVar.h(d10, false);
                h10 = jVar.h(d10 + 1, true);
            } else {
                i11 = jVar.i(d10, false);
                i12 = jVar.i(d10 + 1, true);
            }
            float f10 = h6;
            i11 = h10;
            i12 = f10;
        }
        RectF rectF = new RectF(i11, g5, i12, e);
        return rVar.a(new e3.c(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    public final e3.c c(int i10) {
        int d10;
        p pVar = this.f4762b;
        ArrayList arrayList = pVar.f4785h;
        pVar.l(i10);
        if (i10 == ((g) pVar.f4779a.f1400a).Q.length()) {
            d10 = z.c.v(arrayList);
        } else {
            d10 = f0.d(arrayList, i10);
        }
        r rVar = (r) arrayList.get(d10);
        a aVar = rVar.f4791a;
        int d11 = rVar.d(i10);
        CharSequence charSequence = aVar.e;
        j4.j jVar = aVar.f4686d;
        if (d11 < 0 || d11 > charSequence.length()) {
            StringBuilder l10 = e2.a.l(d11, "offset(", ") is out of bounds [0,");
            l10.append(charSequence.length());
            l10.append(']');
            o4.a.a(l10.toString());
        }
        float h6 = jVar.h(d11, false);
        int lineForOffset = jVar.f5473f.getLineForOffset(d11);
        return rVar.a(new e3.c(h6, jVar.g(lineForOffset), h6, jVar.e(lineForOffset)));
    }

    public final boolean d() {
        p pVar = this.f4762b;
        if (!pVar.f4781c && ((int) (this.f4763c & 4294967295L)) >= pVar.e) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if (((int) (this.f4763c >> 32)) < this.f4762b.f4782d || d()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l0) {
                l0 l0Var = (l0) obj;
                if (s8.j.b(this.f4761a, l0Var.f4761a) && this.f4762b.equals(l0Var.f4762b) && u4.l.a(this.f4763c, l0Var.f4763c) && this.f4764d == l0Var.f4764d && this.e == l0Var.e && s8.j.b(this.f4765f, l0Var.f4765f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final float f(int i10) {
        float f10;
        p pVar = this.f4762b;
        pVar.m(i10);
        ArrayList arrayList = pVar.f4785h;
        r rVar = (r) arrayList.get(f0.e(arrayList, i10));
        a aVar = rVar.f4791a;
        int i11 = i10 - rVar.f4794d;
        j4.j jVar = aVar.f4686d;
        float lineLeft = jVar.f5473f.getLineLeft(i11);
        if (i11 == jVar.f5474g - 1) {
            f10 = jVar.f5477j;
        } else {
            f10 = 0.0f;
        }
        return lineLeft + f10;
    }

    public final float g(int i10) {
        float f10;
        p pVar = this.f4762b;
        pVar.m(i10);
        ArrayList arrayList = pVar.f4785h;
        r rVar = (r) arrayList.get(f0.e(arrayList, i10));
        a aVar = rVar.f4791a;
        int i11 = i10 - rVar.f4794d;
        j4.j jVar = aVar.f4686d;
        float lineRight = jVar.f5473f.getLineRight(i11);
        if (i11 == jVar.f5474g - 1) {
            f10 = jVar.f5478k;
        } else {
            f10 = 0.0f;
        }
        return lineRight + f10;
    }

    public final int h(int i10) {
        p pVar = this.f4762b;
        pVar.m(i10);
        ArrayList arrayList = pVar.f4785h;
        r rVar = (r) arrayList.get(f0.e(arrayList, i10));
        a aVar = rVar.f4791a;
        return aVar.f4686d.f5473f.getLineStart(i10 - rVar.f4794d) + rVar.f4792b;
    }

    public final int hashCode() {
        return this.f4765f.hashCode() + a1.a.b(this.e, a1.a.b(this.f4764d, a1.a.g(this.f4763c, (this.f4762b.hashCode() + (this.f4761a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final t4.j i(int i10) {
        int d10;
        p pVar = this.f4762b;
        ArrayList arrayList = pVar.f4785h;
        pVar.l(i10);
        if (i10 == ((g) pVar.f4779a.f1400a).Q.length()) {
            d10 = z.c.v(arrayList);
        } else {
            d10 = f0.d(arrayList, i10);
        }
        r rVar = (r) arrayList.get(d10);
        a aVar = rVar.f4791a;
        int d11 = rVar.d(i10);
        j4.j jVar = aVar.f4686d;
        if (jVar.f5473f.getParagraphDirection(jVar.f5473f.getLineForOffset(d11)) == 1) {
            return t4.j.P;
        }
        return t4.j.Q;
    }

    public final f3.i j(int i10, int i11) {
        p pVar = this.f4762b;
        g gVar = (g) pVar.f4779a.f1400a;
        if (i10 < 0 || i10 > i11 || i11 > gVar.Q.length()) {
            o4.a.a("Start(" + i10 + ") or End(" + i11 + ") is out of range [0.." + gVar.Q.length() + "), or start > end!");
        }
        if (i10 == i11) {
            return f3.l.a();
        }
        f3.i a10 = f3.l.a();
        f0.g(pVar.f4785h, f0.b(i10, i11), new o(a10, i10, i11));
        return a10;
    }

    public final long k(int i10) {
        int d10;
        int i11;
        int i12;
        int j7;
        p pVar = this.f4762b;
        ArrayList arrayList = pVar.f4785h;
        pVar.l(i10);
        if (i10 == ((g) pVar.f4779a.f1400a).Q.length()) {
            d10 = z.c.v(arrayList);
        } else {
            d10 = f0.d(arrayList, i10);
        }
        r rVar = (r) arrayList.get(d10);
        a aVar = rVar.f4791a;
        int d11 = rVar.d(i10);
        b8.b j9 = aVar.f4686d.j();
        if (j9.i(j9.k(d11))) {
            j9.a(d11);
            i11 = d11;
            while (i11 != -1 && (!j9.i(i11) || j9.e(i11))) {
                i11 = j9.k(i11);
            }
        } else {
            j9.a(d11);
            if (j9.h(d11)) {
                if (j9.f(d11) && !j9.d(d11)) {
                    i11 = d11;
                } else {
                    i11 = j9.k(d11);
                }
            } else if (j9.d(d11)) {
                i11 = j9.k(d11);
            } else {
                i11 = -1;
            }
        }
        if (i11 == -1) {
            i11 = d11;
        }
        if (j9.e(j9.j(d11))) {
            j9.a(d11);
            i12 = d11;
            while (i12 != -1 && (j9.i(i12) || !j9.e(i12))) {
                i12 = j9.j(i12);
            }
        } else {
            j9.a(d11);
            if (j9.d(d11)) {
                if (j9.f(d11) && !j9.h(d11)) {
                    i12 = d11;
                } else {
                    j7 = j9.j(d11);
                    i12 = j7;
                }
            } else if (j9.h(d11)) {
                j7 = j9.j(d11);
                i12 = j7;
            } else {
                i12 = -1;
            }
        }
        if (i12 != -1) {
            d11 = i12;
        }
        return rVar.b(f0.b(i11, d11), false);
    }

    public final boolean l(int i10) {
        p pVar = this.f4762b;
        pVar.m(i10);
        ArrayList arrayList = pVar.f4785h;
        Layout layout = ((r) arrayList.get(f0.e(arrayList, i10))).f4791a.f4686d.f5473f;
        ThreadLocal threadLocal = j4.k.f5485a;
        if (layout.getEllipsisCount(i10) > 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f4761a + ", multiParagraph=" + this.f4762b + ", size=" + ((Object) u4.l.b(this.f4763c)) + ", firstBaseline=" + this.f4764d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f4765f + ')';
    }
}
