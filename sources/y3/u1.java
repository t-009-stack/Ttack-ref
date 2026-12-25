package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u1 extends androidx.lifecycle.s0 {

    /* renamed from: b, reason: collision with root package name */
    public final y0.w f9843b;

    public u1() {
        y0.w wVar = y0.l.f9588a;
        this.f9843b = new y0.w();
    }

    @Override // androidx.lifecycle.s0
    public final void b() {
        y0.w wVar = this.f9843b;
        int[] iArr = wVar.f9585b;
        Object[] objArr = wVar.f9586c;
        long[] jArr = wVar.f9584a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            int i13 = (i10 << 3) + i12;
                            int i14 = iArr[i13];
                            y0.d0 d0Var = (y0.d0) objArr[i13];
                            Object[] objArr2 = d0Var.f9559a;
                            int i15 = d0Var.f9560b;
                            for (int i16 = 0; i16 < i15; i16++) {
                                t1 t1Var = (t1) objArr2[i16];
                                k2.g gVar = t1Var.f9841d;
                                if (gVar != null) {
                                    gVar.cancel();
                                }
                                t1Var.f9841d = null;
                                t2.c cVar = (t2.c) t1Var.f9838a.Q;
                                cVar.Q = true;
                                cVar.P = false;
                                cVar.a();
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }
}
