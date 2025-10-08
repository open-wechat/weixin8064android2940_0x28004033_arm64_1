package ye2;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.MegaVideoSeeLaterDeletedEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rg0.j1;
import sf2.j5;
import wq4.jz;
import wq4.xr0;
import wq4.zr0;

/* loaded from: classes2.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f435151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f435152e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m82.h hVar, Continuation continuation, p0 p0Var) {
        super(2, continuation);
        this.f435151d = hVar;
        this.f435152e = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f435151d, continuation, this.f435152e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        zr0 zr0Var = (zr0) ((m82.i) this.f435151d).f303345b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        p0 p0Var = this.f435152e;
        p0Var.f435201v = jCurrentTimeMillis;
        p0Var.f435200u = zr0Var.getByteString(4);
        xr0 xr0Var = (xr0) zr0Var.getCustom(3);
        if (xr0Var != null) {
            j1.u().d().x(y2.USERINFO_FINDER_FEED_SAFE_CHECK_INTERVAL_SEC_INT_SYNC, new Integer(xr0Var.getInteger(0)));
            j1.u().d().x(y2.USERINFO_FINDER_FEED_SAFE_CHECK_LAST_COUNT_INT_SYNC, new Integer(xr0Var.getInteger(1)));
        }
        LinkedList list = zr0Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getCheck_result(...)");
        ArrayList<jz> arrayList = new ArrayList();
        for (Object obj3 : list) {
            if (((jz) obj3).getLong(1) != 0) {
                arrayList.add(obj3);
            }
        }
        m2.j(p0Var.f435182c, "mega_verify spam list size: %d", new Integer(arrayList.size()));
        if (arrayList.size() > 0) {
            for (jz jzVar : arrayList) {
                long j16 = jzVar.getLong(0);
                Iterator it = p0Var.j().getDataListJustForAdapter().iterator();
                while (true) {
                    obj2 = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    j5 j5Var = (j5) next;
                    if ((j5Var instanceof af2.a) && j5Var.getItemId() == j16) {
                        break;
                    }
                }
                j5 j5Var2 = (j5) next;
                Iterator it5 = p0Var.j().getDataListJustForAdapter().iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    j5 j5Var3 = (j5) next2;
                    if ((j5Var3 instanceof af2.c) && j5Var3.getItemId() == j16) {
                        obj2 = next2;
                        break;
                    }
                }
                j5 j5Var4 = (j5) obj2;
                if (j5Var2 != null) {
                    if (jzVar.getBoolean(3)) {
                        m2.j(p0Var.f435182c, "mega_verify spam lv all scene: %s", new Long(j16));
                        FeedDeleteEvent feedDeleteEvent = new FeedDeleteEvent();
                        feedDeleteEvent.f51594g.f212690a = j5Var2.getItemId();
                        feedDeleteEvent.e();
                    } else {
                        p0.b(p0Var, j5Var2, true);
                    }
                } else if (j5Var4 == null) {
                    m2.j(p0Var.f435182c, "mega_verify unkown feed: %s", new Long(j16));
                } else if (jzVar.getBoolean(3)) {
                    m2.j(p0Var.f435182c, "mega_verify spam later all scene: %s", new Long(j16));
                    MegaVideoSeeLaterDeletedEvent megaVideoSeeLaterDeletedEvent = new MegaVideoSeeLaterDeletedEvent();
                    megaVideoSeeLaterDeletedEvent.f51840g.f213996a = (BaseFinderFeed) j5Var4;
                    megaVideoSeeLaterDeletedEvent.e();
                } else {
                    p0.b(p0Var, j5Var4, false);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
