package ra;

import java.math.BigInteger;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements ja.a {
    public final BigInteger P;
    public final BigInteger Q;
    public final BigInteger R;
    public final d S;

    public c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, d dVar) {
        this.P = bigInteger3;
        this.R = bigInteger;
        this.Q = bigInteger2;
        this.S = dVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!cVar.R.equals(this.R) || !cVar.Q.equals(this.Q) || !cVar.P.equals(this.P)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.P.hashCode() ^ (this.R.hashCode() ^ this.Q.hashCode());
    }
}
