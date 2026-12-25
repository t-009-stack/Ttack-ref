package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class k extends y2.q {

    /* renamed from: d0, reason: collision with root package name */
    public final int f9351d0 = d1.e(this);

    /* renamed from: e0, reason: collision with root package name */
    public y2.q f9352e0;

    @Override // y2.q
    public final void E0() {
        super.E0();
        for (y2.q qVar = this.f9352e0; qVar != null; qVar = qVar.U) {
            qVar.N0(this.W);
            if (!qVar.f9666c0) {
                qVar.E0();
            }
        }
    }

    @Override // y2.q
    public final void F0() {
        for (y2.q qVar = this.f9352e0; qVar != null; qVar = qVar.U) {
            qVar.F0();
        }
        super.F0();
    }

    @Override // y2.q
    public final void J0() {
        super.J0();
        for (y2.q qVar = this.f9352e0; qVar != null; qVar = qVar.U) {
            qVar.J0();
        }
    }

    @Override // y2.q
    public final void K0() {
        for (y2.q qVar = this.f9352e0; qVar != null; qVar = qVar.U) {
            qVar.K0();
        }
        super.K0();
    }

    @Override // y2.q
    public final void L0() {
        super.L0();
        for (y2.q qVar = this.f9352e0; qVar != null; qVar = qVar.U) {
            qVar.L0();
        }
    }

    @Override // y2.q
    public final void M0(y2.q qVar) {
        this.P = qVar;
        for (y2.q qVar2 = this.f9352e0; qVar2 != null; qVar2 = qVar2.U) {
            qVar2.M0(qVar);
        }
    }

    @Override // y2.q
    public final void N0(c1 c1Var) {
        this.W = c1Var;
        for (y2.q qVar = this.f9352e0; qVar != null; qVar = qVar.U) {
            qVar.N0(c1Var);
        }
    }

    public final j O0(j jVar) {
        y2.q qVar;
        y2.q qVar2 = ((y2.q) jVar).P;
        y2.q qVar3 = null;
        if (qVar2 != jVar) {
            if (jVar instanceof y2.q) {
                qVar = (y2.q) jVar;
            } else {
                qVar = null;
            }
            if (qVar != null) {
                qVar3 = qVar.T;
            }
            if (qVar2 != this.P || !s8.j.b(qVar3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
        } else {
            if (qVar2.f9666c0) {
                u3.a.b("Cannot delegate to an already attached node");
            }
            qVar2.M0(this.P);
            int i10 = this.R;
            int f10 = d1.f(qVar2);
            qVar2.R = f10;
            int i11 = this.R;
            int i12 = f10 & 2;
            if (i12 != 0 && (i11 & 2) != 0 && !(this instanceof w)) {
                u3.a.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + qVar2);
            }
            qVar2.U = this.f9352e0;
            this.f9352e0 = qVar2;
            qVar2.T = this;
            Q0(f10 | this.R, false);
            if (this.f9666c0) {
                if (i12 != 0 && (i10 & 2) == 0) {
                    z0 z0Var = l.v(this).v0;
                    this.P.N0(null);
                    z0Var.g();
                } else {
                    N0(this.W);
                }
                qVar2.E0();
                qVar2.K0();
                if (!qVar2.f9666c0) {
                    u3.a.b("autoInvalidateInsertedNode called on unattached node");
                }
                d1.a(qVar2, -1, 1);
            }
        }
        return jVar;
    }

    public final void P0(j jVar) {
        y2.q qVar = null;
        for (y2.q qVar2 = this.f9352e0; qVar2 != null; qVar2 = qVar2.U) {
            if (qVar2 == jVar) {
                boolean z3 = qVar2.f9666c0;
                if (z3) {
                    y0.c0 c0Var = d1.f9289a;
                    if (!z3) {
                        u3.a.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    d1.a(qVar2, -1, 2);
                    qVar2.L0();
                    qVar2.F0();
                }
                qVar2.M0(qVar2);
                qVar2.S = 0;
                if (qVar == null) {
                    this.f9352e0 = qVar2.U;
                } else {
                    qVar.U = qVar2.U;
                }
                qVar2.U = null;
                qVar2.T = null;
                int i10 = this.R;
                int f10 = d1.f(this);
                Q0(f10, true);
                if (this.f9666c0 && (i10 & 2) != 0 && (f10 & 2) == 0) {
                    z0 z0Var = l.v(this).v0;
                    this.P.N0(null);
                    z0Var.g();
                    return;
                }
                return;
            }
            qVar = qVar2;
        }
        throw new IllegalStateException(("Could not find delegate: " + jVar).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void Q0(int i10, boolean z3) {
        int i11;
        y2.q qVar;
        int i12 = this.R;
        this.R = i10;
        if (i12 != i10) {
            y2.q qVar2 = this.P;
            if (qVar2 == this) {
                this.S = i10;
            }
            boolean z10 = this.f9666c0;
            ?? r22 = this;
            if (z10) {
                while (r22 != 0) {
                    i10 |= r22.R;
                    r22.R = i10;
                    if (r22 == qVar2) {
                        break;
                    } else {
                        r22 = r22.T;
                    }
                }
                if (z3 && r22 == qVar2) {
                    i10 = d1.f(qVar2);
                    qVar2.R = i10;
                }
                if (r22 != 0 && (qVar = r22.U) != null) {
                    i11 = qVar.S;
                } else {
                    i11 = 0;
                }
                int i13 = i10 | i11;
                for (y2.q qVar3 = r22; qVar3 != null; qVar3 = qVar3.T) {
                    i13 |= qVar3.R;
                    qVar3.S = i13;
                }
            }
        }
    }
}
