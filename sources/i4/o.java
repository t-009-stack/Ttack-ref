package i4;

import android.graphics.Path;
import java.util.ArrayList;
import y7.g2;
import y7.o2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class o implements r8.c {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ o(int i10, int i11, y7.u uVar) {
        this.Q = i10;
        this.R = i11;
        this.S = uVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.P;
        Object obj2 = this.S;
        int i11 = this.R;
        int i12 = this.Q;
        switch (i10) {
            case 0:
                f3.i iVar = (f3.i) obj2;
                r rVar = (r) obj;
                a aVar = rVar.f4791a;
                int d10 = rVar.d(i12);
                int d11 = rVar.d(i11);
                CharSequence charSequence = aVar.e;
                if (d10 < 0 || d10 > d11 || d11 > charSequence.length()) {
                    o4.a.a("start(" + d10 + ") or end(" + d11 + ") is out of range [0.." + charSequence.length() + "], or start > end!");
                }
                Path path = new Path();
                j4.j jVar = aVar.f4686d;
                jVar.f5473f.getSelectionPath(d10, d11, path);
                int i13 = jVar.f5475h;
                if (i13 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i13);
                }
                f3.i iVar2 = new f3.i(path);
                float f10 = rVar.f4795f;
                iVar2.k((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L));
                f3.i.a(iVar, iVar2);
                return c8.a0.f1343a;
            default:
                y7.u uVar = (y7.u) obj2;
                g2 g2Var = (g2) obj;
                s8.j.f("db", g2Var);
                o2 g5 = g2Var.g("SELECT 1 FROM tiles WHERE zoom_level=14 AND tile_column=? AND tile_row=?");
                boolean z3 = true;
                g5.b(1, i12);
                g5.b(2, 16383 - i11);
                try {
                    if (!g5.i()) {
                        x8.d dVar = y7.i.Y;
                        ArrayList d12 = y7.y.d(g2Var);
                        if (!d12.isEmpty()) {
                            int size = d12.size();
                            int i14 = 0;
                            while (i14 < size) {
                                Object obj3 = d12.get(i14);
                                i14++;
                                y7.g gVar = (y7.g) obj3;
                                if (!gVar.f10016h || gVar.f10013d < 14 || !gVar.f10012c.a(uVar)) {
                                }
                            }
                        }
                        z3 = false;
                    }
                    return Boolean.valueOf(z3);
                } finally {
                    g5.g();
                }
        }
    }

    public /* synthetic */ o(f3.i iVar, int i10, int i11) {
        this.S = iVar;
        this.Q = i10;
        this.R = i11;
    }
}
