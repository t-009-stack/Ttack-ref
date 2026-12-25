package r0;

import f0.d2;
import f0.g2;
import f0.l;
import f0.u2;
import java.util.Iterator;
import z.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c implements d2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f7842a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7843b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7844c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f7845d;
    public final /* synthetic */ l e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f7846f;

    public /* synthetic */ c(d dVar, String str, String str2, u2 u2Var, l lVar, l lVar2) {
        this.f7842a = dVar;
        this.f7843b = str;
        this.f7844c = str2;
        this.f7845d = u2Var;
        this.e = lVar;
        this.f7846f = lVar2;
    }

    @Override // f0.d2
    public final void a(g2 g2Var) {
        d dVar = this.f7842a;
        if (dVar.c() != null) {
            dVar.C();
            dVar.B(dVar.D(this.f7843b, this.f7844c, this.f7845d, this.e, this.f7846f));
            dVar.o();
            g gVar = dVar.f7848q;
            gVar.getClass();
            f2.a.e();
            Iterator it = gVar.P.iterator();
            while (it.hasNext()) {
                gVar.p((p1) it.next());
            }
        }
    }
}
