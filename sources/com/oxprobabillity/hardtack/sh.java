package com.oxprobabillity.hardtack;

import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class sh implements Closeable {
    public final ParcelFileDescriptor P;
    public final PdfRenderer Q;
    public final l9.c R;
    public final ArrayList S;
    public boolean T;

    public sh(File file) {
        ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
        this.P = open;
        PdfRenderer pdfRenderer = new PdfRenderer(open);
        this.Q = pdfRenderer;
        this.R = new l9.c();
        x8.d T = f2.e.T(0, pdfRenderer.getPageCount());
        ArrayList arrayList = new ArrayList(d8.p.T(T, 10));
        Iterator it = T.iterator();
        while (true) {
            x8.c cVar = (x8.c) it;
            if (cVar.R) {
                PdfRenderer.Page openPage = this.Q.openPage(cVar.nextInt());
                try {
                    c8.j jVar = new c8.j(Integer.valueOf(openPage.getWidth()), Integer.valueOf(openPage.getHeight()));
                    f2.g.q(openPage, null);
                    arrayList.add(jVar);
                } finally {
                }
            } else {
                this.S = arrayList;
                return;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        d9.z.r(h7.f1718b, null, null, new b1.f(this, null), 3);
    }
}
