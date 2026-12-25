package l4;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements LineHeightSpan {
    public final float P;
    public final int Q;
    public final boolean R;
    public final boolean S;
    public final float T;
    public final int U;
    public int V = Integer.MIN_VALUE;
    public int W = Integer.MIN_VALUE;
    public int X = Integer.MIN_VALUE;
    public int Y = Integer.MIN_VALUE;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f6172a0;

    public h(float f10, int i10, boolean z3, boolean z10, float f11, int i11) {
        this.P = f10;
        this.Q = i10;
        this.R = z3;
        this.S = z10;
        this.T = f11;
        this.U = i11;
        if ((0.0f <= f11 && f11 <= 1.0f) || f11 == -1.0f) {
            return;
        }
        o4.a.b("topRatio should be in [0..1] range or -1");
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        boolean z3;
        boolean z10;
        int i14;
        int i15;
        double ceil;
        int min;
        int max;
        int i16 = fontMetricsInt.descent;
        int i17 = fontMetricsInt.ascent;
        if (i16 - i17 > 0) {
            if (i10 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i11 == this.Q) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i18 = this.U;
            boolean z11 = this.S;
            boolean z12 = this.R;
            if (z3 && z10 && z12 && z11 && i18 != 2) {
                return;
            }
            if (this.V == Integer.MIN_VALUE) {
                int i19 = i16 - i17;
                int ceil2 = (int) Math.ceil(this.P);
                int i20 = ceil2 - i19;
                if (i18 == 1 && i20 <= 0) {
                    int i21 = fontMetricsInt.ascent;
                    this.W = i21;
                    int i22 = fontMetricsInt.descent;
                    this.X = i22;
                    this.V = i21;
                    this.Y = i22;
                    this.Z = 0;
                    this.f6172a0 = 0;
                } else {
                    float f10 = this.T;
                    if (f10 == -1.0f) {
                        f10 = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                    }
                    if (i20 <= 0) {
                        ceil = Math.ceil(i20 * f10);
                    } else {
                        ceil = Math.ceil((1.0f - f10) * i20);
                    }
                    int i23 = (int) ceil;
                    int i24 = fontMetricsInt.descent;
                    int i25 = i23 + i24;
                    this.X = i25;
                    int i26 = i25 - ceil2;
                    this.W = i26;
                    if (i18 == 0 || i20 >= 0) {
                        if (z12) {
                            i26 = fontMetricsInt.ascent;
                        }
                        this.V = i26;
                        if (z11) {
                            i25 = i24;
                        }
                        this.Y = i25;
                        this.Z = fontMetricsInt.ascent - i26;
                        this.f6172a0 = i25 - i24;
                    } else if (i18 == 2) {
                        if (z12) {
                            min = Math.max(fontMetricsInt.ascent, i26);
                        } else {
                            min = Math.min(fontMetricsInt.ascent, i26);
                        }
                        this.V = min;
                        if (z11) {
                            max = Math.min(fontMetricsInt.descent, this.X);
                        } else {
                            max = Math.max(fontMetricsInt.descent, this.X);
                        }
                        this.Y = max;
                        this.Z = 0;
                        this.f6172a0 = 0;
                    }
                }
            }
            if (z3) {
                i14 = this.V;
            } else {
                i14 = this.W;
            }
            fontMetricsInt.ascent = i14;
            if (z10) {
                i15 = this.Y;
            } else {
                i15 = this.X;
            }
            fontMetricsInt.descent = i15;
        }
    }
}
