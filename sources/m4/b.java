package m4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.util.TypedValue;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.l0;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements u5.g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f6571a;

    public b(Context context, int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f6571a = context;
                return;
            case Logger.VERBOSE /* 2 */:
                this.f6571a = context.getApplicationContext();
                return;
            default:
                this.f6571a = context.getApplicationContext();
                return;
        }
    }

    @Override // u5.g
    public void a(f2.f fVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new u5.a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new l0(this, fVar, threadPoolExecutor, 11));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(m4.n r10, j8.c r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof m4.a
            if (r0 == 0) goto L13
            r0 = r11
            m4.a r0 = (m4.a) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            m4.a r0 = new m4.a
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            android.content.Context r3 = r9.f6571a
            r9 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r9) goto L2e
            m4.e0 r10 = r0.S
            za.b.H(r11)
            goto L7d
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            za.b.H(r11)
            return r11
        L3a:
            za.b.H(r11)
            boolean r11 = r10 instanceof m4.l
            if (r11 != 0) goto L9c
            boolean r11 = r10 instanceof m4.e0
            if (r11 == 0) goto L88
            r11 = r10
            m4.e0 r11 = (m4.e0) r11
            r0.S = r11
            r0.V = r9
            d9.k r9 = new d9.k
            h8.c r0 = f2.f.B(r0)
            r9.<init>(r4, r0)
            r9.s()
            int r4 = r11.f6574a
            m4.c r7 = new m4.c
            r7.<init>(r9, r11)
            java.lang.Object r11 = d5.i.f2881a
            boolean r11 = r3.isRestricted()
            if (r11 == 0) goto L6c
            r11 = -4
            r7.a(r11)
            goto L76
        L6c:
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            r6 = 0
            r8 = 0
            d5.i.a(r3, r4, r5, r6, r7, r8)
        L76:
            java.lang.Object r11 = r9.r()
            if (r11 != r1) goto L7d
            return r1
        L7d:
            android.graphics.Typeface r11 = (android.graphics.Typeface) r11
            m4.e0 r10 = (m4.e0) r10
            m4.y r9 = r10.f6576c
            android.graphics.Typeface r9 = f2.b.A(r11, r9, r3)
            return r9
        L88:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Unknown font type: "
            r11.<init>(r0)
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r10)
            throw r9
        L9c:
            r0.V = r4
            java.lang.UnsupportedOperationException r9 = new java.lang.UnsupportedOperationException
            java.lang.String r10 = "All preloaded fonts are optional local."
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.b.b(m4.n, j8.c):java.lang.Object");
    }

    public Bitmap c(int i10, Integer num) {
        return f2.b.g(f2.b.i(this.f6571a, i10, num));
    }

    public Typeface d(n nVar) {
        boolean z3 = nVar instanceof l;
        Typeface typeface = null;
        Context context = this.f6571a;
        if (z3) {
            l lVar = (l) nVar;
            z zVar = lVar.f6585b;
            y yVar = lVar.f6584a;
            Typeface c10 = e0.g.c("sans-serif-condensed", zVar, 0);
            if (!s8.j.b(c10, Typeface.create(Typeface.DEFAULT, zVar.P, false)) && !s8.j.b(c10, e0.g.c(null, zVar, 0))) {
                typeface = c10;
            }
            return f2.b.A(typeface, yVar, context);
        }
        if (!(nVar instanceof e0)) {
            return null;
        }
        e0 e0Var = (e0) nVar;
        int i10 = e0Var.f6574a;
        Object obj = d5.i.f2881a;
        if (!context.isRestricted()) {
            typeface = d5.i.a(context, i10, new TypedValue(), 0, null, false);
        }
        s8.j.c(typeface);
        return f2.b.A(typeface, e0Var.f6576c, context);
    }
}
