package com.oxprobabillity.hardtack;

import android.view.textclassifier.TextClassifier;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class wd extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ long V;
    public Object W;
    public Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(long j7, d2.s sVar, h8.c cVar, CharSequence charSequence) {
        super(2, cVar);
        this.T = 3;
        this.X = sVar;
        this.Y = charSequence;
        this.V = j7;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((wd) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((wd) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((wd) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.DEBUG /* 3 */:
                return ((wd) m((h8.c) obj2, (TextClassifier) obj)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                return ((wd) m((h8.c) obj2, (f1.o2) obj)).o(c8.a0.f1343a);
            case 5:
                return ((wd) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 6:
                return ((wd) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                return ((wd) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new wd((d9.b1) this.W, this.V, (r8.a) this.X, (ArrayList) this.Y, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new wd((d1.f) this.X, this.V, (h1.k) this.Y, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new wd((d9.b1) this.W, this.V, (h1.k) this.Y, cVar);
            case Logger.DEBUG /* 3 */:
                wd wdVar = new wd(this.V, (d2.s) this.X, cVar, (CharSequence) this.Y);
                wdVar.W = obj;
                return wdVar;
            case Logger.INFO /* 4 */:
                wd wdVar2 = new wd((f1.q2) this.X, this.V, (s8.r) this.Y, cVar, 4);
                wdVar2.W = obj;
                return wdVar2;
            case 5:
                return new wd((k2.z0) this.X, this.V, (h1.k) this.Y, cVar, 5);
            case 6:
                return new wd((y1.g) this.W, this.V, (z1.f) this.X, (y1.f) this.Y, cVar, 6);
            default:
                return new wd((y7.a3) this.W, this.V, (y7.u2) this.X, (String) this.Y, cVar, 7);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x004c, code lost:
    
        if (r12 == r0) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v36, types: [j8.i, r8.e] */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.wd.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(d9.b1 b1Var, long j7, h1.k kVar, h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        this.W = b1Var;
        this.V = j7;
        this.Y = kVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wd(Object obj, long j7, Object obj2, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.X = obj;
        this.V = j7;
        this.Y = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wd(Object obj, long j7, Object obj2, Object obj3, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = obj;
        this.V = j7;
        this.X = obj2;
        this.Y = obj3;
    }
}
