package y9;

import java.io.IOException;
import u9.n;
import u9.q;
import u9.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final a f10320a = new Object();

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, g2.g] */
    @Override // u9.n
    public final t a(z9.f fVar) {
        i iVar = fVar.f10719a;
        synchronized (iVar) {
            try {
                if (iVar.f10335a0) {
                    if (!iVar.Z) {
                        if (iVar.Y) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } else {
                        throw new IllegalStateException("Check failed.");
                    }
                } else {
                    throw new IllegalStateException("released");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e eVar = iVar.V;
        s8.j.c(eVar);
        q qVar = iVar.P;
        try {
            z9.d j7 = eVar.a(fVar.f10723f, fVar.f10724g, fVar.f10725h, qVar.U, !s8.j.b((String) fVar.e.f8084c, "GET")).j(qVar, fVar);
            s8.j.f("finder", eVar);
            ?? obj = new Object();
            obj.f3802b = iVar;
            obj.f3803c = eVar;
            obj.f3804d = j7;
            obj.e = j7.h();
            iVar.X = obj;
            iVar.f10337c0 = obj;
            synchronized (iVar) {
                iVar.Y = true;
                iVar.Z = true;
            }
            if (!iVar.f10336b0) {
                return z9.f.a(fVar, 0, obj, null, 61).b(fVar.e);
            }
            throw new IOException("Canceled");
        } catch (IOException e) {
            eVar.c(e);
            throw new l(e);
        } catch (l e10) {
            eVar.c(e10.Q);
            throw e10;
        }
    }
}
