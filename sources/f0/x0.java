package f0;

import android.util.Size;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class x0 implements z4.j, i0.a, z.m1 {
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ x0(Object obj, Object obj2, Object obj3) {
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }

    @Override // z.m1
    public void a(z.j jVar) {
        boolean z3;
        u0.k kVar;
        s.r0 r0Var = (s.r0) this.P;
        c0 c0Var = (c0) this.Q;
        z.n1 n1Var = (z.n1) this.R;
        u0.j jVar2 = (u0.j) r0Var.Q;
        f2.c.q("PreviewView", "Preview transformation info updated. " + jVar);
        if (c0Var.o().f() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.d dVar = jVar2.S;
        Size size = n1Var.f10502b;
        dVar.getClass();
        f2.c.q("PreviewTransform", "Transformation info set: " + jVar + " " + size + " " + z3);
        dVar.f8637b = jVar.f10491a;
        dVar.f8638c = jVar.f10492b;
        int i10 = jVar.f10493c;
        dVar.e = i10;
        dVar.f8636a = size;
        dVar.f8640f = z3;
        dVar.f8641g = jVar.f10494d;
        dVar.f8639d = jVar.e;
        if (i10 != -1 && ((kVar = jVar2.Q) == null || !(kVar instanceof u0.r))) {
            jVar2.T = false;
        } else {
            jVar2.T = true;
        }
        jVar2.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0149 A[Catch: all -> 0x0041, TryCatch #2 {all -> 0x0041, blocks: (B:4:0x0019, B:12:0x002b, B:13:0x003f, B:16:0x0045, B:17:0x004c, B:19:0x0052, B:21:0x0068, B:22:0x00ca, B:24:0x00d0, B:26:0x00e4, B:28:0x00f4, B:30:0x00f8, B:31:0x0104, B:33:0x0121, B:35:0x0133, B:37:0x013b, B:39:0x0149, B:41:0x015b), top: B:3:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0173  */
    @Override // i0.a
    /* renamed from: apply */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q6.a mo0apply(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.x0.mo0apply(java.lang.Object):q6.a");
    }

    @Override // z4.j
    public Object b(z4.i iVar) {
        z4.l lVar = (z4.l) this.P;
        h0.k kVar = (h0.k) this.Q;
        Collection collection = (Collection) this.R;
        a3.a aVar = new a3.a(12, lVar);
        z4.m mVar = iVar.f10612c;
        if (mVar != null) {
            mVar.a(aVar, kVar);
        }
        lVar.a(new i0.h(0, lVar, new y0(iVar, 0)), kVar);
        return "surfaceList[" + collection + "]";
    }

    public void c() {
        s.r0 r0Var = (s.r0) this.P;
        u0.c cVar = (u0.c) this.Q;
        c0 c0Var = (c0) this.R;
        AtomicReference atomicReference = ((u0.j) r0Var.Q).V;
        while (true) {
            if (atomicReference.compareAndSet(cVar, null)) {
                cVar.b(u0.i.P);
                break;
            } else if (atomicReference.get() != cVar) {
                break;
            }
        }
        i0.d dVar = cVar.e;
        if (dVar != null) {
            dVar.cancel(false);
            cVar.e = null;
        }
        c0Var.c().a(cVar);
    }
}
