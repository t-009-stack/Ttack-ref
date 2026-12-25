package com.oxprobabillity.hardtack;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y3 extends j8.i implements r8.e {
    public final /* synthetic */ int T = 1;
    public /* synthetic */ Object U;
    public final /* synthetic */ b8.y0 V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(b8.y0 y0Var, String str, h8.c cVar) {
        super(2, cVar);
        this.V = y0Var;
        this.W = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((y3) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((y3) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                y3 y3Var = new y3(this.W, this.V, cVar);
                y3Var.U = obj;
                return y3Var;
            default:
                y3 y3Var2 = new y3(this.V, this.W, cVar);
                y3Var2.U = obj;
                return y3Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [c8.l] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.File] */
    @Override // j8.a
    public final Object o(Object obj) {
        c8.l lVar;
        ?? file;
        Closeable closeable;
        ?? d10;
        int i10 = this.T;
        String str = this.W;
        b8.y0 y0Var = this.V;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                try {
                    file = new File(h7.g().getCacheDir(), "manual-" + str.hashCode() + ".pdf");
                    kp g5 = lp.g(y0Var, str, null);
                    s8.j.c(g5);
                    closeable = (Closeable) ((r8.a) g5.e).a();
                } catch (Throwable th) {
                    lVar = za.b.d(th);
                }
                try {
                    InputStream inputStream = (InputStream) closeable;
                    FileOutputStream fileOutputStream = new FileOutputStream((File) file);
                    try {
                        f2.c.p(inputStream, fileOutputStream, 262144);
                        fileOutputStream.close();
                        f2.d.j(closeable, null);
                        lVar = file;
                        if (lVar instanceof c8.l) {
                            return null;
                        }
                        return lVar;
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        f2.d.j(closeable, th2);
                        throw th3;
                    }
                }
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                try {
                    y0Var.getClass();
                    s8.j.f("text", str);
                    ArrayList v0 = d8.o.v0(y0Var.T.g(12, str), y0Var.y(40, str));
                    HashSet hashSet = new HashSet();
                    d10 = new ArrayList();
                    int size = v0.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = v0.get(i11);
                        i11++;
                        if (hashSet.add(((b8.b1) obj2).f870a)) {
                            d10.add(obj2);
                        }
                    }
                } catch (Throwable th4) {
                    d10 = za.b.d(th4);
                }
                if (d10 instanceof c8.l) {
                    return d8.v.P;
                }
                return d10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(String str, b8.y0 y0Var, h8.c cVar) {
        super(2, cVar);
        this.W = str;
        this.V = y0Var;
    }
}
