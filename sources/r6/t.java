package r6;

import java.io.IOException;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class t {
    public static final p P;
    public static final q Q;
    public static final /* synthetic */ t[] R;

    static {
        p pVar = new p();
        P = pVar;
        q qVar = new q();
        Q = qVar;
        R = new t[]{pVar, qVar, new t() { // from class: r6.r
            @Override // r6.t
            public final Number a(z6.b bVar) {
                String M = bVar.M();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(M));
                    } catch (NumberFormatException unused) {
                        Double valueOf = Double.valueOf(M);
                        if (!valueOf.isInfinite()) {
                            if (valueOf.isNaN()) {
                            }
                            return valueOf;
                        }
                        if (!bVar.Q) {
                            throw new IOException("JSON forbids NaN and infinities: " + valueOf + "; at path " + bVar.u());
                        }
                        return valueOf;
                    }
                } catch (NumberFormatException e) {
                    StringBuilder m10 = e2.a.m("Cannot parse ", M, "; at path ");
                    m10.append(bVar.u());
                    throw new RuntimeException(m10.toString(), e);
                }
            }
        }, new t() { // from class: r6.s
            @Override // r6.t
            public final Number a(z6.b bVar) {
                String M = bVar.M();
                try {
                    return new BigDecimal(M);
                } catch (NumberFormatException e) {
                    StringBuilder m10 = e2.a.m("Cannot parse ", M, "; at path ");
                    m10.append(bVar.u());
                    throw new RuntimeException(m10.toString(), e);
                }
            }
        }};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) R.clone();
    }

    public abstract Number a(z6.b bVar);
}
