package zv4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class q implements y20.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f447741a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f447742b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f447743c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f447744d;

    public q(t tVar, HashMap map, List list, HashMap map2) {
        this.f447744d = tVar;
        this.f447741a = map;
        this.f447742b = list;
        this.f447743c = map2;
    }

    @Override // y20.j
    public void a(List list, Map map, Map map2, List list2, Map map3, y20.k kVar, int i16, long j16) {
    }

    @Override // y20.j
    public Map b() {
        return null;
    }

    @Override // y20.j
    public void c(String str, List list, int i16, y20.k kVar, int i17, long j16) throws ClassNotFoundException, IOException {
        t.a(this.f447744d, str, list, kVar.ordinal(), i17, j16, null, UDRConstants$UDRResourceScene.PeriodCheck, this.f447741a, null);
    }

    @Override // y20.j
    public void d(String str, List list, int i16, y20.k kVar, int i17, long j16, String str2) {
    }

    @Override // y20.j
    public void e(List list, Map map, List list2, Map map2, y20.k kVar, int i16, long j16, int i17, int i18, com.tencent.mm.protobuf.g gVar) throws ClassNotFoundException, IOException {
        m2.j("MicroMsg.UDRLogic", "period check callback errorCode:%d,interval:%d,isFinish:%d,newOffset:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), gVar);
        for (String str : map.keySet()) {
            c(str, (List) map.get(str), 0, y20.k.f428762d, i16, j16);
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            c((String) it.next(), null, 0, y20.k.f428763e, i16, j16);
        }
        for (String str2 : map2.keySet()) {
            t.a(this.f447744d, str2, null, ((Integer) map2.get(str2)).intValue(), i16, j16, null, UDRConstants$UDRResourceScene.PeriodCheck, this.f447741a, null);
        }
        y20.k kVar2 = y20.k.f428762d;
        t tVar = this.f447744d;
        if (kVar == kVar2 && i18 == 0) {
            m2.j("MicroMsg.UDRLogic", "period check again", null);
            if (gVar != null) {
                m2.j("MicroMsg.UDRLogic", "newOffset:%s", gVar.i());
            }
            tVar.k(this.f447742b, this.f447743c, gVar);
        }
        tVar.getClass();
        r4 r4VarDa = ((v0) ((c0) n0.c(c0.class))).da("UDRSyncSTORAGE");
        if (r4VarDa == null) {
            m2.e("MicroMsg.UDRLogic", "set interval time fail mmkv is nil", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i17 > 0) {
            r4VarDa.putInt("UDRIntervalTime", i17);
        }
        r4VarDa.putLong("UDRLastCheckTime", jCurrentTimeMillis);
        m2.j("MicroMsg.UDRLogic", "set interval:%d,currentTime:%d", Integer.valueOf(i17), Long.valueOf(jCurrentTimeMillis));
    }
}
