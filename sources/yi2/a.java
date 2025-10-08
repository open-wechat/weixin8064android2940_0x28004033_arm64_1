package yi2;

import ah0.v;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import g42.f;
import h42.c;
import h42.d;
import h42.s;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import ph5.n0;
import sf2.f1;
import v52.l2;
import v52.m2;
import wq4.jp1;
import zb5.f0;

/* loaded from: classes2.dex */
public final class a extends d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f437047g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ DataBuffer f437048h;

    public a(b bVar, DataBuffer dataBuffer) {
        this.f437047g = bVar;
        this.f437048h = dataBuffer;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(c dispatcher, h42.a event) {
        int i16;
        o.g(dispatcher, "dispatcher");
        o.g(event, "event");
        if ((event instanceof s) && ((i16 = ((s) event).f258965d) == 6 || i16 == 7 || i16 == 0)) {
            return true;
        }
        if (!(event instanceof f)) {
            return false;
        }
        int i17 = ((f) event).f236016d;
        return i17 == 27 || i17 == 28 || i17 == 26;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        FinderItem feedObject;
        jp1 liveInfo;
        o.g(ev5, "ev");
        if (!(ev5 instanceof s)) {
            return;
        }
        b bVar = this.f437047g;
        DataBuffer dataBuffer = this.f437048h;
        s sVar = (s) ev5;
        FeedData feedData = sVar.f258975n;
        int i16 = sVar.f258973l;
        if (feedData == null) {
            bVar.getClass();
            return;
        }
        FeedData feedData2 = bVar.f437049a;
        if (!(!(feedData2 != null && feedData.getId() == feedData2.getId()))) {
            feedData = null;
        }
        if (feedData == null) {
            return;
        }
        int i17 = 1;
        while (true) {
            Object objY = n0.Y(dataBuffer, i16 + i17);
            f1 f1Var = objY instanceof f1 ? (f1) objY : null;
            if (f1Var != null && (feedObject = f1Var.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null) {
                m2 m2Var = (m2) ((f0) bv4.n0.c(f0.class));
                synchronized (m2Var) {
                    String strAa = m2Var.aa(liveInfo);
                    String string = liveInfo.getString(3);
                    if ((strAa == null || strAa.length() == 0) || m2Var.f378565e.contains(strAa) || m2Var.f378566f.contains(strAa)) {
                        com.tencent.mm.sdk.platformtools.m2.j(m2Var.f378564d, "preload hit cache, key:" + strAa + ", liveId:" + v.t(liveInfo.getLong(0)) + ", streamUrl:" + string, null);
                    } else {
                        if (string == null || string.length() == 0) {
                            com.tencent.mm.sdk.platformtools.m2.j(m2Var.f378564d, "preload hit cache, key:" + strAa + ", liveId:" + v.t(liveInfo.getLong(0)) + ", streamUrl:" + string, null);
                        } else {
                            m2Var.f378566f.add(strAa);
                            l.d(h2.f293122d, p1.f293216c, null, new l2(m2Var, strAa, liveInfo, string, null), 2, null);
                        }
                    }
                }
            }
            if (i17 == 5) {
                bVar.f437049a = feedData;
                return;
            }
            i17++;
        }
    }
}
