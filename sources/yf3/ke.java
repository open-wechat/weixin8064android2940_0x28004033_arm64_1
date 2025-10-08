package yf3;

import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class ke implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f435704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435705e;

    public ke(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI, int i16) {
        this.f435705e = sayHiWithSnsPermissionUI;
        this.f435704d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435705e;
        ArrayList arrayList = sayHiWithSnsPermissionUI.L;
        int size = arrayList.size();
        StringBuilder sb6 = new StringBuilder();
        int size2 = sayHiWithSnsPermissionUI.P.size();
        if (size2 > 0) {
            for (int i16 = 0; i16 < size2; i16++) {
                sb6.append((String) sayHiWithSnsPermissionUI.P.get(i16));
                if (i16 < size2 - 1) {
                    sb6.append("#");
                }
            }
        }
        StringBuilder sb7 = new StringBuilder();
        int size3 = arrayList.size();
        if (size3 > 0) {
            for (int i17 = 0; i17 < size3; i17++) {
                sb7.append((String) arrayList.get(i17));
                if (i17 < size3 - 1) {
                    sb7.append("#");
                }
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18713, sayHiWithSnsPermissionUI.f145063r, Integer.valueOf(this.f435704d), Integer.valueOf(sayHiWithSnsPermissionUI.f145080y1), Integer.valueOf(sayHiWithSnsPermissionUI.f145082z1), Integer.valueOf(sayHiWithSnsPermissionUI.A1), 2, Long.valueOf(System.currentTimeMillis() - sayHiWithSnsPermissionUI.f145074w1), Integer.valueOf(((com.tencent.mm.storage.o3) nt0.n8.b().r()).O(nt0.b2.f314110p, nt0.w1.s(), "weixin", "helper_entry", "filehelper")), "", sb7.toString(), sb6, Integer.valueOf(size), Integer.valueOf(sayHiWithSnsPermissionUI.B1), 0, Integer.valueOf(sayHiWithSnsPermissionUI.A[0]), Integer.valueOf(sayHiWithSnsPermissionUI.A[1]), Integer.valueOf(sayHiWithSnsPermissionUI.A[2]), Integer.valueOf(sayHiWithSnsPermissionUI.A[3]), Integer.valueOf(sayHiWithSnsPermissionUI.A[4]), Integer.valueOf(sayHiWithSnsPermissionUI.A[5]), Integer.valueOf(sayHiWithSnsPermissionUI.B[0]), Integer.valueOf(sayHiWithSnsPermissionUI.B[1]), Integer.valueOf(sayHiWithSnsPermissionUI.B[2]));
    }
}
