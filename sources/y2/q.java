package y2;

import d9.b1;
import d9.d1;
import d9.x;
import d9.z;
import x3.c1;
import x3.h1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class q implements x3.j {
    public i9.d Q;
    public int R;
    public q T;
    public q U;
    public h1 V;
    public c1 W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f9664a0;

    /* renamed from: b0, reason: collision with root package name */
    public c3.b f9665b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f9666c0;
    public q P = this;
    public int S = -1;

    public final x C0() {
        i9.d dVar = this.Q;
        if (dVar == null) {
            i9.d a10 = z.a(((y3.t) x3.l.w(this)).getCoroutineContext().G(new d1((b1) ((y3.t) x3.l.w(this)).getCoroutineContext().C(d9.u.Q))));
            this.Q = a10;
            return a10;
        }
        return dVar;
    }

    public boolean D0() {
        return !(this instanceof d1.o);
    }

    public void E0() {
        if (this.f9666c0) {
            u3.a.b("node attached multiple times");
        }
        if (this.W == null) {
            u3.a.b("attach invoked on a node without a coordinator");
        }
        this.f9666c0 = true;
        this.Z = true;
    }

    public void F0() {
        if (!this.f9666c0) {
            u3.a.b("Cannot detach a node that is not attached");
        }
        if (this.Z) {
            u3.a.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.f9664a0) {
            u3.a.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.f9666c0 = false;
        i9.d dVar = this.Q;
        if (dVar != null) {
            z.e(dVar, new i1.c("The Modifier.Node was detached", 2));
            this.Q = null;
        }
    }

    public void J0() {
        if (!this.f9666c0) {
            u3.a.b("reset() called on an unattached node");
        }
        I0();
    }

    public void K0() {
        if (!this.f9666c0) {
            u3.a.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.Z) {
            u3.a.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.Z = false;
        G0();
        this.f9664a0 = true;
    }

    public void L0() {
        if (!this.f9666c0) {
            u3.a.b("node detached multiple times");
        }
        if (this.W == null) {
            u3.a.b("detach invoked on a node without a coordinator");
        }
        if (!this.f9664a0) {
            u3.a.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.f9664a0 = false;
        c3.b bVar = this.f9665b0;
        if (bVar != null) {
            bVar.a();
        }
        H0();
    }

    public void M0(q qVar) {
        this.P = qVar;
    }

    public void N0(c1 c1Var) {
        this.W = c1Var;
    }

    public void G0() {
    }

    public void H0() {
    }

    public void I0() {
    }
}
