package d2;

import android.app.RemoteAction;
import android.content.Context;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import com.oxprobabillity.hardtack.cn;
import com.oxprobabillity.hardtack.i6;
import java.util.List;
import k2.v2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final v2 f2742a = new k2.r1(new cn(26));

    /* renamed from: b, reason: collision with root package name */
    public static final i6 f2743b = new i6(4);

    public static final void a(u1.a aVar, Context context, boolean z3, CharSequence charSequence, i4.o0 o0Var, s sVar, r8.c cVar) {
        TextClassification textClassification;
        if (charSequence != null && o0Var != null && sVar != null && (sVar instanceof s)) {
            long j7 = o0Var.f4778a;
            Object obj = sVar.f2738h;
            l9.c cVar2 = sVar.e;
            TextClassification textClassification2 = null;
            if (cVar2.e()) {
                l1 l1Var = (l1) sVar.f2737g.getValue();
                if (l1Var != null && i4.o0.b(j7, l1Var.f2704b) && s8.j.b(charSequence, l1Var.f2703a)) {
                    textClassification = l1Var.f2705c;
                } else {
                    textClassification = null;
                }
                cVar2.f(null);
                textClassification2 = textClassification;
            }
            if (textClassification2 == null) {
                cVar.g(aVar);
            } else {
                if (!textClassification2.getActions().isEmpty()) {
                    aVar.f8667a.a(new v1.h(obj, textClassification2, 0));
                } else if ((textClassification2.getIcon() != null || !TextUtils.isEmpty(textClassification2.getLabel())) && (textClassification2.getIntent() != null || textClassification2.getOnClickListener() != null)) {
                    aVar.f8667a.a(new v1.h(obj, textClassification2, -1));
                }
                cVar.g(aVar);
                List<RemoteAction> actions = textClassification2.getActions();
                int size = actions.size();
                for (int i10 = 0; i10 < size; i10++) {
                    actions.get(i10);
                    if (i10 > 0) {
                        aVar.f8667a.a(new v1.h(obj, textClassification2, i10));
                    }
                }
            }
            t1.b.a(aVar, context, z3, charSequence, o0Var.f4778a);
            return;
        }
        cVar.g(aVar);
        if (charSequence != null && o0Var != null) {
            t1.b.a(aVar, context, z3, charSequence, o0Var.f4778a);
        }
    }

    public static final s b(v vVar, p4.b bVar, k2.r rVar, int i10) {
        boolean z3;
        rVar.c0(430530635);
        Context context = (Context) rVar.k(y3.k0.f9746b);
        h8.h hVar = (h8.h) rVar.k(f2742a);
        boolean g5 = rVar.g(hVar) | rVar.g(context);
        if ((((i10 & 112) ^ 48) > 32 && rVar.g(bVar)) || (i10 & 48) == 32) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z10 = z3 | g5;
        Object Q = rVar.Q();
        if (z10 || Q == k2.m.f5607a) {
            f2743b.getClass();
            Q = new s(hVar, context, vVar, bVar);
            rVar.m0(Q);
        }
        s sVar = (s) Q;
        rVar.q(false);
        return sVar;
    }
}
