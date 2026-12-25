package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class lc extends j8.i implements r8.e {
    public int T;
    public final /* synthetic */ sh U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ k2.z0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(sh shVar, int i10, int i11, int i12, k2.z0 z0Var, h8.c cVar) {
        super(2, cVar);
        this.U = shVar;
        this.V = i10;
        this.W = i11;
        this.X = i12;
        this.Y = z0Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((lc) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new lc(this.U, this.V, this.W, this.X, this.Y, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        int i10 = this.T;
        if (i10 != 0) {
            if (i10 == 1) {
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            int i11 = this.W * this.X;
            this.T = 1;
            k9.e eVar = d9.j0.f2961a;
            obj = d9.z.z(k9.d.R, new rh(this.U, this.V, i11, null), this);
            if (obj == aVar) {
                return aVar;
            }
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.Y.setValue(bitmap);
        }
        return c8.a0.f1343a;
    }
}
