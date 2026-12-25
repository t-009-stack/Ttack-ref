package s1;

import android.view.KeyEvent;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8356a;

    public /* synthetic */ j0(int i10) {
        this.f8356a = i10;
    }

    public final i0 a(KeyEvent keyEvent) {
        i0 i0Var;
        i0 i0Var2 = null;
        switch (this.f8356a) {
            case 0:
                int i10 = k0.W;
                if (keyEvent.isCtrlPressed() && keyEvent.isShiftPressed()) {
                    if (!p3.a.a(p3.c.a(keyEvent.getKeyCode()), p3.a.f7557o)) {
                        return null;
                    }
                    return i0.L0;
                }
                if (keyEvent.isCtrlPressed()) {
                    long b10 = p3.c.b(keyEvent);
                    if (!p3.a.a(b10, p3.a.f7552j) && !p3.a.a(b10, p3.a.f7566x)) {
                        if (p3.a.a(b10, p3.a.f7554l)) {
                            return i0.f8338i0;
                        }
                        if (p3.a.a(b10, p3.a.f7555m)) {
                            return i0.f8339j0;
                        }
                        if (p3.a.a(b10, p3.a.f7551i)) {
                            return i0.f8346q0;
                        }
                        if (p3.a.a(b10, p3.a.f7556n)) {
                            return i0.L0;
                        }
                        if (!p3.a.a(b10, p3.a.f7557o)) {
                            return null;
                        }
                        return i0.K0;
                    }
                    return i0.f8337h0;
                }
                if (keyEvent.isCtrlPressed()) {
                    return null;
                }
                if (keyEvent.isShiftPressed()) {
                    long a10 = p3.c.a(keyEvent.getKeyCode());
                    if (p3.a.a(a10, p3.a.f7548f)) {
                        return i0.f8347r0;
                    }
                    if (p3.a.a(a10, p3.a.f7549g)) {
                        return i0.f8348s0;
                    }
                    if (p3.a.a(a10, p3.a.f7547d)) {
                        return i0.f8349t0;
                    }
                    if (p3.a.a(a10, p3.a.e)) {
                        return i0.f8350u0;
                    }
                    if (p3.a.a(a10, p3.a.C)) {
                        return i0.v0;
                    }
                    if (p3.a.a(a10, p3.a.D)) {
                        return i0.f8351w0;
                    }
                    if (p3.a.a(a10, p3.a.f7564v)) {
                        return i0.D0;
                    }
                    if (p3.a.a(a10, p3.a.f7565w)) {
                        return i0.E0;
                    }
                    if (!p3.a.a(a10, p3.a.f7566x)) {
                        return null;
                    }
                    return i0.f8338i0;
                }
                long a11 = p3.c.a(keyEvent.getKeyCode());
                if (p3.a.a(a11, p3.a.f7548f)) {
                    return i0.Q;
                }
                if (p3.a.a(a11, p3.a.f7549g)) {
                    return i0.R;
                }
                if (p3.a.a(a11, p3.a.f7547d)) {
                    return i0.f8330a0;
                }
                if (p3.a.a(a11, p3.a.e)) {
                    return i0.f8331b0;
                }
                if (p3.a.a(a11, p3.a.f7550h)) {
                    return i0.f8332c0;
                }
                if (p3.a.a(a11, p3.a.C)) {
                    return i0.f8333d0;
                }
                if (p3.a.a(a11, p3.a.D)) {
                    return i0.f8334e0;
                }
                if (p3.a.a(a11, p3.a.f7564v)) {
                    return i0.W;
                }
                if (p3.a.a(a11, p3.a.f7565w)) {
                    return i0.X;
                }
                if (!p3.a.a(a11, p3.a.f7560r) && !p3.a.a(a11, p3.a.E)) {
                    if (p3.a.a(a11, p3.a.f7561s)) {
                        return i0.f8340k0;
                    }
                    if (p3.a.a(a11, p3.a.f7562t)) {
                        return i0.f8341l0;
                    }
                    if (p3.a.a(a11, p3.a.A)) {
                        return i0.f8338i0;
                    }
                    if (p3.a.a(a11, p3.a.f7567y)) {
                        return i0.f8339j0;
                    }
                    if (p3.a.a(a11, p3.a.f7568z)) {
                        return i0.f8337h0;
                    }
                    if (!p3.a.a(a11, p3.a.f7558p)) {
                        return null;
                    }
                    return i0.J0;
                }
                return i0.I0;
            default:
                if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                    long a12 = p3.c.a(keyEvent.getKeyCode());
                    if (p3.a.a(a12, p3.a.f7548f)) {
                        i0Var = i0.F0;
                    } else if (p3.a.a(a12, p3.a.f7549g)) {
                        i0Var = i0.G0;
                    } else if (p3.a.a(a12, p3.a.f7547d)) {
                        i0Var = i0.f8352x0;
                    } else {
                        if (p3.a.a(a12, p3.a.e)) {
                            i0Var = i0.f8353y0;
                        }
                        i0Var = null;
                    }
                } else {
                    if (keyEvent.isAltPressed()) {
                        long a13 = p3.c.a(keyEvent.getKeyCode());
                        if (p3.a.a(a13, p3.a.f7548f)) {
                            i0Var = i0.Y;
                        } else if (p3.a.a(a13, p3.a.f7549g)) {
                            i0Var = i0.Z;
                        } else if (p3.a.a(a13, p3.a.f7547d)) {
                            i0Var = i0.f8335f0;
                        } else if (p3.a.a(a13, p3.a.e)) {
                            i0Var = i0.f8336g0;
                        }
                    }
                    i0Var = null;
                }
                if (i0Var == null) {
                    s.r0 r0Var = l0.f8365a;
                    r0Var.getClass();
                    if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                        long a14 = p3.c.a(keyEvent.getKeyCode());
                        if (p3.a.a(a14, p3.a.f7548f)) {
                            i0Var2 = i0.f8354z0;
                        } else if (p3.a.a(a14, p3.a.f7549g)) {
                            i0Var2 = i0.A0;
                        } else if (p3.a.a(a14, p3.a.f7547d)) {
                            i0Var2 = i0.C0;
                        } else if (p3.a.a(a14, p3.a.e)) {
                            i0Var2 = i0.B0;
                        }
                    } else if (keyEvent.isCtrlPressed()) {
                        long a15 = p3.c.a(keyEvent.getKeyCode());
                        if (p3.a.a(a15, p3.a.f7548f)) {
                            i0Var2 = i0.T;
                        } else if (p3.a.a(a15, p3.a.f7549g)) {
                            i0Var2 = i0.S;
                        } else if (p3.a.a(a15, p3.a.f7547d)) {
                            i0Var2 = i0.V;
                        } else if (p3.a.a(a15, p3.a.e)) {
                            i0Var2 = i0.U;
                        } else if (p3.a.a(a15, p3.a.f7553k)) {
                            i0Var2 = i0.f8340k0;
                        } else if (p3.a.a(a15, p3.a.f7562t)) {
                            i0Var2 = i0.f8343n0;
                        } else if (p3.a.a(a15, p3.a.f7561s)) {
                            i0Var2 = i0.f8342m0;
                        } else if (p3.a.a(a15, p3.a.B)) {
                            i0Var2 = i0.H0;
                        }
                    } else if (keyEvent.isShiftPressed()) {
                        long a16 = p3.c.a(keyEvent.getKeyCode());
                        if (p3.a.a(a16, p3.a.f7564v)) {
                            i0Var2 = i0.D0;
                        } else if (p3.a.a(a16, p3.a.f7565w)) {
                            i0Var2 = i0.E0;
                        }
                    } else if (keyEvent.isAltPressed()) {
                        long a17 = p3.c.a(keyEvent.getKeyCode());
                        if (p3.a.a(a17, p3.a.f7561s)) {
                            i0Var2 = i0.f8344o0;
                        } else if (p3.a.a(a17, p3.a.f7562t)) {
                            i0Var2 = i0.f8345p0;
                        }
                    }
                    if (i0Var2 == null) {
                        return ((j0) r0Var.Q).a(keyEvent);
                    }
                    return i0Var2;
                }
                return i0Var;
        }
    }
}
