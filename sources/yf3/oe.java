package yf3;

import com.tencent.mm.autogen.mmdata.rpt.RemarkTagOperateLogStruct;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class oe implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f435810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435811e;

    public oe(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI, long j16) {
        this.f435811e = sayHiWithSnsPermissionUI;
        this.f435810d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemarkTagOperateLogStruct remarkTagOperateLogStruct = new RemarkTagOperateLogStruct();
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435811e;
        if (sayHiWithSnsPermissionUI.L == null) {
            sayHiWithSnsPermissionUI.L = new ArrayList();
        }
        if (sayHiWithSnsPermissionUI.f145076x0 == null) {
            sayHiWithSnsPermissionUI.f145076x0 = new ArrayList();
        }
        if (sayHiWithSnsPermissionUI.f145076x0 == null) {
            sayHiWithSnsPermissionUI.f145076x0 = new ArrayList();
        }
        ArrayList arrayList = sayHiWithSnsPermissionUI.L;
        remarkTagOperateLogStruct.f57046d = remarkTagOperateLogStruct.b("friendUsername", sayHiWithSnsPermissionUI.f145063r, true);
        long j16 = 0;
        remarkTagOperateLogStruct.f57047e = sayHiWithSnsPermissionUI.X ? 1L : 0L;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (sayHiWithSnsPermissionUI.f145079y0.contains((String) it.next())) {
                i16++;
            }
        }
        remarkTagOperateLogStruct.f57049g = i16;
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            if (sayHiWithSnsPermissionUI.f145054l1.contains((String) it5.next())) {
                j16++;
            }
        }
        remarkTagOperateLogStruct.f57051i = j16;
        Iterator it6 = arrayList.iterator();
        int i17 = 0;
        while (it6.hasNext()) {
            if (sayHiWithSnsPermissionUI.f145062q1.contains((String) it6.next())) {
                i17++;
            }
        }
        remarkTagOperateLogStruct.f57050h = i17;
        Iterator it7 = arrayList.iterator();
        int i18 = 0;
        while (it7.hasNext()) {
            if (sayHiWithSnsPermissionUI.f145060p1.contains((String) it7.next())) {
                i18++;
            }
        }
        remarkTagOperateLogStruct.f57048f = i18;
        remarkTagOperateLogStruct.f57055m = System.currentTimeMillis() - sayHiWithSnsPermissionUI.f145074w1;
        remarkTagOperateLogStruct.f57056n = sayHiWithSnsPermissionUI.Y;
        long j17 = this.f435810d;
        remarkTagOperateLogStruct.f57057o = j17;
        remarkTagOperateLogStruct.f57052j = sayHiWithSnsPermissionUI.Z;
        Iterator it8 = arrayList.iterator();
        int i19 = 0;
        while (it8.hasNext()) {
            if (!sayHiWithSnsPermissionUI.f145076x0.contains((String) it8.next())) {
                i19++;
            }
        }
        Iterator it9 = sayHiWithSnsPermissionUI.f145076x0.iterator();
        int i26 = 0;
        while (it9.hasNext()) {
            if (!arrayList.contains((String) it9.next())) {
                i26++;
            }
        }
        remarkTagOperateLogStruct.f57058p = sayHiWithSnsPermissionUI.f145073w ? 4L : 2L;
        MMLimitedClearEditText mMLimitedClearEditText = sayHiWithSnsPermissionUI.f145053i;
        String strTrim = (mMLimitedClearEditText == null || mMLimitedClearEditText.getText() == null || sayHiWithSnsPermissionUI.f145053i.getText().toString() == null) ? "" : sayHiWithSnsPermissionUI.f145053i.getText().toString().trim();
        String str = strTrim != null ? strTrim : "";
        if (yy0.t1.b(sayHiWithSnsPermissionUI.V)) {
            if (!sayHiWithSnsPermissionUI.T) {
                sayHiWithSnsPermissionUI.W = 3;
            } else if (yy0.t1.b(sayHiWithSnsPermissionUI.U)) {
                if (str.equals(sayHiWithSnsPermissionUI.U)) {
                    sayHiWithSnsPermissionUI.W = 3;
                } else {
                    sayHiWithSnsPermissionUI.W = 2;
                }
            } else if (sayHiWithSnsPermissionUI.U.equals(str)) {
                sayHiWithSnsPermissionUI.W = 1;
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                sayHiWithSnsPermissionUI.W = 3;
            } else {
                sayHiWithSnsPermissionUI.W = 2;
            }
        } else if (sayHiWithSnsPermissionUI.V.equals(str)) {
            sayHiWithSnsPermissionUI.W = 3;
        } else {
            sayHiWithSnsPermissionUI.W = 2;
        }
        remarkTagOperateLogStruct.f57059q = sayHiWithSnsPermissionUI.W;
        remarkTagOperateLogStruct.f57054l = i19;
        remarkTagOperateLogStruct.f57053k = i26;
        remarkTagOperateLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "22865 setAddedLabelCnt = " + i19 + ",setRemovedLabelCnt = " + i26 + ",oriLabelCnt = " + sayHiWithSnsPermissionUI.Z + ",opResult = " + j17 + ",totalLabelCnt = " + sayHiWithSnsPermissionUI.Y + ",selectNewLabelCnt = " + i18 + ",selectAddLabelCnt = " + i17 + ",addRemarkType = " + sayHiWithSnsPermissionUI.W + ",scene= 2,newLebalCountBySearch = " + i16 + ",searchAddLabelCnt = " + j16, null);
    }
}
