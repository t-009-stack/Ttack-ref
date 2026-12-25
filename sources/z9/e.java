package z9;

import e0.g;
import ha.i;
import s8.j;
import u9.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e {
    static {
        i iVar = i.S;
        g.g("\"\\");
        g.g("\t ,=");
    }

    public static final boolean a(t tVar) {
        if (!j.b((String) tVar.P.f8084c, "HEAD")) {
            int i10 = tVar.S;
            if (((i10 >= 100 && i10 < 200) || i10 == 204 || i10 == 304) && v9.b.j(tVar) == -1 && !"chunked".equalsIgnoreCase(t.c("Transfer-Encoding", tVar))) {
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x01ea, code lost:
    
        if (((java.util.regex.Pattern) r3.Q).matcher(r0).matches() == false) goto L107;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(u9.b r35, u9.m r36, u9.k r37) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z9.e.b(u9.b, u9.m, u9.k):void");
    }
}
