package yh4;

import com.tencent.mm.sdk.platformtools.m2;
import es2.x;
import fs2.u;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public class d implements x {

    /* renamed from: d */
    public final /* synthetic */ f f436962d;

    public d(f fVar) {
        this.f436962d = fVar;
    }

    @Override // es2.x
    public void H0(u uVar) {
        m2.j("FTSMatchContact", "syncMatchResultListener.onFTSSearchEnd " + uVar, null);
        a aVar = (a) uVar.f233127b.f233043m;
        if (aVar == null) {
            return;
        }
        CountDownLatch countDownLatch = (CountDownLatch) ((ConcurrentHashMap) this.f436962d.f436964a).remove(aVar);
        int i16 = uVar.f233128c;
        if (i16 == -3 || i16 == -2 || i16 == -1) {
            aVar.a(Collections.emptyList());
        } else if (i16 == 0) {
            List list = uVar.f233130e;
            if (list == null || list.size() == 0) {
                m2.j("FTSMatchContact", "local contact search size 0", null);
                aVar.a(Collections.emptyList());
                if (countDownLatch == null) {
                    m2.s("FTSMatchContact", "syncMatchResultListener try to countDown in FTS_OK when latch is null", null);
                    return;
                }
                m2.j("FTSMatchContact", "syncMatchResultListener FTS_OK countdown latch " + countDownLatch, null);
                countDownLatch.countDown();
                return;
            }
            aVar.a(uVar.f233130e);
        }
        if (countDownLatch == null) {
            m2.s("FTSMatchContact", "syncMatchResultListener try to countDown in finally when latch is null", null);
            return;
        }
        m2.j("FTSMatchContact", "syncMatchResultListener finally countdown latch " + countDownLatch, null);
        countDownLatch.countDown();
    }
}
