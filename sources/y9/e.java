package y9;

import a8.o0;
import ba.c0;
import f1.c1;
import java.io.IOException;
import m.n;
import u9.m;
import u9.v;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f10325a;

    /* renamed from: b, reason: collision with root package name */
    public final u9.a f10326b;

    /* renamed from: c, reason: collision with root package name */
    public final i f10327c;

    /* renamed from: d, reason: collision with root package name */
    public c1 f10328d;
    public n e;

    /* renamed from: f, reason: collision with root package name */
    public int f10329f;

    /* renamed from: g, reason: collision with root package name */
    public int f10330g;

    /* renamed from: h, reason: collision with root package name */
    public int f10331h;

    /* renamed from: i, reason: collision with root package name */
    public v f10332i;

    public e(o0 o0Var, u9.a aVar, i iVar) {
        s8.j.f("connectionPool", o0Var);
        this.f10325a = o0Var;
        this.f10326b = aVar;
        this.f10327c = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0371 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x031f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, m.n] */
    /* JADX WARN: Type inference failed for: r3v6, types: [f1.c1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.List, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final y9.k a(int r13, int r14, int r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 964
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y9.e.a(int, int, int, boolean, boolean):y9.k");
    }

    public final boolean b(m mVar) {
        s8.j.f("url", mVar);
        m mVar2 = this.f10326b.f8827h;
        if (mVar.e == mVar2.e && s8.j.b(mVar.f8900d, mVar2.f8900d)) {
            return true;
        }
        return false;
    }

    public final void c(IOException iOException) {
        s8.j.f("e", iOException);
        this.f10332i = null;
        if ((iOException instanceof c0) && ((c0) iOException).P == 8) {
            this.f10329f++;
        } else if (iOException instanceof ba.a) {
            this.f10330g++;
        } else {
            this.f10331h++;
        }
    }
}
