package zs1;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.downloader_app.model.r0;
import java.util.LinkedList;
import ss1.q;
import ts1.s;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f447290d;

    public e(f fVar) {
        this.f447290d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f447290d;
        fVar.f447294g.d();
        fVar.f447292e.dismiss();
        if (fVar.f447291d) {
            ((q) ((s) n0.c(s.class))).getClass();
            LinkedList linkedList = r0.f91957a;
            Bundle bundleExtra = ((Activity) fVar.f447293f).getIntent().getBundleExtra("download_params");
            if (bundleExtra != null) {
                ((q) ((s) n0.c(s.class))).sa(fVar.f447293f, new Intent().putExtras(bundleExtra), null);
            }
        }
    }
}
