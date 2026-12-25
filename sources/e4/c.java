package e4;

import c8.a0;
import f4.k;
import f4.m;
import f4.v;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends j8.i implements r8.e {
    public boolean T;
    public int U;
    public /* synthetic */ float V;
    public final /* synthetic */ d W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, h8.c cVar) {
        super(2, cVar);
        this.W = dVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((c) m((h8.c) obj2, Float.valueOf(((Number) obj).floatValue()))).o(a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        c cVar2 = new c(this.W, cVar);
        cVar2.V = ((Number) obj).floatValue();
        return cVar2;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        boolean z3;
        float intBitsToFloat;
        i8.a aVar = i8.a.P;
        int i10 = this.U;
        if (i10 != 0) {
            if (i10 == 1) {
                z3 = this.T;
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            float f10 = this.V;
            d dVar = this.W;
            Object g5 = dVar.f3054a.f3667d.P.g(m.e);
            if (g5 == null) {
                g5 = null;
            }
            r8.e eVar = (r8.e) g5;
            if (eVar != null) {
                boolean z10 = ((k) dVar.f3054a.f3667d.c(v.f3697v)).f3624c;
                if (z10) {
                    f10 = -f10;
                }
                e3.b bVar = new e3.b((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L));
                this.T = z10;
                this.U = 1;
                obj = eVar.e(bVar, this);
                if (obj == aVar) {
                    return aVar;
                }
                z3 = z10;
            } else {
                throw e2.a.c("Required value was null.");
            }
        }
        long j7 = ((e3.b) obj).f3041a;
        if (z3) {
            intBitsToFloat = -Float.intBitsToFloat((int) (j7 & 4294967295L));
        } else {
            intBitsToFloat = Float.intBitsToFloat((int) (j7 & 4294967295L));
        }
        return new Float(intBitsToFloat);
    }
}
