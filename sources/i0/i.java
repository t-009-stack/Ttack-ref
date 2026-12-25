package i0;

import androidx.lifecycle.x;
import f0.y0;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i {
    public static Object a(Future future) {
        f2.c.m("Future was expected to be done, " + future, future.isDone());
        return b(future);
    }

    public static Object b(Future future) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static k c(Object obj) {
        if (obj == null) {
            return k.R;
        }
        return new k(0, obj);
    }

    public static q6.a d(q6.a aVar) {
        aVar.getClass();
        if (aVar.isDone()) {
            return aVar;
        }
        return f2.a.o(new e(aVar, 0));
    }

    public static void e(q6.a aVar, z4.i iVar) {
        f(true, aVar, iVar, f2.g.w());
    }

    public static void f(boolean z3, q6.a aVar, z4.i iVar, h0.a aVar2) {
        aVar.getClass();
        iVar.getClass();
        aVar2.getClass();
        aVar.a(new h(0, aVar, new y0(iVar, 1)), aVar2);
        if (z3) {
            x xVar = new x(4, aVar);
            h0.a w10 = f2.g.w();
            z4.m mVar = iVar.f10612c;
            if (mVar != null) {
                mVar.a(xVar, w10);
            }
        }
    }

    public static b g(q6.a aVar, a aVar2, Executor executor) {
        b bVar = new b(aVar2, aVar);
        aVar.a(bVar, executor);
        return bVar;
    }
}
