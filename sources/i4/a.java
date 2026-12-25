package i4;

import a9.v;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.SegmentFinder;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final q4.c f4683a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4684b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4685c;

    /* renamed from: d, reason: collision with root package name */
    public final j4.j f4686d;
    public final CharSequence e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f4687f;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(q4.c r21, int r22, int r23, long r24) {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.a.<init>(q4.c, int, int, long):void");
    }

    public final j4.j a(int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence) {
        boolean z3;
        w wVar;
        float d10 = d();
        q4.c cVar = this.f4683a;
        q4.d dVar = cVar.f7663g;
        int i17 = cVar.f7668l;
        j4.e eVar = cVar.f7665i;
        p0 p0Var = cVar.f7659b;
        q4.a aVar = q4.b.f7657a;
        y yVar = p0Var.f4789c;
        if (yVar != null && (wVar = yVar.f4816b) != null) {
            z3 = wVar.f4812a;
        } else {
            z3 = false;
        }
        return new j4.j(charSequence, d10, dVar, i10, truncateAt, i17, z3, i12, i14, i15, i16, i13, i11, eVar);
    }

    public final float b() {
        return this.f4686d.a();
    }

    /* JADX WARN: Type inference failed for: r10v23, types: [j4.a] */
    public final long c(e3.c cVar, int i10, b1.z zVar) {
        boolean z3;
        b2.s sVar;
        int i11;
        int[] iArr;
        SegmentFinder n9;
        RectF w10 = f3.y.w(cVar);
        if (i10 != 0 && i10 == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        final a9.v vVar = new a9.v(27, zVar);
        j4.j jVar = this.f4686d;
        TextPaint textPaint = jVar.f5469a;
        Layout layout = jVar.f5473f;
        if (Build.VERSION.SDK_INT >= 34) {
            if (z3) {
                n9 = new k4.a(new b2.s(29, layout.getText(), jVar.j()));
            } else {
                b2.p.s();
                n9 = b2.p.n(b2.p.m(layout.getText(), textPaint));
            }
            iArr = layout.getRangeForRect(w10, n9, new Layout.TextInclusionStrategy() { // from class: j4.a
                @Override // android.text.Layout.TextInclusionStrategy
                public final boolean isSegmentInside(RectF rectF, RectF rectF2) {
                    return ((Boolean) v.this.e(rectF, rectF2)).booleanValue();
                }
            });
        } else {
            cc.a c10 = jVar.c();
            if (z3) {
                sVar = new b2.s(29, layout.getText(), jVar.j());
            } else {
                sVar = new b2.s(28, layout.getText(), textPaint);
            }
            int lineForVertical = layout.getLineForVertical((int) w10.top);
            if (w10.top <= jVar.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < jVar.f5474g) {
                int i12 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) w10.bottom);
                if (lineForVertical2 != 0 || w10.bottom >= jVar.g(0)) {
                    int e = j4.g.e(jVar, layout, c10, i12, w10, sVar, vVar, true);
                    while (true) {
                        i11 = i12;
                        if (e != -1 || i11 >= lineForVertical2) {
                            break;
                        }
                        i12 = i11 + 1;
                        e = j4.g.e(jVar, layout, c10, i12, w10, sVar, vVar, true);
                    }
                    if (e != -1) {
                        int i13 = lineForVertical2;
                        int e10 = j4.g.e(jVar, layout, c10, i13, w10, sVar, vVar, false);
                        while (e10 == -1 && i11 < i13) {
                            i13--;
                            e10 = j4.g.e(jVar, layout, c10, i13, w10, sVar, vVar, false);
                        }
                        if (e10 != -1) {
                            iArr = new int[]{sVar.z(e + 1), sVar.t(e10 - 1)};
                        }
                    }
                }
            }
            iArr = null;
        }
        if (iArr == null) {
            return o0.f4776b;
        }
        return f0.b(iArr[0], iArr[1]);
    }

    public final float d() {
        return u4.a.h(this.f4685c);
    }

    public final void e(f3.r rVar) {
        Canvas a10 = f3.b.a(rVar);
        j4.j jVar = this.f4686d;
        if (jVar.f5472d) {
            a10.save();
            a10.clipRect(0.0f, 0.0f, d(), b());
        }
        int i10 = jVar.f5475h;
        if (a10.getClipBounds(jVar.f5483p)) {
            if (i10 != 0) {
                a10.translate(0.0f, i10);
            }
            ThreadLocal threadLocal = j4.k.f5485a;
            Object obj = threadLocal.get();
            if (obj == null) {
                obj = new Canvas();
                threadLocal.set(obj);
            }
            j4.i iVar = (j4.i) obj;
            iVar.f5468a = a10;
            try {
                jVar.f5473f.draw(iVar);
                if (i10 != 0) {
                    a10.translate(0.0f, (-1) * i10);
                }
            } finally {
                iVar.f5468a = null;
            }
        }
        if (jVar.f5472d) {
            a10.restore();
        }
    }

    public final void f(f3.r rVar, long j7, f3.n0 n0Var, t4.l lVar, h3.f fVar) {
        q4.d dVar = this.f4683a.f7663g;
        int i10 = dVar.f7671c;
        dVar.d(j7);
        dVar.f(n0Var);
        dVar.g(lVar);
        dVar.e(fVar);
        dVar.b(3);
        e(rVar);
        dVar.b(i10);
    }

    public final void g(f3.r rVar, f3.p pVar, float f10, f3.n0 n0Var, t4.l lVar, h3.f fVar) {
        q4.d dVar = this.f4683a.f7663g;
        int i10 = dVar.f7671c;
        float d10 = d();
        float b10 = b();
        dVar.c(pVar, (Float.floatToRawIntBits(b10) & 4294967295L) | (Float.floatToRawIntBits(d10) << 32), f10);
        dVar.f(n0Var);
        dVar.g(lVar);
        dVar.e(fVar);
        dVar.b(3);
        e(rVar);
        dVar.b(i10);
    }
}
