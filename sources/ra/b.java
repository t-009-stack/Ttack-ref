package ra;

import java.math.BigInteger;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements ja.a {
    public BigInteger P;
    public BigInteger Q;
    public BigInteger R;

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        BigInteger bigInteger = bVar.R;
        BigInteger bigInteger2 = this.R;
        if (bigInteger2 != null) {
            if (!bigInteger2.equals(bigInteger)) {
                return false;
            }
        } else if (bigInteger != null) {
            return false;
        }
        if (!bVar.Q.equals(this.Q) || !bVar.P.equals(this.P)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.Q.hashCode() ^ this.P.hashCode();
        BigInteger bigInteger = this.R;
        if (bigInteger != null) {
            i10 = bigInteger.hashCode();
        } else {
            i10 = 0;
        }
        return i10 ^ hashCode;
    }
}
