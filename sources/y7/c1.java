package y7;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c1 implements u9.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d9.k f9971a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d2.s1 f9972b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f9973c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9974d;
    public final /* synthetic */ String e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f9975f;

    public c1(d9.k kVar, d2.s1 s1Var, long j7, long j9, String str, AtomicLong atomicLong) {
        this.f9971a = kVar;
        this.f9972b = s1Var;
        this.f9973c = j7;
        this.f9974d = j9;
        this.e = str;
        this.f9975f = atomicLong;
    }

    @Override // u9.d
    public final void a(y9.i iVar, IOException iOException) {
        this.f9971a.q(za.b.d(iOException));
    }

    @Override // u9.d
    public final void b(y9.i iVar, u9.t tVar) {
        d9.k kVar = this.f9971a;
        try {
            try {
                c8.j l10 = d2.s1.l(this.f9972b, tVar, (int) (this.f9973c - this.f9974d), this.e, this.f9975f);
                tVar.close();
                kVar.q(l10);
            } finally {
            }
        } catch (Exception e) {
            kVar.q(za.b.d(e));
        }
    }
}
