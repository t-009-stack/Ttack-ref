package o5;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import l5.a0;
import l5.h0;
import l5.y0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends a0 {
    public final HashMap R;
    public final /* synthetic */ g S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.S = gVar;
        this.R = new HashMap();
    }

    @Override // l5.a0
    public final void b(h0 h0Var) {
        boolean z3;
        ArrayList arrayList = this.S.f7068b;
        if ((h0Var.f6203a.d() & 519) != 0) {
            this.R.remove(h0Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) arrayList.get(size);
                int i10 = cVar.e;
                if (i10 > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i11 = i10 - 1;
                cVar.e = i11;
                if (z3 && i11 == 0) {
                    cVar.c();
                }
            }
        }
    }

    @Override // l5.a0
    public final void c(h0 h0Var) {
        ArrayList arrayList = this.S.f7068b;
        if ((h0Var.f6203a.d() & 519) != 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((c) arrayList.get(size)).e++;
            }
        }
    }

    @Override // l5.a0
    public final y0 d(y0 y0Var, List list) {
        ArrayList arrayList = this.S.f7068b;
        RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
        int i10 = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            h0 h0Var = (h0) list.get(size);
            Integer num = (Integer) this.R.get(h0Var);
            if (num != null) {
                int intValue = num.intValue();
                float a10 = h0Var.f6203a.a();
                if ((intValue & 1) != 0) {
                    rectF.left = a10;
                }
                if ((intValue & 2) != 0) {
                    rectF.top = a10;
                }
                if ((intValue & 4) != 0) {
                    rectF.right = a10;
                }
                if ((intValue & 8) != 0) {
                    rectF.bottom = a10;
                }
                i10 |= intValue;
            }
        }
        e5.b b10 = e5.b.b(y0Var.f6240a.g(519), y0Var.f6240a.g(64));
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList.get(size2);
            e5.b bVar = cVar.f7065d;
            ArrayList arrayList2 = cVar.f7062a;
            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                a aVar = (a) arrayList2.get(size3);
                int i11 = aVar.f7047a;
                if ((i11 & i10) != 0) {
                    b bVar2 = aVar.f7048b;
                    if (!bVar2.f7057d) {
                        bVar2.f7057d = true;
                        l0.a aVar2 = bVar2.f7061i;
                        if (aVar2 != null) {
                            ((View) aVar2.R).setVisibility(0);
                        }
                    }
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 4) {
                                if (i11 == 8) {
                                    int i12 = bVar.f3070d;
                                    if (i12 > 0) {
                                        aVar.b(b10.f3070d / i12);
                                    }
                                    aVar.a(rectF.bottom);
                                }
                            } else {
                                int i13 = bVar.f3069c;
                                if (i13 > 0) {
                                    aVar.b(b10.f3069c / i13);
                                }
                                aVar.a(rectF.right);
                            }
                        } else {
                            int i14 = bVar.f3068b;
                            if (i14 > 0) {
                                aVar.b(b10.f3068b / i14);
                            }
                            aVar.a(rectF.top);
                        }
                    } else {
                        int i15 = bVar.f3067a;
                        if (i15 > 0) {
                            aVar.b(b10.f3067a / i15);
                        }
                        aVar.a(rectF.left);
                    }
                }
            }
        }
        return y0Var;
    }

    @Override // l5.a0
    public final l0.a e(h0 h0Var, l0.a aVar) {
        int i10;
        if ((h0Var.f6203a.d() & 519) != 0) {
            e5.b bVar = (e5.b) aVar.R;
            e5.b bVar2 = (e5.b) aVar.Q;
            if (bVar.f3067a != bVar2.f3067a) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (bVar.f3068b != bVar2.f3068b) {
                i10 |= 2;
            }
            if (bVar.f3069c != bVar2.f3069c) {
                i10 |= 4;
            }
            if (bVar.f3070d != bVar2.f3070d) {
                i10 |= 8;
            }
            this.R.put(h0Var, Integer.valueOf(i10));
        }
        return aVar;
    }
}
