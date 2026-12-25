package u9;

import java.io.Closeable;
import s.b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements Closeable {
    public final b1 P;
    public final r Q;
    public final String R;
    public final int S;
    public final j T;
    public final k U;
    public final u V;
    public final t W;
    public final t X;
    public final t Y;
    public final long Z;

    /* renamed from: a0, reason: collision with root package name */
    public final long f8956a0;

    /* renamed from: b0, reason: collision with root package name */
    public final g2.g f8957b0;

    public t(b1 b1Var, r rVar, String str, int i10, j jVar, k kVar, u uVar, t tVar, t tVar2, t tVar3, long j7, long j9, g2.g gVar) {
        s8.j.f("request", b1Var);
        s8.j.f("protocol", rVar);
        s8.j.f("message", str);
        this.P = b1Var;
        this.Q = rVar;
        this.R = str;
        this.S = i10;
        this.T = jVar;
        this.U = kVar;
        this.V = uVar;
        this.W = tVar;
        this.X = tVar2;
        this.Y = tVar3;
        this.Z = j7;
        this.f8956a0 = j9;
        this.f8957b0 = gVar;
    }

    public static String c(String str, t tVar) {
        tVar.getClass();
        String a10 = tVar.U.a(str);
        if (a10 == null) {
            return null;
        }
        return a10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        u uVar = this.V;
        if (uVar != null) {
            uVar.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, u9.s] */
    public final s e() {
        ?? obj = new Object();
        obj.f8944a = this.P;
        obj.f8945b = this.Q;
        obj.f8946c = this.S;
        obj.f8947d = this.R;
        obj.e = this.T;
        obj.f8948f = this.U.c();
        obj.f8949g = this.V;
        obj.f8950h = this.W;
        obj.f8951i = this.X;
        obj.f8952j = this.Y;
        obj.f8953k = this.Z;
        obj.f8954l = this.f8956a0;
        obj.f8955m = this.f8957b0;
        return obj;
    }

    public final String toString() {
        return "Response{protocol=" + this.Q + ", code=" + this.S + ", message=" + this.R + ", url=" + ((m) this.P.f8083b) + '}';
    }
}
