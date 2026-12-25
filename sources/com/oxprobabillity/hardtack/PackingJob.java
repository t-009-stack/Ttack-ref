package com.oxprobabillity.hardtack;

import android.app.job.JobParameters;
import android.app.job.JobService;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class PackingJob extends JobService {
    public static c8.j P;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        s8.j.f("p", jobParameters);
        setNotification(jobParameters, 72, x5.P(), 1);
        b8 b8Var = b8.f1465a;
        if (!b8.n()) {
            fe feVar = fe.f1630a;
            sd k10 = fe.k();
            if (k10 == null || k10.e != null) {
                return false;
            }
        }
        P = new c8.j(this, jobParameters);
        b8.r();
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        s8.j.f("p", jobParameters);
        P = null;
        b8 b8Var = b8.f1465a;
        if (!b8.n()) {
            fe feVar = fe.f1630a;
            sd k10 = fe.k();
            if (k10 == null || k10.e != null) {
                return false;
            }
            return true;
        }
        return true;
    }
}
