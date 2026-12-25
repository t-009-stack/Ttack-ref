package s9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends e0.i {
    public final boolean R;

    public e(d5.d dVar, boolean z3) {
        super(dVar);
        this.R = z3;
    }

    @Override // e0.i
    public final void e(byte b10) {
        if (this.R) {
            l(String.valueOf(b10 & 255));
        } else {
            j(String.valueOf(b10 & 255));
        }
    }

    @Override // e0.i
    public final void h(int i10) {
        boolean z3 = this.R;
        String unsignedString = Integer.toUnsignedString(i10);
        if (z3) {
            l(unsignedString);
        } else {
            j(unsignedString);
        }
    }

    @Override // e0.i
    public final void i(long j7) {
        boolean z3 = this.R;
        String unsignedString = Long.toUnsignedString(j7);
        if (z3) {
            l(unsignedString);
        } else {
            j(unsignedString);
        }
    }

    @Override // e0.i
    public final void k(short s10) {
        if (this.R) {
            l(String.valueOf(s10 & 65535));
        } else {
            j(String.valueOf(s10 & 65535));
        }
    }
}
