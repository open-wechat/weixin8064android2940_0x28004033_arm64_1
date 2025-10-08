package zd2;

import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes3.dex */
public final class y4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a5 f444348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f444349e;

    public y4(a5 a5Var, kotlin.jvm.internal.h0 h0Var) {
        this.f444348d = a5Var;
        this.f444349e = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a5 a5Var = this.f444348d;
        kotlin.jvm.internal.h0 h0Var = this.f444349e;
        synchronized (a5Var) {
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveMsgSpeedControlSlice", "add msg size = " + ((ArrayList) h0Var.f292782d).size(), null);
            a5Var.f443575m.addAll((Collection) h0Var.f292782d);
            if (a5Var.f443575m.size() > a5Var.f443571f.getInteger(0)) {
                int size = a5Var.f443575m.size() - a5Var.f443571f.getInteger(0);
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveMsgSpeedControlSlice", "cacheSize: " + a5Var.f443575m.size() + ", reach cache limit:" + a5Var.f443571f.getInteger(0) + " del size:" + size, null);
                a5Var.f443575m.d(size);
            }
        }
    }
}
