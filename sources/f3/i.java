package f3;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Path f3537a;

    /* renamed from: b, reason: collision with root package name */
    public RectF f3538b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f3539c;

    /* renamed from: d, reason: collision with root package name */
    public Matrix f3540d;

    public i(Path path) {
        this.f3537a = path;
    }

    public static void a(i iVar, i iVar2) {
        Path path = iVar.f3537a;
        if (iVar2 instanceof i) {
            path.addPath(iVar2.f3537a, Float.intBitsToFloat((int) 0), Float.intBitsToFloat((int) 0));
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public static void b(i iVar, e3.c cVar) {
        h0 h0Var = h0.P;
        iVar.getClass();
        float f10 = cVar.f3042a;
        float f11 = cVar.f3045d;
        float f12 = cVar.f3044c;
        float f13 = cVar.f3043b;
        if (Float.isNaN(f10) || Float.isNaN(f13) || Float.isNaN(f12) || Float.isNaN(f11)) {
            l.c("Invalid rectangle, make sure no value is NaN");
        }
        if (iVar.f3538b == null) {
            iVar.f3538b = new RectF();
        }
        RectF rectF = iVar.f3538b;
        s8.j.c(rectF);
        rectF.set(f10, f13, f12, f11);
        Path path = iVar.f3537a;
        RectF rectF2 = iVar.f3538b;
        s8.j.c(rectF2);
        path.addRect(rectF2, l.b(h0Var));
    }

    public static void c(i iVar, e3.d dVar) {
        h0 h0Var = h0.P;
        if (iVar.f3538b == null) {
            iVar.f3538b = new RectF();
        }
        RectF rectF = iVar.f3538b;
        s8.j.c(rectF);
        float f10 = dVar.f3046a;
        long j7 = dVar.f3052h;
        long j9 = dVar.f3051g;
        long j10 = dVar.f3050f;
        long j11 = dVar.e;
        rectF.set(f10, dVar.f3047b, dVar.f3048c, dVar.f3049d);
        if (iVar.f3539c == null) {
            iVar.f3539c = new float[8];
        }
        float[] fArr = iVar.f3539c;
        s8.j.c(fArr);
        fArr[0] = Float.intBitsToFloat((int) (j11 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j11 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j10 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j10 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j9 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j9 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j7 >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j7 & 4294967295L));
        Path path = iVar.f3537a;
        RectF rectF2 = iVar.f3538b;
        s8.j.c(rectF2);
        float[] fArr2 = iVar.f3539c;
        s8.j.c(fArr2);
        path.addRoundRect(rectF2, fArr2, l.b(h0Var));
    }

    public final void d() {
        this.f3537a.close();
    }

    public final e3.c e() {
        if (this.f3538b == null) {
            this.f3538b = new RectF();
        }
        RectF rectF = this.f3538b;
        s8.j.c(rectF);
        this.f3537a.computeBounds(rectF, true);
        return new e3.c(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void f(float f10, float f11) {
        this.f3537a.lineTo(f10, f11);
    }

    public final void g(float f10, float f11) {
        this.f3537a.moveTo(f10, f11);
    }

    public final boolean h(i iVar, i iVar2, int i10) {
        Path.Op op;
        if (i10 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i10 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i10 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else if (i10 == 2) {
            op = Path.Op.UNION;
        } else {
            op = Path.Op.XOR;
        }
        if (iVar instanceof i) {
            Path path = iVar.f3537a;
            if (iVar2 instanceof i) {
                return this.f3537a.op(path, iVar2.f3537a, op);
            }
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void i() {
        this.f3537a.reset();
    }

    public final void j(int i10) {
        Path.FillType fillType;
        if (i10 == 1) {
            fillType = Path.FillType.EVEN_ODD;
        } else {
            fillType = Path.FillType.WINDING;
        }
        this.f3537a.setFillType(fillType);
    }

    public final void k(long j7) {
        Matrix matrix = this.f3540d;
        if (matrix == null) {
            this.f3540d = new Matrix();
        } else {
            s8.j.c(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.f3540d;
        s8.j.c(matrix2);
        matrix2.setTranslate(Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)));
        Matrix matrix3 = this.f3540d;
        s8.j.c(matrix3);
        this.f3537a.transform(matrix3);
    }
}
