package h9;

import a8.e1;
import android.view.View;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import d2.v1;
import d3.z;
import d9.x;
import g9.b0;
import h2.j8;
import k2.x1;
import org.maplibre.android.log.Logger;
import r3.y;
import y3.m0;
import y3.p1;
import y4.w;
import y7.a3;
import y7.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i10, h8.c cVar, r8.c cVar2) {
        super(2, cVar);
        this.T = 12;
        this.U = i10;
        this.W = cVar2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((e) m((h8.c) obj2, (g9.g) obj)).o(a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((e) m((h8.c) obj2, obj)).o(a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
            case Logger.DEBUG /* 3 */:
                return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
            case Logger.INFO /* 4 */:
                return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
            case 5:
                return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
            case 6:
                return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
            case 7:
                return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
            case 8:
                ((e) m((h8.c) obj2, (p1) obj)).o(a0.f1343a);
                return i8.a.P;
            case j1.d.f4947d /* 9 */:
                return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
            case j1.d.f4948f /* 10 */:
                ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
                return i8.a.P;
            case 11:
                return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
            case 12:
                e eVar = (e) m((h8.c) obj2, (x) obj);
                a0 a0Var = a0.f1343a;
                eVar.o(a0Var);
                return a0Var;
            default:
                return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                e eVar = new e((g9.c) this.W, cVar, 0);
                eVar.V = obj;
                return eVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                e eVar2 = new e((g9.g) this.W, cVar, 1);
                eVar2.V = obj;
                return eVar2;
            case Logger.VERBOSE /* 2 */:
                return new e((z) this.V, (j8) this.W, cVar, 2);
            case Logger.DEBUG /* 3 */:
                return new e((m4.g) this.V, (m4.n) this.W, cVar, 3);
            case Logger.INFO /* 4 */:
                return new e((y) this.V, (o1.b) this.W, cVar, 4);
            case 5:
                return new e((p1.g) this.V, (e1) this.W, cVar, 5);
            case 6:
                return new e((y) this.V, (v1) this.W, cVar, 6);
            case 7:
                return new e((x4.o) this.V, (e3.c) this.W, cVar, 7);
            case 8:
                e eVar3 = new e((m0) this.W, cVar, 8);
                eVar3.V = obj;
                return eVar3;
            case j1.d.f4947d /* 9 */:
                return new e((x1) this.V, (View) this.W, cVar, 9);
            case j1.d.f4948f /* 10 */:
                return new e((b0) this.V, (y3.v1) this.W, cVar, 10);
            case 11:
                e eVar4 = new e((w) this.W, cVar, 11);
                eVar4.V = obj;
                return eVar4;
            case 12:
                e eVar5 = new e(this.U, cVar, (r8.c) this.W);
                eVar5.V = obj;
                return eVar5;
            default:
                return new e((a3) this.V, (u2) this.W, cVar, 13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x00e1 -> B:50:0x00e4). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h9.e.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, Object obj2, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = obj;
        this.W = obj2;
    }
}
