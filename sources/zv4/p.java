package zv4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class p implements y20.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f447738a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wv4.i f447739b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f447740c;

    public p(t tVar, HashMap map, wv4.i iVar) {
        this.f447740c = tVar;
        this.f447738a = map;
        this.f447739b = iVar;
    }

    @Override // y20.j
    public void a(List list, Map map, Map map2, List list2, Map map3, y20.k kVar, int i16, long j16) throws ClassNotFoundException, IOException {
        m2.j("MicroMsg.UDRLogic", "batch check callback errorCode:%d", Integer.valueOf(i16));
        for (String str : map.keySet()) {
            c(str, (List) map.get(str), ((Integer) map2.get(str)).intValue(), y20.k.f428762d, i16, j16);
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            c(str2, null, ((Integer) map2.get(str2)).intValue(), y20.k.f428763e, i16, j16);
        }
        for (String str3 : map3.keySet()) {
            t.a(this.f447740c, str3, null, ((Integer) map3.get(str3)).intValue(), i16, j16, null, UDRConstants$UDRResourceScene.BatchCheck, this.f447738a, this.f447739b);
            if (map2 != null) {
                t.b(this.f447740c, str3, ((Integer) map2.get(str3)).intValue());
            }
        }
    }

    @Override // y20.j
    public Map b() {
        return null;
    }

    @Override // y20.j
    public void c(String str, List list, int i16, y20.k kVar, int i17, long j16) throws ClassNotFoundException, IOException {
        t.a(this.f447740c, str, list, kVar.ordinal(), i17, j16, null, UDRConstants$UDRResourceScene.BatchCheck, this.f447738a, this.f447739b);
        t.b(this.f447740c, str, i16);
    }

    @Override // y20.j
    public void d(String str, List list, int i16, y20.k kVar, int i17, long j16, String str2) {
    }

    @Override // y20.j
    public void e(List list, Map map, List list2, Map map2, y20.k kVar, int i16, long j16, int i17, int i18, com.tencent.mm.protobuf.g gVar) {
    }
}
