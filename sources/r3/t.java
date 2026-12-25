package r3;

import android.view.MotionEvent;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final a f7929a = new a(1000);

    /* renamed from: b, reason: collision with root package name */
    public static final a f7930b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f7931c;

    /* renamed from: d, reason: collision with root package name */
    public static final StackTraceElement[] f7932d;

    static {
        new a(1007);
        f7930b = new a(1008);
        f7931c = new a(1002);
        f7932d = new StackTraceElement[0];
    }

    public static final boolean a(u uVar) {
        if (!uVar.b() && !uVar.f7939h && uVar.f7936d) {
            return true;
        }
        return false;
    }

    public static final boolean b(u uVar) {
        if (!uVar.f7939h && uVar.f7936d) {
            return true;
        }
        return false;
    }

    public static final boolean c(u uVar) {
        if (!uVar.b() && uVar.f7939h && !uVar.f7936d) {
            return true;
        }
        return false;
    }

    public static final boolean d(u uVar) {
        if (uVar.f7939h && !uVar.f7936d) {
            return true;
        }
        return false;
    }

    public static final boolean e(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final boolean f(u uVar, long j7, long j9) {
        int i10;
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (uVar.f7940i == 1) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        long j10 = uVar.f7935c;
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        float f10 = i10;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j9 >> 32)) * f10;
        float f11 = ((int) (j7 >> 32)) + intBitsToFloat3;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j9 & 4294967295L)) * f10;
        float f12 = ((int) (j7 & 4294967295L)) + intBitsToFloat4;
        if (intBitsToFloat < (-intBitsToFloat3)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (intBitsToFloat > f11) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z13 = z10 | z3;
        if (intBitsToFloat2 < (-intBitsToFloat4)) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z14 = z13 | z11;
        if (intBitsToFloat2 > f12) {
            z12 = true;
        }
        return z14 | z12;
    }

    public static y2.r g(y2.r rVar, a aVar) {
        return rVar.e(new o(aVar));
    }

    public static final long h(u uVar, boolean z3) {
        long e = e3.b.e(uVar.f7935c, uVar.f7938g);
        if (!z3 && uVar.b()) {
            return 0L;
        }
        return e;
    }

    public static final void i(l lVar, long j7, r8.c cVar, boolean z3) {
        MotionEvent a10 = lVar.a();
        if (a10 != null) {
            int action = a10.getAction();
            if (z3) {
                a10.setAction(3);
            }
            int i10 = (int) (j7 >> 32);
            int i11 = (int) (j7 & 4294967295L);
            a10.offsetLocation(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
            cVar.g(a10);
            a10.offsetLocation(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
            a10.setAction(action);
            return;
        }
        throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
    }

    public static String j(long j7) {
        return "PointerId(value=" + j7 + ')';
    }
}
