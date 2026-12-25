package com.oxprobabillity.hardtack;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p6 extends j8.i implements r8.e {
    public final /* synthetic */ int T = 4;
    public int U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;
    public Object Z;

    /* renamed from: a0, reason: collision with root package name */
    public /* synthetic */ Object f2034a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ Object f2035b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(ContentResolver contentResolver, Uri uri, r5.a aVar, f9.c cVar, Context context, h8.c cVar2) {
        super(2, cVar2);
        this.X = contentResolver;
        this.Y = uri;
        this.Z = aVar;
        this.f2034a0 = cVar;
        this.f2035b0 = context;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((p6) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((p6) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((p6) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.DEBUG /* 3 */:
                ((p6) m((h8.c) obj2, (g9.g) obj)).o(c8.a0.f1343a);
                return i8.a.P;
            case Logger.INFO /* 4 */:
                return ((p6) m((h8.c) obj2, (g9.g) obj)).o(c8.a0.f1343a);
            default:
                return ((p6) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
        }
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [j8.i, r8.c] */
    /* JADX WARN: Type inference failed for: r9v5, types: [j8.i, r8.c] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new p6((k2.z0) this.X, (k2.g1) this.f2034a0, (k2.z0) this.Y, (k2.h1) this.f2035b0, (k2.z0) this.Z, cVar);
            case BuildConfig.VERSION_CODE /* 1 */:
                p6 p6Var = new p6((d1.g1) this.Z, (d1.k1) this.f2034a0, (r8.c) this.f2035b0, cVar);
                p6Var.Y = obj;
                return p6Var;
            case Logger.VERBOSE /* 2 */:
                p6 p6Var2 = new p6((d1.g1) this.Z, (i2.k0) this.f2034a0, (r8.c) this.f2035b0, cVar);
                p6Var2.Y = obj;
                return p6Var2;
            case Logger.DEBUG /* 3 */:
                p6 p6Var3 = new p6((r8.a) this.f2035b0, cVar);
                p6Var3.f2034a0 = obj;
                return p6Var3;
            case Logger.INFO /* 4 */:
                p6 p6Var4 = new p6((ContentResolver) this.X, (Uri) this.Y, (r5.a) this.Z, (f9.c) this.f2034a0, (Context) this.f2035b0, cVar);
                p6Var4.W = obj;
                return p6Var4;
            default:
                p6 p6Var5 = new p6((y7.g) this.Y, (y7.o1) this.Z, (y7.m1) this.f2034a0, (r8.e) this.f2035b0, cVar);
                p6Var5.X = obj;
                return p6Var5;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:354:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x070b A[Catch: all -> 0x071c, TryCatch #17 {all -> 0x071c, blocks: (B:386:0x0706, B:358:0x0708, B:360:0x0710, B:357:0x070b), top: B:385:0x0706, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0710 A[Catch: all -> 0x071c, TRY_LEAVE, TryCatch #17 {all -> 0x071c, blocks: (B:386:0x0706, B:358:0x0708, B:360:0x0710, B:357:0x070b), top: B:385:0x0706, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x075e A[Catch: all -> 0x07bb, TryCatch #15 {all -> 0x07bb, blocks: (B:351:0x07ae, B:352:0x06ed, B:355:0x0701, B:362:0x0721, B:369:0x074e, B:371:0x075e, B:373:0x0766, B:384:0x071d, B:386:0x0706, B:358:0x0708, B:360:0x0710, B:357:0x070b), top: B:350:0x07ae, inners: #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0706 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0700  */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, s8.t] */
    /* JADX WARN: Type inference failed for: r15v7, types: [l9.h, l9.i] */
    /* JADX WARN: Type inference failed for: r3v19, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v21, types: [r8.c] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v6, types: [r8.c] */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x045e -> B:106:0x0461). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:143:0x0474 -> B:107:0x0389). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0297 -> B:72:0x0256). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r37) {
        /*
            Method dump skipped, instructions count: 2026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.p6.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p6(d1.g1 g1Var, d1.k1 k1Var, r8.c cVar, h8.c cVar2) {
        super(2, cVar2);
        this.Z = g1Var;
        this.f2034a0 = k1Var;
        this.f2035b0 = (j8.i) cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p6(d1.g1 g1Var, i2.k0 k0Var, r8.c cVar, h8.c cVar2) {
        super(2, cVar2);
        this.Z = g1Var;
        this.f2034a0 = k0Var;
        this.f2035b0 = (j8.i) cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(k2.z0 z0Var, k2.g1 g1Var, k2.z0 z0Var2, k2.h1 h1Var, k2.z0 z0Var3, h8.c cVar) {
        super(2, cVar);
        this.X = z0Var;
        this.f2034a0 = g1Var;
        this.Y = z0Var2;
        this.f2035b0 = h1Var;
        this.Z = z0Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(r8.a aVar, h8.c cVar) {
        super(2, cVar);
        this.f2035b0 = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(y7.g gVar, y7.o1 o1Var, y7.m1 m1Var, r8.e eVar, h8.c cVar) {
        super(2, cVar);
        this.Y = gVar;
        this.Z = o1Var;
        this.f2034a0 = m1Var;
        this.f2035b0 = eVar;
    }
}
