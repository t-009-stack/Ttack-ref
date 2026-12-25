package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n2 extends j8.i implements r8.e {
    public q2 T;
    public s8.t U;
    public long V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ q2 Y;
    public final /* synthetic */ s8.t Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ long f3415a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(q2 q2Var, s8.t tVar, long j7, h8.c cVar) {
        super(2, cVar);
        this.Y = q2Var;
        this.Z = tVar;
        this.f3415a0 = j7;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((n2) m((h8.c) obj2, (o2) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        n2 n2Var = new n2(this.Y, this.Z, this.f3415a0, cVar);
        n2Var.X = obj;
        return n2Var;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        q2 q2Var;
        s8.t tVar;
        float c10;
        q2 q2Var2;
        long j7;
        long a10;
        i8.a aVar = i8.a.P;
        int i10 = this.W;
        if (i10 != 0) {
            if (i10 == 1) {
                j7 = this.V;
                tVar = this.U;
                q2Var = this.T;
                q2Var2 = (q2) this.X;
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            o2 o2Var = (o2) this.X;
            q2Var = this.Y;
            m2 m2Var = new m2(q2Var, o2Var);
            t0 t0Var = q2Var.f3436c;
            tVar = this.Z;
            long j9 = tVar.P;
            n1 n1Var = q2Var.f3437d;
            n1 n1Var2 = n1.Q;
            long j10 = this.f3415a0;
            if (n1Var == n1Var2) {
                c10 = u4.q.b(j10);
            } else {
                c10 = u4.q.c(j10);
            }
            float d10 = q2Var.d(c10);
            this.X = q2Var;
            this.T = q2Var;
            this.U = tVar;
            this.V = j9;
            this.W = 1;
            obj = t0Var.a(m2Var, d10, this);
            if (obj == aVar) {
                return aVar;
            }
            q2Var2 = q2Var;
            j7 = j9;
        }
        float d11 = q2Var2.d(((Number) obj).floatValue());
        if (q2Var.f3437d == n1.Q) {
            a10 = u4.q.a(j7, d11, 0.0f, 2);
        } else {
            a10 = u4.q.a(j7, 0.0f, d11, 1);
        }
        tVar.P = a10;
        return c8.a0.f1343a;
    }
}
