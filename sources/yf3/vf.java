package yf3;

import com.tencent.mm.autogen.mmdata.rpt.RemarkTagOperateLogStruct;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class vf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f436031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f436032e;

    public vf(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3, long j16) {
        this.f436032e = sayHiWithSnsPermissionUI3;
        this.f436031d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemarkTagOperateLogStruct remarkTagOperateLogStruct = new RemarkTagOperateLogStruct();
        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f436032e;
        if (sayHiWithSnsPermissionUI3.N == null) {
            sayHiWithSnsPermissionUI3.N = new ArrayList();
        }
        if (sayHiWithSnsPermissionUI3.f145099r1 == null) {
            sayHiWithSnsPermissionUI3.f145099r1 = new ArrayList();
        }
        if (sayHiWithSnsPermissionUI3.f145099r1 == null) {
            sayHiWithSnsPermissionUI3.f145099r1 = new ArrayList();
        }
        ArrayList arrayList = sayHiWithSnsPermissionUI3.N;
        remarkTagOperateLogStruct.f57046d = remarkTagOperateLogStruct.b("friendUsername", sayHiWithSnsPermissionUI3.f145108w, true);
        long j16 = 0;
        remarkTagOperateLogStruct.f57047e = sayHiWithSnsPermissionUI3.f145114y0 ? 1L : 0L;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (sayHiWithSnsPermissionUI3.f145101s1.contains((String) it.next())) {
                i16++;
            }
        }
        remarkTagOperateLogStruct.f57049g = i16;
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            if (sayHiWithSnsPermissionUI3.f145103t1.contains((String) it5.next())) {
                j16++;
            }
        }
        remarkTagOperateLogStruct.f57051i = j16;
        Iterator it6 = arrayList.iterator();
        int i17 = 0;
        while (it6.hasNext()) {
            if (sayHiWithSnsPermissionUI3.f145107v1.contains((String) it6.next())) {
                i17++;
            }
        }
        remarkTagOperateLogStruct.f57050h = i17;
        Iterator it7 = arrayList.iterator();
        int i18 = 0;
        while (it7.hasNext()) {
            if (sayHiWithSnsPermissionUI3.f145105u1.contains((String) it7.next())) {
                i18++;
            }
        }
        remarkTagOperateLogStruct.f57048f = i18;
        remarkTagOperateLogStruct.f57055m = System.currentTimeMillis() - sayHiWithSnsPermissionUI3.B1;
        remarkTagOperateLogStruct.f57056n = sayHiWithSnsPermissionUI3.f145089l1;
        long j17 = this.f436031d;
        remarkTagOperateLogStruct.f57057o = j17;
        remarkTagOperateLogStruct.f57052j = sayHiWithSnsPermissionUI3.f145095p1;
        Iterator it8 = arrayList.iterator();
        int i19 = 0;
        while (it8.hasNext()) {
            if (!sayHiWithSnsPermissionUI3.f145099r1.contains((String) it8.next())) {
                i19++;
            }
        }
        Iterator it9 = sayHiWithSnsPermissionUI3.f145099r1.iterator();
        int i26 = 0;
        while (it9.hasNext()) {
            if (!arrayList.contains((String) it9.next())) {
                i26++;
            }
        }
        remarkTagOperateLogStruct.f57058p = sayHiWithSnsPermissionUI3.B ? 4L : 2L;
        MMLimitedClearEditText mMLimitedClearEditText = sayHiWithSnsPermissionUI3.f145088i;
        String strTrim = (mMLimitedClearEditText == null || mMLimitedClearEditText.getText() == null || sayHiWithSnsPermissionUI3.f145088i.getText().toString() == null) ? "" : sayHiWithSnsPermissionUI3.f145088i.getText().toString().trim();
        String str = strTrim != null ? strTrim : "";
        if (yy0.t1.b(sayHiWithSnsPermissionUI3.f145094p0)) {
            if (!sayHiWithSnsPermissionUI3.Y) {
                sayHiWithSnsPermissionUI3.f145111x0 = 3;
            } else if (yy0.t1.b(sayHiWithSnsPermissionUI3.Z)) {
                if (str.equals(sayHiWithSnsPermissionUI3.Z)) {
                    sayHiWithSnsPermissionUI3.f145111x0 = 3;
                } else {
                    sayHiWithSnsPermissionUI3.f145111x0 = 2;
                }
            } else if (sayHiWithSnsPermissionUI3.Z.equals(str)) {
                sayHiWithSnsPermissionUI3.f145111x0 = 1;
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                sayHiWithSnsPermissionUI3.f145111x0 = 3;
            } else {
                sayHiWithSnsPermissionUI3.f145111x0 = 2;
            }
        } else if (sayHiWithSnsPermissionUI3.f145094p0.equals(str)) {
            sayHiWithSnsPermissionUI3.f145111x0 = 3;
        } else {
            sayHiWithSnsPermissionUI3.f145111x0 = 2;
        }
        remarkTagOperateLogStruct.f57059q = sayHiWithSnsPermissionUI3.f145111x0;
        remarkTagOperateLogStruct.f57054l = i19;
        remarkTagOperateLogStruct.f57053k = i26;
        remarkTagOperateLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "22865 setAddedLabelCnt = " + i19 + ",setRemovedLabelCnt = " + i26 + ",oriLabelCnt = " + sayHiWithSnsPermissionUI3.f145095p1 + ",opResult = " + j17 + ",totalLabelCnt = " + sayHiWithSnsPermissionUI3.f145089l1 + ",selectNewLabelCnt = " + i18 + ",selectAddLabelCnt = " + i17 + ",addRemarkType = " + sayHiWithSnsPermissionUI3.f145111x0 + ",scene= 2,newLebalCountBySearch = " + i16 + ",searchAddLabelCnt = " + j16, null);
    }
}
