package b3;

import a1.h;
import a1.p1;
import android.view.DragEvent;
import android.view.View;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;
import x3.l;
import x3.z1;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements View.OnDragListener, c {

    /* renamed from: a, reason: collision with root package name */
    public final f f790a;

    /* renamed from: b, reason: collision with root package name */
    public final y0.f f791b;

    /* renamed from: c, reason: collision with root package name */
    public final a f792c;

    /* JADX WARN: Type inference failed for: r0v0, types: [b3.f, y2.q] */
    public b() {
        ?? qVar = new q();
        qVar.f796f0 = 0L;
        this.f790a = qVar;
        this.f791b = new y0.f();
        this.f792c = new a(this);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, s8.q] */
    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        p1 p1Var = new p1(8, dragEvent);
        int action = dragEvent.getAction();
        y0.f fVar = this.f791b;
        f fVar2 = this.f790a;
        switch (action) {
            case BuildConfig.VERSION_CODE /* 1 */:
                ?? obj = new Object();
                e eVar = new e(p1Var, fVar2, obj);
                if (eVar.g(fVar2) == z1.P) {
                    l.B(fVar2, eVar);
                }
                boolean z3 = obj.P;
                fVar.getClass();
                y0.a aVar = new y0.a(fVar);
                while (aVar.hasNext()) {
                    ((f) aVar.next()).S0(p1Var);
                }
                return z3;
            case Logger.VERBOSE /* 2 */:
                fVar2.R0(p1Var);
                return false;
            case Logger.DEBUG /* 3 */:
                return fVar2.O0(p1Var);
            case Logger.INFO /* 4 */:
                h hVar = new h(4, p1Var);
                if (hVar.g(fVar2) == z1.P) {
                    l.B(fVar2, hVar);
                }
                fVar.clear();
                return false;
            case 5:
                fVar2.P0(p1Var);
                return false;
            case 6:
                fVar2.Q0(p1Var);
                return false;
            default:
                return false;
        }
    }
}
