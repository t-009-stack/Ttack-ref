package com.oxprobabillity.hardtack;

import java.io.File;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class sf extends j8.i implements r8.e {
    public final /* synthetic */ ab T;
    public final /* synthetic */ File U;
    public final /* synthetic */ d9.b1 V;
    public final /* synthetic */ s8.t W;
    public final /* synthetic */ s8.t X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf(ab abVar, File file, d9.b1 b1Var, s8.t tVar, s8.t tVar2, String str, h8.c cVar) {
        super(2, cVar);
        this.T = abVar;
        this.U = file;
        this.V = b1Var;
        this.W = tVar;
        this.X = tVar2;
        this.Y = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        sf sfVar = (sf) m((h8.c) obj2, (d9.x) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        sfVar.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new sf(this.T, this.U, this.V, this.W, this.X, this.Y, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        x5.B(this.T.a(), this.U, new rf(this.V, this.W, this.X, this.Y, 0));
        return c8.a0.f1343a;
    }
}
