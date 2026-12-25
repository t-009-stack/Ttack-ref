package d2;

import f1.e3;
import f1.o2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r1 extends j8.i implements r8.e {
    public final /* synthetic */ int T = 0;
    public int U;
    public final /* synthetic */ long V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ Object f2731a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s sVar, String str, long j7, i4.o0 o0Var, v1 v1Var, n4.p pVar, h8.c cVar) {
        super(2, cVar);
        this.W = sVar;
        this.X = str;
        this.V = j7;
        this.Y = o0Var;
        this.Z = v1Var;
        this.f2731a0 = pVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((r1) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                return ((r1) m((h8.c) obj2, (o2) obj)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new r1((s) this.W, (String) this.X, this.V, (i4.o0) this.Y, (v1) this.Z, (n4.p) this.f2731a0, cVar);
            default:
                r1 r1Var = new r1((e3) this.X, (f1.i) this.Y, (f1.d) this.Z, this.V, (d9.b1) this.f2731a0, cVar);
                r1Var.W = obj;
                return r1Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
    
        if (r11 != r8) goto L30;
     */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.r1.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(e3 e3Var, f1.i iVar, f1.d dVar, long j7, d9.b1 b1Var, h8.c cVar) {
        super(2, cVar);
        this.X = e3Var;
        this.Y = iVar;
        this.Z = dVar;
        this.V = j7;
        this.f2731a0 = b1Var;
    }
}
