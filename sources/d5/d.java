package d5;

import android.content.res.ColorStateList;
import android.graphics.Shader;
import d8.k;
import java.util.Arrays;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2869a;

    /* renamed from: b, reason: collision with root package name */
    public int f2870b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2871c;

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01da, code lost:
    
        if (r13.size() <= 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01dc, code lost:
    
        r0 = new b2.s(r13, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01e3, code lost:
    
        if (r0 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f5, code lost:
    
        if (r11 == 1) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01f8, code lost:
    
        if (r11 == 2) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fa, code lost:
    
        r16 = (int[]) r0.Q;
        r17 = (float[]) r0.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0208, code lost:
    
        if (r10 == 1) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x020a, code lost:
    
        if (r10 == 2) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x020c, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x021f, code lost:
    
        r11 = new android.graphics.LinearGradient(r21, r22, r26, r27, r16, r17, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0268, code lost:
    
        return new d5.d(r11, null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0219, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x021c, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0223, code lost:
    
        r11 = new android.graphics.SweepGradient(r8, r9, (int[]) r0.Q, (float[]) r0.R);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0235, code lost:
    
        if (r25 <= 0.0f) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0237, code lost:
    
        r20 = (int[]) r0.Q;
        r21 = (float[]) r0.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0246, code lost:
    
        if (r10 == 1) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0249, code lost:
    
        if (r10 == 2) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x024b, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x025c, code lost:
    
        r11 = new android.graphics.RadialGradient(r8, r9, r25, r20, r21, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0256, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0259, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0270, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e7, code lost:
    
        if (r20 == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e9, code lost:
    
        r0 = new b2.s(r6, r5, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ef, code lost:
    
        r0 = new b2.s(r6, r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static d5.d a(android.content.res.Resources r30, int r31, android.content.res.Resources.Theme r32) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.d.a(android.content.res.Resources, int, android.content.res.Resources$Theme):d5.d");
    }

    public void b(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = (char[]) this.f2871c;
        if (cArr.length <= i12) {
            int i13 = i10 * 2;
            if (i12 < i13) {
                i12 = i13;
            }
            char[] copyOf = Arrays.copyOf(cArr, i12);
            s8.j.e("copyOf(...)", copyOf);
            this.f2871c = copyOf;
        }
    }

    public void c() {
        s9.b bVar = s9.b.R;
        char[] cArr = (char[]) this.f2871c;
        bVar.getClass();
        s8.j.f("array", cArr);
        synchronized (bVar) {
            int i10 = bVar.P;
            if (cArr.length + i10 < s9.a.f8511a) {
                bVar.P = i10 + cArr.length;
                ((k) bVar.Q).addLast(cArr);
            }
        }
    }

    public void d(String str) {
        s8.j.f("text", str);
        int length = str.length();
        if (length == 0) {
            return;
        }
        b(this.f2870b, length);
        str.getChars(0, str.length(), (char[]) this.f2871c, this.f2870b);
        this.f2870b += length;
    }

    public String toString() {
        switch (this.f2869a) {
            case Logger.DEBUG /* 3 */:
                return new String((char[]) this.f2871c, 0, this.f2870b);
            default:
                return super.toString();
        }
    }

    public d(Shader shader, ColorStateList colorStateList, int i10) {
        this.f2869a = 0;
        this.f2871c = shader;
        this.f2870b = i10;
    }

    public d(p2.k kVar, int i10) {
        this.f2869a = 2;
        this.f2871c = kVar;
        this.f2870b = i10;
    }

    public d(int i10, d7.a aVar) {
        this.f2869a = 1;
        this.f2870b = i10;
        this.f2871c = new d7.a[]{aVar};
    }

    public d(d7.a aVar, d7.a aVar2) {
        this.f2869a = 1;
        this.f2870b = 62;
        this.f2871c = new d7.a[]{aVar, aVar2};
    }

    public d(int i10, d7.a[] aVarArr) {
        this.f2869a = 4;
        this.f2870b = i10;
        this.f2871c = aVarArr;
    }
}
