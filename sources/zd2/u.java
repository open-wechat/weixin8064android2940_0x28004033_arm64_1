package zd2;

import android.content.Context;
import dz0.ra;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import qb2.nc;
import wq4.d62;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f444104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f444105e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, long j16) {
        super(0);
        this.f444104d = wVar;
        this.f444105e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        Object next2;
        xh0.w wVar;
        w wVar2 = this.f444104d;
        wVar2.getClass();
        long j16 = this.f444105e;
        if (j16 > 0) {
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
            ei0.v0 v0Var = nc.f334685c;
            ni0.s sVar = v0Var instanceof ni0.s ? (ni0.s) v0Var : null;
            if (sVar != null && (wVar = sVar.G1.f356126a) != null) {
                xh0.x listener = wVar2.f444288s;
                xh0.t tVar = (xh0.t) wVar;
                kotlin.jvm.internal.o.g(listener, "listener");
                if (!tVar.f423678g.contains(listener)) {
                    tVar.a(listener);
                }
            }
            i iVar = wVar2.f444281i;
            if (iVar == i.f443829e || iVar == i.f443831g) {
                CopyOnWriteArrayList copyOnWriteArrayList = ((w) wVar2.business(w.class)).f444279g;
                ArrayList arrayList = new ArrayList();
                Iterator it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next3 = it.next();
                    if (((j) next3).f443846a == l.f443890d) {
                        arrayList.add(next3);
                    }
                }
                for (Iterator it5 = arrayList.iterator(); it5.hasNext(); it5 = it5) {
                    j jVar = (j) it5.next();
                    StringBuilder sb6 = new StringBuilder("checkPlayInLivingInMiniMode id:");
                    sb6.append(jVar.f443847b.getString(0));
                    sb6.append(" diff:");
                    d62 d62Var = jVar.f443847b;
                    sb6.append(d62Var.getLong(1) - j16);
                    sb6.append(" state:");
                    sb6.append(jVar.f443846a);
                    sb6.append(" anchorT:");
                    sb6.append(j16);
                    sb6.append(" statT:");
                    sb6.append(d62Var.getLong(1));
                    com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", sb6.toString(), null);
                }
                Iterator it6 = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it6.next();
                    j jVar2 = (j) next;
                    long j17 = jVar2.f443847b.getLong(1);
                    d62 d62Var2 = jVar2.f443847b;
                    if (j16 > d62Var2.getLong(1) && (j17 + d62Var2.getLong(2)) - j16 > 5000 && jVar2.f443846a == l.f443890d) {
                        break;
                    }
                }
                j jVar3 = (j) next;
                if (jVar3 != null) {
                    d62 d62Var3 = jVar3.f443847b;
                    long j18 = (d62Var3.getLong(1) + d62Var3.getLong(2)) - j16;
                    long j19 = d62Var3.getLong(2) - j18;
                    com.tencent.mm.sdk.platformtools.m2.s("LiveAdVideoSlice", "startPlayLivingAdVideoInMiniMode id:" + d62Var3.getString(0) + " left" + j18 + "  startPos:" + j19 + " duration:" + d62Var3.getLong(2), null);
                    h hVar = wVar2.f444285p;
                    if (hVar != null && hVar.getPlayer().isPlaying()) {
                        com.tencent.mm.sdk.platformtools.m2.s("LiveAdVideoSlice", "loadLivingVideoInMiniMode return for playing.", null);
                    } else {
                        qi0.c cVar = qi0.c.f337183a;
                        if (((com.tencent.mm.plugin.ball.service.d) qi0.c.f337184b.f337192a).f87720d.f87642o.f87657d) {
                            String string = d62Var3.getString(3);
                            if (string == null) {
                                string = "";
                            }
                            if (string.length() == 0) {
                                com.tencent.mm.sdk.platformtools.m2.s("LiveAdVideoSlice", "loadLivingVideoInMiniMode return for url:".concat(string), null);
                            } else {
                                String string2 = d62Var3.getString(0);
                                wVar2.f444283n = string2 != null ? string2 : "";
                                com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "loadLivingVideoInMiniMode start play startPositionMs:" + j19 + " duration:" + d62Var3.getLong(2) + " url:" + string, null);
                                if (wVar2.f444285p == null) {
                                    w wVar3 = (w) wVar2.business(w.class);
                                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                                    wVar3.f444285p = new h(context);
                                }
                                h hVar2 = wVar2.f444285p;
                                if (hVar2 != null ? hVar2.u(d62Var3, j19, new t(wVar2, d62Var3)) : false) {
                                    com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "handleOnMiniVideoViewStart liveAdId:" + d62Var3.getString(0), null);
                                    ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
                                    ei0.v0 v0Var2 = nc.f334685c;
                                    ni0.s sVar2 = v0Var2 instanceof ni0.s ? (ni0.s) v0Var2 : null;
                                    if (sVar2 != null) {
                                        sVar2.a1(true);
                                    }
                                    wVar2.f444284o.setValue(f.f443760g);
                                    jVar3.f443846a = l.f443891e;
                                }
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "loadLivingVideoInMiniMode return for isBallPlaying is false.", null);
                        }
                    }
                } else {
                    Iterator it7 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it7.next();
                        j jVar4 = (j) next2;
                        long j26 = jVar4.f443847b.getLong(1) - j16;
                        if (((1000L > j26 ? 1 : (1000L == j26 ? 0 : -1)) <= 0 && (j26 > 5001L ? 1 : (j26 == 5001L ? 0 : -1)) < 0) && jVar4.f443846a == l.f443890d) {
                            break;
                        }
                    }
                    j jVar5 = (j) next2;
                    if (jVar5 != null) {
                        d62 d62Var4 = jVar5.f443847b;
                        com.tencent.mm.sdk.platformtools.m2.s("LiveAdVideoSlice", "startPlayAnimationInMiniMode id:" + d62Var4.getString(0) + " animationDurationMs:" + (d62Var4.getLong(1) - j16), null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
