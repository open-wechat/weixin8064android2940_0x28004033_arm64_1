package zl2;

import com.tencent.wechat.aff.finder.FinderDataService;
import gf5.qn;

/* loaded from: classes9.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public String f446054d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f446055e = "";

    @Override // java.lang.Runnable
    public void run() {
        if (this.f446054d.length() == 0) {
            return;
        }
        FinderDataService.getInstance().reportMsgReadCGIAsync(this.f446055e, this.f446054d, qn.FinderPersonalMsgReadReportScene_Read, new c(this));
    }
}
