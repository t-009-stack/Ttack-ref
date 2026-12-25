package q3;

import a9.l;
import com.github.luben.zstd.BuildConfig;
import d3.c0;
import s8.k;
import x3.a2;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ l R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(l lVar, int i10) {
        super(1);
        this.Q = i10;
        this.R = lVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        switch (this.Q) {
            case 0:
                x3.j jVar = (a2) obj;
                if (((q) jVar).P.f9666c0) {
                    this.R.Q = jVar;
                    z3 = false;
                } else {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                r3.f fVar = (r3.f) obj;
                l lVar = this.R;
                Object obj2 = lVar.Q;
                if (obj2 == null && fVar.f7890f0) {
                    lVar.Q = fVar;
                } else if (obj2 != null) {
                    fVar.getClass();
                }
                return Boolean.TRUE;
            default:
                this.R.Q = (c0) obj;
                return Boolean.TRUE;
        }
    }
}
