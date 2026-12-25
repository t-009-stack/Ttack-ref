package k2;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 extends w2.z implements Parcelable, w2.n, z0, u2 {
    public static final Parcelable.Creator<f1> CREATOR = new d1(1);
    public l2 Q;

    public f1(float f10) {
        w2.f j7 = w2.l.j();
        l2 l2Var = new l2(f10, j7.g());
        if (!(j7 instanceof w2.a)) {
            l2Var.f9124b = new l2(f10, 1);
        }
        this.Q = l2Var;
    }

    @Override // w2.y
    public final w2.a0 a() {
        return this.Q;
    }

    @Override // w2.y
    public final w2.a0 c(w2.a0 a0Var, w2.a0 a0Var2, w2.a0 a0Var3) {
        if (((l2) a0Var2).f5606c == ((l2) a0Var3).f5606c) {
            return a0Var2;
        }
        return null;
    }

    @Override // w2.y
    public final void d(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord", a0Var);
        this.Q = (l2) a0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // w2.n
    public final p2 e() {
        return f.V;
    }

    @Override // k2.u2
    public Object getValue() {
        return Float.valueOf(h());
    }

    public final float h() {
        return ((l2) w2.l.t(this.Q, this)).f5606c;
    }

    public final void i(float f10) {
        w2.f j7;
        l2 l2Var = (l2) w2.l.h(this.Q);
        if (l2Var.f5606c == f10) {
            return;
        }
        l2 l2Var2 = this.Q;
        synchronized (w2.l.f9156c) {
            j7 = w2.l.j();
            ((l2) w2.l.o(l2Var2, this, j7, l2Var)).f5606c = f10;
        }
        w2.l.n(j7, this);
    }

    @Override // k2.z0
    public void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((l2) w2.l.h(this.Q)).f5606c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(h());
    }
}
