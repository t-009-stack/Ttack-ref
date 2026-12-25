package i2;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import com.github.luben.zstd.BuildConfig;
import k2.j1;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends j8.i implements r8.c {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, Object obj2, h8.c cVar, int i10) {
        super(1, cVar);
        this.T = i10;
        this.V = obj;
        this.W = obj2;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        h8.c cVar = (h8.c) obj;
        switch (this.T) {
            case 0:
                return new k((o) this.V, (r8.f) this.W, cVar, 0).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new k((m4.g) this.V, (m4.n) this.W, cVar, 1).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return new k((x1.f) this.V, (z1.e) this.W, cVar, 2).o(c8.a0.f1343a);
            default:
                return new k((z1.c) this.V, (z1.b) this.W, cVar, 3).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        Looper myLooper;
        Handler handler;
        Looper looper;
        Looper looper2;
        x1.d dVar;
        Looper looper3;
        switch (this.T) {
            case 0:
                i8.a aVar = i8.a.P;
                int i10 = this.U;
                if (i10 != 0) {
                    if (i10 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    o oVar = (o) this.V;
                    i iVar = new i(oVar, 3);
                    a1.e0 e0Var = new a1.e0((r8.f) this.W, oVar, (h8.c) null, 24);
                    this.U = 1;
                    if (h.f(iVar, e0Var, this) == aVar) {
                        return aVar;
                    }
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                int i11 = this.U;
                if (i11 != 0) {
                    if (i11 == 1) {
                        za.b.H(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                m4.g gVar = (m4.g) this.V;
                m4.n nVar = (m4.n) this.W;
                this.U = 1;
                Object c10 = gVar.c(nVar, this);
                if (c10 == aVar2) {
                    return aVar2;
                }
                return c10;
            case Logger.VERBOSE /* 2 */:
                x1.f fVar = (x1.f) this.V;
                w2.u uVar = fVar.e;
                View view = fVar.f9237a;
                i8.a aVar3 = i8.a.P;
                int i12 = this.U;
                c8.a0 a0Var = c8.a0.f1343a;
                try {
                    if (i12 != 0) {
                        if (i12 == 1) {
                            za.b.H(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        za.b.H(obj);
                        x1.e eVar = new x1.e();
                        z1.e eVar2 = (z1.e) this.W;
                        x1.d dVar2 = new x1.d(eVar, new x1.b(fVar, eVar2, 0), new x1.b(fVar, eVar2, 1), view);
                        r8.c cVar = fVar.f9238b;
                        if (cVar != null && (dVar = (x1.d) cVar.g(dVar2)) != null) {
                            dVar2 = dVar;
                        }
                        Looper myLooper2 = Looper.myLooper();
                        Handler handler2 = view.getHandler();
                        if (handler2 != null) {
                            looper2 = handler2.getLooper();
                        } else {
                            looper2 = null;
                        }
                        if (myLooper2 != looper2) {
                            com.oxprobabillity.hardtack.l0 l0Var = fVar.f9244i;
                            if (l0Var == null) {
                                l0Var = new com.oxprobabillity.hardtack.l0(fVar, dVar2, eVar, 13);
                                fVar.f9244i = l0Var;
                            }
                            view.post(l0Var);
                        } else {
                            ActionMode startActionMode = view.startActionMode(new x1.j(dVar2), 1);
                            if (startActionMode != null) {
                                fVar.f9243h = startActionMode;
                            }
                            return a0Var;
                        }
                        this.U = 1;
                        Object b10 = eVar.f9236a.b(this);
                        if (b10 != aVar3) {
                            b10 = a0Var;
                        }
                        if (b10 == aVar3) {
                            return aVar3;
                        }
                    }
                    if (handler != null) {
                        looper3 = handler.getLooper();
                    } else {
                        looper3 = null;
                    }
                    if (myLooper != looper3) {
                        Runnable runnable = fVar.f9245j;
                        if (runnable == null) {
                            runnable = new t0.c(3, fVar);
                            fVar.f9245j = runnable;
                        }
                        view.post(runnable);
                    } else {
                        ActionMode actionMode = fVar.f9243h;
                        if (actionMode != null) {
                            actionMode.finish();
                        }
                    }
                    com.oxprobabillity.hardtack.l0 l0Var2 = fVar.f9244i;
                    if (l0Var2 != null) {
                        view.removeCallbacks(l0Var2);
                    }
                    fVar.f9243h = null;
                    return a0Var;
                } finally {
                    uVar.a();
                    myLooper = Looper.myLooper();
                    handler = view.getHandler();
                    if (handler != null) {
                        looper = handler.getLooper();
                    } else {
                        looper = null;
                    }
                    if (myLooper != looper) {
                        Runnable runnable2 = fVar.f9245j;
                        if (runnable2 == null) {
                            runnable2 = new t0.c(3, fVar);
                            fVar.f9245j = runnable2;
                        }
                        view.post(runnable2);
                    } else {
                        ActionMode actionMode2 = fVar.f9243h;
                        if (actionMode2 != null) {
                            actionMode2.finish();
                        }
                    }
                    com.oxprobabillity.hardtack.l0 l0Var3 = fVar.f9244i;
                    if (l0Var3 != null) {
                        view.removeCallbacks(l0Var3);
                    }
                    fVar.f9243h = null;
                }
            default:
                z1.b bVar = (z1.b) this.W;
                j1 j1Var = ((z1.c) this.V).f10579c;
                i8.a aVar4 = i8.a.P;
                int i13 = this.U;
                c8.a0 a0Var2 = c8.a0.f1343a;
                try {
                    if (i13 != 0) {
                        if (i13 == 1) {
                            za.b.H(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        za.b.H(obj);
                        j1Var.setValue(bVar);
                        this.U = 1;
                        Object b11 = bVar.f10576b.b(this);
                        if (b11 != aVar4) {
                            b11 = a0Var2;
                        }
                        if (b11 == aVar4) {
                            return aVar4;
                        }
                    }
                    return a0Var2;
                } finally {
                    j1Var.setValue(null);
                }
        }
    }
}
