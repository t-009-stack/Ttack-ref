package a1;

import android.content.Context;
import android.view.Choreographer;
import android.view.MotionEvent;
import b1.e2;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;
import x3.c2;
import y3.w2;
import y3.x2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        super(1);
        this.Q = i10;
        this.R = obj;
        this.S = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.c
    public final Object g(Object obj) {
        r3.z zVar;
        b2.a0 a0Var;
        switch (this.Q) {
            case 0:
                ((v3.b1) obj).g((v3.c1) this.R, 0, 0, ((o0) this.S).f66c.h());
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                v3.b1.q((v3.b1) obj, (v3.c1) this.R, ((f3.o) this.S).f3563d0);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                v3.b1.q((v3.b1) obj, (v3.c1) this.R, ((f3.p0) this.S).f3576p0);
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                MotionEvent motionEvent = (MotionEvent) obj;
                r3.a0 a0Var2 = (r3.a0) this.S;
                if (motionEvent.getActionMasked() == 0) {
                    e2 e2Var = (e2) this.R;
                    if (((Boolean) ((r3.b0) a0Var2.g()).g(motionEvent)).booleanValue()) {
                        zVar = r3.z.Q;
                    } else {
                        zVar = r3.z.R;
                    }
                    e2Var.Q = zVar;
                } else {
                    ((r3.b0) a0Var2.g()).g(motionEvent);
                }
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                ((x3.f0) this.R).f0(((y2.r) obj).e((y2.r) this.S));
                return c8.a0.f1343a;
            case 5:
                ((v3.b1) obj).g((v3.c1) this.R, 0, 0, ((y2.v) this.S).f9670d0);
                return c8.a0.f1343a;
            case 6:
                Context context = (Context) this.R;
                Context applicationContext = context.getApplicationContext();
                y3.i0 i0Var = (y3.i0) this.S;
                applicationContext.registerComponentCallbacks(i0Var);
                return new b1.l0(10, context, i0Var);
            case 7:
                Context context2 = (Context) this.R;
                Context applicationContext2 = context2.getApplicationContext();
                y3.j0 j0Var = (y3.j0) this.S;
                applicationContext2.registerComponentCallbacks(j0Var);
                return new b1.l0(11, context2, j0Var);
            case 8:
                return new y3.p1((b2.z) this.R, new c0(14, (y3.m0) this.S));
            case j1.d.f4947d /* 9 */:
                y3.p1 p1Var = (y3.p1) this.R;
                synchronized (p1Var.f9776c) {
                    try {
                        p1Var.e = true;
                        m2.e eVar = p1Var.f9777d;
                        Object[] objArr = eVar.P;
                        int i10 = eVar.R;
                        for (int i11 = 0; i11 < i10; i11++) {
                            n4.m mVar = (n4.m) ((c2) objArr[i11]).get();
                            if (mVar != null && (a0Var = mVar.f6855b) != null) {
                                mVar.a(a0Var);
                                mVar.f6855b = null;
                            }
                        }
                        p1Var.f9777d.g();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                n4.w wVar = ((y3.m0) this.S).Q;
                wVar.f6875b.set(null);
                wVar.f6874a.h();
                return c8.a0.f1343a;
            case j1.d.f4948f /* 10 */:
                y3.p0 p0Var = (y3.p0) this.R;
                y3.q0 q0Var = (y3.q0) this.S;
                synchronized (p0Var.T) {
                    p0Var.V.remove(q0Var);
                }
                return c8.a0.f1343a;
            case 11:
                ((Choreographer) ((k2.e) this.R).Q).removeFrameCallback((y3.q0) this.S);
                return c8.a0.f1343a;
            case 12:
                y3.l lVar = (y3.l) obj;
                r8.e eVar2 = (r8.e) this.S;
                x2 x2Var = (x2) this.R;
                if (!x2Var.R) {
                    androidx.lifecycle.v g5 = lVar.f9752a.g();
                    x2Var.T = eVar2;
                    if (x2Var.S == null) {
                        x2Var.S = g5;
                        g5.a(x2Var);
                    } else if (g5.f495c.compareTo(androidx.lifecycle.o.R) >= 0) {
                        x2Var.Q.B(new s2.d(new w2(x2Var, eVar2, 1), true, 1330788943));
                    }
                }
                return c8.a0.f1343a;
            default:
                y4.w wVar2 = (y4.w) this.R;
                wVar2.setPositionProvider((y4.y) this.S);
                wVar2.o();
                return new Object();
        }
    }
}
