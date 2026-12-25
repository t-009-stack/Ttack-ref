package y0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends j8.h implements r8.e {
    public q2.c R;
    public g0 S;
    public long[] T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ g0 X;
    public final /* synthetic */ q2.c Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0 g0Var, q2.c cVar, h8.c cVar2) {
        super(2, cVar2);
        this.X = g0Var;
        this.Y = cVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((f0) m((h8.c) obj2, (z8.i) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        f0 f0Var = new f0(this.X, this.Y, cVar);
        f0Var.W = obj;
        return f0Var;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        z8.i iVar;
        g0 g0Var;
        long[] jArr;
        int i10;
        q2.c cVar;
        i8.a aVar = i8.a.P;
        int i11 = this.V;
        if (i11 != 0) {
            if (i11 == 1) {
                i10 = this.U;
                jArr = this.T;
                g0Var = this.S;
                cVar = this.R;
                iVar = (z8.i) this.W;
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            iVar = (z8.i) this.W;
            g0Var = this.X;
            e0 e0Var = g0Var.Q;
            jArr = e0Var.f9564c;
            i10 = e0Var.e;
            cVar = this.Y;
        }
        if (i10 != Integer.MAX_VALUE) {
            int i12 = (int) ((jArr[i10] >> 31) & 2147483647L);
            cVar.Q = i10;
            Object obj2 = g0Var.Q.f9563b[i10];
            this.W = iVar;
            this.R = cVar;
            this.S = g0Var;
            this.T = jArr;
            this.U = i12;
            this.V = 1;
            iVar.b(this, obj2);
            return aVar;
        }
        return c8.a0.f1343a;
    }
}
