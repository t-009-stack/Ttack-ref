package v3;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements p0, p {
    public final /* synthetic */ p P;
    public final u4.m Q;

    public t(p pVar, u4.m mVar) {
        this.P = pVar;
        this.Q = mVar;
    }

    @Override // u4.c
    public final float J(long j7) {
        return this.P.J(j7);
    }

    @Override // u4.c
    public final int P(float f10) {
        return this.P.P(f10);
    }

    @Override // v3.p0
    public final o0 Q(int i10, int i11, Map map, r8.c cVar, r8.c cVar2) {
        if (i10 < 0) {
            i10 = 0;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            u3.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new s(i10, i11, map, cVar);
    }

    @Override // u4.c
    public final long Y(long j7) {
        return this.P.Y(j7);
    }

    @Override // u4.c
    public final float b() {
        return this.P.b();
    }

    @Override // u4.c
    public final float b0(long j7) {
        return this.P.b0(j7);
    }

    @Override // v3.p
    public final u4.m getLayoutDirection() {
        return this.Q;
    }

    @Override // u4.c
    public final float j() {
        return this.P.j();
    }

    @Override // u4.c
    public final long l0(float f10) {
        return this.P.l0(f10);
    }

    @Override // v3.p
    public final boolean o() {
        return this.P.o();
    }

    @Override // u4.c
    public final float t0(int i10) {
        return this.P.t0(i10);
    }

    @Override // u4.c
    public final long v(float f10) {
        return this.P.v(f10);
    }

    @Override // u4.c
    public final long x(long j7) {
        return this.P.x(j7);
    }

    @Override // u4.c
    public final float z(float f10) {
        return this.P.z(f10);
    }

    @Override // u4.c
    public final float z0(float f10) {
        return this.P.z0(f10);
    }
}
