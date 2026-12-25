package t0;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Process;
import android.os.Trace;
import android.view.ActionMode;
import b1.e2;
import com.github.luben.zstd.BuildConfig;
import f0.x0;
import f2.h;
import i5.j;
import java.nio.MappedByteBuffer;
import java.util.HashSet;
import java.util.Set;
import org.maplibre.android.log.Logger;
import u5.p;
import y3.z;
import z.e1;
import z.n0;
import z4.i;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ c(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    private final void a() {
        p pVar = (p) this.Q;
        synchronized (pVar.f8709d) {
            try {
                if (pVar.f8712h == null) {
                    return;
                }
                try {
                    j c10 = pVar.c();
                    int i10 = c10.f4846f;
                    if (i10 == 2) {
                        synchronized (pVar.f8709d) {
                        }
                    }
                    if (i10 == 0) {
                        try {
                            Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            t6.e eVar = pVar.f8708c;
                            Context context = pVar.f8706a;
                            eVar.getClass();
                            Typeface a10 = e5.d.a(context, new j[]{c10}, 0);
                            MappedByteBuffer D = za.b.D(pVar.f8706a, c10.f4842a);
                            if (D != null && a10 != null) {
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    e2 e2Var = new e2(a10, h.k0(D));
                                    Trace.endSection();
                                    synchronized (pVar.f8709d) {
                                        try {
                                            f2.f fVar = pVar.f8712h;
                                            if (fVar != null) {
                                                fVar.G(e2Var);
                                            }
                                        } finally {
                                        }
                                    }
                                    pVar.b();
                                    return;
                                } finally {
                                    Trace.endSection();
                                }
                            }
                            throw new RuntimeException("Unable to open file.");
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    throw new RuntimeException("fetchFonts result is not OK. (" + i10 + ")");
                } catch (Throwable th2) {
                    synchronized (pVar.f8709d) {
                        try {
                            f2.f fVar2 = pVar.f8712h;
                            if (fVar2 != null) {
                                fVar2.F(th2);
                            }
                            pVar.b();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                gb.a aVar = (gb.a) this.Q;
                aVar.f();
                f fVar = (f) aVar.f3945d;
                Set<a> set = (HashSet) aVar.f3948h;
                synchronized (fVar.f8552a) {
                    if (set == null) {
                        try {
                            set = fVar.f8553b.keySet();
                        } finally {
                        }
                    }
                    for (a aVar2 : set) {
                        if (fVar.f8553b.containsKey(aVar2)) {
                            fVar.j((b) fVar.f8553b.get(aVar2));
                        }
                    }
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((x0) this.Q).c();
                return;
            case Logger.VERBOSE /* 2 */:
                a();
                return;
            case Logger.DEBUG /* 3 */:
                ActionMode actionMode = ((x1.f) this.Q).f9243h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case Logger.INFO /* 4 */:
                y.c cVar = (y.c) this.Q;
                i iVar = cVar.f9543g;
                if (iVar != null) {
                    iVar.a(null);
                    cVar.f9543g = null;
                    return;
                }
                return;
            case 5:
                z zVar = (z) this.Q;
                Trace.beginSection("measureAndLayout");
                try {
                    zVar.S.q(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        zVar.i();
                        Trace.endSection();
                        zVar.f9879y0 = false;
                        return;
                    } finally {
                    }
                } finally {
                }
            case 6:
                Runnable runnable = (Runnable) this.Q;
                Process.setThreadPriority(-3);
                runnable.run();
                return;
            case 7:
                n0 n0Var = (n0) this.Q;
                synchronized (n0Var.f10498l0) {
                    try {
                        n0Var.f10500n0 = null;
                        z.x0 x0Var = n0Var.f10499m0;
                        if (x0Var != null) {
                            n0Var.f10499m0 = null;
                            n0Var.f(x0Var);
                        }
                    } finally {
                    }
                }
                return;
            default:
                ((e1) this.Q).o();
                return;
        }
    }
}
