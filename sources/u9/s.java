package u9;

import com.oxprobabillity.hardtack.i1;
import s.b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public b1 f8944a;

    /* renamed from: b, reason: collision with root package name */
    public r f8945b;

    /* renamed from: d, reason: collision with root package name */
    public String f8947d;
    public j e;

    /* renamed from: g, reason: collision with root package name */
    public u f8949g;

    /* renamed from: h, reason: collision with root package name */
    public t f8950h;

    /* renamed from: i, reason: collision with root package name */
    public t f8951i;

    /* renamed from: j, reason: collision with root package name */
    public t f8952j;

    /* renamed from: k, reason: collision with root package name */
    public long f8953k;

    /* renamed from: l, reason: collision with root package name */
    public long f8954l;

    /* renamed from: m, reason: collision with root package name */
    public g2.g f8955m;

    /* renamed from: c, reason: collision with root package name */
    public int f8946c = -1;

    /* renamed from: f, reason: collision with root package name */
    public i1 f8948f = new i1(4);

    public static void b(String str, t tVar) {
        if (tVar != null) {
            if (tVar.V == null) {
                if (tVar.W == null) {
                    if (tVar.X == null) {
                        if (tVar.Y != null) {
                            throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
                        }
                        return;
                    }
                    throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
                }
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            throw new IllegalArgumentException(str.concat(".body != null").toString());
        }
    }

    public final t a() {
        int i10 = this.f8946c;
        if (i10 >= 0) {
            b1 b1Var = this.f8944a;
            if (b1Var != null) {
                r rVar = this.f8945b;
                if (rVar != null) {
                    String str = this.f8947d;
                    if (str != null) {
                        return new t(b1Var, rVar, str, i10, this.e, this.f8948f.d(), this.f8949g, this.f8950h, this.f8951i, this.f8952j, this.f8953k, this.f8954l, this.f8955m);
                    }
                    throw new IllegalStateException("message == null");
                }
                throw new IllegalStateException("protocol == null");
            }
            throw new IllegalStateException("request == null");
        }
        throw new IllegalStateException(("code < 0: " + this.f8946c).toString());
    }
}
