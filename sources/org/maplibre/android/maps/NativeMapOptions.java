package org.maplibre.android.maps;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class NativeMapOptions {
    private final boolean actionJournalEnabled;
    private final long actionJournalLogFileCount;
    private final long actionJournalLogFileSize;
    private final String actionJournalPath;
    private final int actionJournalRenderingReportInterval;
    private final boolean asyncRendererCleanup;
    private final boolean crossSourceCollisions;
    private final boolean fastPFOREnabled;
    private final boolean featureInfoEnabled;
    private final float pixelRatio;

    public NativeMapOptions(w wVar) {
        this.pixelRatio = wVar.f7490y0;
        this.crossSourceCollisions = wVar.f7491z0;
        this.actionJournalEnabled = wVar.A0;
        this.actionJournalPath = wVar.B0;
        this.actionJournalLogFileSize = wVar.C0;
        this.actionJournalLogFileCount = wVar.D0;
        this.actionJournalRenderingReportInterval = wVar.E0;
        this.asyncRendererCleanup = wVar.F0;
        this.fastPFOREnabled = wVar.G0;
        this.featureInfoEnabled = wVar.H0;
    }

    public boolean actionJournalEnabled() {
        return this.actionJournalEnabled;
    }

    public long actionJournalLogFileCount() {
        return this.actionJournalLogFileCount;
    }

    public long actionJournalLogFileSize() {
        return this.actionJournalLogFileSize;
    }

    public String actionJournalPath() {
        return this.actionJournalPath;
    }

    public int actionJournalRenderingReportInterval() {
        return this.actionJournalRenderingReportInterval;
    }

    public boolean asyncRendererCleanup() {
        return this.asyncRendererCleanup;
    }

    public boolean crossSourceCollisions() {
        return this.crossSourceCollisions;
    }

    public boolean fastPFOREnabled() {
        return this.fastPFOREnabled;
    }

    public boolean featureInfoEnabled() {
        return this.featureInfoEnabled;
    }

    public float pixelRatio() {
        return this.pixelRatio;
    }

    public NativeMapOptions(float f10, boolean z3) {
        this.pixelRatio = f10;
        this.crossSourceCollisions = z3;
        this.actionJournalEnabled = false;
        this.actionJournalPath = BuildConfig.FLAVOR;
        this.actionJournalLogFileSize = 0L;
        this.actionJournalLogFileCount = 0L;
        this.actionJournalRenderingReportInterval = 0;
        this.asyncRendererCleanup = false;
        this.fastPFOREnabled = false;
        this.featureInfoEnabled = false;
    }
}
