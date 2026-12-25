package com.oxprobabillity.hardtack;

import android.speech.tts.UtteranceProgressListener;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(boolean z3, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.U = z3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                n nVar = (n) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                nVar.o(a0Var);
                return a0Var;
            default:
                n nVar2 = (n) m(cVar, xVar);
                c8.a0 a0Var2 = c8.a0.f1343a;
                nVar2.o(a0Var2);
                return a0Var2;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new n(this.U, cVar, 0);
            default:
                return new n(this.U, cVar, 1);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        boolean z3 = this.U;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                k2.j1 j1Var = qn.f2078a;
                qn.f2078a.setValue(Boolean.valueOf(z3));
                return a0Var;
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                nm nmVar = nm.f1961a;
                nm.f1964d = !z3;
                nm nmVar2 = nm.f1961a;
                nm.f1962b.setValue(Boolean.valueOf(z3));
                nm.f1968i.clear();
                if (z3) {
                    nm.d().setAudioAttributes(nm.e);
                    nm.d().setSpeechRate(0.95f);
                    nm.d().setOnUtteranceProgressListener(new UtteranceProgressListener());
                }
                mj mjVar = nm.f1963c;
                if (mjVar != null) {
                    mjVar.a();
                }
                nm.f1963c = null;
                return a0Var;
        }
    }
}
