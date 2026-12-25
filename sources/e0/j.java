package e0;

import a7.q;
import a8.u0;
import android.util.Log;
import b1.e2;
import f0.g1;
import f0.q0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import z.y;
import z.z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j implements y {
    public e2 Q;
    public final ArrayList R;
    public final ArrayDeque P = new ArrayDeque();
    public boolean S = false;

    public j(t6.e eVar) {
        f2.a.e();
        this.R = new ArrayList();
    }

    public final void a() {
        f2.a.e();
        new q("Camera is closed.", (Throwable) null);
        ArrayDeque arrayDeque = this.P;
        Iterator it = arrayDeque.iterator();
        if (!it.hasNext()) {
            arrayDeque.clear();
            ArrayList arrayList = new ArrayList(this.R);
            if (arrayList.size() <= 0) {
                return;
            }
            a1.a.w(arrayList.get(0));
            throw null;
        }
        throw a1.a.k(it);
    }

    public final void b() {
        boolean z3;
        int x10;
        f2.a.e();
        Log.d("TakePictureManagerImpl", "Issue the next TakePictureRequest.");
        if (this.S) {
            Log.d("TakePictureManagerImpl", "The class is paused.");
            return;
        }
        e2 e2Var = this.Q;
        e2Var.getClass();
        f2.a.e();
        u0 u0Var = (u0) e2Var.Q;
        u0Var.getClass();
        f2.a.e();
        if (((q0) u0Var.R) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.m("The ImageReader is not initialized.", z3);
        q0 q0Var = (q0) u0Var.R;
        synchronized (q0Var.R) {
            x10 = ((g1) q0Var.S).x() - q0Var.P;
        }
        if (x10 == 0) {
            Log.d("TakePictureManagerImpl", "Too many acquire images. Close image to be able to process next.");
        } else {
            if (this.P.poll() == null) {
                Log.d("TakePictureManagerImpl", "No new request.");
                return;
            }
            throw new ClassCastException();
        }
    }

    @Override // z.y
    public final void c(z zVar) {
        f2.g.N().execute(new a3.a(9, this));
    }
}
